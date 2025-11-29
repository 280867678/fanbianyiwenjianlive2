package okhttp3.internal.http2;

import com.slzhibo.library.utils.LogConstants;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Hpack.Reader;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;
import okio.Timeout;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 #2\u00020\u0001:\u0003#$%B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0016\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010J(\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010\u0017\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J.\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010\u001c\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010\u001d\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J\u0018\u0010\u001e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010\u001e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010\u001f\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010 \u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010!\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010\"\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lokhttp3/internal/http2/Http2Reader;", "Ljava/io/Closeable;", "source", "Lokio/BufferedSource;", "client", "", "(Lokio/BufferedSource;Z)V", "continuation", "Lokhttp3/internal/http2/Http2Reader$ContinuationSource;", "hpackReader", "Lokhttp3/internal/http2/Hpack$Reader;", "close", "", "nextFrame", "requireSettings", "handler", "Lokhttp3/internal/http2/Http2Reader$Handler;", "readConnectionPreface", "readData", "length", "", "flags", "streamId", "readGoAway", "readHeaderBlock", "", "Lokhttp3/internal/http2/Header;", "padding", "readHeaders", "readPing", "readPriority", "readPushPromise", "readRstStream", "readSettings", "readWindowUpdate", "Companion", "ContinuationSource", "Handler", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class Http2Reader implements Closeable {
    public static final Companion Companion = new Companion();
    @NotNull
    private static final Logger logger;
    private final boolean client;
    private final ContinuationSource continuation = new ContinuationSource(this.source);
    private final Reader hpackReader = new Reader(this.continuation, 4096, 0, 4, null);
    private final BufferedSource source;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J8\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH&J(\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006H&J \u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\nH&J.\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH&J \u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006H&J(\u0010#\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0011H&J&\u0010'\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00062\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH&J\u0018\u0010*\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0018\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020-H&J\u0018\u0010.\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u000eH&¨\u00060"}, d2 = {"Lokhttp3/internal/http2/Http2Reader$Handler;", "", "ackSettings", "", "alternateService", "streamId", "", "origin", "", "protocol", "Lokio/ByteString;", "host", "port", "maxAge", "", "data", "inFinished", "", "source", "Lokio/BufferedSource;", "length", "goAway", "lastGoodStreamId", "errorCode", "Lokhttp3/internal/http2/ErrorCode;", "debugData", "headers", "associatedStreamId", "headerBlock", "", "Lokhttp3/internal/http2/Header;", "ping", "ack", "payload1", "payload2", "priority", "streamDependency", "weight", "exclusive", "pushPromise", "promisedStreamId", "requestHeaders", "rstStream", "settings", "clearPrevious", "Lokhttp3/internal/http2/Settings;", "windowUpdate", "windowSizeIncrement", "okhttp"}, k = 1, mv = {1, 1, 15})
    public interface Handler {
        void ackSettings();

        void alternateService(int i, @NotNull String str, @NotNull ByteString byteString, @NotNull String str2, int i2, long j);

        void data(boolean z, int i, @NotNull BufferedSource bufferedSource, int i2) throws IOException;

        void goAway(int i, @NotNull ErrorCode errorCode, @NotNull ByteString byteString);

        void headers(boolean z, int i, int i2, @NotNull List<Header> list);

        void ping(boolean z, int i, int i2);

        void priority(int i, int i2, int i3, boolean z);

        void pushPromise(int i, int i2, @NotNull List<Header> list) throws IOException;

        void rstStream(int i, @NotNull ErrorCode errorCode);

        void settings(boolean z, @NotNull Settings settings);

        void windowUpdate(int i, long j);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lokhttp3/internal/http2/Http2Reader$Companion;", "", "()V", "logger", "Ljava/util/logging/Logger;", "getLogger", "()Ljava/util/logging/Logger;", "lengthWithoutPadding", "", "length", "flags", "padding", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Logger getLogger() {
            return Http2Reader.logger;
        }

        public final int lengthWithoutPadding(int i, int i2, int i3) throws IOException {
            if ((i2 & 8) != 0) {
                i--;
            }
            if (i3 <= i) {
                return i - i3;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PROTOCOL_ERROR padding ");
            stringBuilder.append(i3);
            stringBuilder.append(" > remaining length ");
            stringBuilder.append(i);
            throw new IOException(stringBuilder.toString());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001aH\u0016J\b\u0010\u001e\u001a\u00020\u0018H\u0002J\b\u0010\u001f\u001a\u00020 H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001a\u0010\u000e\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR\u001a\u0010\u0011\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\n¨\u0006!"}, d2 = {"Lokhttp3/internal/http2/Http2Reader$ContinuationSource;", "Lokio/Source;", "source", "Lokio/BufferedSource;", "(Lokio/BufferedSource;)V", "flags", "", "getFlags", "()I", "setFlags", "(I)V", "left", "getLeft", "setLeft", "length", "getLength", "setLength", "padding", "getPadding", "setPadding", "streamId", "getStreamId", "setStreamId", "close", "", "read", "", "sink", "Lokio/Buffer;", "byteCount", "readContinuationHeader", "timeout", "Lokio/Timeout;", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class ContinuationSource implements Source {
        private int flags;
        private int left;
        private int length;
        private int padding;
        private final BufferedSource source;
        private int streamId;

        public void close() throws IOException {
        }

        public ContinuationSource(@NotNull BufferedSource bufferedSource) {
            Intrinsics.checkParameterIsNotNull(bufferedSource, LogConstants.ENTER_SOURCE);
            this.source = bufferedSource;
        }

        public final int getLength() {
            return this.length;
        }

        public final void setLength(int i) {
            this.length = i;
        }

        public final int getFlags() {
            return this.flags;
        }

        public final void setFlags(int i) {
            this.flags = i;
        }

        public final int getStreamId() {
            return this.streamId;
        }

        public final void setStreamId(int i) {
            this.streamId = i;
        }

        public final int getLeft() {
            return this.left;
        }

        public final void setLeft(int i) {
            this.left = i;
        }

        public final int getPadding() {
            return this.padding;
        }

        public final void setPadding(int i) {
            this.padding = i;
        }

        public long read(@NotNull Buffer buffer, long j) throws IOException {
            int i;
            Intrinsics.checkParameterIsNotNull(buffer, "sink");
            while (true) {
                i = this.left;
                if (i != 0) {
                    break;
                }
                this.source.skip((long) this.padding);
                this.padding = 0;
                if ((this.flags & 4) != 0) {
                    return -1;
                }
                readContinuationHeader();
            }
            buffer = this.source.read(buffer, Math.min(j, (long) i));
            if (buffer == -1) {
                return -1;
            }
            this.left -= (int) buffer;
            return buffer;
        }

        @NotNull
        public Timeout timeout() {
            return this.source.timeout();
        }

        private final void readContinuationHeader() throws IOException {
            int i = this.streamId;
            this.left = Util.readMedium(this.source);
            this.length = this.left;
            int and = Util.and(this.source.readByte(), 255);
            this.flags = Util.and(this.source.readByte(), 255);
            if (Http2Reader.Companion.getLogger().isLoggable(Level.FINE)) {
                Http2Reader.Companion.getLogger().fine(Http2.INSTANCE.frameLog(true, this.streamId, this.length, and, this.flags));
            }
            this.streamId = this.source.readInt() & Integer.MAX_VALUE;
            if (and != 9) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(and);
                stringBuilder.append(" != TYPE_CONTINUATION");
                throw new IOException(stringBuilder.toString());
            } else if (this.streamId != i) {
                throw new IOException("TYPE_CONTINUATION streamId changed");
            }
        }
    }

    public Http2Reader(@NotNull BufferedSource bufferedSource, boolean z) {
        Intrinsics.checkParameterIsNotNull(bufferedSource, LogConstants.ENTER_SOURCE);
        this.source = bufferedSource;
        this.client = z;
    }

    public final void readConnectionPreface(@NotNull Handler handler) throws IOException {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        if (!this.client) {
            Object readByteString = this.source.readByteString((long) Http2.CONNECTION_PREFACE.size());
            if (logger.isLoggable(Level.FINE)) {
                Logger logger = logger;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("<< CONNECTION ");
                stringBuilder.append(readByteString.hex());
                logger.fine(Util.format(stringBuilder.toString(), new Object[0]));
            }
            if ((Intrinsics.areEqual(Http2.CONNECTION_PREFACE, readByteString) ^ 1) != 0) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Expected a connection header but was ");
                stringBuilder2.append(readByteString.utf8());
                throw new IOException(stringBuilder2.toString());
            }
        } else if (nextFrame(true, handler) == null) {
            throw new IOException("Required SETTINGS preface not received");
        }
    }

    public final boolean nextFrame(boolean r11, @org.jetbrains.annotations.NotNull okhttp3.internal.http2.Http2Reader.Handler r12) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r10 = this;
        r0 = "handler";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r12, r0);
        r0 = r10.source;	 Catch:{ EOFException -> 0x00b4 }
        r1 = 9;	 Catch:{ EOFException -> 0x00b4 }
        r0.require(r1);	 Catch:{ EOFException -> 0x00b4 }
        r0 = r10.source;
        r0 = okhttp3.internal.Util.readMedium(r0);
        r1 = 16384; // 0x4000 float:2.2959E-41 double:8.0948E-320;
        if (r0 > r1) goto L_0x009d;
    L_0x0016:
        r1 = r10.source;
        r1 = r1.readByte();
        r2 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        r7 = okhttp3.internal.Util.and(r1, r2);
        if (r11 == 0) goto L_0x003f;
    L_0x0024:
        r11 = 4;
        if (r7 != r11) goto L_0x0028;
    L_0x0027:
        goto L_0x003f;
    L_0x0028:
        r11 = new java.io.IOException;
        r12 = new java.lang.StringBuilder;
        r12.<init>();
        r0 = "Expected a SETTINGS frame but was ";
        r12.append(r0);
        r12.append(r7);
        r12 = r12.toString();
        r11.<init>(r12);
        throw r11;
    L_0x003f:
        r11 = r10.source;
        r11 = r11.readByte();
        r11 = okhttp3.internal.Util.and(r11, r2);
        r1 = r10.source;
        r1 = r1.readInt();
        r2 = 2147483647; // 0x7fffffff float:NaN double:1.060997895E-314;
        r8 = r1 & r2;
        r1 = logger;
        r2 = java.util.logging.Level.FINE;
        r1 = r1.isLoggable(r2);
        if (r1 == 0) goto L_0x006e;
    L_0x005e:
        r9 = logger;
        r1 = okhttp3.internal.http2.Http2.INSTANCE;
        r2 = 1;
        r3 = r8;
        r4 = r0;
        r5 = r7;
        r6 = r11;
        r1 = r1.frameLog(r2, r3, r4, r5, r6);
        r9.fine(r1);
    L_0x006e:
        switch(r7) {
            case 0: goto L_0x0098;
            case 1: goto L_0x0094;
            case 2: goto L_0x0090;
            case 3: goto L_0x008c;
            case 4: goto L_0x0088;
            case 5: goto L_0x0084;
            case 6: goto L_0x0080;
            case 7: goto L_0x007c;
            case 8: goto L_0x0078;
            default: goto L_0x0071;
        };
    L_0x0071:
        r11 = r10.source;
        r0 = (long) r0;
        r11.skip(r0);
        goto L_0x009b;
    L_0x0078:
        r10.readWindowUpdate(r12, r0, r11, r8);
        goto L_0x009b;
    L_0x007c:
        r10.readGoAway(r12, r0, r11, r8);
        goto L_0x009b;
    L_0x0080:
        r10.readPing(r12, r0, r11, r8);
        goto L_0x009b;
    L_0x0084:
        r10.readPushPromise(r12, r0, r11, r8);
        goto L_0x009b;
    L_0x0088:
        r10.readSettings(r12, r0, r11, r8);
        goto L_0x009b;
    L_0x008c:
        r10.readRstStream(r12, r0, r11, r8);
        goto L_0x009b;
    L_0x0090:
        r10.readPriority(r12, r0, r11, r8);
        goto L_0x009b;
    L_0x0094:
        r10.readHeaders(r12, r0, r11, r8);
        goto L_0x009b;
    L_0x0098:
        r10.readData(r12, r0, r11, r8);
    L_0x009b:
        r11 = 1;
        return r11;
    L_0x009d:
        r11 = new java.io.IOException;
        r12 = new java.lang.StringBuilder;
        r12.<init>();
        r1 = "FRAME_SIZE_ERROR: ";
        r12.append(r1);
        r12.append(r0);
        r12 = r12.toString();
        r11.<init>(r12);
        throw r11;
    L_0x00b4:
        r11 = 0;
        return r11;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.nextFrame(boolean, okhttp3.internal.http2.Http2Reader$Handler):boolean");
    }

    private final void readHeaders(Handler handler, int i, int i2, int i3) throws IOException {
        if (i3 != 0) {
            int i4 = 0;
            boolean z = (i2 & 1) != 0;
            if ((i2 & 8) != 0) {
                i4 = Util.and(this.source.readByte(), 255);
            }
            if ((i2 & 32) != 0) {
                readPriority(handler, i3);
                i -= 5;
            }
            handler.headers(z, i3, -1, readHeaderBlock(Companion.lengthWithoutPadding(i, i2, i4), i4, i2, i3));
            return;
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
    }

    private final List<Header> readHeaderBlock(int i, int i2, int i3, int i4) throws IOException {
        this.continuation.setLeft(i);
        i = this.continuation;
        i.setLength(i.getLeft());
        this.continuation.setPadding(i2);
        this.continuation.setFlags(i3);
        this.continuation.setStreamId(i4);
        this.hpackReader.readHeaders();
        return this.hpackReader.getAndResetHeaderList();
    }

    private final void readData(Handler handler, int i, int i2, int i3) throws IOException {
        if (i3 != 0) {
            int i4 = 0;
            Object obj = 1;
            boolean z = (i2 & 1) != 0;
            if ((i2 & 32) == 0) {
                obj = null;
            }
            if (obj == null) {
                if ((i2 & 8) != 0) {
                    i4 = Util.and(this.source.readByte(), 255);
                }
                handler.data(z, i3, this.source, Companion.lengthWithoutPadding(i, i2, i4));
                this.source.skip((long) i4);
                return;
            }
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
    }

    private final void readPriority(Handler handler, int i, int i2, int i3) throws IOException {
        if (i != 5) {
            i2 = new StringBuilder();
            i2.append("TYPE_PRIORITY length: ");
            i2.append(i);
            i2.append(" != 5");
            throw new IOException(i2.toString());
        } else if (i3 != 0) {
            readPriority(handler, i3);
        } else {
            throw new IOException("TYPE_PRIORITY streamId == 0");
        }
    }

    private final void readPriority(Handler handler, int i) throws IOException {
        int readInt = this.source.readInt();
        handler.priority(i, readInt & Integer.MAX_VALUE, Util.and(this.source.readByte(), 255) + 1, (readInt & ((int) 2147483648L)) != 0);
    }

    private final void readRstStream(Handler handler, int i, int i2, int i3) throws IOException {
        if (i != 4) {
            i2 = new StringBuilder();
            i2.append("TYPE_RST_STREAM length: ");
            i2.append(i);
            i2.append(" != 4");
            throw new IOException(i2.toString());
        } else if (i3 != 0) {
            i = this.source.readInt();
            i2 = ErrorCode.Companion.fromHttp2(i);
            if (i2 != 0) {
                handler.rstStream(i3, i2);
                return;
            }
            i2 = new StringBuilder();
            i2.append("TYPE_RST_STREAM unexpected error code: ");
            i2.append(i);
            throw new IOException(i2.toString());
        } else {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void readSettings(okhttp3.internal.http2.Http2Reader.Handler r8, int r9, int r10, int r11) throws java.io.IOException {
        /*
        r7 = this;
        if (r11 != 0) goto L_0x00ba;
    L_0x0002:
        r11 = 1;
        r10 = r10 & r11;
        if (r10 == 0) goto L_0x0014;
    L_0x0006:
        if (r9 != 0) goto L_0x000c;
    L_0x0008:
        r8.ackSettings();
        return;
    L_0x000c:
        r8 = new java.io.IOException;
        r9 = "FRAME_SIZE_ERROR ack frame should be empty!";
        r8.<init>(r9);
        throw r8;
    L_0x0014:
        r10 = r9 % 6;
        if (r10 != 0) goto L_0x00a3;
    L_0x0018:
        r10 = new okhttp3.internal.http2.Settings;
        r10.<init>();
        r0 = 0;
        r9 = kotlin.ranges.RangesKt___RangesKt.until(r0, r9);
        r1 = 6;
        r9 = kotlin.ranges.RangesKt___RangesKt.step(r9, r1);
        r1 = r9.getFirst();
        r2 = r9.getLast();
        r9 = r9.getStep();
        if (r9 < 0) goto L_0x0038;
    L_0x0035:
        if (r1 > r2) goto L_0x009f;
    L_0x0037:
        goto L_0x003a;
    L_0x0038:
        if (r1 < r2) goto L_0x009f;
    L_0x003a:
        r3 = r7.source;
        r3 = r3.readShort();
        r4 = 65535; // 0xffff float:9.1834E-41 double:3.23786E-319;
        r3 = okhttp3.internal.Util.and(r3, r4);
        r4 = r7.source;
        r4 = r4.readInt();
        r5 = 4;
        if (r3 == r11) goto L_0x0098;
    L_0x0050:
        r6 = 2;
        if (r3 == r6) goto L_0x008b;
    L_0x0053:
        r6 = 3;
        if (r3 == r6) goto L_0x0089;
    L_0x0056:
        if (r3 == r5) goto L_0x007d;
    L_0x0058:
        r5 = 5;
        if (r3 == r5) goto L_0x005c;
    L_0x005b:
        goto L_0x0098;
    L_0x005c:
        r5 = 16384; // 0x4000 float:2.2959E-41 double:8.0948E-320;
        if (r4 < r5) goto L_0x0066;
    L_0x0060:
        r5 = 16777215; // 0xffffff float:2.3509886E-38 double:8.2890456E-317;
        if (r4 > r5) goto L_0x0066;
    L_0x0065:
        goto L_0x0098;
    L_0x0066:
        r8 = new java.io.IOException;
        r9 = new java.lang.StringBuilder;
        r9.<init>();
        r10 = "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ";
        r9.append(r10);
        r9.append(r4);
        r9 = r9.toString();
        r8.<init>(r9);
        throw r8;
    L_0x007d:
        r3 = 7;
        if (r4 < 0) goto L_0x0081;
    L_0x0080:
        goto L_0x0098;
    L_0x0081:
        r8 = new java.io.IOException;
        r9 = "PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1";
        r8.<init>(r9);
        throw r8;
    L_0x0089:
        r3 = 4;
        goto L_0x0098;
    L_0x008b:
        if (r4 == 0) goto L_0x0098;
    L_0x008d:
        if (r4 != r11) goto L_0x0090;
    L_0x008f:
        goto L_0x0098;
    L_0x0090:
        r8 = new java.io.IOException;
        r9 = "PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1";
        r8.<init>(r9);
        throw r8;
    L_0x0098:
        r10.set(r3, r4);
        if (r1 == r2) goto L_0x009f;
    L_0x009d:
        r1 = r1 + r9;
        goto L_0x003a;
    L_0x009f:
        r8.settings(r0, r10);
        return;
    L_0x00a3:
        r8 = new java.io.IOException;
        r10 = new java.lang.StringBuilder;
        r10.<init>();
        r11 = "TYPE_SETTINGS length % 6 != 0: ";
        r10.append(r11);
        r10.append(r9);
        r9 = r10.toString();
        r8.<init>(r9);
        throw r8;
    L_0x00ba:
        r8 = new java.io.IOException;
        r9 = "TYPE_SETTINGS streamId != 0";
        r8.<init>(r9);
        goto L_0x00c3;
    L_0x00c2:
        throw r8;
    L_0x00c3:
        goto L_0x00c2;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.readSettings(okhttp3.internal.http2.Http2Reader$Handler, int, int, int):void");
    }

    private final void readPushPromise(Handler handler, int i, int i2, int i3) throws IOException {
        if (i3 != 0) {
            int and = (i2 & 8) != 0 ? Util.and(this.source.readByte(), 255) : 0;
            handler.pushPromise(i3, this.source.readInt() & Integer.MAX_VALUE, readHeaderBlock(Companion.lengthWithoutPadding(i - 4, i2, and), and, i2, i3));
            return;
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
    }

    private final void readPing(Handler handler, int i, int i2, int i3) throws IOException {
        if (i != 8) {
            i2 = new StringBuilder();
            i2.append("TYPE_PING length != 8: ");
            i2.append(i);
            throw new IOException(i2.toString());
        } else if (i3 == 0) {
            i = this.source.readInt();
            i3 = this.source.readInt();
            boolean z = true;
            if ((i2 & 1) == 0) {
                z = false;
            }
            handler.ping(z, i, i3);
        } else {
            throw new IOException("TYPE_PING streamId != 0");
        }
    }

    private final void readGoAway(Handler handler, int i, int i2, int i3) throws IOException {
        if (i < 8) {
            i2 = new StringBuilder();
            i2.append("TYPE_GOAWAY length < 8: ");
            i2.append(i);
            throw new IOException(i2.toString());
        } else if (i3 == 0) {
            i3 = this.source.readInt();
            int readInt = this.source.readInt();
            i -= 8;
            i2 = ErrorCode.Companion.fromHttp2(readInt);
            if (i2 != 0) {
                ByteString byteString = ByteString.EMPTY;
                if (i > 0) {
                    byteString = this.source.readByteString((long) i);
                }
                handler.goAway(i3, i2, byteString);
                return;
            }
            i = new StringBuilder();
            i.append("TYPE_GOAWAY unexpected error code: ");
            i.append(readInt);
            throw new IOException(i.toString());
        } else {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
    }

    private final void readWindowUpdate(Handler handler, int i, int i2, int i3) throws IOException {
        if (i == 4) {
            i = Util.and(this.source.readInt(), 2147483647L);
            if (i != 0) {
                handler.windowUpdate(i3, i);
                return;
            }
            throw new IOException("windowSizeIncrement was 0");
        }
        i2 = new StringBuilder();
        i2.append("TYPE_WINDOW_UPDATE length !=4: ");
        i2.append(i);
        throw new IOException(i2.toString());
    }

    public void close() throws IOException {
        this.source.close();
    }

    static {
        Logger logger = Logger.getLogger(Http2.class.getName());
        Intrinsics.checkExpressionValueIsNotNull(logger, "Logger.getLogger(Http2::class.java.name)");
        logger = logger;
    }
}
