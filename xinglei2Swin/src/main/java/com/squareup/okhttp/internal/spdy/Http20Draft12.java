package com.squareup.okhttp.internal.spdy;

import androidx.core.view.MotionEventCompat;
import com.seven.movie.commonservice.api.ApiConstant;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.internal.spdy.FrameReader.Handler;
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

public final class Http20Draft12 implements Variant {
    private static final ByteString CONNECTION_PREFACE = ByteString.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    static final byte FLAG_ACK = (byte) 1;
    static final byte FLAG_COMPRESSED = (byte) 32;
    static final byte FLAG_END_HEADERS = (byte) 4;
    static final byte FLAG_END_PUSH_PROMISE = (byte) 4;
    static final byte FLAG_END_SEGMENT = (byte) 2;
    static final byte FLAG_END_STREAM = (byte) 1;
    static final byte FLAG_NONE = (byte) 0;
    static final byte FLAG_PAD_HIGH = (byte) 16;
    static final byte FLAG_PAD_LOW = (byte) 8;
    static final byte FLAG_PRIORITY = (byte) 32;
    static final int MAX_FRAME_SIZE = 16383;
    static final byte TYPE_ALTSVC = (byte) 10;
    static final byte TYPE_BLOCKED = (byte) 11;
    static final byte TYPE_CONTINUATION = (byte) 9;
    static final byte TYPE_DATA = (byte) 0;
    static final byte TYPE_GOAWAY = (byte) 7;
    static final byte TYPE_HEADERS = (byte) 1;
    static final byte TYPE_PING = (byte) 6;
    static final byte TYPE_PRIORITY = (byte) 2;
    static final byte TYPE_PUSH_PROMISE = (byte) 5;
    static final byte TYPE_RST_STREAM = (byte) 3;
    static final byte TYPE_SETTINGS = (byte) 4;
    static final byte TYPE_WINDOW_UPDATE = (byte) 8;
    private static final Logger logger = Logger.getLogger(Http20Draft12.class.getName());

    static final class ContinuationSource implements Source {
        byte flags;
        short left;
        short length;
        short padding;
        private final BufferedSource source;
        int streamId;

        public void close() throws IOException {
        }

        public ContinuationSource(BufferedSource bufferedSource) {
            this.source = bufferedSource;
        }

        public long read(Buffer buffer, long j) throws IOException {
            short s;
            while (true) {
                s = this.left;
                if (s != (short) 0) {
                    break;
                }
                this.source.skip((long) this.padding);
                this.padding = (short) 0;
                if ((this.flags & 4) != 0) {
                    return -1;
                }
                readContinuationHeader();
            }
            buffer = this.source.read(buffer, Math.min(j, (long) s));
            if (buffer == -1) {
                return -1;
            }
            this.left = (short) ((int) (((long) this.left) - buffer));
            return buffer;
        }

        public Timeout timeout() {
            return this.source.timeout();
        }

        private void readContinuationHeader() throws IOException {
            int i = this.streamId;
            int readInt = this.source.readInt();
            int readInt2 = this.source.readInt();
            this.length = (short) ((1073676288 & readInt) >> 16);
            byte b = (byte) ((MotionEventCompat.ACTION_POINTER_INDEX_MASK & readInt) >> 8);
            this.flags = (byte) (readInt & 255);
            if (Http20Draft12.logger.isLoggable(Level.FINE)) {
                Http20Draft12.logger.fine(FrameLogger.formatHeader(true, this.streamId, this.length, b, this.flags));
            }
            this.padding = Http20Draft12.readPadding(this.source, this.flags);
            short access$400 = Http20Draft12.lengthWithoutPadding(this.length, this.flags, this.padding);
            this.left = access$400;
            this.length = access$400;
            this.streamId = Integer.MAX_VALUE & readInt2;
            if (b != (byte) 9) {
                throw Http20Draft12.ioException("%s != TYPE_CONTINUATION", Byte.valueOf(b));
            } else if (this.streamId != i) {
                throw Http20Draft12.ioException("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }
    }

    static final class FrameLogger {
        private static final String[] BINARY = new String[256];
        private static final String[] FLAGS = new String[64];
        private static final String[] TYPES = new String[]{ApiConstant.DATA, "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION", "ALTSVC", "BLOCKED"};

        FrameLogger() {
        }

        static String formatHeader(boolean z, int i, int i2, byte b, byte b2) {
            String[] strArr = TYPES;
            String format = b < strArr.length ? strArr[b] : String.format("0x%02x", new Object[]{Byte.valueOf(b)});
            b = formatFlags(b, b2);
            b2 = new Object[Http20Draft12.TYPE_PUSH_PROMISE];
            b2[0] = z ? "<<" : ">>";
            b2[1] = Integer.valueOf(i);
            b2[true] = Integer.valueOf(i2);
            b2[true] = format;
            b2[true] = b;
            return String.format("%s 0x%08x %5d %-13s %s", b2);
        }

        static String formatFlags(byte b, byte b2) {
            if (b2 == (byte) 0) {
                return "";
            }
            switch (b) {
                case (byte) 2:
                case (byte) 3:
                case (byte) 7:
                case (byte) 8:
                case (byte) 10:
                case (byte) 11:
                    return BINARY[b2];
                case (byte) 4:
                case (byte) 6:
                    return b2 == (byte) 1 ? "ACK" : BINARY[b2];
                default:
                    String str;
                    String[] strArr = FLAGS;
                    if (b2 < strArr.length) {
                        str = strArr[b2];
                    } else {
                        str = BINARY[b2];
                    }
                    if (b != Http20Draft12.TYPE_PUSH_PROMISE || (b2 & 4) == 0) {
                        return (b != (byte) 0 || (b2 & 32) == (byte) 0) ? str : str.replace("PRIORITY", "COMPRESSED");
                    } else {
                        return str.replace("HEADERS", "PUSH_PROMISE");
                    }
            }
        }

        static {
            String[] strArr;
            int length;
            int i = 0;
            while (true) {
                strArr = BINARY;
                if (i >= strArr.length) {
                    break;
                }
                strArr[i] = String.format("%8s", new Object[]{Integer.toBinaryString(i)}).replace(' ', '0');
                i++;
            }
            String[] strArr2 = FLAGS;
            strArr2[0] = "";
            strArr2[1] = "END_STREAM";
            strArr2[2] = "END_SEGMENT";
            strArr2[3] = "END_STREAM|END_SEGMENT";
            int[] iArr = new int[]{1, 2, 3};
            strArr2[8] = "PAD_LOW";
            strArr2[24] = "PAD_LOW|PAD_HIGH";
            int[] iArr2 = new int[]{8, 24};
            for (int i2 : iArr) {
                for (int length2 : iArr2) {
                    String[] strArr3 = FLAGS;
                    int i3 = i2 | length2;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(FLAGS[i2]);
                    stringBuilder.append('|');
                    stringBuilder.append(FLAGS[length2]);
                    strArr3[i3] = stringBuilder.toString();
                }
            }
            strArr = FLAGS;
            strArr[4] = "END_HEADERS";
            strArr[32] = "PRIORITY";
            strArr[36] = "END_HEADERS|PRIORITY";
            for (int i4 : new int[]{4, 32, 36}) {
                int[] iArr3;
                for (int i5 : iArr) {
                    String[] strArr4 = FLAGS;
                    int i6 = i5 | i4;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(FLAGS[i5]);
                    stringBuilder2.append('|');
                    stringBuilder2.append(FLAGS[i4]);
                    strArr4[i6] = stringBuilder2.toString();
                    length2 = iArr2.length;
                    i3 = 0;
                    while (i3 < length2) {
                        int i7 = iArr2[i3];
                        String[] strArr5 = FLAGS;
                        int i8 = i6 | i7;
                        StringBuilder stringBuilder3 = new StringBuilder();
                        iArr3 = iArr2;
                        stringBuilder3.append(FLAGS[i5]);
                        stringBuilder3.append('|');
                        stringBuilder3.append(FLAGS[i4]);
                        stringBuilder3.append('|');
                        stringBuilder3.append(FLAGS[i7]);
                        strArr5[i8] = stringBuilder3.toString();
                        i3++;
                        iArr2 = iArr3;
                    }
                    iArr3 = iArr2;
                }
                iArr3 = iArr2;
            }
            int i9 = 0;
            while (true) {
                strArr2 = FLAGS;
                if (i9 < strArr2.length) {
                    if (strArr2[i9] == null) {
                        strArr2[i9] = BINARY[i9];
                    }
                    i9++;
                } else {
                    return;
                }
            }
        }
    }

    static final class Reader implements FrameReader {
        private final boolean client;
        private final ContinuationSource continuation = new ContinuationSource(this.source);
        final Reader hpackReader;
        private final BufferedSource source;

        Reader(BufferedSource bufferedSource, int i, boolean z) {
            this.source = bufferedSource;
            this.client = z;
            this.hpackReader = new Reader(i, this.continuation);
        }

        public void readConnectionPreface() throws IOException {
            if (!this.client) {
                ByteString readByteString = this.source.readByteString((long) Http20Draft12.CONNECTION_PREFACE.size());
                if (Http20Draft12.logger.isLoggable(Level.FINE)) {
                    Http20Draft12.logger.fine(String.format("<< CONNECTION %s", new Object[]{readByteString.hex()}));
                }
                if (!Http20Draft12.CONNECTION_PREFACE.equals(readByteString)) {
                    throw Http20Draft12.ioException("Expected a connection header but was %s", readByteString.utf8());
                }
            }
        }

        public boolean nextFrame(com.squareup.okhttp.internal.spdy.FrameReader.Handler r9) throws java.io.IOException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r8 = this;
            r0 = 0;
            r1 = r8.source;	 Catch:{ IOException -> 0x0085 }
            r1 = r1.readInt();	 Catch:{ IOException -> 0x0085 }
            r2 = r8.source;	 Catch:{ IOException -> 0x0085 }
            r2 = r2.readInt();	 Catch:{ IOException -> 0x0085 }
            r3 = 1073676288; // 0x3fff0000 float:1.9921875 double:5.304665687E-315;
            r3 = r3 & r1;
            r3 = r3 >> 16;
            r3 = (short) r3;
            r4 = 65280; // 0xff00 float:9.1477E-41 double:3.22526E-319;
            r4 = r4 & r1;
            r4 = r4 >> 8;
            r4 = (byte) r4;
            r1 = r1 & 255;
            r1 = (byte) r1;
            r5 = 2147483647; // 0x7fffffff float:NaN double:1.060997895E-314;
            r2 = r2 & r5;
            r5 = com.squareup.okhttp.internal.spdy.Http20Draft12.logger;
            r6 = java.util.logging.Level.FINE;
            r5 = r5.isLoggable(r6);
            r6 = 1;
            if (r5 == 0) goto L_0x0039;
        L_0x002e:
            r5 = com.squareup.okhttp.internal.spdy.Http20Draft12.logger;
            r7 = com.squareup.okhttp.internal.spdy.Http20Draft12.FrameLogger.formatHeader(r6, r2, r3, r4, r1);
            r5.fine(r7);
        L_0x0039:
            switch(r4) {
                case 0: goto L_0x0081;
                case 1: goto L_0x007d;
                case 2: goto L_0x0079;
                case 3: goto L_0x0075;
                case 4: goto L_0x0071;
                case 5: goto L_0x006d;
                case 6: goto L_0x0069;
                case 7: goto L_0x0065;
                case 8: goto L_0x0061;
                case 9: goto L_0x003c;
                case 10: goto L_0x005d;
                case 11: goto L_0x004b;
                default: goto L_0x003c;
            };
        L_0x003c:
            r9 = new java.lang.Object[r6];
            r1 = java.lang.Byte.valueOf(r4);
            r9[r0] = r1;
            r0 = "PROTOCOL_ERROR: unknown frame type %s";
            r9 = com.squareup.okhttp.internal.spdy.Http20Draft12.ioException(r0, r9);
            throw r9;
        L_0x004b:
            if (r3 != 0) goto L_0x004e;
        L_0x004d:
            goto L_0x0084;
        L_0x004e:
            r9 = new java.lang.Object[r6];
            r1 = java.lang.Short.valueOf(r3);
            r9[r0] = r1;
            r0 = "TYPE_BLOCKED length != 0: %s";
            r9 = com.squareup.okhttp.internal.spdy.Http20Draft12.ioException(r0, r9);
            throw r9;
        L_0x005d:
            r8.readAlternateService(r9, r3, r1, r2);
            goto L_0x0084;
        L_0x0061:
            r8.readWindowUpdate(r9, r3, r1, r2);
            goto L_0x0084;
        L_0x0065:
            r8.readGoAway(r9, r3, r1, r2);
            goto L_0x0084;
        L_0x0069:
            r8.readPing(r9, r3, r1, r2);
            goto L_0x0084;
        L_0x006d:
            r8.readPushPromise(r9, r3, r1, r2);
            goto L_0x0084;
        L_0x0071:
            r8.readSettings(r9, r3, r1, r2);
            goto L_0x0084;
        L_0x0075:
            r8.readRstStream(r9, r3, r1, r2);
            goto L_0x0084;
        L_0x0079:
            r8.readPriority(r9, r3, r1, r2);
            goto L_0x0084;
        L_0x007d:
            r8.readHeaders(r9, r3, r1, r2);
            goto L_0x0084;
        L_0x0081:
            r8.readData(r9, r3, r1, r2);
        L_0x0084:
            return r6;
        L_0x0085:
            return r0;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.spdy.Http20Draft12.Reader.nextFrame(com.squareup.okhttp.internal.spdy.FrameReader$Handler):boolean");
        }

        private void readHeaders(Handler handler, short s, byte b, int i) throws IOException {
            if (i != 0) {
                boolean z = (b & 1) != 0;
                short access$300 = Http20Draft12.readPadding(this.source, b);
                if ((b & 32) != 0) {
                    readPriority(handler, i);
                    s = (short) (s - 5);
                }
                handler.headers(false, z, i, -1, readHeaderBlock(Http20Draft12.lengthWithoutPadding(s, b, access$300), access$300, b, i), HeadersMode.HTTP_20_HEADERS);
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

        private void readData(Handler handler, short s, byte b, int i) throws IOException {
            Object obj = 1;
            boolean z = (b & 1) != 0;
            if ((b & 32) == 0) {
                obj = null;
            }
            if (obj == null) {
                short access$300 = Http20Draft12.readPadding(this.source, b);
                handler.data(z, i, this.source, Http20Draft12.lengthWithoutPadding(s, b, access$300));
                this.source.skip((long) access$300);
                return;
            }
            throw Http20Draft12.ioException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }

        private void readPriority(Handler handler, short s, byte b, int i) throws IOException {
            if (s != (short) 5) {
                throw Http20Draft12.ioException("TYPE_PRIORITY length: %d != 5", new Object[]{Short.valueOf(s)});
            } else if (i != 0) {
                readPriority(handler, i);
            } else {
                throw Http20Draft12.ioException("TYPE_PRIORITY streamId == 0", new Object[0]);
            }
        }

        private void readPriority(Handler handler, int i) throws IOException {
            int readInt = this.source.readInt();
            handler.priority(i, readInt & Integer.MAX_VALUE, (this.source.readByte() & 255) + 1, (Integer.MIN_VALUE & readInt) != 0);
        }

        private void readRstStream(Handler handler, short s, byte b, int i) throws IOException {
            if (s != (short) 4) {
                throw Http20Draft12.ioException("TYPE_RST_STREAM length: %d != 4", new Object[]{Short.valueOf(s)});
            } else if (i != 0) {
                ErrorCode fromHttp2 = ErrorCode.fromHttp2(this.source.readInt());
                if (fromHttp2 != null) {
                    handler.rstStream(i, fromHttp2);
                } else {
                    throw Http20Draft12.ioException("TYPE_RST_STREAM unexpected error code: %d", new Object[]{Integer.valueOf(s)});
                }
            } else {
                throw Http20Draft12.ioException("TYPE_RST_STREAM streamId == 0", new Object[0]);
            }
        }

        private void readSettings(Handler handler, short s, byte b, int i) throws IOException {
            if (i != 0) {
                throw Http20Draft12.ioException("TYPE_SETTINGS streamId != 0", new Object[0]);
            } else if ((b & (byte) 1) != (byte) 0) {
                if (s == (short) 0) {
                    handler.ackSettings();
                } else {
                    throw Http20Draft12.ioException("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                }
            } else if (s % 5 == (byte) 0) {
                b = new Settings();
                for (short s2 = (short) 0; s2 < s; s2 += 5) {
                    int readByte = this.source.readByte();
                    int readInt = this.source.readInt();
                    if (readByte != 1) {
                        if (readByte != 2) {
                            if (readByte == 3) {
                                readByte = 4;
                            } else if (readByte == 4) {
                                readByte = 7;
                                if (readInt < 0) {
                                    throw Http20Draft12.ioException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                }
                            } else if (readByte != 5) {
                                throw Http20Draft12.ioException("PROTOCOL_ERROR invalid settings id: %s", new Object[]{Integer.valueOf(readByte)});
                            }
                        } else if (readInt == 0) {
                            continue;
                        } else if (readInt != 1) {
                            throw Http20Draft12.ioException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                        }
                    }
                    b.set(readByte, 0, readInt);
                }
                handler.settings(false, b);
                if (b.getHeaderTableSize() >= null) {
                    this.hpackReader.maxHeaderTableByteCountSetting(b.getHeaderTableSize());
                }
            } else {
                throw Http20Draft12.ioException("TYPE_SETTINGS length %% 5 != 0: %s", new Object[]{Short.valueOf(s)});
            }
        }

        private void readPushPromise(Handler handler, short s, byte b, int i) throws IOException {
            if (i != 0) {
                handler.pushPromise(i, this.source.readInt() & Integer.MAX_VALUE, readHeaderBlock((short) (s - 4), Http20Draft12.readPadding(this.source, b), b, i));
                return;
            }
            throw Http20Draft12.ioException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[null]);
        }

        private void readPing(Handler handler, short s, byte b, int i) throws IOException {
            boolean z = false;
            if (s != (short) 8) {
                throw Http20Draft12.ioException("TYPE_PING length != 8: %s", new Object[]{Short.valueOf(s)});
            } else if (i == 0) {
                s = this.source.readInt();
                i = this.source.readInt();
                if ((b & (byte) 1) != (byte) 0) {
                    z = true;
                }
                handler.ping(z, s, i);
            } else {
                throw Http20Draft12.ioException("TYPE_PING streamId != 0", new Object[0]);
            }
        }

        private void readGoAway(Handler handler, short s, byte b, int i) throws IOException {
            if (s < (short) 8) {
                throw Http20Draft12.ioException("TYPE_GOAWAY length < 8: %s", new Object[]{Short.valueOf(s)});
            } else if (i == 0) {
                i = this.source.readInt();
                s -= (short) 8;
                ErrorCode fromHttp2 = ErrorCode.fromHttp2(this.source.readInt());
                if (fromHttp2 != null) {
                    b = ByteString.EMPTY;
                    if (s > (short) 0) {
                        b = this.source.readByteString((long) s);
                    }
                    handler.goAway(i, fromHttp2, b);
                    return;
                }
                throw Http20Draft12.ioException("TYPE_GOAWAY unexpected error code: %d", new Object[]{Integer.valueOf(r2)});
            } else {
                throw Http20Draft12.ioException("TYPE_GOAWAY streamId != 0", new Object[0]);
            }
        }

        private void readWindowUpdate(Handler handler, short s, byte b, int i) throws IOException {
            if (s == (short) 4) {
                long readInt = ((long) this.source.readInt()) & 2147483647L;
                if (readInt != 0) {
                    handler.windowUpdate(i, readInt);
                    return;
                } else {
                    throw Http20Draft12.ioException("windowSizeIncrement was 0", new Object[]{Long.valueOf(readInt)});
                }
            }
            throw Http20Draft12.ioException("TYPE_WINDOW_UPDATE length !=4: %s", new Object[]{Short.valueOf(s)});
        }

        private void readAlternateService(Handler handler, short s, byte b, int i) throws IOException {
            long readInt = ((long) this.source.readInt()) & BodyPartID.bodyIdMax;
            int readShort = this.source.readShort() & 65535;
            this.source.readByte();
            int readByte = this.source.readByte() & 255;
            int readByte2 = this.source.readByte() & 255;
            Handler handler2 = handler;
            int i2 = i;
            handler2.alternateService(i2, this.source.readUtf8((long) (((s - 9) - readByte) - readByte2)), this.source.readByteString((long) readByte), this.source.readUtf8((long) readByte2), readShort, readInt);
        }

        public void close() throws IOException {
            this.source.close();
        }
    }

    static final class Writer implements FrameWriter {
        private final boolean client;
        private boolean closed;
        private final Buffer hpackBuffer = new Buffer();
        private final Writer hpackWriter = new Writer(this.hpackBuffer);
        private final BufferedSink sink;

        Writer(BufferedSink bufferedSink, boolean z) {
            this.sink = bufferedSink;
            this.client = z;
        }

        public synchronized void flush() throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            }
            this.sink.flush();
        }

        public synchronized void ackSettings() throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            }
            frameHeader(0, 0, (byte) 4, (byte) 1);
            this.sink.flush();
        }

        public synchronized void connectionPreface() throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            } else if (this.client) {
                if (Http20Draft12.logger.isLoggable(Level.FINE)) {
                    Http20Draft12.logger.fine(String.format(">> CONNECTION %s", new Object[]{Http20Draft12.CONNECTION_PREFACE.hex()}));
                }
                this.sink.write(Http20Draft12.CONNECTION_PREFACE.toByteArray());
                this.sink.flush();
            }
        }

        public synchronized void synStream(boolean z, boolean z2, int i, int i2, List<Header> list) throws IOException {
            if (z2) {
                throw new UnsupportedOperationException();
            } else if (this.closed) {
                throw new IOException("closed");
            } else {
                headers(z, i, list);
            }
        }

        public synchronized void synReply(boolean z, int i, List<Header> list) throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            }
            headers(z, i, list);
        }

        public synchronized void headers(int i, List<Header> list) throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            }
            headers(false, i, list);
        }

        public synchronized void pushPromise(int i, int i2, List<Header> list) throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            } else if (this.hpackBuffer.size() == 0) {
                this.hpackWriter.writeHeaders(list);
                long size = this.hpackBuffer.size();
                list = (int) Math.min(16379, size);
                long j = (long) list;
                frameHeader(i, list + 4, Http20Draft12.TYPE_PUSH_PROMISE, size == j ? (byte) 4 : (byte) 0);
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
                list = (int) Math.min(16383, size);
                long j = (long) list;
                byte b = size == j ? (byte) 4 : (byte) 0;
                if (z) {
                    b = (byte) (b | 1);
                }
                frameHeader(i, list, true, b);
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
                int min = (int) Math.min(16383, j);
                long j2 = (long) min;
                j -= j2;
                frameHeader(i, min, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
                this.sink.write(this.hpackBuffer, j2);
            }
        }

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

        public synchronized void data(boolean z, int i, Buffer buffer) throws IOException {
            data(z, i, buffer, (int) buffer.size());
        }

        public synchronized void data(boolean z, int i, Buffer buffer, int i2) throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            }
            byte b = (byte) 0;
            if (z) {
                b = (byte) true;
            }
            dataFrame(i, b, buffer, i2);
        }

        void dataFrame(int i, byte b, Buffer buffer, int i2) throws IOException {
            frameHeader(i, i2, (byte) 0, b);
            if (i2 > 0) {
                this.sink.write(buffer, (long) i2);
            }
        }

        public synchronized void settings(Settings settings) throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            }
            int i = 0;
            frameHeader(0, settings.size() * 5, (byte) 4, (byte) 0);
            while (i < 10) {
                if (settings.isSet(i)) {
                    int i2 = i == 4 ? 3 : i == 7 ? 4 : i;
                    this.sink.writeByte(i2);
                    this.sink.writeInt(settings.get(i));
                }
                i++;
            }
            this.sink.flush();
        }

        public synchronized void ping(boolean z, int i, int i2) throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            }
            frameHeader(0, 8, Http20Draft12.TYPE_PING, z);
            this.sink.writeInt(i);
            this.sink.writeInt(i2);
            this.sink.flush();
        }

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

        public synchronized void close() throws IOException {
            this.closed = true;
            this.sink.close();
        }

        void frameHeader(int i, int i2, byte b, byte b2) throws IOException {
            if (Http20Draft12.logger.isLoggable(Level.FINE)) {
                Http20Draft12.logger.fine(FrameLogger.formatHeader(false, i, i2, b, b2));
            }
            if (i2 > Http20Draft12.MAX_FRAME_SIZE) {
                throw Http20Draft12.illegalArgument("FRAME_SIZE_ERROR length > %d: %d", new Object[]{Integer.valueOf(Http20Draft12.MAX_FRAME_SIZE), Integer.valueOf(i2)});
            } else if ((Integer.MIN_VALUE & i) == 0) {
                this.sink.writeInt((((i2 & Http20Draft12.MAX_FRAME_SIZE) << 16) | ((b & 255) << 8)) | (b2 & 255));
                this.sink.writeInt(i & UByte.MAX_VALUE);
            } else {
                throw Http20Draft12.illegalArgument("reserved bit set: %s", new Object[]{Integer.valueOf(i)});
            }
        }
    }

    public int maxFrameSize() {
        return MAX_FRAME_SIZE;
    }

    public Protocol getProtocol() {
        return Protocol.HTTP_2;
    }

    public FrameReader newReader(BufferedSource bufferedSource, boolean z) {
        return new Reader(bufferedSource, 4096, z);
    }

    public FrameWriter newWriter(BufferedSink bufferedSink, boolean z) {
        return new Writer(bufferedSink, z);
    }

    private static IllegalArgumentException illegalArgument(String str, Object... objArr) {
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    private static IOException ioException(String str, Object... objArr) throws IOException {
        throw new IOException(String.format(str, objArr));
    }

    private static short readPadding(BufferedSource bufferedSource, byte b) throws IOException {
        int i = b & 16;
        if (i != 0) {
            if ((b & 8) == 0) {
                throw ioException("PROTOCOL_ERROR FLAG_PAD_HIGH set without FLAG_PAD_LOW", new Object[0]);
            }
        }
        bufferedSource = i != 0 ? bufferedSource.readShort() & UByte.MAX_VALUE : (b & 8) != (byte) 0 ? bufferedSource.readByte() & 255 : null;
        if (bufferedSource <= 16383) {
            return (short) bufferedSource;
        }
        throw ioException("PROTOCOL_ERROR padding > %d: %d", Integer.valueOf(MAX_FRAME_SIZE), Integer.valueOf(bufferedSource));
    }

    private static short lengthWithoutPadding(short s, byte b, short s2) throws IOException {
        if ((b & 16) != 0) {
            s -= 2;
        } else {
            if ((b & 8) != (byte) 0) {
                s--;
            }
            if (s2 <= s) {
                return (short) (s - s2);
            }
            throw ioException("PROTOCOL_ERROR padding %s > remaining length %s", new Object[]{Short.valueOf(s2), Short.valueOf(s)});
        }
        s = (short) s;
        if (s2 <= s) {
            return (short) (s - s2);
        }
        throw ioException("PROTOCOL_ERROR padding %s > remaining length %s", new Object[]{Short.valueOf(s2), Short.valueOf(s)});
    }
}
