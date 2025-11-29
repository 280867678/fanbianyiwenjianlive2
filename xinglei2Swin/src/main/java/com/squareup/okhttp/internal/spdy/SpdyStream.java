package com.squareup.okhttp.internal.spdy;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.List;
import okio.AsyncTimeout;
import okio.Buffer;
import okio.BufferedSource;
import okio.Sink;
import okio.Source;
import okio.Timeout;

public final class SpdyStream {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    long bytesLeftInWriteWindow;
    private final SpdyConnection connection;
    private ErrorCode errorCode = null;
    private final int id;
    private final SpdyTimeout readTimeout = new SpdyTimeout();
    private long readTimeoutMillis = 0;
    private final List<Header> requestHeaders;
    private List<Header> responseHeaders;
    final SpdyDataSink sink;
    private final SpdyDataSource source;
    long unacknowledgedBytesRead = 0;
    private final SpdyTimeout writeTimeout = new SpdyTimeout();

    final class SpdyDataSink implements Sink {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private boolean closed;
        private boolean finished;

        SpdyDataSink() {
        }

        public void write(Buffer buffer, long j) throws IOException {
            while (j > 0) {
                long min;
                synchronized (SpdyStream.this) {
                    SpdyStream.this.writeTimeout.enter();
                    while (SpdyStream.this.bytesLeftInWriteWindow <= 0 && !this.finished && !this.closed && SpdyStream.this.errorCode == null) {
                        try {
                            SpdyStream.this.waitForIo();
                        } finally {
                            j = SpdyStream.this.writeTimeout;
                            j.exitAndThrowIfTimedOut();
                        }
                    }
                    SpdyStream.this.checkOutNotClosed();
                    min = Math.min(SpdyStream.this.bytesLeftInWriteWindow, j);
                    SpdyStream spdyStream = SpdyStream.this;
                    spdyStream.bytesLeftInWriteWindow -= min;
                }
                j -= min;
                SpdyStream.this.connection.writeData(SpdyStream.this.id, false, buffer, min);
            }
        }

        public void flush() throws IOException {
            synchronized (SpdyStream.this) {
                SpdyStream.this.checkOutNotClosed();
            }
            SpdyStream.this.connection.flush();
        }

        public Timeout timeout() {
            return SpdyStream.this.writeTimeout;
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void close() throws java.io.IOException {
            /*
            r8 = this;
            r0 = com.squareup.okhttp.internal.spdy.SpdyStream.this;
            monitor-enter(r0);
            r1 = r8.closed;	 Catch:{ all -> 0x003c }
            if (r1 == 0) goto L_0x0009;
        L_0x0007:
            monitor-exit(r0);	 Catch:{ all -> 0x003c }
            return;
        L_0x0009:
            monitor-exit(r0);	 Catch:{ all -> 0x003c }
            r0 = com.squareup.okhttp.internal.spdy.SpdyStream.this;
            r1 = r0.sink;
            r1 = r1.finished;
            if (r1 != 0) goto L_0x0023;
        L_0x0012:
            r2 = r0.connection;
            r0 = com.squareup.okhttp.internal.spdy.SpdyStream.this;
            r3 = r0.id;
            r4 = 1;
            r5 = 0;
            r6 = 0;
            r2.writeData(r3, r4, r5, r6);
        L_0x0023:
            r1 = com.squareup.okhttp.internal.spdy.SpdyStream.this;
            monitor-enter(r1);
            r0 = 1;
            r8.closed = r0;	 Catch:{ all -> 0x0039 }
            monitor-exit(r1);	 Catch:{ all -> 0x0039 }
            r0 = com.squareup.okhttp.internal.spdy.SpdyStream.this;
            r0 = r0.connection;
            r0.flush();
            r0 = com.squareup.okhttp.internal.spdy.SpdyStream.this;
            r0.cancelStreamIfNecessary();
            return;
        L_0x0039:
            r0 = move-exception;
            monitor-exit(r1);	 Catch:{ all -> 0x0039 }
            throw r0;
        L_0x003c:
            r1 = move-exception;
            monitor-exit(r0);	 Catch:{ all -> 0x003c }
            throw r1;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.spdy.SpdyStream.SpdyDataSink.close():void");
        }
    }

    private final class SpdyDataSource implements Source {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private boolean closed;
        private boolean finished;
        private final long maxByteCount;
        private final Buffer readBuffer;
        private final Buffer receiveBuffer;

        private SpdyDataSource(long j) {
            this.receiveBuffer = new Buffer();
            this.readBuffer = new Buffer();
            this.maxByteCount = j;
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public long read(okio.Buffer r9, long r10) throws java.io.IOException {
            /*
            r8 = this;
            r0 = 0;
            r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1));
            if (r2 < 0) goto L_0x00b4;
        L_0x0006:
            r2 = com.squareup.okhttp.internal.spdy.SpdyStream.this;
            monitor-enter(r2);
            r8.waitUntilReadable();	 Catch:{ all -> 0x00b1 }
            r8.checkNotClosed();	 Catch:{ all -> 0x00b1 }
            r3 = r8.readBuffer;	 Catch:{ all -> 0x00b1 }
            r3 = r3.size();	 Catch:{ all -> 0x00b1 }
            r5 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1));
            if (r5 != 0) goto L_0x001d;
        L_0x0019:
            r9 = -1;
            monitor-exit(r2);	 Catch:{ all -> 0x00b1 }
            return r9;
        L_0x001d:
            r3 = r8.readBuffer;	 Catch:{ all -> 0x00b1 }
            r4 = r8.readBuffer;	 Catch:{ all -> 0x00b1 }
            r4 = r4.size();	 Catch:{ all -> 0x00b1 }
            r10 = java.lang.Math.min(r10, r4);	 Catch:{ all -> 0x00b1 }
            r9 = r3.read(r9, r10);	 Catch:{ all -> 0x00b1 }
            r11 = com.squareup.okhttp.internal.spdy.SpdyStream.this;	 Catch:{ all -> 0x00b1 }
            r3 = r11.unacknowledgedBytesRead;	 Catch:{ all -> 0x00b1 }
            r3 = r3 + r9;
            r11.unacknowledgedBytesRead = r3;	 Catch:{ all -> 0x00b1 }
            r11 = com.squareup.okhttp.internal.spdy.SpdyStream.this;	 Catch:{ all -> 0x00b1 }
            r3 = r11.unacknowledgedBytesRead;	 Catch:{ all -> 0x00b1 }
            r11 = com.squareup.okhttp.internal.spdy.SpdyStream.this;	 Catch:{ all -> 0x00b1 }
            r11 = r11.connection;	 Catch:{ all -> 0x00b1 }
            r11 = r11.okHttpSettings;	 Catch:{ all -> 0x00b1 }
            r5 = 65536; // 0x10000 float:9.18355E-41 double:3.2379E-319;
            r11 = r11.getInitialWindowSize(r5);	 Catch:{ all -> 0x00b1 }
            r11 = r11 / 2;
            r6 = (long) r11;	 Catch:{ all -> 0x00b1 }
            r11 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1));
            if (r11 < 0) goto L_0x0064;
        L_0x004d:
            r11 = com.squareup.okhttp.internal.spdy.SpdyStream.this;	 Catch:{ all -> 0x00b1 }
            r11 = r11.connection;	 Catch:{ all -> 0x00b1 }
            r3 = com.squareup.okhttp.internal.spdy.SpdyStream.this;	 Catch:{ all -> 0x00b1 }
            r3 = r3.id;	 Catch:{ all -> 0x00b1 }
            r4 = com.squareup.okhttp.internal.spdy.SpdyStream.this;	 Catch:{ all -> 0x00b1 }
            r6 = r4.unacknowledgedBytesRead;	 Catch:{ all -> 0x00b1 }
            r11.writeWindowUpdateLater(r3, r6);	 Catch:{ all -> 0x00b1 }
            r11 = com.squareup.okhttp.internal.spdy.SpdyStream.this;	 Catch:{ all -> 0x00b1 }
            r11.unacknowledgedBytesRead = r0;	 Catch:{ all -> 0x00b1 }
        L_0x0064:
            monitor-exit(r2);	 Catch:{ all -> 0x00b1 }
            r11 = com.squareup.okhttp.internal.spdy.SpdyStream.this;
            r11 = r11.connection;
            monitor-enter(r11);
            r2 = com.squareup.okhttp.internal.spdy.SpdyStream.this;	 Catch:{ all -> 0x00ae }
            r2 = r2.connection;	 Catch:{ all -> 0x00ae }
            r3 = r2.unacknowledgedBytesRead;	 Catch:{ all -> 0x00ae }
            r3 = r3 + r9;
            r2.unacknowledgedBytesRead = r3;	 Catch:{ all -> 0x00ae }
            r2 = com.squareup.okhttp.internal.spdy.SpdyStream.this;	 Catch:{ all -> 0x00ae }
            r2 = r2.connection;	 Catch:{ all -> 0x00ae }
            r2 = r2.unacknowledgedBytesRead;	 Catch:{ all -> 0x00ae }
            r4 = com.squareup.okhttp.internal.spdy.SpdyStream.this;	 Catch:{ all -> 0x00ae }
            r4 = r4.connection;	 Catch:{ all -> 0x00ae }
            r4 = r4.okHttpSettings;	 Catch:{ all -> 0x00ae }
            r4 = r4.getInitialWindowSize(r5);	 Catch:{ all -> 0x00ae }
            r4 = r4 / 2;
            r4 = (long) r4;	 Catch:{ all -> 0x00ae }
            r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1));
            if (r6 < 0) goto L_0x00ac;
        L_0x0092:
            r2 = com.squareup.okhttp.internal.spdy.SpdyStream.this;	 Catch:{ all -> 0x00ae }
            r2 = r2.connection;	 Catch:{ all -> 0x00ae }
            r3 = 0;
            r4 = com.squareup.okhttp.internal.spdy.SpdyStream.this;	 Catch:{ all -> 0x00ae }
            r4 = r4.connection;	 Catch:{ all -> 0x00ae }
            r4 = r4.unacknowledgedBytesRead;	 Catch:{ all -> 0x00ae }
            r2.writeWindowUpdateLater(r3, r4);	 Catch:{ all -> 0x00ae }
            r2 = com.squareup.okhttp.internal.spdy.SpdyStream.this;	 Catch:{ all -> 0x00ae }
            r2 = r2.connection;	 Catch:{ all -> 0x00ae }
            r2.unacknowledgedBytesRead = r0;	 Catch:{ all -> 0x00ae }
        L_0x00ac:
            monitor-exit(r11);	 Catch:{ all -> 0x00ae }
            return r9;
        L_0x00ae:
            r9 = move-exception;
            monitor-exit(r11);	 Catch:{ all -> 0x00ae }
            throw r9;
        L_0x00b1:
            r9 = move-exception;
            monitor-exit(r2);	 Catch:{ all -> 0x00b1 }
            throw r9;
        L_0x00b4:
            r9 = new java.lang.IllegalArgumentException;
            r0 = new java.lang.StringBuilder;
            r0.<init>();
            r1 = "byteCount < 0: ";
            r0.append(r1);
            r0.append(r10);
            r10 = r0.toString();
            r9.<init>(r10);
            throw r9;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.spdy.SpdyStream.SpdyDataSource.read(okio.Buffer, long):long");
        }

        private void waitUntilReadable() throws IOException {
            SpdyStream.this.readTimeout.enter();
            while (this.readBuffer.size() == 0 && !this.finished && !this.closed && SpdyStream.this.errorCode == null) {
                try {
                    SpdyStream.this.waitForIo();
                } catch (Throwable th) {
                    SpdyStream.this.readTimeout.exitAndThrowIfTimedOut();
                }
            }
            SpdyStream.this.readTimeout.exitAndThrowIfTimedOut();
        }

        void receive(BufferedSource bufferedSource, long j) throws IOException {
            while (j > 0) {
                synchronized (SpdyStream.this) {
                    boolean z = this.finished;
                    Object obj = 1;
                    Object obj2 = this.readBuffer.size() + j > this.maxByteCount ? 1 : null;
                }
                if (obj2 != null) {
                    bufferedSource.skip(j);
                    SpdyStream.this.closeLater(ErrorCode.FLOW_CONTROL_ERROR);
                    return;
                } else if (z) {
                    bufferedSource.skip(j);
                    return;
                } else {
                    long read = bufferedSource.read(this.receiveBuffer, j);
                    if (read != -1) {
                        j -= read;
                        synchronized (SpdyStream.this) {
                            if (this.readBuffer.size() != 0) {
                                obj = null;
                            }
                            this.readBuffer.writeAll(this.receiveBuffer);
                            if (obj != null) {
                                SpdyStream.this.notifyAll();
                            }
                        }
                    } else {
                        throw new EOFException();
                    }
                }
            }
        }

        public Timeout timeout() {
            return SpdyStream.this.readTimeout;
        }

        public void close() throws IOException {
            synchronized (SpdyStream.this) {
                this.closed = true;
                this.readBuffer.clear();
                SpdyStream.this.notifyAll();
            }
            SpdyStream.this.cancelStreamIfNecessary();
        }

        private void checkNotClosed() throws IOException {
            if (this.closed) {
                throw new IOException("stream closed");
            } else if (SpdyStream.this.errorCode != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("stream was reset: ");
                stringBuilder.append(SpdyStream.this.errorCode);
                throw new IOException(stringBuilder.toString());
            }
        }
    }

    class SpdyTimeout extends AsyncTimeout {
        SpdyTimeout() {
        }

        protected void timedOut() {
            SpdyStream.this.closeLater(ErrorCode.CANCEL);
        }

        public void exitAndThrowIfTimedOut() throws InterruptedIOException {
            if (exit()) {
                throw new InterruptedIOException("timeout");
            }
        }
    }

    SpdyStream(int i, SpdyConnection spdyConnection, boolean z, boolean z2, List<Header> list) {
        if (spdyConnection == null) {
            throw new NullPointerException("connection == null");
        } else if (list != null) {
            this.id = i;
            this.connection = spdyConnection;
            this.bytesLeftInWriteWindow = (long) spdyConnection.peerSettings.getInitialWindowSize(65536);
            this.source = new SpdyDataSource((long) spdyConnection.okHttpSettings.getInitialWindowSize(65536));
            this.sink = new SpdyDataSink();
            this.source.finished = z2;
            this.sink.finished = z;
            this.requestHeaders = list;
        } else {
            throw new NullPointerException("requestHeaders == null");
        }
    }

    public int getId() {
        return this.id;
    }

    public synchronized boolean isOpen() {
        if (this.errorCode != null) {
            return false;
        }
        if ((this.source.finished || this.source.closed) && ((this.sink.finished || this.sink.closed) && this.responseHeaders != null)) {
            return false;
        }
        return true;
    }

    public boolean isLocallyInitiated() {
        if (this.connection.client == ((this.id & 1) == 1)) {
            return true;
        }
        return false;
    }

    public SpdyConnection getConnection() {
        return this.connection;
    }

    public List<Header> getRequestHeaders() {
        return this.requestHeaders;
    }

    public synchronized List<Header> getResponseHeaders() throws IOException {
        this.readTimeout.enter();
        while (this.responseHeaders == null && this.errorCode == null) {
            try {
                waitForIo();
            } finally {
                this.readTimeout.exitAndThrowIfTimedOut();
            }
        }
        if (this.responseHeaders != null) {
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("stream was reset: ");
            stringBuilder.append(this.errorCode);
            throw new IOException(stringBuilder.toString());
        }
        return this.responseHeaders;
    }

    public synchronized ErrorCode getErrorCode() {
        return this.errorCode;
    }

    public void reply(List<Header> list, boolean z) throws IOException {
        boolean z2 = false;
        synchronized (this) {
            if (list == null) {
                throw new NullPointerException("responseHeaders == null");
            } else if (this.responseHeaders == null) {
                this.responseHeaders = list;
                if (!z) {
                    this.sink.finished = true;
                    z2 = true;
                }
            } else {
                throw new IllegalStateException("reply already sent");
            }
        }
        this.connection.writeSynReply(this.id, z2, list);
        if (z2) {
            this.connection.flush();
        }
    }

    public Timeout readTimeout() {
        return this.readTimeout;
    }

    public Timeout writeTimeout() {
        return this.writeTimeout;
    }

    public Source getSource() {
        return this.source;
    }

    public Sink getSink() {
        synchronized (this) {
            if (this.responseHeaders == null) {
                if (!isLocallyInitiated()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
            }
        }
        return this.sink;
    }

    public void close(ErrorCode errorCode) throws IOException {
        if (closeInternal(errorCode)) {
            this.connection.writeSynReset(this.id, errorCode);
        }
    }

    public void closeLater(ErrorCode errorCode) {
        if (closeInternal(errorCode)) {
            this.connection.writeSynResetLater(this.id, errorCode);
        }
    }

    private boolean closeInternal(ErrorCode errorCode) {
        synchronized (this) {
            if (this.errorCode != null) {
                return false;
            } else if (this.source.finished && this.sink.finished) {
                return false;
            } else {
                this.errorCode = errorCode;
                notifyAll();
                this.connection.removeStream(this.id);
                return true;
            }
        }
    }

    void receiveHeaders(List<Header> list, HeadersMode headersMode) {
        ErrorCode errorCode = null;
        boolean z = true;
        synchronized (this) {
            if (this.responseHeaders == null) {
                if (headersMode.failIfHeadersAbsent() != null) {
                    errorCode = ErrorCode.PROTOCOL_ERROR;
                } else {
                    this.responseHeaders = list;
                    z = isOpen();
                    notifyAll();
                }
            } else if (headersMode.failIfHeadersPresent() != null) {
                errorCode = ErrorCode.STREAM_IN_USE;
            } else {
                headersMode = new ArrayList();
                headersMode.addAll(this.responseHeaders);
                headersMode.addAll(list);
                this.responseHeaders = headersMode;
            }
        }
        if (errorCode != null) {
            closeLater(errorCode);
        } else if (!z) {
            this.connection.removeStream(this.id);
        }
    }

    void receiveData(BufferedSource bufferedSource, int i) throws IOException {
        this.source.receive(bufferedSource, (long) i);
    }

    void receiveFin() {
        synchronized (this) {
            this.source.finished = true;
            boolean isOpen = isOpen();
            notifyAll();
        }
        if (!isOpen) {
            this.connection.removeStream(this.id);
        }
    }

    synchronized void receiveRstStream(ErrorCode errorCode) {
        if (this.errorCode == null) {
            this.errorCode = errorCode;
            notifyAll();
        }
    }

    private void cancelStreamIfNecessary() throws IOException {
        synchronized (this) {
            Object obj = (!this.source.finished && this.source.closed && (this.sink.finished || this.sink.closed)) ? 1 : null;
            boolean isOpen = isOpen();
        }
        if (obj != null) {
            close(ErrorCode.CANCEL);
        } else if (!isOpen) {
            this.connection.removeStream(this.id);
        }
    }

    void addBytesToWriteWindow(long j) {
        this.bytesLeftInWriteWindow += j;
        if (j > 0) {
            notifyAll();
        }
    }

    private void checkOutNotClosed() throws IOException {
        if (this.sink.closed) {
            throw new IOException("stream closed");
        } else if (this.sink.finished) {
            throw new IOException("stream finished");
        } else if (this.errorCode != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("stream was reset: ");
            stringBuilder.append(this.errorCode);
            throw new IOException(stringBuilder.toString());
        }
    }

    private void waitForIo() throws java.io.InterruptedIOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r1.wait();	 Catch:{ InterruptedException -> 0x0004 }
        return;
    L_0x0004:
        r0 = new java.io.InterruptedIOException;
        r0.<init>();
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.spdy.SpdyStream.waitForIo():void");
    }
}
