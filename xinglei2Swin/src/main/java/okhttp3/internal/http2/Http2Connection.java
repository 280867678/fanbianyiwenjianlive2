package okhttp3.internal.http2;

import com.alipay.sdk.cons.c;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.slzhibo.library.utils.LogConstants;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Http2Reader.Handler;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 \u00012\u00020\u0001:\b\u0001\u0001\u0001\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010H\u001a\u00020IJ\b\u0010J\u001a\u00020IH\u0016J'\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020L2\b\u0010N\u001a\u0004\u0018\u00010OH\u0000¢\u0006\u0002\bPJ\u0012\u0010Q\u001a\u00020I2\b\u0010R\u001a\u0004\u0018\u00010OH\u0002J\u0006\u0010S\u001a\u00020IJ\u0010\u0010T\u001a\u0004\u0018\u00010;2\u0006\u0010U\u001a\u00020\u0010J\u0006\u0010V\u001a\u00020\u0010J&\u0010W\u001a\u00020;2\u0006\u0010X\u001a\u00020\u00102\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020[0Z2\u0006\u0010\\\u001a\u00020\u0006H\u0002J\u001c\u0010W\u001a\u00020;2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020[0Z2\u0006\u0010\\\u001a\u00020\u0006J\u0006\u0010]\u001a\u00020\u0010J-\u0010^\u001a\u00020I2\u0006\u0010_\u001a\u00020\u00102\u0006\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020\u00102\u0006\u0010c\u001a\u00020\u0006H\u0000¢\u0006\u0002\bdJ+\u0010e\u001a\u00020I2\u0006\u0010_\u001a\u00020\u00102\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020[0Z2\u0006\u0010c\u001a\u00020\u0006H\u0000¢\u0006\u0002\bfJ#\u0010g\u001a\u00020I2\u0006\u0010_\u001a\u00020\u00102\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020[0ZH\u0000¢\u0006\u0002\bhJ\u001d\u0010i\u001a\u00020I2\u0006\u0010_\u001a\u00020\u00102\u0006\u0010j\u001a\u00020LH\u0000¢\u0006\u0002\bkJ$\u0010l\u001a\u00020;2\u0006\u0010X\u001a\u00020\u00102\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020[0Z2\u0006\u0010\\\u001a\u00020\u0006J\u0015\u0010m\u001a\u00020\u00062\u0006\u0010_\u001a\u00020\u0010H\u0000¢\u0006\u0002\bnJ\u0017\u0010o\u001a\u0004\u0018\u00010;2\u0006\u0010_\u001a\u00020\u0010H\u0000¢\u0006\u0002\bpJ\u000e\u0010q\u001a\u00020I2\u0006\u0010r\u001a\u00020\"J\u000e\u0010s\u001a\u00020I2\u0006\u0010t\u001a\u00020LJ\u0012\u0010u\u001a\u00020I2\b\b\u0002\u0010v\u001a\u00020\u0006H\u0007J\u0015\u0010w\u001a\u00020I2\u0006\u0010x\u001a\u00020+H\u0000¢\u0006\u0002\byJ(\u0010z\u001a\u00020I2\u0006\u0010_\u001a\u00020\u00102\u0006\u0010{\u001a\u00020\u00062\b\u0010|\u001a\u0004\u0018\u00010}2\u0006\u0010b\u001a\u00020+J,\u0010~\u001a\u00020I2\u0006\u0010_\u001a\u00020\u00102\u0006\u0010{\u001a\u00020\u00062\f\u0010\u001a\b\u0012\u0004\u0012\u00020[0ZH\u0000¢\u0006\u0003\b\u0001J\"\u0010\u0001\u001a\u00020I2\u0007\u0010\u0001\u001a\u00020\u00062\u0007\u0010\u0001\u001a\u00020\u00102\u0007\u0010\u0001\u001a\u00020\u0010J\u0007\u0010\u0001\u001a\u00020IJ\u001f\u0010\u0001\u001a\u00020I2\u0006\u0010_\u001a\u00020\u00102\u0006\u0010t\u001a\u00020LH\u0000¢\u0006\u0003\b\u0001J\u001f\u0010\u0001\u001a\u00020I2\u0006\u0010_\u001a\u00020\u00102\u0006\u0010j\u001a\u00020LH\u0000¢\u0006\u0003\b\u0001J \u0010\u0001\u001a\u00020I2\u0006\u0010_\u001a\u00020\u00102\u0007\u0010\u0001\u001a\u00020+H\u0000¢\u0006\u0003\b\u0001R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0004¢\u0006\u0002\n\u0000R&\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068F@@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\t\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u001bX\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0017\"\u0004\b \u0010\u0019R\u0011\u0010!\u001a\u00020\"¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020\"¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u000e\u0010'\u001a\u00020(X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0004¢\u0006\u0002\n\u0000R\u001e\u0010,\u001a\u00020+2\u0006\u0010\u0011\u001a\u00020+@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u001e\u0010/\u001a\u00020+2\u0006\u0010\u0011\u001a\u00020+@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b0\u0010.R\u0015\u00101\u001a\u000602R\u00020\u0000¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0014\u00105\u001a\u000206X\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R \u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020;0:X\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u001e\u0010>\u001a\u00020+2\u0006\u0010\u0011\u001a\u00020+@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b?\u0010.R\u001e\u0010@\u001a\u00020+2\u0006\u0010\u0011\u001a\u00020+@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\bA\u0010.R\u0011\u0010B\u001a\u00020C¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u000e\u0010F\u001a\u00020GX\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001"}, d2 = {"Lokhttp3/internal/http2/Http2Connection;", "Ljava/io/Closeable;", "builder", "Lokhttp3/internal/http2/Http2Connection$Builder;", "(Lokhttp3/internal/http2/Http2Connection$Builder;)V", "awaitingPong", "", "client", "getClient$okhttp", "()Z", "connectionName", "", "getConnectionName$okhttp", "()Ljava/lang/String;", "currentPushRequests", "", "", "<set-?>", "isShutdown", "setShutdown$okhttp", "(Z)V", "lastGoodStreamId", "getLastGoodStreamId$okhttp", "()I", "setLastGoodStreamId$okhttp", "(I)V", "listener", "Lokhttp3/internal/http2/Http2Connection$Listener;", "getListener$okhttp", "()Lokhttp3/internal/http2/Http2Connection$Listener;", "nextStreamId", "getNextStreamId$okhttp", "setNextStreamId$okhttp", "okHttpSettings", "Lokhttp3/internal/http2/Settings;", "getOkHttpSettings", "()Lokhttp3/internal/http2/Settings;", "peerSettings", "getPeerSettings", "pushExecutor", "Ljava/util/concurrent/ThreadPoolExecutor;", "pushObserver", "Lokhttp3/internal/http2/PushObserver;", "", "readBytesAcknowledged", "getReadBytesAcknowledged", "()J", "readBytesTotal", "getReadBytesTotal", "readerRunnable", "Lokhttp3/internal/http2/Http2Connection$ReaderRunnable;", "getReaderRunnable", "()Lokhttp3/internal/http2/Http2Connection$ReaderRunnable;", "socket", "Ljava/net/Socket;", "getSocket$okhttp", "()Ljava/net/Socket;", "streams", "", "Lokhttp3/internal/http2/Http2Stream;", "getStreams$okhttp", "()Ljava/util/Map;", "writeBytesMaximum", "getWriteBytesMaximum", "writeBytesTotal", "getWriteBytesTotal", "writer", "Lokhttp3/internal/http2/Http2Writer;", "getWriter", "()Lokhttp3/internal/http2/Http2Writer;", "writerExecutor", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "awaitPong", "", "close", "connectionCode", "Lokhttp3/internal/http2/ErrorCode;", "streamCode", "cause", "Ljava/io/IOException;", "close$okhttp", "failConnection", "e", "flush", "getStream", "id", "maxConcurrentStreams", "newStream", "associatedStreamId", "requestHeaders", "", "Lokhttp3/internal/http2/Header;", "out", "openStreamCount", "pushDataLater", "streamId", "source", "Lokio/BufferedSource;", "byteCount", "inFinished", "pushDataLater$okhttp", "pushHeadersLater", "pushHeadersLater$okhttp", "pushRequestLater", "pushRequestLater$okhttp", "pushResetLater", "errorCode", "pushResetLater$okhttp", "pushStream", "pushedStream", "pushedStream$okhttp", "removeStream", "removeStream$okhttp", "setSettings", "settings", "shutdown", "statusCode", "start", "sendConnectionPreface", "updateConnectionFlowControl", "read", "updateConnectionFlowControl$okhttp", "writeData", "outFinished", "buffer", "Lokio/Buffer;", "writeHeaders", "alternating", "writeHeaders$okhttp", "writePing", "reply", "payload1", "payload2", "writePingAndAwaitPong", "writeSynReset", "writeSynReset$okhttp", "writeSynResetLater", "writeSynResetLater$okhttp", "writeWindowUpdateLater", "unacknowledgedBytesRead", "writeWindowUpdateLater$okhttp", "Builder", "Companion", "Listener", "ReaderRunnable", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class Http2Connection implements Closeable {
    public static final Companion Companion = new Companion();
    public static final int OKHTTP_CLIENT_WINDOW_SIZE = 16777216;
    private static final ThreadPoolExecutor listenerExecutor = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("OkHttp Http2Connection", true));
    private boolean awaitingPong;
    private final boolean client;
    @NotNull
    private final String connectionName;
    private final Set<Integer> currentPushRequests;
    private boolean isShutdown;
    private int lastGoodStreamId;
    @NotNull
    private final Listener listener;
    private int nextStreamId;
    @NotNull
    private final Settings okHttpSettings;
    @NotNull
    private final Settings peerSettings;
    private final ThreadPoolExecutor pushExecutor;
    private final PushObserver pushObserver;
    private long readBytesAcknowledged;
    private long readBytesTotal;
    @NotNull
    private final ReaderRunnable readerRunnable;
    @NotNull
    private final Socket socket;
    @NotNull
    private final Map<Integer, Http2Stream> streams = new LinkedHashMap();
    private long writeBytesMaximum;
    private long writeBytesTotal;
    @NotNull
    private final Http2Writer writer;
    private final ScheduledThreadPoolExecutor writerExecutor;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH&¨\u0006\u000b"}, d2 = {"Lokhttp3/internal/http2/Http2Connection$Listener;", "", "()V", "onSettings", "", "connection", "Lokhttp3/internal/http2/Http2Connection;", "onStream", "stream", "Lokhttp3/internal/http2/Http2Stream;", "Companion", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static abstract class Listener {
        public static final Companion Companion = new Companion();
        @NotNull
        @JvmField
        public static final Listener REFUSE_INCOMING_STREAMS = new Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1();

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/http2/Http2Connection$Listener$Companion;", "", "()V", "REFUSE_INCOMING_STREAMS", "Lokhttp3/internal/http2/Http2Connection$Listener;", "okhttp"}, k = 1, mv = {1, 1, 15})
        public static final class Companion {
            private Companion() {
            }
        }

        public void onSettings(@NotNull Http2Connection http2Connection) {
            Intrinsics.checkParameterIsNotNull(http2Connection, "connection");
        }

        public abstract void onStream(@NotNull Http2Stream http2Stream) throws IOException;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u00102\u001a\u000203J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001bJ.\u0010&\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010,\u001a\u00020-2\b\b\u0002\u0010 \u001a\u00020!H\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004R\u001a\u0010\b\u001a\u00020\tX.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020!X.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020'X.¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010,\u001a\u00020-X.¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00064"}, d2 = {"Lokhttp3/internal/http2/Http2Connection$Builder;", "", "client", "", "(Z)V", "getClient$okhttp", "()Z", "setClient$okhttp", "connectionName", "", "getConnectionName$okhttp", "()Ljava/lang/String;", "setConnectionName$okhttp", "(Ljava/lang/String;)V", "listener", "Lokhttp3/internal/http2/Http2Connection$Listener;", "getListener$okhttp", "()Lokhttp3/internal/http2/Http2Connection$Listener;", "setListener$okhttp", "(Lokhttp3/internal/http2/Http2Connection$Listener;)V", "pingIntervalMillis", "", "getPingIntervalMillis$okhttp", "()I", "setPingIntervalMillis$okhttp", "(I)V", "pushObserver", "Lokhttp3/internal/http2/PushObserver;", "getPushObserver$okhttp", "()Lokhttp3/internal/http2/PushObserver;", "setPushObserver$okhttp", "(Lokhttp3/internal/http2/PushObserver;)V", "sink", "Lokio/BufferedSink;", "getSink$okhttp", "()Lokio/BufferedSink;", "setSink$okhttp", "(Lokio/BufferedSink;)V", "socket", "Ljava/net/Socket;", "getSocket$okhttp", "()Ljava/net/Socket;", "setSocket$okhttp", "(Ljava/net/Socket;)V", "source", "Lokio/BufferedSource;", "getSource$okhttp", "()Lokio/BufferedSource;", "setSource$okhttp", "(Lokio/BufferedSource;)V", "build", "Lokhttp3/internal/http2/Http2Connection;", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Builder {
        private boolean client;
        @NotNull
        public String connectionName;
        @NotNull
        private Listener listener = Listener.REFUSE_INCOMING_STREAMS;
        private int pingIntervalMillis;
        @NotNull
        private PushObserver pushObserver = PushObserver.CANCEL;
        @NotNull
        public BufferedSink sink;
        @NotNull
        public Socket socket;
        @NotNull
        public BufferedSource source;

        @NotNull
        @JvmOverloads
        public final Builder socket(@NotNull Socket socket) throws IOException {
            return socket$default(this, socket, null, null, null, 14, null);
        }

        @NotNull
        @JvmOverloads
        public final Builder socket(@NotNull Socket socket, @NotNull String str) throws IOException {
            return socket$default(this, socket, str, null, null, 12, null);
        }

        @NotNull
        @JvmOverloads
        public final Builder socket(@NotNull Socket socket, @NotNull String str, @NotNull BufferedSource bufferedSource) throws IOException {
            return socket$default(this, socket, str, bufferedSource, null, 8, null);
        }

        public Builder(boolean z) {
            this.client = z;
        }

        public final boolean getClient$okhttp() {
            return this.client;
        }

        public final void setClient$okhttp(boolean z) {
            this.client = z;
        }

        @NotNull
        public final Socket getSocket$okhttp() {
            Socket socket = this.socket;
            if (socket == null) {
                Intrinsics.throwUninitializedPropertyAccessException("socket");
            }
            return socket;
        }

        public final void setSocket$okhttp(@NotNull Socket socket) {
            Intrinsics.checkParameterIsNotNull(socket, "<set-?>");
            this.socket = socket;
        }

        @NotNull
        public final String getConnectionName$okhttp() {
            String str = this.connectionName;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("connectionName");
            }
            return str;
        }

        public final void setConnectionName$okhttp(@NotNull String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.connectionName = str;
        }

        @NotNull
        public final BufferedSource getSource$okhttp() {
            BufferedSource bufferedSource = this.source;
            if (bufferedSource == null) {
                Intrinsics.throwUninitializedPropertyAccessException(LogConstants.ENTER_SOURCE);
            }
            return bufferedSource;
        }

        public final void setSource$okhttp(@NotNull BufferedSource bufferedSource) {
            Intrinsics.checkParameterIsNotNull(bufferedSource, "<set-?>");
            this.source = bufferedSource;
        }

        @NotNull
        public final BufferedSink getSink$okhttp() {
            BufferedSink bufferedSink = this.sink;
            if (bufferedSink == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sink");
            }
            return bufferedSink;
        }

        public final void setSink$okhttp(@NotNull BufferedSink bufferedSink) {
            Intrinsics.checkParameterIsNotNull(bufferedSink, "<set-?>");
            this.sink = bufferedSink;
        }

        @NotNull
        public final Listener getListener$okhttp() {
            return this.listener;
        }

        public final void setListener$okhttp(@NotNull Listener listener) {
            Intrinsics.checkParameterIsNotNull(listener, "<set-?>");
            this.listener = listener;
        }

        @NotNull
        public final PushObserver getPushObserver$okhttp() {
            return this.pushObserver;
        }

        public final void setPushObserver$okhttp(@NotNull PushObserver pushObserver) {
            Intrinsics.checkParameterIsNotNull(pushObserver, "<set-?>");
            this.pushObserver = pushObserver;
        }

        public final int getPingIntervalMillis$okhttp() {
            return this.pingIntervalMillis;
        }

        public final void setPingIntervalMillis$okhttp(int i) {
            this.pingIntervalMillis = i;
        }

        public static /* synthetic */ Builder socket$default(Builder builder, Socket socket, String str, BufferedSource bufferedSource, BufferedSink bufferedSink, int i, Object obj) throws IOException {
            if ((i & 2) != null) {
                str = Util.connectionName(socket);
            }
            if ((i & 4) != null) {
                bufferedSource = Okio.buffer(Okio.source(socket));
            }
            if ((i & 8) != 0) {
                bufferedSink = Okio.buffer(Okio.sink(socket));
            }
            return builder.socket(socket, str, bufferedSource, bufferedSink);
        }

        @NotNull
        @JvmOverloads
        public final Builder socket(@NotNull Socket socket, @NotNull String str, @NotNull BufferedSource bufferedSource, @NotNull BufferedSink bufferedSink) throws IOException {
            Intrinsics.checkParameterIsNotNull(socket, "socket");
            Intrinsics.checkParameterIsNotNull(str, "connectionName");
            Intrinsics.checkParameterIsNotNull(bufferedSource, LogConstants.ENTER_SOURCE);
            Intrinsics.checkParameterIsNotNull(bufferedSink, "sink");
            this.socket = socket;
            this.connectionName = str;
            this.source = bufferedSource;
            this.sink = bufferedSink;
            return this;
        }

        @NotNull
        public final Builder listener(@NotNull Listener listener) {
            Intrinsics.checkParameterIsNotNull(listener, "listener");
            this.listener = listener;
            return this;
        }

        @NotNull
        public final Builder pushObserver(@NotNull PushObserver pushObserver) {
            Intrinsics.checkParameterIsNotNull(pushObserver, "pushObserver");
            this.pushObserver = pushObserver;
            return this;
        }

        @NotNull
        public final Builder pingIntervalMillis(int i) {
            this.pingIntervalMillis = i;
            return this;
        }

        @NotNull
        public final Http2Connection build() {
            return new Http2Connection(this);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lokhttp3/internal/http2/Http2Connection$Companion;", "", "()V", "OKHTTP_CLIENT_WINDOW_SIZE", "", "listenerExecutor", "Ljava/util/concurrent/ThreadPoolExecutor;", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J8\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0016\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J(\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\fH\u0016J \u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0010H\u0016J.\u0010$\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010%\u001a\u00020\f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0016J \u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\f2\u0006\u0010,\u001a\u00020\fH\u0016J(\u0010-\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010.\u001a\u00020\f2\u0006\u0010/\u001a\u00020\f2\u0006\u00100\u001a\u00020\u0017H\u0016J&\u00101\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u00102\u001a\u00020\f2\f\u00103\u001a\b\u0012\u0004\u0012\u00020(0'H\u0016J\u0018\u00104\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010!\u001a\u00020\"H\u0016J\b\u00105\u001a\u00020\tH\u0016J\u0018\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u00106\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u00107\u001a\u00020\u0014H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u00068"}, d2 = {"Lokhttp3/internal/http2/Http2Connection$ReaderRunnable;", "Ljava/lang/Runnable;", "Lokhttp3/internal/http2/Http2Reader$Handler;", "reader", "Lokhttp3/internal/http2/Http2Reader;", "(Lokhttp3/internal/http2/Http2Connection;Lokhttp3/internal/http2/Http2Reader;)V", "getReader$okhttp", "()Lokhttp3/internal/http2/Http2Reader;", "ackSettings", "", "alternateService", "streamId", "", "origin", "", "protocol", "Lokio/ByteString;", "host", "port", "maxAge", "", "applyAndAckSettings", "clearPrevious", "", "settings", "Lokhttp3/internal/http2/Settings;", "data", "inFinished", "source", "Lokio/BufferedSource;", "length", "goAway", "lastGoodStreamId", "errorCode", "Lokhttp3/internal/http2/ErrorCode;", "debugData", "headers", "associatedStreamId", "headerBlock", "", "Lokhttp3/internal/http2/Header;", "ping", "ack", "payload1", "payload2", "priority", "streamDependency", "weight", "exclusive", "pushPromise", "promisedStreamId", "requestHeaders", "rstStream", "run", "windowUpdate", "windowSizeIncrement", "okhttp"}, k = 1, mv = {1, 1, 15})
    public final class ReaderRunnable implements Runnable, Handler {
        @NotNull
        private final Http2Reader reader;
        final /* synthetic */ Http2Connection this$0;

        public void ackSettings() {
        }

        public void alternateService(int i, @NotNull String str, @NotNull ByteString byteString, @NotNull String str2, int i2, long j) {
            Intrinsics.checkParameterIsNotNull(str, TtmlNode.ATTR_TTS_ORIGIN);
            Intrinsics.checkParameterIsNotNull(byteString, "protocol");
            Intrinsics.checkParameterIsNotNull(str2, c.f);
        }

        public void priority(int i, int i2, int i3, boolean z) {
        }

        public ReaderRunnable(@NotNull Http2Connection http2Connection, Http2Reader http2Reader) {
            Intrinsics.checkParameterIsNotNull(http2Reader, "reader");
            this.this$0 = http2Connection;
            this.reader = http2Reader;
        }

        @NotNull
        public final Http2Reader getReader$okhttp() {
            return this.reader;
        }

        public void run() {
            ErrorCode errorCode;
            Throwable th;
            ErrorCode errorCode2 = ErrorCode.INTERNAL_ERROR;
            IOException iOException = null;
            try {
                this.reader.readConnectionPreface(this);
                while (this.reader.nextFrame(false, this)) {
                }
                errorCode = ErrorCode.NO_ERROR;
                try {
                    errorCode2 = ErrorCode.CANCEL;
                } catch (IOException e) {
                    iOException = e;
                    try {
                        errorCode = ErrorCode.PROTOCOL_ERROR;
                        errorCode2 = ErrorCode.PROTOCOL_ERROR;
                        this.this$0.close$okhttp(errorCode, errorCode2, iOException);
                        Util.closeQuietly(this.reader);
                    } catch (Throwable th2) {
                        th = th2;
                        this.this$0.close$okhttp(errorCode, errorCode2, iOException);
                        Util.closeQuietly(this.reader);
                        throw th;
                    }
                }
            } catch (IOException e2) {
                iOException = e2;
                errorCode = errorCode2;
                errorCode = ErrorCode.PROTOCOL_ERROR;
                errorCode2 = ErrorCode.PROTOCOL_ERROR;
                this.this$0.close$okhttp(errorCode, errorCode2, iOException);
                Util.closeQuietly(this.reader);
            } catch (Throwable th3) {
                th = th3;
                errorCode = errorCode2;
                this.this$0.close$okhttp(errorCode, errorCode2, iOException);
                Util.closeQuietly(this.reader);
                throw th;
            }
            this.this$0.close$okhttp(errorCode, errorCode2, iOException);
            Util.closeQuietly(this.reader);
        }

        public void data(boolean z, int i, @NotNull BufferedSource bufferedSource, int i2) throws IOException {
            Intrinsics.checkParameterIsNotNull(bufferedSource, LogConstants.ENTER_SOURCE);
            if (this.this$0.pushedStream$okhttp(i)) {
                this.this$0.pushDataLater$okhttp(i, bufferedSource, i2, z);
                return;
            }
            Http2Stream stream = this.this$0.getStream(i);
            if (stream == null) {
                this.this$0.writeSynResetLater$okhttp(i, ErrorCode.PROTOCOL_ERROR);
                long j = (long) i2;
                this.this$0.updateConnectionFlowControl$okhttp(j);
                bufferedSource.skip(j);
                return;
            }
            stream.receiveData(bufferedSource, i2);
            if (z) {
                stream.receiveHeaders(Util.EMPTY_HEADERS, 1);
            }
        }

        public void headers(boolean z, int i, int i2, @NotNull List<Header> list) {
            boolean z2 = z;
            int i3 = i;
            List<Header> list2 = list;
            Intrinsics.checkParameterIsNotNull(list2, "headerBlock");
            if (this.this$0.pushedStream$okhttp(i3)) {
                r9.this$0.pushHeadersLater$okhttp(i3, list2, z2);
                return;
            }
            synchronized (r9.this$0) {
                Http2Stream stream = r9.this$0.getStream(i3);
                if (stream != null) {
                    Unit unit = Unit.INSTANCE;
                    stream.receiveHeaders(Util.toHeaders(list), z2);
                } else if (r9.this$0.isShutdown()) {
                } else if (i3 <= r9.this$0.getLastGoodStreamId$okhttp()) {
                } else if (i3 % 2 == r9.this$0.getNextStreamId$okhttp() % 2) {
                } else {
                    int i4 = i;
                    Http2Stream http2Stream = new Http2Stream(i4, r9.this$0, false, z, Util.toHeaders(list));
                    r9.this$0.setLastGoodStreamId$okhttp(i3);
                    r9.this$0.getStreams$okhttp().put(Integer.valueOf(i), http2Stream);
                    Executor access$getListenerExecutor$cp = Http2Connection.listenerExecutor;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("OkHttp ");
                    stringBuilder.append(r9.this$0.getConnectionName$okhttp());
                    stringBuilder.append(" stream ");
                    stringBuilder.append(i3);
                    access$getListenerExecutor$cp.execute(new Http2Connection$ReaderRunnable$headers$$inlined$synchronized$lambda$1(stringBuilder.toString(), http2Stream, this, stream, i, list, z));
                }
            }
        }

        public void rstStream(int i, @NotNull ErrorCode errorCode) {
            Intrinsics.checkParameterIsNotNull(errorCode, "errorCode");
            if (this.this$0.pushedStream$okhttp(i)) {
                this.this$0.pushResetLater$okhttp(i, errorCode);
                return;
            }
            i = this.this$0.removeStream$okhttp(i);
            if (i != 0) {
                i.receiveRstStream(errorCode);
            }
        }

        public void settings(boolean r4, @org.jetbrains.annotations.NotNull okhttp3.internal.http2.Settings r5) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r3 = this;
            r0 = "settings";
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r5, r0);
            r0 = r3.this$0;
            r0 = r0.writerExecutor;
            r1 = new java.lang.StringBuilder;
            r1.<init>();
            r2 = "OkHttp ";
            r1.append(r2);
            r2 = r3.this$0;
            r2 = r2.getConnectionName$okhttp();
            r1.append(r2);
            r2 = " ACK Settings";
            r1.append(r2);
            r1 = r1.toString();
            r2 = new okhttp3.internal.http2.Http2Connection$ReaderRunnable$settings$$inlined$tryExecute$1;	 Catch:{ RejectedExecutionException -> 0x002f }
            r2.<init>(r1, r3, r4, r5);	 Catch:{ RejectedExecutionException -> 0x002f }
            r0.execute(r2);	 Catch:{ RejectedExecutionException -> 0x002f }
        L_0x002f:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Connection.ReaderRunnable.settings(boolean, okhttp3.internal.http2.Settings):void");
        }

        public final void applyAndAckSettings(boolean z, @NotNull Settings settings) {
            Intrinsics.checkParameterIsNotNull(settings, "settings");
            synchronized (this.this$0.getWriter()) {
                synchronized (this.this$0) {
                    boolean initialWindowSize = this.this$0.getPeerSettings().getInitialWindowSize();
                    if (z) {
                        this.this$0.getPeerSettings().clear();
                    }
                    this.this$0.getPeerSettings().merge(settings);
                    z = this.this$0.getPeerSettings().getInitialWindowSize();
                    int i = 0;
                    Http2Stream[] http2StreamArr = null;
                    if (z || z == initialWindowSize) {
                        z = 0;
                    } else {
                        z = (long) (z - initialWindowSize);
                        if ((this.this$0.getStreams$okhttp().isEmpty() ^ 1) != 0) {
                            Object[] toArray = this.this$0.getStreams$okhttp().values().toArray(new Http2Stream[0]);
                            if (toArray != null) {
                                http2StreamArr = (Http2Stream[]) toArray;
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                }
                try {
                    this.this$0.getWriter().applyAndAckSettings(this.this$0.getPeerSettings());
                } catch (IOException e) {
                    this.this$0.failConnection(e);
                }
                Unit unit2 = Unit.INSTANCE;
            }
            if (http2StreamArr != null) {
                if (http2StreamArr == null) {
                    Intrinsics.throwNpe();
                }
                int length = http2StreamArr.length;
                while (i < length) {
                    Http2Stream http2Stream = http2StreamArr[i];
                    synchronized (http2Stream) {
                        http2Stream.addBytesToWriteWindow(z);
                        unit = Unit.INSTANCE;
                    }
                    i++;
                }
            }
            z = Http2Connection.listenerExecutor;
            settings = new StringBuilder();
            settings.append("OkHttp ");
            settings.append(this.this$0.getConnectionName$okhttp());
            settings.append(" settings");
            z.execute(new Http2Connection$ReaderRunnable$applyAndAckSettings$$inlined$execute$1(settings.toString(), this));
        }

        public void ping(boolean r3, int r4, int r5) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r2 = this;
            if (r3 == 0) goto L_0x0021;
        L_0x0002:
            r3 = r2.this$0;
            monitor-enter(r3);
            r4 = r2.this$0;	 Catch:{ all -> 0x001e }
            r5 = 0;	 Catch:{ all -> 0x001e }
            r4.awaitingPong = r5;	 Catch:{ all -> 0x001e }
            r4 = r2.this$0;	 Catch:{ all -> 0x001e }
            if (r4 == 0) goto L_0x0016;	 Catch:{ all -> 0x001e }
        L_0x000f:
            r4.notifyAll();	 Catch:{ all -> 0x001e }
            r4 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x001e }
            monitor-exit(r3);
            goto L_0x004b;
        L_0x0016:
            r4 = new kotlin.TypeCastException;	 Catch:{ all -> 0x001e }
            r5 = "null cannot be cast to non-null type java.lang.Object";	 Catch:{ all -> 0x001e }
            r4.<init>(r5);	 Catch:{ all -> 0x001e }
            throw r4;	 Catch:{ all -> 0x001e }
        L_0x001e:
            r4 = move-exception;
            monitor-exit(r3);
            throw r4;
        L_0x0021:
            r3 = r2.this$0;
            r3 = r3.writerExecutor;
            r0 = new java.lang.StringBuilder;
            r0.<init>();
            r1 = "OkHttp ";
            r0.append(r1);
            r1 = r2.this$0;
            r1 = r1.getConnectionName$okhttp();
            r0.append(r1);
            r1 = " ping";
            r0.append(r1);
            r0 = r0.toString();
            r1 = new okhttp3.internal.http2.Http2Connection$ReaderRunnable$ping$$inlined$tryExecute$1;	 Catch:{ RejectedExecutionException -> 0x004b }
            r1.<init>(r0, r2, r4, r5);	 Catch:{ RejectedExecutionException -> 0x004b }
            r3.execute(r1);	 Catch:{ RejectedExecutionException -> 0x004b }
        L_0x004b:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Connection.ReaderRunnable.ping(boolean, int, int):void");
        }

        public void goAway(int i, @NotNull ErrorCode errorCode, @NotNull ByteString byteString) {
            Http2Stream[] http2StreamArr;
            Intrinsics.checkParameterIsNotNull(errorCode, "errorCode");
            Intrinsics.checkParameterIsNotNull(byteString, "debugData");
            errorCode = byteString.size();
            synchronized (this.this$0) {
                int i2 = 0;
                byteString = this.this$0.getStreams$okhttp().values().toArray(new Http2Stream[0]);
                if (byteString != null) {
                    http2StreamArr = (Http2Stream[]) byteString;
                    this.this$0.setShutdown$okhttp(true);
                    Unit unit = Unit.INSTANCE;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            }
            errorCode = http2StreamArr.length;
            while (i2 < errorCode) {
                Http2Stream http2Stream = http2StreamArr[i2];
                if (http2Stream.getId() > i && http2Stream.isLocallyInitiated()) {
                    http2Stream.receiveRstStream(ErrorCode.REFUSED_STREAM);
                    this.this$0.removeStream$okhttp(http2Stream.getId());
                }
                i2++;
            }
        }

        public void windowUpdate(int i, long j) {
            if (i == 0) {
                synchronized (this.this$0) {
                    Http2Connection http2Connection = this.this$0;
                    http2Connection.writeBytesMaximum = http2Connection.getWriteBytesMaximum() + j;
                    j = this.this$0;
                    if (j != null) {
                        j.notifyAll();
                        j = Unit.INSTANCE;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.Object");
                    }
                }
                return;
            }
            i = this.this$0.getStream(i);
            if (i != 0) {
                synchronized (i) {
                    i.addBytesToWriteWindow(j);
                    j = Unit.INSTANCE;
                }
            }
        }

        public void pushPromise(int i, int i2, @NotNull List<Header> list) {
            Intrinsics.checkParameterIsNotNull(list, "requestHeaders");
            this.this$0.pushRequestLater$okhttp(i2, list);
        }
    }

    public final boolean pushedStream$okhttp(int i) {
        return i != 0 && (i & 1) == 0;
    }

    @JvmOverloads
    public final void start() throws IOException {
        start$default(this, false, 1, null);
    }

    public Http2Connection(@NotNull Builder builder) {
        Intrinsics.checkParameterIsNotNull(builder, "builder");
        this.client = builder.getClient$okhttp();
        this.listener = builder.getListener$okhttp();
        this.connectionName = builder.getConnectionName$okhttp();
        this.nextStreamId = builder.getClient$okhttp() ? 3 : 2;
        this.writerExecutor = new ScheduledThreadPoolExecutor(1, Util.threadFactory(Util.format("OkHttp %s Writer", this.connectionName), false));
        this.pushExecutor = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), Util.threadFactory(Util.format("OkHttp %s Push Observer", this.connectionName), true));
        this.pushObserver = builder.getPushObserver$okhttp();
        Settings settings = new Settings();
        if (builder.getClient$okhttp()) {
            settings.set(7, 16777216);
        }
        this.okHttpSettings = settings;
        settings = new Settings();
        settings.set(7, 65535);
        settings.set(5, 16384);
        this.peerSettings = settings;
        this.writeBytesMaximum = (long) this.peerSettings.getInitialWindowSize();
        this.socket = builder.getSocket$okhttp();
        this.writer = new Http2Writer(builder.getSink$okhttp(), this.client);
        this.readerRunnable = new ReaderRunnable(this, new Http2Reader(builder.getSource$okhttp(), this.client));
        this.currentPushRequests = new LinkedHashSet();
        if (builder.getPingIntervalMillis$okhttp() != 0) {
            this.writerExecutor.scheduleAtFixedRate(new Runnable() {
                public final void run() {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("OkHttp ");
                    stringBuilder.append(this.getConnectionName$okhttp());
                    stringBuilder.append(" ping");
                    String stringBuilder2 = stringBuilder.toString();
                    Thread currentThread = Thread.currentThread();
                    Intrinsics.checkExpressionValueIsNotNull(currentThread, "currentThread");
                    String name = currentThread.getName();
                    currentThread.setName(stringBuilder2);
                    try {
                        this.writePing(false, 0, 0);
                    } finally {
                        currentThread.setName(name);
                    }
                }
            }, (long) builder.getPingIntervalMillis$okhttp(), (long) builder.getPingIntervalMillis$okhttp(), TimeUnit.MILLISECONDS);
        }
    }

    public final boolean getClient$okhttp() {
        return this.client;
    }

    @NotNull
    public final Listener getListener$okhttp() {
        return this.listener;
    }

    @NotNull
    public final Map<Integer, Http2Stream> getStreams$okhttp() {
        return this.streams;
    }

    @NotNull
    public final String getConnectionName$okhttp() {
        return this.connectionName;
    }

    public final int getLastGoodStreamId$okhttp() {
        return this.lastGoodStreamId;
    }

    public final void setLastGoodStreamId$okhttp(int i) {
        this.lastGoodStreamId = i;
    }

    public final int getNextStreamId$okhttp() {
        return this.nextStreamId;
    }

    public final void setNextStreamId$okhttp(int i) {
        this.nextStreamId = i;
    }

    public final synchronized boolean isShutdown() {
        return this.isShutdown;
    }

    public final void setShutdown$okhttp(boolean z) {
        this.isShutdown = z;
    }

    @NotNull
    public final Settings getOkHttpSettings() {
        return this.okHttpSettings;
    }

    @NotNull
    public final Settings getPeerSettings() {
        return this.peerSettings;
    }

    public final long getReadBytesTotal() {
        return this.readBytesTotal;
    }

    public final long getReadBytesAcknowledged() {
        return this.readBytesAcknowledged;
    }

    public final long getWriteBytesTotal() {
        return this.writeBytesTotal;
    }

    public final long getWriteBytesMaximum() {
        return this.writeBytesMaximum;
    }

    @NotNull
    public final Socket getSocket$okhttp() {
        return this.socket;
    }

    @NotNull
    public final Http2Writer getWriter() {
        return this.writer;
    }

    @NotNull
    public final ReaderRunnable getReaderRunnable() {
        return this.readerRunnable;
    }

    public final synchronized int openStreamCount() {
        return this.streams.size();
    }

    @Nullable
    public final synchronized Http2Stream getStream(int i) {
        return (Http2Stream) this.streams.get(Integer.valueOf(i));
    }

    @Nullable
    public final synchronized Http2Stream removeStream$okhttp(int i) {
        Http2Stream http2Stream;
        http2Stream = (Http2Stream) this.streams.remove(Integer.valueOf(i));
        notifyAll();
        return http2Stream;
    }

    public final synchronized int maxConcurrentStreams() {
        return this.peerSettings.getMaxConcurrentStreams(Integer.MAX_VALUE);
    }

    public final synchronized void updateConnectionFlowControl$okhttp(long j) {
        this.readBytesTotal += j;
        j = this.readBytesTotal - this.readBytesAcknowledged;
        if (j >= ((long) (this.okHttpSettings.getInitialWindowSize() / 2))) {
            writeWindowUpdateLater$okhttp(0, j);
            this.readBytesAcknowledged += j;
        }
    }

    @NotNull
    public final Http2Stream pushStream(int i, @NotNull List<Header> list, boolean z) throws IOException {
        Intrinsics.checkParameterIsNotNull(list, "requestHeaders");
        if ((this.client ^ 1) != 0) {
            return newStream(i, list, z);
        }
        throw new IllegalStateException("Client cannot push requests.".toString());
    }

    @NotNull
    public final Http2Stream newStream(@NotNull List<Header> list, boolean z) throws IOException {
        Intrinsics.checkParameterIsNotNull(list, "requestHeaders");
        return newStream(0, list, z);
    }

    private final Http2Stream newStream(int i, List<Header> list, boolean z) throws IOException {
        Http2Stream http2Stream;
        boolean z2 = z ^ 1;
        synchronized (this.writer) {
            synchronized (this) {
                if (this.nextStreamId > LockFreeTaskQueueCore.MAX_CAPACITY_MASK) {
                    shutdown(ErrorCode.REFUSED_STREAM);
                }
                if (this.isShutdown) {
                    throw new ConnectionShutdownException();
                }
                Unit unit;
                int i2 = this.nextStreamId;
                this.nextStreamId += 2;
                http2Stream = new Http2Stream(i2, this, z2, false, null);
                if (z && this.writeBytesTotal < this.writeBytesMaximum) {
                    if (http2Stream.getWriteBytesTotal() < http2Stream.getWriteBytesMaximum()) {
                        z = false;
                        if (http2Stream.isOpen()) {
                            this.streams.put(Integer.valueOf(i2), http2Stream);
                        }
                        unit = Unit.INSTANCE;
                    }
                }
                z = true;
                if (http2Stream.isOpen()) {
                    this.streams.put(Integer.valueOf(i2), http2Stream);
                }
                unit = Unit.INSTANCE;
            }
            if (i == 0) {
                this.writer.headers(z2, i2, list);
            } else if ((1 ^ this.client) != 0) {
                this.writer.pushPromise(i, i2, list);
            } else {
                throw new IllegalArgumentException("client streams shouldn't have associated stream IDs".toString());
            }
            i = Unit.INSTANCE;
        }
        if (z) {
            this.writer.flush();
        }
        return http2Stream;
    }

    public final void writeHeaders$okhttp(int i, boolean z, @NotNull List<Header> list) throws IOException {
        Intrinsics.checkParameterIsNotNull(list, "alternating");
        this.writer.headers(z, i, list);
    }

    public final void writeData(int r10, boolean r11, @org.jetbrains.annotations.Nullable okio.Buffer r12, long r13) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = 0;
        r1 = 0;
        r3 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1));
        if (r3 != 0) goto L_0x000d;
    L_0x0007:
        r13 = r9.writer;
        r13.data(r11, r10, r12, r0);
        return;
    L_0x000d:
        r3 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1));
        if (r3 <= 0) goto L_0x0082;
    L_0x0011:
        r3 = new kotlin.jvm.internal.Ref$IntRef;
        r3.<init>();
        monitor-enter(r9);
    L_0x0017:
        r4 = r9.writeBytesTotal;	 Catch:{ InterruptedException -> 0x0073 }
        r6 = r9.writeBytesMaximum;	 Catch:{ InterruptedException -> 0x0073 }
        r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1));	 Catch:{ InterruptedException -> 0x0073 }
        if (r8 < 0) goto L_0x0037;	 Catch:{ InterruptedException -> 0x0073 }
    L_0x001f:
        r4 = r9.streams;	 Catch:{ InterruptedException -> 0x0073 }
        r5 = java.lang.Integer.valueOf(r10);	 Catch:{ InterruptedException -> 0x0073 }
        r4 = r4.containsKey(r5);	 Catch:{ InterruptedException -> 0x0073 }
        if (r4 == 0) goto L_0x002f;	 Catch:{ InterruptedException -> 0x0073 }
    L_0x002b:
        r9.wait();	 Catch:{ InterruptedException -> 0x0073 }
        goto L_0x0017;	 Catch:{ InterruptedException -> 0x0073 }
    L_0x002f:
        r10 = new java.io.IOException;	 Catch:{ InterruptedException -> 0x0073 }
        r11 = "stream closed";	 Catch:{ InterruptedException -> 0x0073 }
        r10.<init>(r11);	 Catch:{ InterruptedException -> 0x0073 }
        throw r10;	 Catch:{ InterruptedException -> 0x0073 }
    L_0x0037:
        r4 = r9.writeBytesMaximum;	 Catch:{ all -> 0x0071 }
        r6 = r9.writeBytesTotal;	 Catch:{ all -> 0x0071 }
        r4 = r4 - r6;	 Catch:{ all -> 0x0071 }
        r4 = java.lang.Math.min(r13, r4);	 Catch:{ all -> 0x0071 }
        r5 = (int) r4;	 Catch:{ all -> 0x0071 }
        r3.element = r5;	 Catch:{ all -> 0x0071 }
        r4 = r3.element;	 Catch:{ all -> 0x0071 }
        r5 = r9.writer;	 Catch:{ all -> 0x0071 }
        r5 = r5.maxDataLength();	 Catch:{ all -> 0x0071 }
        r4 = java.lang.Math.min(r4, r5);	 Catch:{ all -> 0x0071 }
        r3.element = r4;	 Catch:{ all -> 0x0071 }
        r4 = r9.writeBytesTotal;	 Catch:{ all -> 0x0071 }
        r6 = r3.element;	 Catch:{ all -> 0x0071 }
        r6 = (long) r6;	 Catch:{ all -> 0x0071 }
        r4 = r4 + r6;	 Catch:{ all -> 0x0071 }
        r9.writeBytesTotal = r4;	 Catch:{ all -> 0x0071 }
        r4 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0071 }
        monitor-exit(r9);
        r4 = r3.element;
        r4 = (long) r4;
        r13 = r13 - r4;
        r4 = r9.writer;
        if (r11 == 0) goto L_0x006a;
    L_0x0064:
        r5 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1));
        if (r5 != 0) goto L_0x006a;
    L_0x0068:
        r5 = 1;
        goto L_0x006b;
    L_0x006a:
        r5 = 0;
    L_0x006b:
        r3 = r3.element;
        r4.data(r5, r10, r12, r3);
        goto L_0x000d;
    L_0x0071:
        r10 = move-exception;
        goto L_0x0080;
    L_0x0073:
        r10 = java.lang.Thread.currentThread();	 Catch:{ all -> 0x0071 }
        r10.interrupt();	 Catch:{ all -> 0x0071 }
        r10 = new java.io.InterruptedIOException;	 Catch:{ all -> 0x0071 }
        r10.<init>();	 Catch:{ all -> 0x0071 }
        throw r10;	 Catch:{ all -> 0x0071 }
    L_0x0080:
        monitor-exit(r9);
        throw r10;
    L_0x0082:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Connection.writeData(int, boolean, okio.Buffer, long):void");
    }

    public final void writeSynResetLater$okhttp(int r4, @org.jetbrains.annotations.NotNull okhttp3.internal.http2.ErrorCode r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = "errorCode";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r5, r0);
        r0 = r3.writerExecutor;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "OkHttp ";
        r1.append(r2);
        r2 = r3.connectionName;
        r1.append(r2);
        r2 = " stream ";
        r1.append(r2);
        r1.append(r4);
        r1 = r1.toString();
        r2 = new okhttp3.internal.http2.Http2Connection$writeSynResetLater$$inlined$tryExecute$1;	 Catch:{ RejectedExecutionException -> 0x002a }
        r2.<init>(r1, r3, r4, r5);	 Catch:{ RejectedExecutionException -> 0x002a }
        r0.execute(r2);	 Catch:{ RejectedExecutionException -> 0x002a }
    L_0x002a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Connection.writeSynResetLater$okhttp(int, okhttp3.internal.http2.ErrorCode):void");
    }

    public final void writeSynReset$okhttp(int i, @NotNull ErrorCode errorCode) throws IOException {
        Intrinsics.checkParameterIsNotNull(errorCode, "statusCode");
        this.writer.rstStream(i, errorCode);
    }

    public final void writeWindowUpdateLater$okhttp(int r10, long r11) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = r9.writerExecutor;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "OkHttp Window Update ";
        r1.append(r2);
        r2 = r9.connectionName;
        r1.append(r2);
        r2 = " stream ";
        r1.append(r2);
        r1.append(r10);
        r4 = r1.toString();
        r1 = new okhttp3.internal.http2.Http2Connection$writeWindowUpdateLater$$inlined$tryExecute$1;	 Catch:{ RejectedExecutionException -> 0x0029 }
        r3 = r1;	 Catch:{ RejectedExecutionException -> 0x0029 }
        r5 = r9;	 Catch:{ RejectedExecutionException -> 0x0029 }
        r6 = r10;	 Catch:{ RejectedExecutionException -> 0x0029 }
        r7 = r11;	 Catch:{ RejectedExecutionException -> 0x0029 }
        r3.<init>(r4, r5, r6, r7);	 Catch:{ RejectedExecutionException -> 0x0029 }
        r0.execute(r1);	 Catch:{ RejectedExecutionException -> 0x0029 }
    L_0x0029:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Connection.writeWindowUpdateLater$okhttp(int, long):void");
    }

    public final void writePing(boolean z, int i, int i2) {
        if (!z) {
            boolean z2;
            synchronized (this) {
                z2 = this.awaitingPong;
                this.awaitingPong = true;
                Unit unit = Unit.INSTANCE;
            }
            if (z2) {
                failConnection(false);
                return;
            }
        }
        try {
            this.writer.ping(z, i, i2);
        } catch (boolean z3) {
            failConnection(z3);
        }
    }

    public final void writePingAndAwaitPong() throws InterruptedException {
        writePing(false, 1330343787, -257978967);
        awaitPong();
    }

    public final synchronized void awaitPong() throws InterruptedException {
        while (this.awaitingPong) {
            wait();
        }
    }

    public final void flush() throws IOException {
        this.writer.flush();
    }

    public final void shutdown(@NotNull ErrorCode errorCode) throws IOException {
        Intrinsics.checkParameterIsNotNull(errorCode, "statusCode");
        synchronized (this.writer) {
            synchronized (this) {
                if (this.isShutdown) {
                    return;
                }
                this.isShutdown = true;
                int i = this.lastGoodStreamId;
                Unit unit = Unit.INSTANCE;
                this.writer.goAway(i, errorCode, Util.EMPTY_BYTE_ARRAY);
                errorCode = Unit.INSTANCE;
            }
        }
    }

    public void close() {
        close$okhttp(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }

    public final void close$okhttp(@org.jetbrains.annotations.NotNull okhttp3.internal.http2.ErrorCode r4, @org.jetbrains.annotations.NotNull okhttp3.internal.http2.ErrorCode r5, @org.jetbrains.annotations.Nullable java.io.IOException r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = "connectionCode";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r4, r0);
        r0 = "streamCode";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r5, r0);
        r0 = java.lang.Thread.holdsLock(r3);
        r0 = r0 ^ 1;
        r1 = kotlin._Assertions.ENABLED;
        if (r1 == 0) goto L_0x001f;
    L_0x0014:
        if (r0 == 0) goto L_0x0017;
    L_0x0016:
        goto L_0x001f;
    L_0x0017:
        r4 = new java.lang.AssertionError;
        r5 = "Assertion failed";
        r4.<init>(r5);
        throw r4;
    L_0x001f:
        r3.shutdown(r4);	 Catch:{ IOException -> 0x0022 }
    L_0x0022:
        r4 = 0;
        monitor-enter(r3);
        r0 = r3.streams;	 Catch:{ all -> 0x0072 }
        r0 = r0.isEmpty();	 Catch:{ all -> 0x0072 }
        r0 = r0 ^ 1;	 Catch:{ all -> 0x0072 }
        r1 = 0;	 Catch:{ all -> 0x0072 }
        if (r0 == 0) goto L_0x004d;	 Catch:{ all -> 0x0072 }
    L_0x002f:
        r4 = r3.streams;	 Catch:{ all -> 0x0072 }
        r4 = r4.values();	 Catch:{ all -> 0x0072 }
        r0 = new okhttp3.internal.http2.Http2Stream[r1];	 Catch:{ all -> 0x0072 }
        r4 = r4.toArray(r0);	 Catch:{ all -> 0x0072 }
        if (r4 == 0) goto L_0x0045;	 Catch:{ all -> 0x0072 }
    L_0x003d:
        r4 = (okhttp3.internal.http2.Http2Stream[]) r4;	 Catch:{ all -> 0x0072 }
        r0 = r3.streams;	 Catch:{ all -> 0x0072 }
        r0.clear();	 Catch:{ all -> 0x0072 }
        goto L_0x004d;	 Catch:{ all -> 0x0072 }
    L_0x0045:
        r4 = new kotlin.TypeCastException;	 Catch:{ all -> 0x0072 }
        r5 = "null cannot be cast to non-null type kotlin.Array<T>";	 Catch:{ all -> 0x0072 }
        r4.<init>(r5);	 Catch:{ all -> 0x0072 }
        throw r4;	 Catch:{ all -> 0x0072 }
    L_0x004d:
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0072 }
        monitor-exit(r3);
        if (r4 == 0) goto L_0x005d;
    L_0x0052:
        r0 = r4.length;
    L_0x0053:
        if (r1 >= r0) goto L_0x005d;
    L_0x0055:
        r2 = r4[r1];
        r2.close(r5, r6);	 Catch:{ IOException -> 0x005a }
    L_0x005a:
        r1 = r1 + 1;
        goto L_0x0053;
    L_0x005d:
        r4 = r3.writer;	 Catch:{ IOException -> 0x0062 }
        r4.close();	 Catch:{ IOException -> 0x0062 }
    L_0x0062:
        r4 = r3.socket;	 Catch:{ IOException -> 0x0067 }
        r4.close();	 Catch:{ IOException -> 0x0067 }
    L_0x0067:
        r4 = r3.writerExecutor;
        r4.shutdown();
        r4 = r3.pushExecutor;
        r4.shutdown();
        return;
    L_0x0072:
        r4 = move-exception;
        monitor-exit(r3);
        goto L_0x0076;
    L_0x0075:
        throw r4;
    L_0x0076:
        goto L_0x0075;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Connection.close$okhttp(okhttp3.internal.http2.ErrorCode, okhttp3.internal.http2.ErrorCode, java.io.IOException):void");
    }

    private final void failConnection(IOException iOException) {
        ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
        close$okhttp(errorCode, errorCode, iOException);
    }

    public static /* synthetic */ void start$default(Http2Connection http2Connection, boolean z, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            z = true;
        }
        http2Connection.start(z);
    }

    @JvmOverloads
    public final void start(boolean z) throws IOException {
        if (z) {
            this.writer.connectionPreface();
            this.writer.settings(this.okHttpSettings);
            z = this.okHttpSettings.getInitialWindowSize();
            if (!z) {
                this.writer.windowUpdate(0, (long) (z - true));
            }
        }
        Runnable runnable = this.readerRunnable;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OkHttp ");
        stringBuilder.append(this.connectionName);
        new Thread(runnable, stringBuilder.toString()).start();
    }

    public final void setSettings(@NotNull Settings settings) throws IOException {
        Intrinsics.checkParameterIsNotNull(settings, "settings");
        synchronized (this.writer) {
            synchronized (this) {
                if (this.isShutdown) {
                    throw new ConnectionShutdownException();
                }
                this.okHttpSettings.merge(settings);
                Unit unit = Unit.INSTANCE;
            }
            this.writer.settings(settings);
            settings = Unit.INSTANCE;
        }
    }

    public final void pushRequestLater$okhttp(int r4, @org.jetbrains.annotations.NotNull java.util.List<okhttp3.internal.http2.Header> r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = "requestHeaders";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r5, r0);
        monitor-enter(r3);
        r0 = r3.currentPushRequests;	 Catch:{ all -> 0x0052 }
        r1 = java.lang.Integer.valueOf(r4);	 Catch:{ all -> 0x0052 }
        r0 = r0.contains(r1);	 Catch:{ all -> 0x0052 }
        if (r0 == 0) goto L_0x0019;	 Catch:{ all -> 0x0052 }
    L_0x0012:
        r5 = okhttp3.internal.http2.ErrorCode.PROTOCOL_ERROR;	 Catch:{ all -> 0x0052 }
        r3.writeSynResetLater$okhttp(r4, r5);	 Catch:{ all -> 0x0052 }
        monitor-exit(r3);
        return;
    L_0x0019:
        r0 = r3.currentPushRequests;	 Catch:{ all -> 0x0052 }
        r1 = java.lang.Integer.valueOf(r4);	 Catch:{ all -> 0x0052 }
        r0.add(r1);	 Catch:{ all -> 0x0052 }
        monitor-exit(r3);
        r0 = r3.isShutdown;
        if (r0 != 0) goto L_0x0051;
    L_0x0027:
        r0 = r3.pushExecutor;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "OkHttp ";
        r1.append(r2);
        r2 = r3.connectionName;
        r1.append(r2);
        r2 = " Push Request[";
        r1.append(r2);
        r1.append(r4);
        r2 = 93;
        r1.append(r2);
        r1 = r1.toString();
        r2 = new okhttp3.internal.http2.Http2Connection$pushRequestLater$$inlined$tryExecute$1;	 Catch:{ RejectedExecutionException -> 0x0051 }
        r2.<init>(r1, r3, r4, r5);	 Catch:{ RejectedExecutionException -> 0x0051 }
        r0.execute(r2);	 Catch:{ RejectedExecutionException -> 0x0051 }
    L_0x0051:
        return;
    L_0x0052:
        r4 = move-exception;
        monitor-exit(r3);
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Connection.pushRequestLater$okhttp(int, java.util.List):void");
    }

    public final void pushHeadersLater$okhttp(int r10, @org.jetbrains.annotations.NotNull java.util.List<okhttp3.internal.http2.Header> r11, boolean r12) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = "requestHeaders";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r11, r0);
        r0 = r9.isShutdown;
        if (r0 != 0) goto L_0x0038;
    L_0x0009:
        r0 = r9.pushExecutor;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "OkHttp ";
        r1.append(r2);
        r2 = r9.connectionName;
        r1.append(r2);
        r2 = " Push Headers[";
        r1.append(r2);
        r1.append(r10);
        r2 = 93;
        r1.append(r2);
        r4 = r1.toString();
        r1 = new okhttp3.internal.http2.Http2Connection$pushHeadersLater$$inlined$tryExecute$1;	 Catch:{ RejectedExecutionException -> 0x0038 }
        r3 = r1;	 Catch:{ RejectedExecutionException -> 0x0038 }
        r5 = r9;	 Catch:{ RejectedExecutionException -> 0x0038 }
        r6 = r10;	 Catch:{ RejectedExecutionException -> 0x0038 }
        r7 = r11;	 Catch:{ RejectedExecutionException -> 0x0038 }
        r8 = r12;	 Catch:{ RejectedExecutionException -> 0x0038 }
        r3.<init>(r4, r5, r6, r7, r8);	 Catch:{ RejectedExecutionException -> 0x0038 }
        r0.execute(r1);	 Catch:{ RejectedExecutionException -> 0x0038 }
    L_0x0038:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Connection.pushHeadersLater$okhttp(int, java.util.List, boolean):void");
    }

    public final void pushDataLater$okhttp(int i, @NotNull BufferedSource bufferedSource, int i2, boolean z) throws IOException {
        Intrinsics.checkParameterIsNotNull(bufferedSource, LogConstants.ENTER_SOURCE);
        Buffer buffer = new Buffer();
        long j = (long) i2;
        bufferedSource.require(j);
        bufferedSource.read(buffer, j);
        if (this.isShutdown == null) {
            bufferedSource = this.pushExecutor;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("OkHttp ");
            stringBuilder.append(this.connectionName);
            stringBuilder.append(" Push Data[");
            stringBuilder.append(i);
            stringBuilder.append(']');
            bufferedSource.execute(new Http2Connection$pushDataLater$$inlined$execute$1(stringBuilder.toString(), this, i, buffer, i2, z));
        }
    }

    public final void pushResetLater$okhttp(int i, @NotNull ErrorCode errorCode) {
        Intrinsics.checkParameterIsNotNull(errorCode, "errorCode");
        if (!this.isShutdown) {
            Executor executor = this.pushExecutor;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("OkHttp ");
            stringBuilder.append(this.connectionName);
            stringBuilder.append(" Push Reset[");
            stringBuilder.append(i);
            stringBuilder.append(']');
            executor.execute(new Http2Connection$pushResetLater$$inlined$execute$1(stringBuilder.toString(), this, i, errorCode));
        }
    }
}
