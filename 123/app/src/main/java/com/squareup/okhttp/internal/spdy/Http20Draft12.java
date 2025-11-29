package com.squareup.okhttp.internal.spdy;

import com.seven.movie.commonservice.api.ApiConstant;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.internal.spdy.FrameReader;
import com.squareup.okhttp.internal.spdy.HpackDraft07;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UByte;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;
import okio.Timeout;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.eclipse.jetty.http.HttpTokens;

/* loaded from: classes12.dex */
public final class Http20Draft12 implements Variant {
    static final byte FLAG_ACK = 1;
    static final byte FLAG_COMPRESSED = 32;
    static final byte FLAG_END_HEADERS = 4;
    static final byte FLAG_END_PUSH_PROMISE = 4;
    static final byte FLAG_END_SEGMENT = 2;
    static final byte FLAG_END_STREAM = 1;
    static final byte FLAG_NONE = 0;
    static final byte FLAG_PAD_HIGH = 16;
    static final byte FLAG_PAD_LOW = 8;
    static final byte FLAG_PRIORITY = 32;
    static final int MAX_FRAME_SIZE = 16383;
    static final byte TYPE_ALTSVC = 10;
    static final byte TYPE_BLOCKED = 11;
    static final byte TYPE_CONTINUATION = 9;
    static final byte TYPE_DATA = 0;
    static final byte TYPE_GOAWAY = 7;
    static final byte TYPE_HEADERS = 1;
    static final byte TYPE_PING = 6;
    static final byte TYPE_PRIORITY = 2;
    static final byte TYPE_PUSH_PROMISE = 5;
    static final byte TYPE_RST_STREAM = 3;
    static final byte TYPE_SETTINGS = 4;
    static final byte TYPE_WINDOW_UPDATE = 8;
    private static final Logger logger = Logger.getLogger(Http20Draft12.class.getName());
    private static final ByteString CONNECTION_PREFACE = ByteString.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    @Override // com.squareup.okhttp.internal.spdy.Variant
    public int maxFrameSize() {
        return MAX_FRAME_SIZE;
    }

    @Override // com.squareup.okhttp.internal.spdy.Variant
    public Protocol getProtocol() {
        return Protocol.HTTP_2;
    }

    @Override // com.squareup.okhttp.internal.spdy.Variant
    public FrameReader newReader(BufferedSource bufferedSource, boolean z) {
        return new Reader(bufferedSource, 4096, z);
    }

    @Override // com.squareup.okhttp.internal.spdy.Variant
    public FrameWriter newWriter(BufferedSink bufferedSink, boolean z) {
        return new Writer(bufferedSink, z);
    }

    /* loaded from: classes12.dex */
    static final class Reader implements FrameReader {
        private final boolean client;
        private final ContinuationSource continuation;
        final HpackDraft07.Reader hpackReader;
        private final BufferedSource source;

        Reader(BufferedSource bufferedSource, int i, boolean z) {
            this.source = bufferedSource;
            this.client = z;
            this.continuation = new ContinuationSource(this.source);
            this.hpackReader = new HpackDraft07.Reader(i, this.continuation);
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameReader
        public void readConnectionPreface() throws IOException {
            if (!this.client) {
                ByteString readByteString = this.source.readByteString(Http20Draft12.CONNECTION_PREFACE.size());
                if (Http20Draft12.logger.isLoggable(Level.FINE)) {
                    Http20Draft12.logger.fine(String.format("<< CONNECTION %s", readByteString.hex()));
                }
                if (!Http20Draft12.CONNECTION_PREFACE.equals(readByteString)) {
                    throw Http20Draft12.ioException("Expected a connection header but was %s", readByteString.utf8());
                }
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameReader
        public boolean nextFrame(FrameReader.Handler handler) throws IOException {
            try {
                int readInt = this.source.readInt();
                short s = (short) ((1073676288 & readInt) >> 16);
                byte b = (byte) ((65280 & readInt) >> 8);
                byte b2 = (byte) (readInt & 255);
                int readInt2 = this.source.readInt() & Integer.MAX_VALUE;
                if (Http20Draft12.logger.isLoggable(Level.FINE)) {
                    Http20Draft12.logger.fine(FrameLogger.formatHeader(true, readInt2, s, b, b2));
                }
                switch (b) {
                    case 0:
                        readData(handler, s, b2, readInt2);
                        break;
                    case 1:
                        readHeaders(handler, s, b2, readInt2);
                        break;
                    case 2:
                        readPriority(handler, s, b2, readInt2);
                        break;
                    case 3:
                        readRstStream(handler, s, b2, readInt2);
                        break;
                    case 4:
                        readSettings(handler, s, b2, readInt2);
                        break;
                    case 5:
                        readPushPromise(handler, s, b2, readInt2);
                        break;
                    case 6:
                        readPing(handler, s, b2, readInt2);
                        break;
                    case 7:
                        readGoAway(handler, s, b2, readInt2);
                        break;
                    case 8:
                        readWindowUpdate(handler, s, b2, readInt2);
                        break;
                    case 9:
                    default:
                        throw Http20Draft12.ioException("PROTOCOL_ERROR: unknown frame type %s", Byte.valueOf(b));
                    case 10:
                        readAlternateService(handler, s, b2, readInt2);
                        break;
                    case 11:
                        if (s != 0) {
                            throw Http20Draft12.ioException("TYPE_BLOCKED length != 0: %s", Short.valueOf(s));
                        }
                        break;
                }
                return true;
            } catch (IOException unused) {
                return false;
            }
        }

        private void readHeaders(FrameReader.Handler handler, short s, byte b, int i) throws IOException {
            if (i != 0) {
                boolean z = (b & 1) != 0;
                short readPadding = Http20Draft12.readPadding(this.source, b);
                if ((b & HttpTokens.SPACE) != 0) {
                    readPriority(handler, i);
                    s = (short) (s - 5);
                }
                handler.headers(false, z, i, -1, readHeaderBlock(Http20Draft12.lengthWithoutPadding(s, b, readPadding), readPadding, b, i), HeadersMode.HTTP_20_HEADERS);
                return;
            }
            throw Http20Draft12.ioException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        }

        private List<Header> readHeaderBlock(short s, short s2, byte b, int i) throws IOException {
            ContinuationSource continuationSource = this.continuation;
            continuationSource.left = s;
            continuationSource.length = s;
            continuationSource.padding = s2;
            continuationSource.flags = b;
            continuationSource.streamId = i;
            this.hpackReader.readHeaders();
            this.hpackReader.emitReferenceSet();
            return this.hpackReader.getAndReset();
        }

        private void readData(FrameReader.Handler handler, short s, byte b, int i) throws IOException {
            boolean z = true;
            boolean z2 = (b & 1) != 0;
            if ((b & HttpTokens.SPACE) == 0) {
                z = false;
            }
            if (!z) {
                short readPadding = Http20Draft12.readPadding(this.source, b);
                handler.data(z2, i, this.source, Http20Draft12.lengthWithoutPadding(s, b, readPadding));
                this.source.skip(readPadding);
                return;
            }
            throw Http20Draft12.ioException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }

        private void readPriority(FrameReader.Handler handler, short s, byte b, int i) throws IOException {
            if (s != 5) {
                throw Http20Draft12.ioException("TYPE_PRIORITY length: %d != 5", Short.valueOf(s));
            } else if (i != 0) {
                readPriority(handler, i);
            } else {
                throw Http20Draft12.ioException("TYPE_PRIORITY streamId == 0", new Object[0]);
            }
        }

        private void readPriority(FrameReader.Handler handler, int i) throws IOException {
            int readInt = this.source.readInt();
            handler.priority(i, readInt & Integer.MAX_VALUE, (this.source.readByte() & UByte.MAX_VALUE) + 1, (Integer.MIN_VALUE & readInt) != 0);
        }

        private void readRstStream(FrameReader.Handler handler, short s, byte b, int i) throws IOException {
            if (s != 4) {
                throw Http20Draft12.ioException("TYPE_RST_STREAM length: %d != 4", Short.valueOf(s));
            } else if (i != 0) {
                int readInt = this.source.readInt();
                ErrorCode fromHttp2 = ErrorCode.fromHttp2(readInt);
                if (fromHttp2 != null) {
                    handler.rstStream(i, fromHttp2);
                    return;
                }
                throw Http20Draft12.ioException("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(readInt));
            } else {
                throw Http20Draft12.ioException("TYPE_RST_STREAM streamId == 0", new Object[0]);
            }
        }

        private void readSettings(FrameReader.Handler handler, short s, byte b, int i) throws IOException {
            if (i != 0) {
                throw Http20Draft12.ioException("TYPE_SETTINGS streamId != 0", new Object[0]);
            } else if ((b & 1) != 0) {
                if (s == 0) {
                    handler.ackSettings();
                    return;
                }
                throw Http20Draft12.ioException("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            } else if (s % 5 == 0) {
                Settings settings = new Settings();
                for (int i2 = 0; i2 < s; i2 += 5) {
                    byte readByte = this.source.readByte();
                    int readInt = this.source.readInt();
                    if (readByte != 1) {
                        if (readByte != 2) {
                            if (readByte == 3) {
                                readByte = 4;
                            } else if (readByte == 4) {
                                readByte = Http20Draft12.TYPE_GOAWAY;
                                if (readInt < 0) {
                                    throw Http20Draft12.ioException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                }
                            } else if (readByte != 5) {
                                throw Http20Draft12.ioException("PROTOCOL_ERROR invalid settings id: %s", Integer.valueOf(readByte));
                            }
                        } else if (!(readInt == 0 || readInt == 1)) {
                            throw Http20Draft12.ioException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                        }
                    }
                    settings.set(readByte, 0, readInt);
                }
                handler.settings(false, settings);
                if (settings.getHeaderTableSize() >= 0) {
                    this.hpackReader.maxHeaderTableByteCountSetting(settings.getHeaderTableSize());
                }
            } else {
                throw Http20Draft12.ioException("TYPE_SETTINGS length %% 5 != 0: %s", Short.valueOf(s));
            }
        }

        private void readPushPromise(FrameReader.Handler handler, short s, byte b, int i) throws IOException {
            if (i != 0) {
                handler.pushPromise(i, this.source.readInt() & Integer.MAX_VALUE, readHeaderBlock((short) (s - 4), Http20Draft12.readPadding(this.source, b), b, i));
                return;
            }
            throw Http20Draft12.ioException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        }

        private void readPing(FrameReader.Handler handler, short s, byte b, int i) throws IOException {
            boolean z = false;
            if (s != 8) {
                throw Http20Draft12.ioException("TYPE_PING length != 8: %s", Short.valueOf(s));
            } else if (i == 0) {
                int readInt = this.source.readInt();
                int readInt2 = this.source.readInt();
                if ((b & 1) != 0) {
                    z = true;
                }
                handler.ping(z, readInt, readInt2);
            } else {
                throw Http20Draft12.ioException("TYPE_PING streamId != 0", new Object[0]);
            }
        }

        private void readGoAway(FrameReader.Handler handler, short s, byte b, int i) throws IOException {
            if (s < 8) {
                throw Http20Draft12.ioException("TYPE_GOAWAY length < 8: %s", Short.valueOf(s));
            } else if (i == 0) {
                int readInt = this.source.readInt();
                int readInt2 = this.source.readInt();
                int i2 = s - 8;
                ErrorCode fromHttp2 = ErrorCode.fromHttp2(readInt2);
                if (fromHttp2 != null) {
                    ByteString byteString = ByteString.EMPTY;
                    if (i2 > 0) {
                        byteString = this.source.readByteString(i2);
                    }
                    handler.goAway(readInt, fromHttp2, byteString);
                    return;
                }
                throw Http20Draft12.ioException("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(readInt2));
            } else {
                throw Http20Draft12.ioException("TYPE_GOAWAY streamId != 0", new Object[0]);
            }
        }

        private void readWindowUpdate(FrameReader.Handler handler, short s, byte b, int i) throws IOException {
            if (s == 4) {
                long readInt = this.source.readInt() & 2147483647L;
                if (readInt != 0) {
                    handler.windowUpdate(i, readInt);
                    return;
                }
                throw Http20Draft12.ioException("windowSizeIncrement was 0", Long.valueOf(readInt));
            }
            throw Http20Draft12.ioException("TYPE_WINDOW_UPDATE length !=4: %s", Short.valueOf(s));
        }

        private void readAlternateService(FrameReader.Handler handler, short s, byte b, int i) throws IOException {
            long readInt = this.source.readInt() & BodyPartID.bodyIdMax;
            int readShort = this.source.readShort() & 65535;
            this.source.readByte();
            int readByte = this.source.readByte() & UByte.MAX_VALUE;
            ByteString readByteString = this.source.readByteString(readByte);
            int readByte2 = this.source.readByte() & UByte.MAX_VALUE;
            handler.alternateService(i, this.source.readUtf8(((s - 9) - readByte) - readByte2), readByteString, this.source.readUtf8(readByte2), readShort, readInt);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.source.close();
        }
    }

    /* loaded from: classes12.dex */
    static final class Writer implements FrameWriter {
        private final boolean client;
        private boolean closed;
        private final Buffer hpackBuffer = new Buffer();
        private final HpackDraft07.Writer hpackWriter = new HpackDraft07.Writer(this.hpackBuffer);
        private final BufferedSink sink;

        Writer(BufferedSink bufferedSink, boolean z) {
            this.sink = bufferedSink;
            this.client = z;
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public synchronized void flush() throws IOException {
            if (!this.closed) {
                this.sink.flush();
            } else {
                throw new IOException("closed");
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public synchronized void ackSettings() throws IOException {
            if (!this.closed) {
                frameHeader(0, 0, (byte) 4, (byte) 1);
                this.sink.flush();
            } else {
                throw new IOException("closed");
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public synchronized void connectionPreface() throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            } else if (this.client) {
                if (Http20Draft12.logger.isLoggable(Level.FINE)) {
                    Http20Draft12.logger.fine(String.format(">> CONNECTION %s", Http20Draft12.CONNECTION_PREFACE.hex()));
                }
                this.sink.write(Http20Draft12.CONNECTION_PREFACE.toByteArray());
                this.sink.flush();
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public synchronized void synStream(boolean z, boolean z2, int i, int i2, List<Header> list) throws IOException {
            try {
                if (z2) {
                    throw new UnsupportedOperationException();
                } else if (!this.closed) {
                    headers(z, i, list);
                } else {
                    throw new IOException("closed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public synchronized void synReply(boolean z, int i, List<Header> list) throws IOException {
            if (!this.closed) {
                headers(z, i, list);
            } else {
                throw new IOException("closed");
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public synchronized void headers(int i, List<Header> list) throws IOException {
            if (!this.closed) {
                headers(false, i, list);
            } else {
                throw new IOException("closed");
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public synchronized void pushPromise(int i, int i2, List<Header> list) throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            } else if (this.hpackBuffer.size() == 0) {
                this.hpackWriter.writeHeaders(list);
                long size = this.hpackBuffer.size();
                int min = (int) Math.min(16379L, size);
                long j = min;
                frameHeader(i, min + 4, Http20Draft12.TYPE_PUSH_PROMISE, size == j ? (byte) 4 : (byte) 0);
                this.sink.writeInt(i2 & Integer.MAX_VALUE);
                this.sink.write(this.hpackBuffer, j);
                if (size > j) {
                    writeContinuationFrames(i, size - j);
                }
            } else {
                throw new IllegalStateException();
            }
        }

        void headers(boolean z, int i, List<Header> list) throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            } else if (this.hpackBuffer.size() == 0) {
                this.hpackWriter.writeHeaders(list);
                long size = this.hpackBuffer.size();
                int min = (int) Math.min(16383L, size);
                long j = min;
                byte b = size == j ? (byte) 4 : (byte) 0;
                if (z) {
                    b = (byte) (b | 1);
                }
                frameHeader(i, min, (byte) 1, b);
                this.sink.write(this.hpackBuffer, j);
                if (size > j) {
                    writeContinuationFrames(i, size - j);
                }
            } else {
                throw new IllegalStateException();
            }
        }

        private void writeContinuationFrames(int i, long j) throws IOException {
            while (j > 0) {
                int min = (int) Math.min(16383L, j);
                long j2 = min;
                j -= j2;
                frameHeader(i, min, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
                this.sink.write(this.hpackBuffer, j2);
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public synchronized void rstStream(int i, ErrorCode errorCode) throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            } else if (errorCode.spdyRstCode != -1) {
                frameHeader(i, 4, Http20Draft12.TYPE_RST_STREAM, (byte) 0);
                this.sink.writeInt(errorCode.httpCode);
                this.sink.flush();
            } else {
                throw new IllegalArgumentException();
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public synchronized void data(boolean z, int i, Buffer buffer) throws IOException {
            data(z, i, buffer, (int) buffer.size());
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public synchronized void data(boolean z, int i, Buffer buffer, int i2) throws IOException {
            if (!this.closed) {
                byte b = 0;
                if (z) {
                    b = (byte) 1;
                }
                dataFrame(i, b, buffer, i2);
            } else {
                throw new IOException("closed");
            }
        }

        void dataFrame(int i, byte b, Buffer buffer, int i2) throws IOException {
            frameHeader(i, i2, (byte) 0, b);
            if (i2 > 0) {
                this.sink.write(buffer, i2);
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public synchronized void settings(Settings settings) throws IOException {
            if (!this.closed) {
                int i = 0;
                frameHeader(0, settings.size() * 5, (byte) 4, (byte) 0);
                while (i < 10) {
                    if (settings.isSet(i)) {
                        this.sink.writeByte(i == 4 ? 3 : i == 7 ? 4 : i);
                        this.sink.writeInt(settings.get(i));
                    }
                    i++;
                }
                this.sink.flush();
            } else {
                throw new IOException("closed");
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public synchronized void ping(boolean z, int i, int i2) throws IOException {
            if (!this.closed) {
                frameHeader(0, 8, Http20Draft12.TYPE_PING, z ? (byte) 1 : (byte) 0);
                this.sink.writeInt(i);
                this.sink.writeInt(i2);
                this.sink.flush();
            } else {
                throw new IOException("closed");
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public synchronized void goAway(int i, ErrorCode errorCode, byte[] bArr) throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            } else if (errorCode.httpCode != -1) {
                frameHeader(0, bArr.length + 8, Http20Draft12.TYPE_GOAWAY, (byte) 0);
                this.sink.writeInt(i);
                this.sink.writeInt(errorCode.httpCode);
                if (bArr.length > 0) {
                    this.sink.write(bArr);
                }
                this.sink.flush();
            } else {
                throw Http20Draft12.illegalArgument("errorCode.httpCode == -1", new Object[0]);
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public synchronized void windowUpdate(int i, long j) throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            } else if (j == 0 || j > 2147483647L) {
                throw Http20Draft12.illegalArgument("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
            } else {
                frameHeader(i, 4, (byte) 8, (byte) 0);
                this.sink.writeInt((int) j);
                this.sink.flush();
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            this.closed = true;
            this.sink.close();
        }

        void frameHeader(int i, int i2, byte b, byte b2) throws IOException {
            if (Http20Draft12.logger.isLoggable(Level.FINE)) {
                Http20Draft12.logger.fine(FrameLogger.formatHeader(false, i, i2, b, b2));
            }
            if (i2 > Http20Draft12.MAX_FRAME_SIZE) {
                throw Http20Draft12.illegalArgument("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf((int) Http20Draft12.MAX_FRAME_SIZE), Integer.valueOf(i2));
            } else if ((Integer.MIN_VALUE & i) == 0) {
                this.sink.writeInt(((i2 & Http20Draft12.MAX_FRAME_SIZE) << 16) | ((b & UByte.MAX_VALUE) << 8) | (b2 & UByte.MAX_VALUE));
                this.sink.writeInt(i & Integer.MAX_VALUE);
            } else {
                throw Http20Draft12.illegalArgument("reserved bit set: %s", Integer.valueOf(i));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IllegalArgumentException illegalArgument(String str, Object... objArr) {
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IOException ioException(String str, Object... objArr) throws IOException {
        throw new IOException(String.format(str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes12.dex */
    public static final class ContinuationSource implements Source {
        byte flags;
        short left;
        short length;
        short padding;
        private final BufferedSource source;
        int streamId;

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        public ContinuationSource(BufferedSource bufferedSource) {
            this.source = bufferedSource;
        }

        @Override // okio.Source
        public long read(Buffer buffer, long j) throws IOException {
            while (true) {
                short s = this.left;
                if (s == 0) {
                    this.source.skip(this.padding);
                    this.padding = (short) 0;
                    if ((this.flags & 4) != 0) {
                        return -1L;
                    }
                    readContinuationHeader();
                } else {
                    long read = this.source.read(buffer, Math.min(j, s));
                    if (read == -1) {
                        return -1L;
                    }
                    this.left = (short) (this.left - read);
                    return read;
                }
            }
        }

        @Override // okio.Source
        public Timeout timeout() {
            return this.source.timeout();
        }

        private void readContinuationHeader() throws IOException {
            int i = this.streamId;
            int readInt = this.source.readInt();
            int readInt2 = this.source.readInt();
            this.length = (short) ((1073676288 & readInt) >> 16);
            byte b = (byte) ((65280 & readInt) >> 8);
            this.flags = (byte) (readInt & 255);
            if (Http20Draft12.logger.isLoggable(Level.FINE)) {
                Http20Draft12.logger.fine(FrameLogger.formatHeader(true, this.streamId, this.length, b, this.flags));
            }
            this.padding = Http20Draft12.readPadding(this.source, this.flags);
            short lengthWithoutPadding = Http20Draft12.lengthWithoutPadding(this.length, this.flags, this.padding);
            this.left = lengthWithoutPadding;
            this.length = lengthWithoutPadding;
            this.streamId = Integer.MAX_VALUE & readInt2;
            if (b != 9) {
                throw Http20Draft12.ioException("%s != TYPE_CONTINUATION", Byte.valueOf(b));
            } else if (this.streamId != i) {
                throw Http20Draft12.ioException("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static short readPadding(BufferedSource bufferedSource, byte b) throws IOException {
        int i;
        int i2 = b & 16;
        if (i2 == 0 || (b & 8) != 0) {
            if (i2 != 0) {
                i = bufferedSource.readShort() & 65535;
            } else {
                i = (b & 8) != 0 ? bufferedSource.readByte() & UByte.MAX_VALUE : 0;
            }
            if (i <= MAX_FRAME_SIZE) {
                return (short) i;
            }
            throw ioException("PROTOCOL_ERROR padding > %d: %d", Integer.valueOf((int) MAX_FRAME_SIZE), Integer.valueOf(i));
        }
        throw ioException("PROTOCOL_ERROR FLAG_PAD_HIGH set without FLAG_PAD_LOW", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static short lengthWithoutPadding(short r1, byte r2, short r3) throws java.io.IOException {
        /*
            r0 = r2 & 16
            if (r0 == 0) goto L_0x0008
            int r1 = r1 + (-2)
        L_0x0006:
            short r1 = (short) r1
            goto L_0x000f
        L_0x0008:
            r2 = r2 & 8
            if (r2 == 0) goto L_0x000f
            int r1 = r1 + (-1)
            goto L_0x0006
        L_0x000f:
            if (r3 > r1) goto L_0x0014
            int r1 = r1 - r3
            short r1 = (short) r1
            return r1
        L_0x0014:
            r2 = 2
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r0 = 0
            java.lang.Short r3 = java.lang.Short.valueOf(r3)
            r2[r0] = r3
            java.lang.Short r1 = java.lang.Short.valueOf(r1)
            r3 = 1
            r2[r3] = r1
            java.lang.String r1 = "PROTOCOL_ERROR padding %s > remaining length %s"
            java.io.IOException r1 = ioException(r1, r2)
            goto L_0x002d
        L_0x002c:
            throw r1
        L_0x002d:
            goto L_0x002c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.spdy.Http20Draft12.lengthWithoutPadding(short, byte, short):short");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes12.dex */
    public static final class FrameLogger {
        private static final String[] TYPES = {ApiConstant.DATA, "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION", "ALTSVC", "BLOCKED"};
        private static final String[] FLAGS = new String[64];
        private static final String[] BINARY = new String[256];

        FrameLogger() {
        }

        static String formatHeader(boolean z, int i, int i2, byte b, byte b2) {
            String[] strArr = TYPES;
            String format = b < strArr.length ? strArr[b] : String.format("0x%02x", Byte.valueOf(b));
            String formatFlags = formatFlags(b, b2);
            Object[] objArr = new Object[5];
            objArr[0] = z ? "<<" : ">>";
            objArr[1] = Integer.valueOf(i);
            objArr[2] = Integer.valueOf(i2);
            objArr[3] = format;
            objArr[4] = formatFlags;
            return String.format("%s 0x%08x %5d %-13s %s", objArr);
        }

        static String formatFlags(byte b, byte b2) {
            if (b2 == 0) {
                return "";
            }
            switch (b) {
                case 2:
                case 3:
                case 7:
                case 8:
                case 10:
                case 11:
                    return BINARY[b2];
                case 4:
                case 6:
                    return b2 == 1 ? "ACK" : BINARY[b2];
                case 5:
                case 9:
                default:
                    String[] strArr = FLAGS;
                    String str = b2 < strArr.length ? strArr[b2] : BINARY[b2];
                    if (b != 5 || (b2 & 4) == 0) {
                        return (b != 0 || (b2 & HttpTokens.SPACE) == 0) ? str : str.replace("PRIORITY", "COMPRESSED");
                    }
                    return str.replace("HEADERS", "PUSH_PROMISE");
            }
        }

        static {
            int[] iArr;
            int i;
            int i2 = 0;
            while (true) {
                String[] strArr = BINARY;
                if (i2 >= strArr.length) {
                    break;
                }
                strArr[i2] = String.format("%8s", Integer.toBinaryString(i2)).replace(' ', '0');
                i2++;
            }
            String[] strArr2 = FLAGS;
            strArr2[0] = "";
            strArr2[1] = "END_STREAM";
            strArr2[2] = "END_SEGMENT";
            strArr2[3] = "END_STREAM|END_SEGMENT";
            int[] iArr2 = {1, 2, 3};
            strArr2[8] = "PAD_LOW";
            strArr2[24] = "PAD_LOW|PAD_HIGH";
            int[] iArr3 = {8, 24};
            for (int i3 : iArr2) {
                for (int i4 : iArr3) {
                    FLAGS[i3 | i4] = FLAGS[i3] + '|' + FLAGS[i4];
                }
            }
            String[] strArr3 = FLAGS;
            strArr3[4] = "END_HEADERS";
            strArr3[32] = "PRIORITY";
            strArr3[36] = "END_HEADERS|PRIORITY";
            for (int i5 : new int[]{4, 32, 36}) {
                for (int i6 : iArr2) {
                    int i7 = i6 | i5;
                    FLAGS[i7] = FLAGS[i6] + '|' + FLAGS[i5];
                    int length = iArr3.length;
                    int i8 = 0;
                    while (i8 < length) {
                        FLAGS[i7 | iArr3[i8]] = FLAGS[i6] + '|' + FLAGS[i5] + '|' + FLAGS[i];
                        i8++;
                        iArr3 = iArr3;
                    }
                }
            }
            int i9 = 0;
            while (true) {
                String[] strArr4 = FLAGS;
                if (i9 < strArr4.length) {
                    if (strArr4[i9] == null) {
                        strArr4[i9] = BINARY[i9];
                    }
                    i9++;
                } else {
                    return;
                }
            }
        }
    }
}
