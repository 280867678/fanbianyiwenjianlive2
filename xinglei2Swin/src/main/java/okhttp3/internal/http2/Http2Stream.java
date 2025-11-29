package okhttp3.internal.http2;

import com.slzhibo.library.utils.LogConstants;
import java.io.EOFException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin._Assertions;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.internal.Util;
import okio.AsyncTimeout;
import okio.Buffer;
import okio.BufferedSource;
import okio.Sink;
import okio.Source;
import okio.Timeout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 _2\u00020\u0001:\u0004_`abB1\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u000e\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020#J\r\u0010C\u001a\u00020AH\u0000¢\u0006\u0002\bDJ\r\u0010E\u001a\u00020AH\u0000¢\u0006\u0002\bFJ\u0018\u0010G\u001a\u00020A2\u0006\u0010H\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u001a\u0010I\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u000e\u0010J\u001a\u00020A2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010K\u001a\u00020A2\u0006\u0010L\u001a\u00020\nJ\u0006\u0010M\u001a\u00020NJ\u0006\u0010O\u001a\u00020PJ\u0006\u0010,\u001a\u00020QJ\u0016\u0010R\u001a\u00020A2\u0006\u00104\u001a\u00020S2\u0006\u0010T\u001a\u00020\u0003J\u0016\u0010U\u001a\u00020A2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010V\u001a\u00020A2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010W\u001a\u00020\nJ\u0006\u0010L\u001a\u00020\nJ\r\u0010X\u001a\u00020AH\u0000¢\u0006\u0002\bYJ$\u0010Z\u001a\u00020A2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020]0\\2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010^\u001a\u00020\u0007J\u0006\u0010>\u001a\u00020QR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000f8@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u001cX\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b!\u0010 R$\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020#@@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010)\u001a\u00020#2\u0006\u0010\"\u001a\u00020#@@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R\u0018\u0010,\u001a\u00060-R\u00020\u0000X\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0018\u00100\u001a\u000601R\u00020\u0000X\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0018\u00104\u001a\u000605R\u00020\u0000X\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R$\u00108\u001a\u00020#2\u0006\u0010\"\u001a\u00020#@@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010&\"\u0004\b:\u0010(R$\u0010;\u001a\u00020#2\u0006\u0010\"\u001a\u00020#@@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010&\"\u0004\b=\u0010(R\u0018\u0010>\u001a\u00060-R\u00020\u0000X\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010/¨\u0006c"}, d2 = {"Lokhttp3/internal/http2/Http2Stream;", "", "id", "", "connection", "Lokhttp3/internal/http2/Http2Connection;", "outFinished", "", "inFinished", "headers", "Lokhttp3/Headers;", "(ILokhttp3/internal/http2/Http2Connection;ZZLokhttp3/Headers;)V", "getConnection", "()Lokhttp3/internal/http2/Http2Connection;", "errorCode", "Lokhttp3/internal/http2/ErrorCode;", "getErrorCode$okhttp", "()Lokhttp3/internal/http2/ErrorCode;", "setErrorCode$okhttp", "(Lokhttp3/internal/http2/ErrorCode;)V", "errorException", "Ljava/io/IOException;", "getErrorException$okhttp", "()Ljava/io/IOException;", "setErrorException$okhttp", "(Ljava/io/IOException;)V", "hasResponseHeaders", "headersQueue", "Ljava/util/ArrayDeque;", "getId", "()I", "isLocallyInitiated", "()Z", "isOpen", "<set-?>", "", "readBytesAcknowledged", "getReadBytesAcknowledged", "()J", "setReadBytesAcknowledged$okhttp", "(J)V", "readBytesTotal", "getReadBytesTotal", "setReadBytesTotal$okhttp", "readTimeout", "Lokhttp3/internal/http2/Http2Stream$StreamTimeout;", "getReadTimeout$okhttp", "()Lokhttp3/internal/http2/Http2Stream$StreamTimeout;", "sink", "Lokhttp3/internal/http2/Http2Stream$FramingSink;", "getSink$okhttp", "()Lokhttp3/internal/http2/Http2Stream$FramingSink;", "source", "Lokhttp3/internal/http2/Http2Stream$FramingSource;", "getSource$okhttp", "()Lokhttp3/internal/http2/Http2Stream$FramingSource;", "writeBytesMaximum", "getWriteBytesMaximum", "setWriteBytesMaximum$okhttp", "writeBytesTotal", "getWriteBytesTotal", "setWriteBytesTotal$okhttp", "writeTimeout", "getWriteTimeout$okhttp", "addBytesToWriteWindow", "", "delta", "cancelStreamIfNecessary", "cancelStreamIfNecessary$okhttp", "checkOutNotClosed", "checkOutNotClosed$okhttp", "close", "rstStatusCode", "closeInternal", "closeLater", "enqueueTrailers", "trailers", "getSink", "Lokio/Sink;", "getSource", "Lokio/Source;", "Lokio/Timeout;", "receiveData", "Lokio/BufferedSource;", "length", "receiveHeaders", "receiveRstStream", "takeHeaders", "waitForIo", "waitForIo$okhttp", "writeHeaders", "responseHeaders", "", "Lokhttp3/internal/http2/Header;", "flushHeaders", "Companion", "FramingSink", "FramingSource", "StreamTimeout", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class Http2Stream {
    public static final Companion Companion = new Companion();
    public static final long EMIT_BUFFER_SIZE = 16384;
    @NotNull
    private final Http2Connection connection;
    @Nullable
    private ErrorCode errorCode;
    @Nullable
    private IOException errorException;
    private boolean hasResponseHeaders;
    private final ArrayDeque<Headers> headersQueue = new ArrayDeque();
    private final int id;
    private long readBytesAcknowledged;
    private long readBytesTotal;
    @NotNull
    private final StreamTimeout readTimeout;
    @NotNull
    private final FramingSink sink;
    @NotNull
    private final FramingSource source;
    private long writeBytesMaximum = ((long) this.connection.getPeerSettings().getInitialWindowSize());
    private long writeBytesTotal;
    @NotNull
    private final StreamTimeout writeTimeout;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/http2/Http2Stream$Companion;", "", "()V", "EMIT_BUFFER_SIZE", "", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0003H\u0002J\b\u0010\u0018\u001a\u00020\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016R\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lokhttp3/internal/http2/Http2Stream$FramingSink;", "Lokio/Sink;", "finished", "", "(Lokhttp3/internal/http2/Http2Stream;Z)V", "closed", "getClosed", "()Z", "setClosed", "(Z)V", "getFinished", "setFinished", "sendBuffer", "Lokio/Buffer;", "trailers", "Lokhttp3/Headers;", "getTrailers", "()Lokhttp3/Headers;", "setTrailers", "(Lokhttp3/Headers;)V", "close", "", "emitFrame", "outFinishedOnLastFrame", "flush", "timeout", "Lokio/Timeout;", "write", "source", "byteCount", "", "okhttp"}, k = 1, mv = {1, 1, 15})
    public final class FramingSink implements Sink {
        private boolean closed;
        private boolean finished;
        private final Buffer sendBuffer;
        @Nullable
        private Headers trailers;

        public FramingSink(boolean z) {
            this.finished = z;
            this.sendBuffer = new Buffer();
        }

        public /* synthetic */ FramingSink(Http2Stream http2Stream, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                z = false;
            }
            this(z);
        }

        public final boolean getFinished() {
            return this.finished;
        }

        public final void setFinished(boolean z) {
            this.finished = z;
        }

        @Nullable
        public final Headers getTrailers() {
            return this.trailers;
        }

        public final void setTrailers(@Nullable Headers headers) {
            this.trailers = headers;
        }

        public final boolean getClosed() {
            return this.closed;
        }

        public final void setClosed(boolean z) {
            this.closed = z;
        }

        public void write(@NotNull Buffer buffer, long j) throws IOException {
            Intrinsics.checkParameterIsNotNull(buffer, LogConstants.ENTER_SOURCE);
            int holdsLock = Thread.holdsLock(Http2Stream.this) ^ 1;
            if (_Assertions.ENABLED) {
                if (holdsLock == 0) {
                    throw new AssertionError("Assertion failed");
                }
            }
            this.sendBuffer.write(buffer, j);
            while (this.sendBuffer.size() >= 16384) {
                emitFrame(null);
            }
        }

        private final void emitFrame(boolean z) throws IOException {
            synchronized (Http2Stream.this) {
                Http2Stream.this.getWriteTimeout$okhttp().enter();
                while (Http2Stream.this.getWriteBytesTotal() >= Http2Stream.this.getWriteBytesMaximum() && !this.finished && !this.closed && Http2Stream.this.getErrorCode$okhttp() == null) {
                    try {
                        Http2Stream.this.waitForIo$okhttp();
                    } finally {
                        Http2Stream.this.getWriteTimeout$okhttp().exitAndThrowIfTimedOut();
                    }
                }
                Http2Stream.this.checkOutNotClosed$okhttp();
                long min = Math.min(Http2Stream.this.getWriteBytesMaximum() - Http2Stream.this.getWriteBytesTotal(), this.sendBuffer.size());
                Http2Stream http2Stream = Http2Stream.this;
                http2Stream.setWriteBytesTotal$okhttp(http2Stream.getWriteBytesTotal() + min);
                boolean z2 = z && min == this.sendBuffer.size() && !Http2Stream.this.getErrorCode$okhttp();
                z = Unit.INSTANCE;
            }
            Http2Stream.this.getWriteTimeout$okhttp().enter();
            try {
                Http2Stream.this.getConnection().writeData(Http2Stream.this.getId(), z2, this.sendBuffer, min);
            } finally {
                Http2Stream.this.getWriteTimeout$okhttp().exitAndThrowIfTimedOut();
            }
        }

        public void flush() throws IOException {
            int holdsLock = Thread.holdsLock(Http2Stream.this) ^ 1;
            if (_Assertions.ENABLED) {
                if (holdsLock == 0) {
                    throw new AssertionError("Assertion failed");
                }
            }
            synchronized (Http2Stream.this) {
                Http2Stream.this.checkOutNotClosed$okhttp();
                Unit unit = Unit.INSTANCE;
            }
            while (this.sendBuffer.size() > 0) {
                emitFrame(false);
                Http2Stream.this.getConnection().flush();
            }
        }

        @NotNull
        public Timeout timeout() {
            return Http2Stream.this.getWriteTimeout$okhttp();
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void close() throws java.io.IOException {
            /*
            r8 = this;
            r0 = okhttp3.internal.http2.Http2Stream.this;
            r0 = java.lang.Thread.holdsLock(r0);
            r1 = 1;
            r0 = r0 ^ r1;
            r2 = kotlin._Assertions.ENABLED;
            if (r2 == 0) goto L_0x0017;
        L_0x000c:
            if (r0 == 0) goto L_0x000f;
        L_0x000e:
            goto L_0x0017;
        L_0x000f:
            r0 = new java.lang.AssertionError;
            r1 = "Assertion failed";
            r0.<init>(r1);
            throw r0;
        L_0x0017:
            r0 = okhttp3.internal.http2.Http2Stream.this;
            monitor-enter(r0);
            r2 = r8.closed;	 Catch:{ all -> 0x00b9 }
            if (r2 == 0) goto L_0x0020;
        L_0x001e:
            monitor-exit(r0);
            return;
        L_0x0020:
            r2 = okhttp3.internal.http2.Http2Stream.this;	 Catch:{ all -> 0x00b9 }
            r2 = r2.getErrorCode$okhttp();	 Catch:{ all -> 0x00b9 }
            r3 = 0;
            if (r2 != 0) goto L_0x002b;
        L_0x0029:
            r2 = 1;
            goto L_0x002c;
        L_0x002b:
            r2 = 0;
        L_0x002c:
            r4 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00b9 }
            monitor-exit(r0);
            r0 = okhttp3.internal.http2.Http2Stream.this;
            r0 = r0.getSink$okhttp();
            r0 = r0.finished;
            if (r0 != 0) goto L_0x009f;
        L_0x0039:
            r0 = r8.sendBuffer;
            r4 = r0.size();
            r6 = 0;
            r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1));
            if (r0 <= 0) goto L_0x0047;
        L_0x0045:
            r0 = 1;
            goto L_0x0048;
        L_0x0047:
            r0 = 0;
        L_0x0048:
            r4 = r8.trailers;
            if (r4 == 0) goto L_0x004e;
        L_0x004c:
            r4 = 1;
            goto L_0x004f;
        L_0x004e:
            r4 = 0;
        L_0x004f:
            if (r4 == 0) goto L_0x007a;
        L_0x0051:
            r0 = r8.sendBuffer;
            r4 = r0.size();
            r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1));
            if (r0 <= 0) goto L_0x005f;
        L_0x005b:
            r8.emitFrame(r3);
            goto L_0x0051;
        L_0x005f:
            r0 = okhttp3.internal.http2.Http2Stream.this;
            r0 = r0.getConnection();
            r3 = okhttp3.internal.http2.Http2Stream.this;
            r3 = r3.getId();
            r4 = r8.trailers;
            if (r4 != 0) goto L_0x0072;
        L_0x006f:
            kotlin.jvm.internal.Intrinsics.throwNpe();
        L_0x0072:
            r4 = okhttp3.internal.Util.toHeaderList(r4);
            r0.writeHeaders$okhttp(r3, r2, r4);
            goto L_0x009f;
        L_0x007a:
            if (r0 == 0) goto L_0x008a;
        L_0x007c:
            r0 = r8.sendBuffer;
            r2 = r0.size();
            r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1));
            if (r0 <= 0) goto L_0x009f;
        L_0x0086:
            r8.emitFrame(r1);
            goto L_0x007c;
        L_0x008a:
            if (r2 == 0) goto L_0x009f;
        L_0x008c:
            r0 = okhttp3.internal.http2.Http2Stream.this;
            r2 = r0.getConnection();
            r0 = okhttp3.internal.http2.Http2Stream.this;
            r3 = r0.getId();
            r4 = 1;
            r5 = 0;
            r6 = 0;
            r2.writeData(r3, r4, r5, r6);
        L_0x009f:
            r0 = okhttp3.internal.http2.Http2Stream.this;
            monitor-enter(r0);
            r8.closed = r1;	 Catch:{ all -> 0x00b6 }
            r1 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00b6 }
            monitor-exit(r0);
            r0 = okhttp3.internal.http2.Http2Stream.this;
            r0 = r0.getConnection();
            r0.flush();
            r0 = okhttp3.internal.http2.Http2Stream.this;
            r0.cancelStreamIfNecessary$okhttp();
            return;
        L_0x00b6:
            r1 = move-exception;
            monitor-exit(r0);
            throw r1;
        L_0x00b9:
            r1 = move-exception;
            monitor-exit(r0);
            goto L_0x00bd;
        L_0x00bc:
            throw r1;
        L_0x00bd:
            goto L_0x00bc;
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.FramingSink.close():void");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0018\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u0003H\u0016J\u001d\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\"J\b\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0003H\u0002R\u001a\u0010\u0007\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Lokhttp3/internal/http2/Http2Stream$FramingSource;", "Lokio/Source;", "maxByteCount", "", "finished", "", "(Lokhttp3/internal/http2/Http2Stream;JZ)V", "closed", "getClosed$okhttp", "()Z", "setClosed$okhttp", "(Z)V", "getFinished$okhttp", "setFinished$okhttp", "readBuffer", "Lokio/Buffer;", "getReadBuffer", "()Lokio/Buffer;", "receiveBuffer", "getReceiveBuffer", "trailers", "Lokhttp3/Headers;", "getTrailers", "()Lokhttp3/Headers;", "setTrailers", "(Lokhttp3/Headers;)V", "close", "", "read", "sink", "byteCount", "receive", "source", "Lokio/BufferedSource;", "receive$okhttp", "timeout", "Lokio/Timeout;", "updateConnectionFlowControl", "okhttp"}, k = 1, mv = {1, 1, 15})
    public final class FramingSource implements Source {
        private boolean closed;
        private boolean finished;
        private final long maxByteCount;
        @NotNull
        private final Buffer readBuffer = new Buffer();
        @NotNull
        private final Buffer receiveBuffer = new Buffer();
        @Nullable
        private Headers trailers;

        public FramingSource(long j, boolean z) {
            this.maxByteCount = j;
            this.finished = z;
        }

        public final boolean getFinished$okhttp() {
            return this.finished;
        }

        public final void setFinished$okhttp(boolean z) {
            this.finished = z;
        }

        @NotNull
        public final Buffer getReceiveBuffer() {
            return this.receiveBuffer;
        }

        @NotNull
        public final Buffer getReadBuffer() {
            return this.readBuffer;
        }

        @Nullable
        public final Headers getTrailers() {
            return this.trailers;
        }

        public final void setTrailers(@Nullable Headers headers) {
            this.trailers = headers;
        }

        public final boolean getClosed$okhttp() {
            return this.closed;
        }

        public final void setClosed$okhttp(boolean z) {
            this.closed = z;
        }

        public long read(@NotNull Buffer buffer, long j) throws IOException {
            FramingSource framingSource = this;
            Object obj = buffer;
            long j2 = j;
            String str = "sink";
            Intrinsics.checkParameterIsNotNull(obj, str);
            if ((j2 >= 0 ? 1 : null) != null) {
                IOException iOException;
                long readTimeout$okhttp;
                Object obj2;
                loop0:
                while (true) {
                    iOException = null;
                    synchronized (Http2Stream.this) {
                        readTimeout$okhttp = Http2Stream.this.getReadTimeout$okhttp();
                        readTimeout$okhttp.enter();
                        try {
                            if (Http2Stream.this.getErrorCode$okhttp() != null) {
                                iOException = Http2Stream.this.getErrorException$okhttp();
                                if (iOException == null) {
                                    ErrorCode errorCode$okhttp = Http2Stream.this.getErrorCode$okhttp();
                                    if (errorCode$okhttp == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    iOException = new StreamResetException(errorCode$okhttp);
                                }
                            }
                            readTimeout$okhttp = framingSource.closed;
                            if (readTimeout$okhttp != false) {
                                throw new IOException("stream closed");
                            }
                            Unit unit;
                            obj2 = -1;
                            if (framingSource.readBuffer.size() > 0) {
                                readTimeout$okhttp = framingSource.readBuffer.read(obj, Math.min(j2, framingSource.readBuffer.size()));
                                Http2Stream http2Stream = Http2Stream.this;
                                http2Stream.setReadBytesTotal$okhttp(http2Stream.getReadBytesTotal() + readTimeout$okhttp);
                                long readBytesTotal = Http2Stream.this.getReadBytesTotal() - Http2Stream.this.getReadBytesAcknowledged();
                                if (iOException == null && readBytesTotal >= ((long) (Http2Stream.this.getConnection().getOkHttpSettings().getInitialWindowSize() / 2))) {
                                    Http2Stream.this.getConnection().writeWindowUpdateLater$okhttp(Http2Stream.this.getId(), readBytesTotal);
                                    Http2Stream.this.setReadBytesAcknowledged$okhttp(Http2Stream.this.getReadBytesTotal());
                                }
                            } else if (framingSource.finished || iOException != null) {
                                readTimeout$okhttp = -1;
                            } else {
                                Http2Stream.this.waitForIo$okhttp();
                                readTimeout$okhttp = -1;
                                str = true;
                                unit = Unit.INSTANCE;
                            }
                            str = null;
                            unit = Unit.INSTANCE;
                        } finally {
                            j2 = Http2Stream.this.getReadTimeout$okhttp();
                            j2.exitAndThrowIfTimedOut();
                        }
                    }
                    if (str == null) {
                        break loop0;
                    }
                }
                if (readTimeout$okhttp != obj2) {
                    updateConnectionFlowControl(readTimeout$okhttp);
                    return readTimeout$okhttp;
                } else if (iOException == null) {
                    return obj2;
                } else {
                    if (iOException == null) {
                        Intrinsics.throwNpe();
                    }
                    throw iOException;
                }
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("byteCount < 0: ");
            stringBuilder.append(j2);
            throw new IllegalArgumentException(stringBuilder.toString().toString());
        }

        private final void updateConnectionFlowControl(long j) {
            int holdsLock = Thread.holdsLock(Http2Stream.this) ^ 1;
            if (_Assertions.ENABLED) {
                if (holdsLock == 0) {
                    throw new AssertionError("Assertion failed");
                }
            }
            Http2Stream.this.getConnection().updateConnectionFlowControl$okhttp(j);
        }

        public final void receive$okhttp(@NotNull BufferedSource bufferedSource, long j) throws IOException {
            Intrinsics.checkParameterIsNotNull(bufferedSource, LogConstants.ENTER_SOURCE);
            int holdsLock = Thread.holdsLock(Http2Stream.this) ^ 1;
            if (_Assertions.ENABLED) {
                if (holdsLock == 0) {
                    throw new AssertionError("Assertion failed");
                }
            }
            while (j > 0) {
                synchronized (Http2Stream.this) {
                    boolean z = this.finished;
                    Object obj = null;
                    Object obj2 = this.readBuffer.size() + j > this.maxByteCount ? 1 : null;
                    Unit unit = Unit.INSTANCE;
                }
                if (obj2 != null) {
                    bufferedSource.skip(j);
                    Http2Stream.this.closeLater(ErrorCode.FLOW_CONTROL_ERROR);
                    return;
                } else if (z) {
                    bufferedSource.skip(j);
                    return;
                } else {
                    long read = bufferedSource.read(this.receiveBuffer, j);
                    if (read != -1) {
                        j -= read;
                        synchronized (Http2Stream.this) {
                            if (this.closed) {
                                read = this.receiveBuffer.size();
                                this.receiveBuffer.clear();
                            } else {
                                if (this.readBuffer.size() == 0) {
                                    obj = 1;
                                }
                                this.readBuffer.writeAll(this.receiveBuffer);
                                if (obj != null) {
                                    Http2Stream http2Stream = Http2Stream.this;
                                    if (http2Stream != null) {
                                        http2Stream.notifyAll();
                                    } else {
                                        throw new TypeCastException("null cannot be cast to non-null type java.lang.Object");
                                    }
                                }
                                read = 0;
                            }
                            unit = Unit.INSTANCE;
                        }
                        if (read > 0) {
                            updateConnectionFlowControl(read);
                        }
                    } else {
                        throw new EOFException();
                    }
                }
            }
        }

        @NotNull
        public Timeout timeout() {
            return Http2Stream.this.getReadTimeout$okhttp();
        }

        public void close() throws IOException {
            synchronized (Http2Stream.this) {
                this.closed = true;
                long size = this.readBuffer.size();
                this.readBuffer.clear();
                Http2Stream http2Stream = Http2Stream.this;
                if (http2Stream != null) {
                    http2Stream.notifyAll();
                    Unit unit = Unit.INSTANCE;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.Object");
                }
            }
            if (size > 0) {
                updateConnectionFlowControl(size);
            }
            Http2Stream.this.cancelStreamIfNecessary$okhttp();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\b\u0010\b\u001a\u00020\u0004H\u0014¨\u0006\t"}, d2 = {"Lokhttp3/internal/http2/Http2Stream$StreamTimeout;", "Lokio/AsyncTimeout;", "(Lokhttp3/internal/http2/Http2Stream;)V", "exitAndThrowIfTimedOut", "", "newTimeoutException", "Ljava/io/IOException;", "cause", "timedOut", "okhttp"}, k = 1, mv = {1, 1, 15})
    public final class StreamTimeout extends AsyncTimeout {
        protected void timedOut() {
            Http2Stream.this.closeLater(ErrorCode.CANCEL);
        }

        @NotNull
        protected IOException newTimeoutException(@Nullable IOException iOException) {
            IOException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        public final void exitAndThrowIfTimedOut() throws IOException {
            if (exit()) {
                throw newTimeoutException(null);
            }
        }
    }

    public Http2Stream(int i, @NotNull Http2Connection http2Connection, boolean z, boolean z2, @Nullable Headers headers) {
        Intrinsics.checkParameterIsNotNull(http2Connection, "connection");
        this.id = i;
        this.connection = http2Connection;
        this.source = new FramingSource((long) this.connection.getOkHttpSettings().getInitialWindowSize(), z2);
        this.sink = new FramingSink(z);
        this.readTimeout = new StreamTimeout();
        this.writeTimeout = new StreamTimeout();
        if (headers != null) {
            if ((isLocallyInitiated() ^ 1) != 0) {
                this.headersQueue.add(headers);
                return;
            }
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
        } else if (isLocallyInitiated() == 0) {
            throw new IllegalStateException("remotely-initiated streams should have headers".toString());
        }
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final Http2Connection getConnection() {
        return this.connection;
    }

    public final long getReadBytesTotal() {
        return this.readBytesTotal;
    }

    public final void setReadBytesTotal$okhttp(long j) {
        this.readBytesTotal = j;
    }

    public final long getReadBytesAcknowledged() {
        return this.readBytesAcknowledged;
    }

    public final void setReadBytesAcknowledged$okhttp(long j) {
        this.readBytesAcknowledged = j;
    }

    public final long getWriteBytesTotal() {
        return this.writeBytesTotal;
    }

    public final void setWriteBytesTotal$okhttp(long j) {
        this.writeBytesTotal = j;
    }

    public final long getWriteBytesMaximum() {
        return this.writeBytesMaximum;
    }

    public final void setWriteBytesMaximum$okhttp(long j) {
        this.writeBytesMaximum = j;
    }

    @NotNull
    public final FramingSource getSource$okhttp() {
        return this.source;
    }

    @NotNull
    public final FramingSink getSink$okhttp() {
        return this.sink;
    }

    @NotNull
    public final StreamTimeout getReadTimeout$okhttp() {
        return this.readTimeout;
    }

    @NotNull
    public final StreamTimeout getWriteTimeout$okhttp() {
        return this.writeTimeout;
    }

    @Nullable
    public final synchronized ErrorCode getErrorCode$okhttp() {
        return this.errorCode;
    }

    public final void setErrorCode$okhttp(@Nullable ErrorCode errorCode) {
        this.errorCode = errorCode;
    }

    @Nullable
    public final IOException getErrorException$okhttp() {
        return this.errorException;
    }

    public final void setErrorException$okhttp(@Nullable IOException iOException) {
        this.errorException = iOException;
    }

    public final synchronized boolean isOpen() {
        if (this.errorCode != null) {
            return false;
        }
        if ((this.source.getFinished$okhttp() || this.source.getClosed$okhttp()) && ((this.sink.getFinished() || this.sink.getClosed()) && this.hasResponseHeaders)) {
            return false;
        }
        return true;
    }

    public final boolean isLocallyInitiated() {
        if (this.connection.getClient$okhttp() == ((this.id & 1) == 1)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final synchronized Headers takeHeaders() throws IOException {
        Object removeFirst;
        this.readTimeout.enter();
        while (this.headersQueue.isEmpty() && this.errorCode == null) {
            try {
                waitForIo$okhttp();
            } finally {
                this.readTimeout.exitAndThrowIfTimedOut();
            }
        }
        if ((this.headersQueue.isEmpty() ^ 1) != 0) {
            removeFirst = this.headersQueue.removeFirst();
            Intrinsics.checkExpressionValueIsNotNull(removeFirst, "headersQueue.removeFirst()");
        } else {
            IOException iOException = this.errorException;
            if (iOException == null) {
                ErrorCode errorCode = this.errorCode;
                if (errorCode == null) {
                    Intrinsics.throwNpe();
                }
                iOException = new StreamResetException(errorCode);
            }
            throw iOException;
        }
        return (Headers) removeFirst;
    }

    @NotNull
    public final synchronized Headers trailers() throws IOException {
        Headers trailers;
        if (this.errorCode != null) {
            IOException iOException = this.errorException;
            if (iOException == null) {
                ErrorCode errorCode = this.errorCode;
                if (errorCode == null) {
                    Intrinsics.throwNpe();
                }
                iOException = new StreamResetException(errorCode);
            }
            throw iOException;
        }
        Object obj = (this.source.getFinished$okhttp() && this.source.getReceiveBuffer().exhausted() && this.source.getReadBuffer().exhausted()) ? 1 : null;
        if (obj != null) {
            trailers = this.source.getTrailers();
            if (trailers == null) {
                trailers = Util.EMPTY_HEADERS;
            }
        } else {
            throw new IllegalStateException("too early; can't read the trailers yet".toString());
        }
        return trailers;
    }

    public final void writeHeaders(@NotNull List<Header> list, boolean z, boolean z2) throws IOException {
        Intrinsics.checkParameterIsNotNull(list, "responseHeaders");
        int holdsLock = Thread.holdsLock(this) ^ 1;
        if (_Assertions.ENABLED) {
            if (holdsLock == 0) {
                throw new AssertionError("Assertion failed");
            }
        }
        synchronized (this) {
            this.hasResponseHeaders = true;
            if (z) {
                this.sink.setFinished(true);
            }
            Unit unit = Unit.INSTANCE;
        }
        if (!z2) {
            boolean z3;
            synchronized (this.connection) {
                z3 = this.connection.getWriteBytesTotal() >= this.connection.getWriteBytesMaximum();
                Unit unit2 = Unit.INSTANCE;
            }
            z2 = z3;
        }
        this.connection.writeHeaders$okhttp(this.id, z, list);
        if (z2) {
            this.connection.flush();
        }
    }

    public final void enqueueTrailers(@NotNull Headers headers) {
        Intrinsics.checkParameterIsNotNull(headers, "trailers");
        synchronized (this) {
            int i = 1;
            if ((this.sink.getFinished() ^ 1) != 0) {
                if (headers.size() == 0) {
                    i = 0;
                }
                if (i != 0) {
                    this.sink.setTrailers(headers);
                    headers = Unit.INSTANCE;
                } else {
                    throw new IllegalArgumentException("trailers.size() == 0".toString());
                }
            }
            throw new IllegalStateException("already finished".toString());
        }
    }

    @NotNull
    public final Timeout readTimeout() {
        return this.readTimeout;
    }

    @NotNull
    public final Timeout writeTimeout() {
        return this.writeTimeout;
    }

    @NotNull
    public final Source getSource() {
        return this.source;
    }

    @NotNull
    public final Sink getSink() {
        synchronized (this) {
            Object obj;
            if (!this.hasResponseHeaders) {
                if (!isLocallyInitiated()) {
                    obj = null;
                    if (obj == null) {
                        Unit unit = Unit.INSTANCE;
                    } else {
                        throw new IllegalStateException("reply before requesting the sink".toString());
                    }
                }
            }
            obj = 1;
            if (obj == null) {
                throw new IllegalStateException("reply before requesting the sink".toString());
            }
            Unit unit2 = Unit.INSTANCE;
        }
        return this.sink;
    }

    public final void close(@NotNull ErrorCode errorCode, @Nullable IOException iOException) throws IOException {
        Intrinsics.checkParameterIsNotNull(errorCode, "rstStatusCode");
        if (closeInternal(errorCode, iOException) != null) {
            this.connection.writeSynReset$okhttp(this.id, errorCode);
        }
    }

    public final void closeLater(@NotNull ErrorCode errorCode) {
        Intrinsics.checkParameterIsNotNull(errorCode, "errorCode");
        if (closeInternal(errorCode, null)) {
            this.connection.writeSynResetLater$okhttp(this.id, errorCode);
        }
    }

    private final boolean closeInternal(ErrorCode errorCode, IOException iOException) {
        int holdsLock = Thread.holdsLock(this) ^ 1;
        if (_Assertions.ENABLED) {
            if (holdsLock == 0) {
                throw new AssertionError("Assertion failed");
            }
        }
        synchronized (this) {
            if (this.errorCode != null) {
                return false;
            } else if (this.source.getFinished$okhttp() && this.sink.getFinished()) {
                return false;
            } else {
                this.errorCode = errorCode;
                this.errorException = iOException;
                notifyAll();
                errorCode = Unit.INSTANCE;
                this.connection.removeStream$okhttp(this.id);
                return true;
            }
        }
    }

    public final void receiveData(@NotNull BufferedSource bufferedSource, int i) throws IOException {
        Intrinsics.checkParameterIsNotNull(bufferedSource, LogConstants.ENTER_SOURCE);
        int holdsLock = Thread.holdsLock(this) ^ 1;
        if (_Assertions.ENABLED) {
            if (holdsLock == 0) {
                throw new AssertionError("Assertion failed");
            }
        }
        this.source.receive$okhttp(bufferedSource, (long) i);
    }

    public final void receiveHeaders(@NotNull Headers headers, boolean z) {
        Intrinsics.checkParameterIsNotNull(headers, "headers");
        int holdsLock = Thread.holdsLock(this) ^ 1;
        if (_Assertions.ENABLED) {
            if (holdsLock == 0) {
                throw new AssertionError("Assertion failed");
            }
        }
        synchronized (this) {
            if (this.hasResponseHeaders) {
                if (z) {
                    this.source.setTrailers(headers);
                    if (z) {
                        this.source.setFinished$okhttp(true);
                    }
                    headers = isOpen();
                    notifyAll();
                    z = Unit.INSTANCE;
                }
            }
            this.hasResponseHeaders = true;
            this.headersQueue.add(headers);
            if (z) {
                this.source.setFinished$okhttp(true);
            }
            headers = isOpen();
            notifyAll();
            z = Unit.INSTANCE;
        }
        if (headers == null) {
            this.connection.removeStream$okhttp(this.id);
        }
    }

    public final synchronized void receiveRstStream(@NotNull ErrorCode errorCode) {
        Intrinsics.checkParameterIsNotNull(errorCode, "errorCode");
        if (this.errorCode == null) {
            this.errorCode = errorCode;
            notifyAll();
        }
    }

    public final void cancelStreamIfNecessary$okhttp() throws IOException {
        boolean isOpen;
        int i = 1;
        int holdsLock = Thread.holdsLock(this) ^ 1;
        if (_Assertions.ENABLED) {
            if (holdsLock == 0) {
                throw new AssertionError("Assertion failed");
            }
        }
        synchronized (this) {
            Unit unit;
            if (!this.source.getFinished$okhttp() && this.source.getClosed$okhttp()) {
                if (!this.sink.getFinished()) {
                    if (this.sink.getClosed()) {
                    }
                }
                isOpen = isOpen();
                unit = Unit.INSTANCE;
            }
            i = 0;
            isOpen = isOpen();
            unit = Unit.INSTANCE;
        }
        if (i != 0) {
            close(ErrorCode.CANCEL, null);
        } else if (!isOpen) {
            this.connection.removeStream$okhttp(this.id);
        }
    }

    public final void addBytesToWriteWindow(long j) {
        this.writeBytesMaximum += j;
        if (j > 0) {
            notifyAll();
        }
    }

    public final void checkOutNotClosed$okhttp() throws IOException {
        if (this.sink.getClosed()) {
            throw new IOException("stream closed");
        } else if (this.sink.getFinished()) {
            throw new IOException("stream finished");
        } else {
            ErrorCode errorCode = this.errorCode;
            if (errorCode != null) {
                IOException iOException = this.errorException;
                if (iOException == null) {
                    if (errorCode == null) {
                        Intrinsics.throwNpe();
                    }
                    iOException = new StreamResetException(errorCode);
                }
                throw iOException;
            }
        }
    }

    public final void waitForIo$okhttp() throws java.io.InterruptedIOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r1.wait();	 Catch:{ InterruptedException -> 0x0004 }
        return;
    L_0x0004:
        r0 = java.lang.Thread.currentThread();
        r0.interrupt();
        r0 = new java.io.InterruptedIOException;
        r0.<init>();
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.waitForIo$okhttp():void");
    }
}
