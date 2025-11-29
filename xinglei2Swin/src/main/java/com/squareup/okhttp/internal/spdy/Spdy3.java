package com.squareup.okhttp.internal.spdy;

import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.internal.Util;
import com.squareup.okhttp.internal.spdy.FrameReader.Handler;
import java.io.IOException;
import java.util.List;
import java.util.zip.Deflater;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.DeflaterSink;
import okio.Okio;

public final class Spdy3 implements Variant {
    static final byte[] DICTIONARY;
    static final int FLAG_FIN = 1;
    static final int FLAG_UNIDIRECTIONAL = 2;
    static final int TYPE_DATA = 0;
    static final int TYPE_GOAWAY = 7;
    static final int TYPE_HEADERS = 8;
    static final int TYPE_PING = 6;
    static final int TYPE_RST_STREAM = 3;
    static final int TYPE_SETTINGS = 4;
    static final int TYPE_SYN_REPLY = 2;
    static final int TYPE_SYN_STREAM = 1;
    static final int TYPE_WINDOW_UPDATE = 9;
    static final int VERSION = 3;

    static final class Reader implements FrameReader {
        private final boolean client;
        private final NameValueBlockReader headerBlockReader = new NameValueBlockReader(this.source);
        private final BufferedSource source;

        public void readConnectionPreface() {
        }

        Reader(BufferedSource bufferedSource, boolean z) {
            this.source = bufferedSource;
            this.client = z;
        }

        public boolean nextFrame(com.squareup.okhttp.internal.spdy.FrameReader.Handler r8) throws java.io.IOException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r7 = this;
            r0 = 0;
            r1 = r7.source;	 Catch:{ IOException -> 0x007d }
            r1 = r1.readInt();	 Catch:{ IOException -> 0x007d }
            r2 = r7.source;	 Catch:{ IOException -> 0x007d }
            r2 = r2.readInt();	 Catch:{ IOException -> 0x007d }
            r3 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
            r3 = r3 & r1;
            r4 = 1;
            if (r3 == 0) goto L_0x0015;
        L_0x0013:
            r3 = 1;
            goto L_0x0016;
        L_0x0015:
            r3 = 0;
        L_0x0016:
            r5 = -16777216; // 0xffffffffff000000 float:-1.7014118E38 double:NaN;
            r5 = r5 & r2;
            r5 = r5 >>> 24;
            r6 = 16777215; // 0xffffff float:2.3509886E-38 double:8.2890456E-317;
            r2 = r2 & r6;
            if (r3 == 0) goto L_0x006e;
        L_0x0021:
            r0 = 2147418112; // 0x7fff0000 float:NaN double:1.0609655164E-314;
            r0 = r0 & r1;
            r0 = r0 >>> 16;
            r3 = 65535; // 0xffff float:9.1834E-41 double:3.23786E-319;
            r1 = r1 & r3;
            r3 = 3;
            if (r0 != r3) goto L_0x0057;
        L_0x002d:
            switch(r1) {
                case 1: goto L_0x0053;
                case 2: goto L_0x004f;
                case 3: goto L_0x004b;
                case 4: goto L_0x0047;
                case 5: goto L_0x0030;
                case 6: goto L_0x0043;
                case 7: goto L_0x003f;
                case 8: goto L_0x003b;
                case 9: goto L_0x0037;
                default: goto L_0x0030;
            };
        L_0x0030:
            r8 = r7.source;
            r0 = (long) r2;
            r8.skip(r0);
            return r4;
        L_0x0037:
            r7.readWindowUpdate(r8, r5, r2);
            return r4;
        L_0x003b:
            r7.readHeaders(r8, r5, r2);
            return r4;
        L_0x003f:
            r7.readGoAway(r8, r5, r2);
            return r4;
        L_0x0043:
            r7.readPing(r8, r5, r2);
            return r4;
        L_0x0047:
            r7.readSettings(r8, r5, r2);
            return r4;
        L_0x004b:
            r7.readRstStream(r8, r5, r2);
            return r4;
        L_0x004f:
            r7.readSynReply(r8, r5, r2);
            return r4;
        L_0x0053:
            r7.readSynStream(r8, r5, r2);
            return r4;
        L_0x0057:
            r8 = new java.net.ProtocolException;
            r1 = new java.lang.StringBuilder;
            r1.<init>();
            r2 = "version != 3: ";
            r1.append(r2);
            r1.append(r0);
            r0 = r1.toString();
            r8.<init>(r0);
            throw r8;
        L_0x006e:
            r3 = 2147483647; // 0x7fffffff float:NaN double:1.060997895E-314;
            r1 = r1 & r3;
            r3 = r5 & 1;
            if (r3 == 0) goto L_0x0077;
        L_0x0076:
            r0 = 1;
        L_0x0077:
            r3 = r7.source;
            r8.data(r0, r1, r3, r2);
            return r4;
        L_0x007d:
            return r0;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.spdy.Spdy3.Reader.nextFrame(com.squareup.okhttp.internal.spdy.FrameReader$Handler):boolean");
        }

        private void readSynStream(Handler handler, int i, int i2) throws IOException {
            int readInt = this.source.readInt() & Integer.MAX_VALUE;
            int readInt2 = this.source.readInt() & Integer.MAX_VALUE;
            this.source.readShort();
            List readNameValueBlock = this.headerBlockReader.readNameValueBlock(i2 - 10);
            handler.headers((i & 2) != 0, (i & 1) != 0, readInt, readInt2, readNameValueBlock, HeadersMode.SPDY_SYN_STREAM);
        }

        private void readSynReply(Handler handler, int i, int i2) throws IOException {
            handler.headers(false, (i & 1) != 0, this.source.readInt() & Integer.MAX_VALUE, -1, this.headerBlockReader.readNameValueBlock(i2 - 4), HeadersMode.SPDY_REPLY);
        }

        private void readRstStream(Handler handler, int i, int i2) throws IOException {
            if (i2 == 8) {
                i2 = this.source.readInt() & Integer.MAX_VALUE;
                ErrorCode fromSpdy3Rst = ErrorCode.fromSpdy3Rst(this.source.readInt());
                if (fromSpdy3Rst != null) {
                    handler.rstStream(i2, fromSpdy3Rst);
                    return;
                } else {
                    throw ioException("TYPE_RST_STREAM unexpected error code: %d", new Object[]{Integer.valueOf(r1)});
                }
            }
            throw ioException("TYPE_RST_STREAM length: %d != 8", new Object[]{Integer.valueOf(i2)});
        }

        private void readHeaders(Handler handler, int i, int i2) throws IOException {
            handler.headers(false, false, this.source.readInt() & Integer.MAX_VALUE, -1, this.headerBlockReader.readNameValueBlock(i2 - 4), HeadersMode.SPDY_HEADERS);
        }

        private void readWindowUpdate(Handler handler, int i, int i2) throws IOException {
            if (i2 == 8) {
                i2 = this.source.readInt() & Integer.MAX_VALUE;
                long readInt = (long) (this.source.readInt() & Integer.MAX_VALUE);
                if (readInt != 0) {
                    handler.windowUpdate(i2, readInt);
                    return;
                } else {
                    throw ioException("windowSizeIncrement was 0", new Object[]{Long.valueOf(readInt)});
                }
            }
            throw ioException("TYPE_WINDOW_UPDATE length: %d != 8", new Object[]{Integer.valueOf(i2)});
        }

        private void readPing(Handler handler, int i, int i2) throws IOException {
            boolean z = true;
            if (i2 == 4) {
                i2 = this.source.readInt();
                if (this.client != ((i2 & 1) == 1)) {
                    z = false;
                }
                handler.ping(z, i2, 0);
                return;
            }
            throw ioException("TYPE_PING length: %d != 4", new Object[]{Integer.valueOf(i2)});
        }

        private void readGoAway(Handler handler, int i, int i2) throws IOException {
            if (i2 == 8) {
                i2 = this.source.readInt() & Integer.MAX_VALUE;
                ErrorCode fromSpdyGoAway = ErrorCode.fromSpdyGoAway(this.source.readInt());
                if (fromSpdyGoAway != null) {
                    handler.goAway(i2, fromSpdyGoAway, ByteString.EMPTY);
                    return;
                } else {
                    throw ioException("TYPE_GOAWAY unexpected error code: %d", new Object[]{Integer.valueOf(r1)});
                }
            }
            throw ioException("TYPE_GOAWAY length: %d != 8", new Object[]{Integer.valueOf(i2)});
        }

        private void readSettings(Handler handler, int i, int i2) throws IOException {
            int readInt = this.source.readInt();
            boolean z = false;
            if (i2 == (readInt * 8) + 4) {
                i2 = new Settings();
                for (int i3 = 0; i3 < readInt; i3++) {
                    int readInt2 = this.source.readInt();
                    int i4 = (-16777216 & readInt2) >>> 24;
                    i2.set(readInt2 & 16777215, i4, this.source.readInt());
                }
                if ((i & 1) != 0) {
                    z = true;
                }
                handler.settings(z, i2);
                return;
            }
            throw ioException("TYPE_SETTINGS length: %d != 4 + 8 * %d", new Object[]{Integer.valueOf(i2), Integer.valueOf(readInt)});
        }

        private static IOException ioException(String str, Object... objArr) throws IOException {
            throw new IOException(String.format(str, objArr));
        }

        public void close() throws IOException {
            this.headerBlockReader.close();
        }
    }

    static final class Writer implements FrameWriter {
        private final boolean client;
        private boolean closed;
        private final Buffer headerBlockBuffer = new Buffer();
        private final BufferedSink headerBlockOut;
        private final BufferedSink sink;

        public void ackSettings() {
        }

        public void pushPromise(int i, int i2, List<Header> list) throws IOException {
        }

        Writer(BufferedSink bufferedSink, boolean z) {
            this.sink = bufferedSink;
            this.client = z;
            bufferedSink = new Deflater();
            bufferedSink.setDictionary(Spdy3.DICTIONARY);
            this.headerBlockOut = Okio.buffer(new DeflaterSink(this.headerBlockBuffer, bufferedSink));
        }

        public synchronized void connectionPreface() {
        }

        public synchronized void flush() throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            }
            this.sink.flush();
        }

        public synchronized void synStream(boolean z, boolean z2, int i, int i2, List<Header> list) throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            }
            writeNameValueBlockToBuffer(list);
            list = (int) (this.headerBlockBuffer.size() + 10);
            z |= z2 ? true : false;
            this.sink.writeInt(-2147287039);
            this.sink.writeInt(((z & 255) << 24) | (list & 16777215));
            this.sink.writeInt(i & Integer.MAX_VALUE);
            this.sink.writeInt(true & i2);
            this.sink.writeShort(0);
            this.sink.writeAll(this.headerBlockBuffer);
            this.sink.flush();
        }

        public synchronized void synReply(boolean z, int i, List<Header> list) throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            }
            writeNameValueBlockToBuffer(list);
            z = z;
            list = (int) (this.headerBlockBuffer.size() + 4);
            this.sink.writeInt(-2147287038);
            this.sink.writeInt(((z & 255) << 24) | (list & 16777215));
            this.sink.writeInt(i & Integer.MAX_VALUE);
            this.sink.writeAll(this.headerBlockBuffer);
            this.sink.flush();
        }

        public synchronized void headers(int i, List<Header> list) throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            }
            writeNameValueBlockToBuffer(list);
            list = (int) (this.headerBlockBuffer.size() + 4);
            this.sink.writeInt(-2147287032);
            this.sink.writeInt((list & 16777215) | 0);
            this.sink.writeInt(i & Integer.MAX_VALUE);
            this.sink.writeAll(this.headerBlockBuffer);
        }

        public synchronized void rstStream(int i, ErrorCode errorCode) throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            } else if (errorCode.spdyRstCode != -1) {
                this.sink.writeInt(-2147287037);
                this.sink.writeInt(8);
                this.sink.writeInt(i & Integer.MAX_VALUE);
                this.sink.writeInt(errorCode.spdyRstCode);
                this.sink.flush();
            } else {
                throw new IllegalArgumentException();
            }
        }

        public synchronized void data(boolean z, int i, Buffer buffer) throws IOException {
            data(z, i, buffer, (int) buffer.size());
        }

        public synchronized void data(boolean z, int i, Buffer buffer, int i2) throws IOException {
            sendDataFrame(i, z, buffer, i2);
        }

        void sendDataFrame(int i, int i2, Buffer buffer, int i3) throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            }
            long j = (long) i3;
            if (j <= 16777215) {
                this.sink.writeInt(i & Integer.MAX_VALUE);
                this.sink.writeInt(((i2 & 255) << 24) | (16777215 & i3));
                if (i3 > 0) {
                    this.sink.write(buffer, j);
                    return;
                }
                return;
            }
            i2 = new StringBuilder();
            i2.append("FRAME_TOO_LARGE max size is 16Mib: ");
            i2.append(i3);
            throw new IllegalArgumentException(i2.toString());
        }

        private void writeNameValueBlockToBuffer(List<Header> list) throws IOException {
            if (this.headerBlockBuffer.size() == 0) {
                this.headerBlockOut.writeInt(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ByteString byteString = ((Header) list.get(i)).name;
                    this.headerBlockOut.writeInt(byteString.size());
                    this.headerBlockOut.write(byteString);
                    byteString = ((Header) list.get(i)).value;
                    this.headerBlockOut.writeInt(byteString.size());
                    this.headerBlockOut.write(byteString);
                }
                this.headerBlockOut.flush();
                return;
            }
            throw new IllegalStateException();
        }

        public synchronized void settings(Settings settings) throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            }
            int size = settings.size();
            int i = (size * 8) + 4;
            this.sink.writeInt(-2147287036);
            int i2 = 0;
            this.sink.writeInt((i & 16777215) | 0);
            this.sink.writeInt(size);
            while (i2 <= 10) {
                if (settings.isSet(i2)) {
                    this.sink.writeInt(((settings.flags(i2) & 255) << 24) | (i2 & 16777215));
                    this.sink.writeInt(settings.get(i2));
                }
                i2++;
            }
            this.sink.flush();
        }

        public synchronized void ping(boolean z, int i, int i2) throws IOException {
            if (this.closed == 0) {
                boolean z2 = false;
                if (this.client != ((i & 1) == 1 ? 1 : 0)) {
                    z2 = true;
                }
                if (z == z2) {
                    this.sink.writeInt(-2147287034);
                    this.sink.writeInt(4);
                    this.sink.writeInt(i);
                    this.sink.flush();
                } else {
                    throw new IllegalArgumentException("payload != reply");
                }
            }
            throw new IOException("closed");
        }

        public synchronized void goAway(int i, ErrorCode errorCode, byte[] bArr) throws IOException {
            if (this.closed != null) {
                throw new IOException("closed");
            } else if (errorCode.spdyGoAwayCode != -1) {
                this.sink.writeInt(-2147287033);
                this.sink.writeInt(8);
                this.sink.writeInt(i);
                this.sink.writeInt(errorCode.spdyGoAwayCode);
                this.sink.flush();
            } else {
                throw new IllegalArgumentException("errorCode.spdyGoAwayCode == -1");
            }
        }

        public synchronized void windowUpdate(int i, long j) throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            } else if (j == 0 || j > 2147483647L) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("windowSizeIncrement must be between 1 and 0x7fffffff: ");
                stringBuilder.append(j);
                throw new IllegalArgumentException(stringBuilder.toString());
            } else {
                this.sink.writeInt(-2147287031);
                this.sink.writeInt(8);
                this.sink.writeInt(i);
                this.sink.writeInt((int) j);
                this.sink.flush();
            }
        }

        public synchronized void close() throws IOException {
            this.closed = true;
            Util.closeAll(this.sink, this.headerBlockOut);
        }
    }

    public int maxFrameSize() {
        return 16383;
    }

    public Protocol getProtocol() {
        return Protocol.SPDY_3;
    }

    static {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "\u0000\u0000\u0000\u0007options\u0000\u0000\u0000\u0004head\u0000\u0000\u0000\u0004post\u0000\u0000\u0000\u0003put\u0000\u0000\u0000\u0006delete\u0000\u0000\u0000\u0005trace\u0000\u0000\u0000\u0006accept\u0000\u0000\u0000\u000eaccept-charset\u0000\u0000\u0000\u000faccept-encoding\u0000\u0000\u0000\u000faccept-language\u0000\u0000\u0000\raccept-ranges\u0000\u0000\u0000\u0003age\u0000\u0000\u0000\u0005allow\u0000\u0000\u0000\rauthorization\u0000\u0000\u0000\rcache-control\u0000\u0000\u0000\nconnection\u0000\u0000\u0000\fcontent-base\u0000\u0000\u0000\u0010content-encoding\u0000\u0000\u0000\u0010content-language\u0000\u0000\u0000\u000econtent-length\u0000\u0000\u0000\u0010content-location\u0000\u0000\u0000\u000bcontent-md5\u0000\u0000\u0000\rcontent-range\u0000\u0000\u0000\fcontent-type\u0000\u0000\u0000\u0004date\u0000\u0000\u0000\u0004etag\u0000\u0000\u0000\u0006expect\u0000\u0000\u0000\u0007expires\u0000\u0000\u0000\u0004from\u0000\u0000\u0000\u0004host\u0000\u0000\u0000\bif-match\u0000\u0000\u0000\u0011if-modified-since\u0000\u0000\u0000\rif-none-match\u0000\u0000\u0000\bif-range\u0000\u0000\u0000\u0013if-unmodified-since\u0000\u0000\u0000\rlast-modified\u0000\u0000\u0000\blocation\u0000\u0000\u0000\fmax-forwards\u0000\u0000\u0000\u0006pragma\u0000\u0000\u0000\u0012proxy-authenticate\u0000\u0000\u0000\u0013proxy-authorization\u0000\u0000\u0000\u0005range\u0000\u0000\u0000\u0007referer\u0000\u0000\u0000\u000bretry-after\u0000\u0000\u0000\u0006server\u0000\u0000\u0000\u0002te\u0000\u0000\u0000\u0007trailer\u0000\u0000\u0000\u0011transfer-encoding\u0000\u0000\u0000\u0007upgrade\u0000\u0000\u0000\nuser-agent\u0000\u0000\u0000\u0004vary\u0000\u0000\u0000\u0003via\u0000\u0000\u0000\u0007warning\u0000\u0000\u0000\u0010www-authenticate\u0000\u0000\u0000\u0006method\u0000\u0000\u0000\u0003get\u0000\u0000\u0000\u0006status\u0000\u0000\u0000\u0006200 OK\u0000\u0000\u0000\u0007version\u0000\u0000\u0000\bHTTP/1.1\u0000\u0000\u0000\u0003url\u0000\u0000\u0000\u0006public\u0000\u0000\u0000\nset-cookie\u0000\u0000\u0000\nkeep-alive\u0000\u0000\u0000\u0006origin100101201202205206300302303304305306307402405406407408409410411412413414415416417502504505203 Non-Authoritative Information204 No Content301 Moved Permanently400 Bad Request401 Unauthorized403 Forbidden404 Not Found500 Internal Server Error501 Not Implemented503 Service UnavailableJan Feb Mar Apr May Jun Jul Aug Sept Oct Nov Dec 00:00:00 Mon, Tue, Wed, Thu, Fri, Sat, Sun, GMTchunked,text/html,image/png,image/jpg,image/gif,application/xml,application/xhtml+xml,text/plain,text/javascript,publicprivatemax-age=gzip,deflate,sdchcharset=utf-8charset=iso-8859-1,utf-,*,enq=0.";	 Catch:{ UnsupportedEncodingException -> 0x000f }
        r1 = com.squareup.okhttp.internal.Util.UTF_8;	 Catch:{ UnsupportedEncodingException -> 0x000f }
        r1 = r1.name();	 Catch:{ UnsupportedEncodingException -> 0x000f }
        r0 = r0.getBytes(r1);	 Catch:{ UnsupportedEncodingException -> 0x000f }
        DICTIONARY = r0;	 Catch:{ UnsupportedEncodingException -> 0x000f }
        return;
    L_0x000f:
        r0 = new java.lang.AssertionError;
        r0.<init>();
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.spdy.Spdy3.<clinit>():void");
    }

    public FrameReader newReader(BufferedSource bufferedSource, boolean z) {
        return new Reader(bufferedSource, z);
    }

    public FrameWriter newWriter(BufferedSink bufferedSink, boolean z) {
        return new Writer(bufferedSink, z);
    }
}
