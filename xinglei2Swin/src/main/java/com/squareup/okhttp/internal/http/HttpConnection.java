package com.squareup.okhttp.internal.http;

import com.squareup.okhttp.Connection;
import com.squareup.okhttp.ConnectionPool;
import com.squareup.okhttp.Headers;
import com.squareup.okhttp.Response.Builder;
import com.squareup.okhttp.internal.Internal;
import com.squareup.okhttp.internal.Util;
import java.io.IOException;
import java.io.OutputStream;
import java.net.CacheRequest;
import java.net.ProtocolException;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;
import okio.Source;
import okio.Timeout;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.eclipse.jetty.http.HttpTokens;

public final class HttpConnection {
    private static final String CRLF = "\r\n";
    private static final byte[] FINAL_CHUNK = new byte[]{TarConstants.LF_NORMAL, HttpTokens.CARRIAGE_RETURN, (byte) 10, HttpTokens.CARRIAGE_RETURN, (byte) 10};
    private static final byte[] HEX_DIGITS = new byte[]{TarConstants.LF_NORMAL, (byte) 49, (byte) 50, TarConstants.LF_CHR, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, (byte) 56, (byte) 57, (byte) 97, (byte) 98, (byte) 99, (byte) 100, (byte) 101, (byte) 102};
    private static final int ON_IDLE_CLOSE = 2;
    private static final int ON_IDLE_HOLD = 0;
    private static final int ON_IDLE_POOL = 1;
    private static final int STATE_CLOSED = 6;
    private static final int STATE_IDLE = 0;
    private static final int STATE_OPEN_REQUEST_BODY = 1;
    private static final int STATE_OPEN_RESPONSE_BODY = 4;
    private static final int STATE_READING_RESPONSE_BODY = 5;
    private static final int STATE_READ_RESPONSE_HEADERS = 3;
    private static final int STATE_WRITING_REQUEST_BODY = 2;
    private final Connection connection;
    private int onIdle = 0;
    private final ConnectionPool pool;
    private final BufferedSink sink;
    private final Socket socket;
    private final BufferedSource source;
    private int state = 0;

    private class AbstractSource {
        protected final OutputStream cacheBody;
        private final CacheRequest cacheRequest;
        protected boolean closed;

        AbstractSource(CacheRequest cacheRequest) throws IOException {
            HttpConnection httpConnection = null;
            OutputStream body = cacheRequest != null ? cacheRequest.getBody() : null;
            if (body != null) {
                httpConnection = cacheRequest;
            }
            this.cacheBody = body;
            this.cacheRequest = httpConnection;
        }

        protected final void cacheWrite(Buffer buffer, long j) throws IOException {
            OutputStream outputStream = this.cacheBody;
            if (outputStream != null) {
                buffer.copyTo(outputStream, buffer.size() - j, j);
            }
        }

        protected final void endOfInput(boolean z) throws IOException {
            if (HttpConnection.this.state == 5) {
                if (this.cacheRequest != null) {
                    this.cacheBody.close();
                }
                HttpConnection.this.state = 0;
                if (z && HttpConnection.this.onIdle) {
                    HttpConnection.this.onIdle = 0;
                    Internal.instance.recycle(HttpConnection.this.pool, HttpConnection.this.connection);
                    return;
                } else if (HttpConnection.this.onIdle) {
                    HttpConnection.this.state = 6;
                    HttpConnection.this.connection.getSocket().close();
                    return;
                } else {
                    return;
                }
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("state: ");
            stringBuilder.append(HttpConnection.this.state);
            throw new IllegalStateException(stringBuilder.toString());
        }

        protected final void unexpectedEndOfInput() {
            CacheRequest cacheRequest = this.cacheRequest;
            if (cacheRequest != null) {
                cacheRequest.abort();
            }
            Util.closeQuietly(HttpConnection.this.connection.getSocket());
            HttpConnection.this.state = 6;
        }
    }

    private final class ChunkedSink implements Sink {
        private boolean closed;
        private final byte[] hex;

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private ChunkedSink() {
            /*
            r0 = this;
            com.squareup.okhttp.internal.http.HttpConnection.this = r1;
            r0.<init>();
            r1 = 18;
            r1 = new byte[r1];
            r1 = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 13, 10};
            r0.hex = r1;
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.http.HttpConnection.ChunkedSink.<init>(com.squareup.okhttp.internal.http.HttpConnection):void");
        }

        public Timeout timeout() {
            return HttpConnection.this.sink.timeout();
        }

        public void write(Buffer buffer, long j) throws IOException {
            if (this.closed) {
                throw new IllegalStateException("closed");
            } else if (j != 0) {
                writeHex(j);
                HttpConnection.this.sink.write(buffer, j);
                HttpConnection.this.sink.writeUtf8("\r\n");
            }
        }

        public synchronized void flush() throws IOException {
            if (!this.closed) {
                HttpConnection.this.sink.flush();
            }
        }

        public synchronized void close() throws IOException {
            if (!this.closed) {
                this.closed = true;
                HttpConnection.this.sink.write(HttpConnection.FINAL_CHUNK);
                HttpConnection.this.state = 3;
            }
        }

        private void writeHex(long j) throws IOException {
            int i = 16;
            do {
                i--;
                this.hex[i] = HttpConnection.HEX_DIGITS[(int) (15 & j)];
                j >>>= 4;
            } while (j != 0);
            j = HttpConnection.this.sink;
            byte[] bArr = this.hex;
            j.write(bArr, i, bArr.length - i);
        }
    }

    private class ChunkedSource extends AbstractSource implements Source {
        private static final int NO_CHUNK_YET = -1;
        private int bytesRemainingInChunk = -1;
        private boolean hasMoreChunks = true;
        private final HttpEngine httpEngine;

        ChunkedSource(CacheRequest cacheRequest, HttpEngine httpEngine) throws IOException {
            super(cacheRequest);
            this.httpEngine = httpEngine;
        }

        public long read(Buffer buffer, long j) throws IOException {
            if (j < 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("byteCount < 0: ");
                stringBuilder.append(j);
                throw new IllegalArgumentException(stringBuilder.toString());
            } else if (this.closed) {
                throw new IllegalStateException("closed");
            } else if (!this.hasMoreChunks) {
                return -1;
            } else {
                int i = this.bytesRemainingInChunk;
                if (i == 0 || i == -1) {
                    readChunkSize();
                    if (!this.hasMoreChunks) {
                        return -1;
                    }
                }
                j = HttpConnection.this.source.read(buffer, Math.min(j, (long) this.bytesRemainingInChunk));
                if (j != -1) {
                    this.bytesRemainingInChunk = (int) (((long) this.bytesRemainingInChunk) - j);
                    cacheWrite(buffer, j);
                    return j;
                }
                unexpectedEndOfInput();
                throw new IOException("unexpected end of stream");
            }
        }

        private void readChunkSize() throws java.io.IOException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r4 = this;
            r0 = r4.bytesRemainingInChunk;
            r1 = -1;
            if (r0 == r1) goto L_0x000e;
        L_0x0005:
            r0 = com.squareup.okhttp.internal.http.HttpConnection.this;
            r0 = r0.source;
            r0.readUtf8LineStrict();
        L_0x000e:
            r0 = com.squareup.okhttp.internal.http.HttpConnection.this;
            r0 = r0.source;
            r0 = r0.readUtf8LineStrict();
            r2 = ";";
            r2 = r0.indexOf(r2);
            r3 = 0;
            if (r2 == r1) goto L_0x0025;
        L_0x0021:
            r0 = r0.substring(r3, r2);
        L_0x0025:
            r1 = r0.trim();	 Catch:{ NumberFormatException -> 0x004f }
            r2 = 16;	 Catch:{ NumberFormatException -> 0x004f }
            r1 = java.lang.Integer.parseInt(r1, r2);	 Catch:{ NumberFormatException -> 0x004f }
            r4.bytesRemainingInChunk = r1;	 Catch:{ NumberFormatException -> 0x004f }
            r0 = r4.bytesRemainingInChunk;
            if (r0 != 0) goto L_0x004e;
        L_0x0035:
            r4.hasMoreChunks = r3;
            r0 = new com.squareup.okhttp.Headers$Builder;
            r0.<init>();
            r1 = com.squareup.okhttp.internal.http.HttpConnection.this;
            r1.readHeaders(r0);
            r1 = r4.httpEngine;
            r0 = r0.build();
            r1.receiveHeaders(r0);
            r0 = 1;
            r4.endOfInput(r0);
        L_0x004e:
            return;
        L_0x004f:
            r1 = new java.net.ProtocolException;
            r2 = new java.lang.StringBuilder;
            r2.<init>();
            r3 = "Expected a hex chunk size but was ";
            r2.append(r3);
            r2.append(r0);
            r0 = r2.toString();
            r1.<init>(r0);
            throw r1;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.http.HttpConnection.ChunkedSource.readChunkSize():void");
        }

        public Timeout timeout() {
            return HttpConnection.this.source.timeout();
        }

        public void close() throws IOException {
            if (!this.closed) {
                if (this.hasMoreChunks && !HttpConnection.this.discard(this, 100)) {
                    unexpectedEndOfInput();
                }
                this.closed = true;
            }
        }
    }

    private final class FixedLengthSink implements Sink {
        private long bytesRemaining;
        private boolean closed;

        private FixedLengthSink(long j) {
            this.bytesRemaining = j;
        }

        public Timeout timeout() {
            return HttpConnection.this.sink.timeout();
        }

        public void write(Buffer buffer, long j) throws IOException {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            Util.checkOffsetAndCount(buffer.size(), 0, j);
            if (j <= this.bytesRemaining) {
                HttpConnection.this.sink.write(buffer, j);
                this.bytesRemaining -= j;
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("expected ");
            stringBuilder.append(this.bytesRemaining);
            stringBuilder.append(" bytes but received ");
            stringBuilder.append(j);
            throw new ProtocolException(stringBuilder.toString());
        }

        public void flush() throws IOException {
            if (!this.closed) {
                HttpConnection.this.sink.flush();
            }
        }

        public void close() throws IOException {
            if (!this.closed) {
                this.closed = true;
                if (this.bytesRemaining <= 0) {
                    HttpConnection.this.state = 3;
                    return;
                }
                throw new ProtocolException("unexpected end of stream");
            }
        }
    }

    private class FixedLengthSource extends AbstractSource implements Source {
        private long bytesRemaining;

        public FixedLengthSource(CacheRequest cacheRequest, long j) throws IOException {
            super(cacheRequest);
            this.bytesRemaining = j;
            if (this.bytesRemaining == 0) {
                endOfInput(true);
            }
        }

        public long read(Buffer buffer, long j) throws IOException {
            if (j < 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("byteCount < 0: ");
                stringBuilder.append(j);
                throw new IllegalArgumentException(stringBuilder.toString());
            } else if (this.closed) {
                throw new IllegalStateException("closed");
            } else if (this.bytesRemaining == 0) {
                return -1;
            } else {
                j = HttpConnection.this.source.read(buffer, Math.min(this.bytesRemaining, j));
                if (j != -1) {
                    this.bytesRemaining -= j;
                    cacheWrite(buffer, j);
                    if (this.bytesRemaining == 0) {
                        endOfInput(true);
                    }
                    return j;
                }
                unexpectedEndOfInput();
                throw new ProtocolException("unexpected end of stream");
            }
        }

        public Timeout timeout() {
            return HttpConnection.this.source.timeout();
        }

        public void close() throws IOException {
            if (!this.closed) {
                if (!(this.bytesRemaining == 0 || HttpConnection.this.discard(this, 100))) {
                    unexpectedEndOfInput();
                }
                this.closed = true;
            }
        }
    }

    class UnknownLengthSource extends AbstractSource implements Source {
        private boolean inputExhausted;

        UnknownLengthSource(CacheRequest cacheRequest) throws IOException {
            super(cacheRequest);
        }

        public long read(Buffer buffer, long j) throws IOException {
            if (j < 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("byteCount < 0: ");
                stringBuilder.append(j);
                throw new IllegalArgumentException(stringBuilder.toString());
            } else if (this.closed) {
                throw new IllegalStateException("closed");
            } else if (this.inputExhausted) {
                return -1;
            } else {
                j = HttpConnection.this.source.read(buffer, j);
                if (j == -1) {
                    this.inputExhausted = true;
                    endOfInput(null);
                    return -1;
                }
                cacheWrite(buffer, j);
                return j;
            }
        }

        public Timeout timeout() {
            return HttpConnection.this.source.timeout();
        }

        public void close() throws IOException {
            if (!this.closed) {
                if (!this.inputExhausted) {
                    unexpectedEndOfInput();
                }
                this.closed = true;
            }
        }
    }

    public HttpConnection(ConnectionPool connectionPool, Connection connection, Socket socket) throws IOException {
        this.pool = connectionPool;
        this.connection = connection;
        this.socket = socket;
        this.source = Okio.buffer(Okio.source(socket));
        this.sink = Okio.buffer(Okio.sink(socket));
    }

    public void setTimeouts(int i, int i2) {
        if (i != 0) {
            this.source.timeout().timeout((long) i, TimeUnit.MILLISECONDS);
        }
        if (i2 != 0) {
            this.sink.timeout().timeout((long) i2, TimeUnit.MILLISECONDS);
        }
    }

    public void poolOnIdle() {
        this.onIdle = 1;
        if (this.state == 0) {
            this.onIdle = 0;
            Internal.instance.recycle(this.pool, this.connection);
        }
    }

    public void closeOnIdle() throws IOException {
        this.onIdle = 2;
        if (this.state == 0) {
            this.state = 6;
            this.connection.getSocket().close();
        }
    }

    public boolean isClosed() {
        return this.state == 6;
    }

    public void closeIfOwnedBy(Object obj) throws IOException {
        Internal.instance.closeIfOwnedBy(this.connection, obj);
    }

    public void flush() throws IOException {
        this.sink.flush();
    }

    public long bufferSize() {
        return this.source.buffer().size();
    }

    public boolean isReadable() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r5 = this;
        r0 = 0;
        r1 = 1;
        r2 = r5.socket;	 Catch:{ SocketTimeoutException -> 0x0029, IOException -> 0x0028 }
        r2 = r2.getSoTimeout();	 Catch:{ SocketTimeoutException -> 0x0029, IOException -> 0x0028 }
        r3 = r5.socket;	 Catch:{ all -> 0x0021 }
        r3.setSoTimeout(r1);	 Catch:{ all -> 0x0021 }
        r3 = r5.source;	 Catch:{ all -> 0x0021 }
        r3 = r3.exhausted();	 Catch:{ all -> 0x0021 }
        if (r3 == 0) goto L_0x001b;
    L_0x0015:
        r3 = r5.socket;	 Catch:{ SocketTimeoutException -> 0x0029, IOException -> 0x0028 }
        r3.setSoTimeout(r2);	 Catch:{ SocketTimeoutException -> 0x0029, IOException -> 0x0028 }
        return r0;	 Catch:{ SocketTimeoutException -> 0x0029, IOException -> 0x0028 }
    L_0x001b:
        r3 = r5.socket;	 Catch:{ SocketTimeoutException -> 0x0029, IOException -> 0x0028 }
        r3.setSoTimeout(r2);	 Catch:{ SocketTimeoutException -> 0x0029, IOException -> 0x0028 }
        return r1;	 Catch:{ SocketTimeoutException -> 0x0029, IOException -> 0x0028 }
    L_0x0021:
        r3 = move-exception;	 Catch:{ SocketTimeoutException -> 0x0029, IOException -> 0x0028 }
        r4 = r5.socket;	 Catch:{ SocketTimeoutException -> 0x0029, IOException -> 0x0028 }
        r4.setSoTimeout(r2);	 Catch:{ SocketTimeoutException -> 0x0029, IOException -> 0x0028 }
        throw r3;	 Catch:{ SocketTimeoutException -> 0x0029, IOException -> 0x0028 }
    L_0x0028:
        return r0;
    L_0x0029:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.http.HttpConnection.isReadable():boolean");
    }

    public void writeRequest(Headers headers, String str) throws IOException {
        if (this.state == 0) {
            String str2 = "\r\n";
            this.sink.writeUtf8(str).writeUtf8(str2);
            for (str = null; str < headers.size(); str++) {
                this.sink.writeUtf8(headers.name(str)).writeUtf8(": ").writeUtf8(headers.value(str)).writeUtf8(str2);
            }
            this.sink.writeUtf8(str2);
            this.state = 1;
            return;
        }
        str = new StringBuilder();
        str.append("state: ");
        str.append(this.state);
        throw new IllegalStateException(str.toString());
    }

    public Builder readResponse() throws IOException {
        Builder message;
        int i = this.state;
        if (i != 1) {
            if (i != 3) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("state: ");
                stringBuilder.append(this.state);
                throw new IllegalStateException(stringBuilder.toString());
            }
        }
        StatusLine parse;
        do {
            parse = StatusLine.parse(this.source.readUtf8LineStrict());
            message = new Builder().protocol(parse.protocol).code(parse.code).message(parse.message);
            Headers.Builder builder = new Headers.Builder();
            readHeaders(builder);
            builder.add(OkHeaders.SELECTED_PROTOCOL, parse.protocol.toString());
            message.headers(builder.build());
        } while (parse.code == 100);
        this.state = 4;
        return message;
    }

    public void readHeaders(Headers.Builder builder) throws IOException {
        while (true) {
            String readUtf8LineStrict = this.source.readUtf8LineStrict();
            if (readUtf8LineStrict.length() != 0) {
                Internal.instance.addLine(builder, readUtf8LineStrict);
            } else {
                return;
            }
        }
    }

    public boolean discard(okio.Source r3, int r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r0 = r2.socket;	 Catch:{ IOException -> 0x001c }
        r0 = r0.getSoTimeout();	 Catch:{ IOException -> 0x001c }
        r1 = r2.socket;	 Catch:{ IOException -> 0x001c }
        r1.setSoTimeout(r4);	 Catch:{ IOException -> 0x001c }
        r3 = com.squareup.okhttp.internal.Util.skipAll(r3, r4);	 Catch:{ all -> 0x0015 }
        r4 = r2.socket;	 Catch:{ IOException -> 0x001c }
        r4.setSoTimeout(r0);	 Catch:{ IOException -> 0x001c }
        return r3;	 Catch:{ IOException -> 0x001c }
    L_0x0015:
        r3 = move-exception;	 Catch:{ IOException -> 0x001c }
        r4 = r2.socket;	 Catch:{ IOException -> 0x001c }
        r4.setSoTimeout(r0);	 Catch:{ IOException -> 0x001c }
        throw r3;	 Catch:{ IOException -> 0x001c }
    L_0x001c:
        r3 = 0;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.http.HttpConnection.discard(okio.Source, int):boolean");
    }

    public Sink newChunkedSink() {
        if (this.state == 1) {
            this.state = 2;
            return new ChunkedSink();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("state: ");
        stringBuilder.append(this.state);
        throw new IllegalStateException(stringBuilder.toString());
    }

    public Sink newFixedLengthSink(long j) {
        if (this.state == 1) {
            this.state = 2;
            return new FixedLengthSink(j);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("state: ");
        stringBuilder.append(this.state);
        throw new IllegalStateException(stringBuilder.toString());
    }

    public void writeRequestBody(RetryableSink retryableSink) throws IOException {
        if (this.state == 1) {
            this.state = 3;
            retryableSink.writeToSocket(this.sink);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("state: ");
        stringBuilder.append(this.state);
        throw new IllegalStateException(stringBuilder.toString());
    }

    public Source newFixedLengthSource(CacheRequest cacheRequest, long j) throws IOException {
        if (this.state == 4) {
            this.state = 5;
            return new FixedLengthSource(cacheRequest, j);
        }
        j = new StringBuilder();
        j.append("state: ");
        j.append(this.state);
        throw new IllegalStateException(j.toString());
    }

    public void emptyResponseBody() throws IOException {
        newFixedLengthSource(null, 0);
    }

    public Source newChunkedSource(CacheRequest cacheRequest, HttpEngine httpEngine) throws IOException {
        if (this.state == 4) {
            this.state = 5;
            return new ChunkedSource(cacheRequest, httpEngine);
        }
        httpEngine = new StringBuilder();
        httpEngine.append("state: ");
        httpEngine.append(this.state);
        throw new IllegalStateException(httpEngine.toString());
    }

    public Source newUnknownLengthSource(CacheRequest cacheRequest) throws IOException {
        if (this.state == 4) {
            this.state = 5;
            return new UnknownLengthSource(cacheRequest);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("state: ");
        stringBuilder.append(this.state);
        throw new IllegalStateException(stringBuilder.toString());
    }
}
