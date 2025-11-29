package okhttp3.internal.ws;

import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.slzhibo.library.utils.LogConstants;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin._Assertions;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.RealCall;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.ws.WebSocketReader.FrameCallback;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import org.eclipse.jetty.http.HttpHeaderValues;
import org.eclipse.jetty.http.HttpMethods;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u0000 ]2\u00020\u00012\u00020\u0002:\u0006[\\]^_`B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020#2\u0006\u00101\u001a\u000202J\b\u00103\u001a\u00020/H\u0016J\u001f\u00104\u001a\u00020/2\u0006\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u000108H\u0000¢\u0006\u0002\b9J\u001a\u0010:\u001a\u00020\r2\u0006\u0010;\u001a\u00020#2\b\u0010<\u001a\u0004\u0018\u00010\u0017H\u0016J \u0010:\u001a\u00020\r2\u0006\u0010;\u001a\u00020#2\b\u0010<\u001a\u0004\u0018\u00010\u00172\u0006\u0010=\u001a\u00020\nJ\u000e\u0010>\u001a\u00020/2\u0006\u0010?\u001a\u00020@J\u001c\u0010A\u001a\u00020/2\n\u0010B\u001a\u00060Cj\u0002`D2\b\u00105\u001a\u0004\u0018\u000106J\u0016\u0010E\u001a\u00020/2\u0006\u0010F\u001a\u00020\u00172\u0006\u0010(\u001a\u00020)J\u0006\u0010G\u001a\u00020/J\u0018\u0010H\u001a\u00020/2\u0006\u0010;\u001a\u00020#2\u0006\u0010<\u001a\u00020\u0017H\u0016J\u0010\u0010I\u001a\u00020/2\u0006\u0010J\u001a\u00020\u0017H\u0016J\u0010\u0010I\u001a\u00020/2\u0006\u0010K\u001a\u00020\u001eH\u0016J\u0010\u0010L\u001a\u00020/2\u0006\u0010M\u001a\u00020\u001eH\u0016J\u0010\u0010N\u001a\u00020/2\u0006\u0010M\u001a\u00020\u001eH\u0016J\u000e\u0010O\u001a\u00020\r2\u0006\u0010M\u001a\u00020\u001eJ\u0006\u0010P\u001a\u00020\rJ\b\u0010\u001f\u001a\u00020\nH\u0016J\u0006\u0010%\u001a\u00020#J\u0006\u0010&\u001a\u00020#J\b\u0010Q\u001a\u00020\u0004H\u0016J\b\u0010R\u001a\u00020/H\u0002J\u0010\u0010S\u001a\u00020\r2\u0006\u0010J\u001a\u00020\u0017H\u0016J\u0010\u0010S\u001a\u00020\r2\u0006\u0010K\u001a\u00020\u001eH\u0016J\u0018\u0010S\u001a\u00020\r2\u0006\u0010T\u001a\u00020\u001e2\u0006\u0010U\u001a\u00020#H\u0002J\u0006\u0010'\u001a\u00020#J\u0006\u0010V\u001a\u00020/J\r\u0010W\u001a\u00020\rH\u0000¢\u0006\u0002\bXJ\r\u0010Y\u001a\u00020/H\u0000¢\u0006\u0002\bZR\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020#X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020#X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020#X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0004¢\u0006\u0002\n\u0000¨\u0006a"}, d2 = {"Lokhttp3/internal/ws/RealWebSocket;", "Lokhttp3/WebSocket;", "Lokhttp3/internal/ws/WebSocketReader$FrameCallback;", "originalRequest", "Lokhttp3/Request;", "listener", "Lokhttp3/WebSocketListener;", "random", "Ljava/util/Random;", "pingIntervalMillis", "", "(Lokhttp3/Request;Lokhttp3/WebSocketListener;Ljava/util/Random;J)V", "awaitingPong", "", "call", "Lokhttp3/Call;", "cancelFuture", "Ljava/util/concurrent/ScheduledFuture;", "enqueuedClose", "executor", "Ljava/util/concurrent/ScheduledExecutorService;", "failed", "key", "", "getListener$okhttp", "()Lokhttp3/WebSocketListener;", "messageAndCloseQueue", "Ljava/util/ArrayDeque;", "", "pongQueue", "Lokio/ByteString;", "queueSize", "reader", "Lokhttp3/internal/ws/WebSocketReader;", "receivedCloseCode", "", "receivedCloseReason", "receivedPingCount", "receivedPongCount", "sentPingCount", "streams", "Lokhttp3/internal/ws/RealWebSocket$Streams;", "writer", "Lokhttp3/internal/ws/WebSocketWriter;", "writerRunnable", "Ljava/lang/Runnable;", "awaitTermination", "", "timeout", "timeUnit", "Ljava/util/concurrent/TimeUnit;", "cancel", "checkUpgradeSuccess", "response", "Lokhttp3/Response;", "exchange", "Lokhttp3/internal/connection/Exchange;", "checkUpgradeSuccess$okhttp", "close", "code", "reason", "cancelAfterCloseMillis", "connect", "client", "Lokhttp3/OkHttpClient;", "failWebSocket", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "initReaderAndWriter", "name", "loopReader", "onReadClose", "onReadMessage", "text", "bytes", "onReadPing", "payload", "onReadPong", "pong", "processNextFrame", "request", "runWriter", "send", "data", "formatOpcode", "tearDown", "writeOneFrame", "writeOneFrame$okhttp", "writePingFrame", "writePingFrame$okhttp", "CancelRunnable", "Close", "Companion", "Message", "PingRunnable", "Streams", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class RealWebSocket implements WebSocket, FrameCallback {
    private static final long CANCEL_AFTER_CLOSE_MILLIS = 60000;
    public static final Companion Companion = new Companion();
    private static final long MAX_QUEUE_SIZE = 16777216;
    private static final List<Protocol> ONLY_HTTP1 = CollectionsKt__CollectionsJVMKt.listOf(Protocol.HTTP_1_1);
    private boolean awaitingPong;
    private Call call;
    private ScheduledFuture<?> cancelFuture;
    private boolean enqueuedClose;
    private ScheduledExecutorService executor;
    private boolean failed;
    private final String key;
    @NotNull
    private final WebSocketListener listener;
    private final ArrayDeque<Object> messageAndCloseQueue = new ArrayDeque();
    private final Request originalRequest;
    private final long pingIntervalMillis;
    private final ArrayDeque<ByteString> pongQueue = new ArrayDeque();
    private long queueSize;
    private final Random random;
    private WebSocketReader reader;
    private int receivedCloseCode = -1;
    private String receivedCloseReason;
    private int receivedPingCount;
    private int receivedPongCount;
    private int sentPingCount;
    private Streams streams;
    private WebSocketWriter writer;
    private final Runnable writerRunnable;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lokhttp3/internal/ws/RealWebSocket$Streams;", "Ljava/io/Closeable;", "client", "", "source", "Lokio/BufferedSource;", "sink", "Lokio/BufferedSink;", "(ZLokio/BufferedSource;Lokio/BufferedSink;)V", "getClient", "()Z", "getSink", "()Lokio/BufferedSink;", "getSource", "()Lokio/BufferedSource;", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static abstract class Streams implements Closeable {
        private final boolean client;
        @NotNull
        private final BufferedSink sink;
        @NotNull
        private final BufferedSource source;

        public Streams(boolean z, @NotNull BufferedSource bufferedSource, @NotNull BufferedSink bufferedSink) {
            Intrinsics.checkParameterIsNotNull(bufferedSource, LogConstants.ENTER_SOURCE);
            Intrinsics.checkParameterIsNotNull(bufferedSink, "sink");
            this.client = z;
            this.source = bufferedSource;
            this.sink = bufferedSink;
        }

        public final boolean getClient() {
            return this.client;
        }

        @NotNull
        public final BufferedSource getSource() {
            return this.source;
        }

        @NotNull
        public final BufferedSink getSink() {
            return this.sink;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/ws/RealWebSocket$CancelRunnable;", "Ljava/lang/Runnable;", "(Lokhttp3/internal/ws/RealWebSocket;)V", "run", "", "okhttp"}, k = 1, mv = {1, 1, 15})
    public final class CancelRunnable implements Runnable {
        public void run() {
            RealWebSocket.this.cancel();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lokhttp3/internal/ws/RealWebSocket$Close;", "", "code", "", "reason", "Lokio/ByteString;", "cancelAfterCloseMillis", "", "(ILokio/ByteString;J)V", "getCancelAfterCloseMillis", "()J", "getCode", "()I", "getReason", "()Lokio/ByteString;", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Close {
        private final long cancelAfterCloseMillis;
        private final int code;
        @Nullable
        private final ByteString reason;

        public Close(int i, @Nullable ByteString byteString, long j) {
            this.code = i;
            this.reason = byteString;
            this.cancelAfterCloseMillis = j;
        }

        public final int getCode() {
            return this.code;
        }

        @Nullable
        public final ByteString getReason() {
            return this.reason;
        }

        public final long getCancelAfterCloseMillis() {
            return this.cancelAfterCloseMillis;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lokhttp3/internal/ws/RealWebSocket$Companion;", "", "()V", "CANCEL_AFTER_CLOSE_MILLIS", "", "MAX_QUEUE_SIZE", "ONLY_HTTP1", "", "Lokhttp3/Protocol;", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lokhttp3/internal/ws/RealWebSocket$Message;", "", "formatOpcode", "", "data", "Lokio/ByteString;", "(ILokio/ByteString;)V", "getData", "()Lokio/ByteString;", "getFormatOpcode", "()I", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Message {
        @NotNull
        private final ByteString data;
        private final int formatOpcode;

        public Message(int i, @NotNull ByteString byteString) {
            Intrinsics.checkParameterIsNotNull(byteString, "data");
            this.formatOpcode = i;
            this.data = byteString;
        }

        public final int getFormatOpcode() {
            return this.formatOpcode;
        }

        @NotNull
        public final ByteString getData() {
            return this.data;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/ws/RealWebSocket$PingRunnable;", "Ljava/lang/Runnable;", "(Lokhttp3/internal/ws/RealWebSocket;)V", "run", "", "okhttp"}, k = 1, mv = {1, 1, 15})
    private final class PingRunnable implements Runnable {
        public void run() {
            RealWebSocket.this.writePingFrame$okhttp();
        }
    }

    public void onReadClose(int r5, @org.jetbrains.annotations.NotNull java.lang.String r6) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: Can't find block by offset: 0x005b in list [B:34:0x0058]
	at jadx.core.utils.BlockUtils.getBlockByOffset(BlockUtils.java:43)
	at jadx.core.dex.instructions.IfNode.initBlocks(IfNode.java:60)
	at jadx.core.dex.visitors.blocksmaker.BlockFinish.initBlocksInIfNodes(BlockFinish.java:48)
	at jadx.core.dex.visitors.blocksmaker.BlockFinish.visit(BlockFinish.java:33)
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
        r4 = this;
        r0 = "reason";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r6, r0);
        r0 = 1;
        r1 = -1;
        r2 = 0;
        if (r5 == r1) goto L_0x000c;
    L_0x000a:
        r3 = 1;
        goto L_0x000d;
    L_0x000c:
        r3 = 0;
    L_0x000d:
        if (r3 == 0) goto L_0x0072;
    L_0x000f:
        monitor-enter(r4);
        r3 = r4.receivedCloseCode;
        if (r3 != r1) goto L_0x0015;
    L_0x0014:
        goto L_0x0016;
    L_0x0015:
        r0 = 0;
    L_0x0016:
        if (r0 == 0) goto L_0x0063;
    L_0x0018:
        r4.receivedCloseCode = r5;
        r4.receivedCloseReason = r6;
        r0 = r4.enqueuedClose;
        r1 = 0;
        if (r0 == 0) goto L_0x0046;
    L_0x0021:
        r0 = r4.messageAndCloseQueue;
        r0 = r0.isEmpty();
        if (r0 == 0) goto L_0x0046;
    L_0x0029:
        r0 = r4.streams;
        r4.streams = r1;
        r1 = r4.cancelFuture;
        if (r1 == 0) goto L_0x003b;
    L_0x0031:
        r1 = r4.cancelFuture;
        if (r1 != 0) goto L_0x0038;
    L_0x0035:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x0038:
        r1.cancel(r2);
    L_0x003b:
        r1 = r4.executor;
        if (r1 != 0) goto L_0x0042;
    L_0x003f:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x0042:
        r1.shutdown();
        goto L_0x0047;
    L_0x0046:
        r0 = r1;
    L_0x0047:
        r1 = kotlin.Unit.INSTANCE;
        monitor-exit(r4);
        r1 = r4.listener;	 Catch:{ all -> 0x005c }
        r1.onClosing(r4, r5, r6);	 Catch:{ all -> 0x005c }
        if (r0 == 0) goto L_0x0056;	 Catch:{ all -> 0x005c }
    L_0x0051:
        r1 = r4.listener;	 Catch:{ all -> 0x005c }
        r1.onClosed(r4, r5, r6);	 Catch:{ all -> 0x005c }
    L_0x0056:
        if (r0 == 0) goto L_0x005b;
    L_0x0058:
        okhttp3.internal.Util.closeQuietly(r0);
    L_0x005b:
        return;
    L_0x005c:
        r5 = move-exception;
        if (r0 == 0) goto L_0x0062;
    L_0x005f:
        okhttp3.internal.Util.closeQuietly(r0);
    L_0x0062:
        throw r5;
    L_0x0063:
        r5 = "already closed";
        r6 = new java.lang.IllegalStateException;
        r5 = r5.toString();
        r6.<init>(r5);
        throw r6;
    L_0x006f:
        r5 = move-exception;
        monitor-exit(r4);
        throw r5;
    L_0x0072:
        r5 = new java.lang.IllegalArgumentException;
        r6 = "Failed requirement.";
        r6 = r6.toString();
        r5.<init>(r6);
        throw r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.RealWebSocket.onReadClose(int, java.lang.String):void");
    }

    public RealWebSocket(@NotNull Request request, @NotNull WebSocketListener webSocketListener, @NotNull Random random, long j) {
        Intrinsics.checkParameterIsNotNull(request, "originalRequest");
        Intrinsics.checkParameterIsNotNull(webSocketListener, "listener");
        Intrinsics.checkParameterIsNotNull(random, "random");
        this.originalRequest = request;
        this.listener = webSocketListener;
        this.random = random;
        this.pingIntervalMillis = j;
        if (Intrinsics.areEqual(HttpMethods.GET, this.originalRequest.method()) != null) {
            okio.ByteString.Companion companion = ByteString.Companion;
            byte[] bArr = new byte[16];
            this.random.nextBytes(bArr);
            this.key = okio.ByteString.Companion.of$default(companion, bArr, 0, 0, 3, null).base64();
            this.writerRunnable = new Runnable() {
                public final void run() {
                    while (this.writeOneFrame$okhttp()) {
                        try {
                        } catch (Exception e) {
                            this.failWebSocket(e, null);
                            return;
                        }
                    }
                }
            };
            return;
        }
        request = new StringBuilder();
        request.append("Request must be GET: ");
        request.append(this.originalRequest.method());
        throw new IllegalArgumentException(request.toString().toString());
    }

    @NotNull
    public final WebSocketListener getListener$okhttp() {
        return this.listener;
    }

    @NotNull
    public Request request() {
        return this.originalRequest;
    }

    public synchronized long queueSize() {
        return this.queueSize;
    }

    public void cancel() {
        Call call = this.call;
        if (call == null) {
            Intrinsics.throwNpe();
        }
        call.cancel();
    }

    public final void connect(@NotNull OkHttpClient okHttpClient) {
        Intrinsics.checkParameterIsNotNull(okHttpClient, "client");
        okHttpClient = okHttpClient.newBuilder().eventListener(EventListener.NONE).protocols(ONLY_HTTP1).build();
        String str = "Upgrade";
        Request build = this.originalRequest.newBuilder().header(str, "websocket").header("Connection", str).header("Sec-WebSocket-Key", this.key).header("Sec-WebSocket-Version", SessionUser.AUTH_LOU_FENG).build();
        this.call = RealCall.Companion.newRealCall(okHttpClient, build, true);
        okHttpClient = this.call;
        if (okHttpClient == null) {
            Intrinsics.throwNpe();
        }
        okHttpClient.enqueue(new RealWebSocket$connect$1(this, build));
    }

    public final void checkUpgradeSuccess$okhttp(@NotNull Response response, @Nullable Exchange exchange) throws IOException {
        Intrinsics.checkParameterIsNotNull(response, "response");
        if (response.code() == 101) {
            String header$default = Response.header$default(response, "Connection", null, 2, null);
            String str = "Upgrade";
            if (StringsKt__StringsJVMKt.equals(str, header$default, true)) {
                header$default = Response.header$default(response, str, null, 2, null);
                if (StringsKt__StringsJVMKt.equals("websocket", header$default, true)) {
                    Object header$default2 = Response.header$default(response, "Sec-WebSocket-Accept", null, 2, null);
                    okio.ByteString.Companion companion = ByteString.Companion;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this.key);
                    stringBuilder.append(WebSocketProtocol.ACCEPT_MAGIC);
                    Object base64 = companion.encodeUtf8(stringBuilder.toString()).sha1().base64();
                    if ((Intrinsics.areEqual(base64, header$default2) ^ 1) != 0) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Expected 'Sec-WebSocket-Accept' header value '");
                        stringBuilder.append(base64);
                        stringBuilder.append("' but was '");
                        stringBuilder.append(header$default2);
                        stringBuilder.append('\'');
                        throw new ProtocolException(stringBuilder.toString());
                    } else if (exchange == null) {
                        throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
                    } else {
                        return;
                    }
                }
                exchange = new StringBuilder();
                exchange.append("Expected 'Upgrade' header value 'websocket' but was '");
                exchange.append(header$default);
                exchange.append('\'');
                throw new ProtocolException(exchange.toString());
            }
            exchange = new StringBuilder();
            exchange.append("Expected 'Connection' header value 'Upgrade' but was '");
            exchange.append(header$default);
            exchange.append('\'');
            throw new ProtocolException(exchange.toString());
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Expected HTTP 101 response but was '");
        stringBuilder2.append(response.code());
        stringBuilder2.append(' ');
        stringBuilder2.append(response.message());
        stringBuilder2.append('\'');
        throw new ProtocolException(stringBuilder2.toString());
    }

    public final void initReaderAndWriter(@NotNull String str, @NotNull Streams streams) throws IOException {
        Intrinsics.checkParameterIsNotNull(str, "name");
        Intrinsics.checkParameterIsNotNull(streams, "streams");
        synchronized (this) {
            this.streams = streams;
            this.writer = new WebSocketWriter(streams.getClient(), streams.getSink(), this.random);
            this.executor = new ScheduledThreadPoolExecutor(1, Util.threadFactory(str, false));
            if (this.pingIntervalMillis != 0) {
                ScheduledExecutorService scheduledExecutorService = this.executor;
                if (scheduledExecutorService == null) {
                    Intrinsics.throwNpe();
                }
                scheduledExecutorService.scheduleAtFixedRate(new PingRunnable(), this.pingIntervalMillis, this.pingIntervalMillis, TimeUnit.MILLISECONDS);
            }
            if ((this.messageAndCloseQueue.isEmpty() ^ 1) != null) {
                runWriter();
            }
            str = Unit.INSTANCE;
        }
        this.reader = new WebSocketReader(streams.getClient(), streams.getSource(), this);
    }

    public final void loopReader() throws IOException {
        while (this.receivedCloseCode == -1) {
            WebSocketReader webSocketReader = this.reader;
            if (webSocketReader == null) {
                Intrinsics.throwNpe();
            }
            webSocketReader.processNextFrame();
        }
    }

    public final boolean processNextFrame() throws IOException {
        try {
            WebSocketReader webSocketReader = this.reader;
            if (webSocketReader == null) {
                Intrinsics.throwNpe();
            }
            webSocketReader.processNextFrame();
            if (this.receivedCloseCode == -1) {
                return true;
            }
            return false;
        } catch (Exception e) {
            failWebSocket(e, null);
            return false;
        }
    }

    public final void awaitTermination(int i, @NotNull TimeUnit timeUnit) throws InterruptedException {
        Intrinsics.checkParameterIsNotNull(timeUnit, "timeUnit");
        ScheduledExecutorService scheduledExecutorService = this.executor;
        if (scheduledExecutorService == null) {
            Intrinsics.throwNpe();
        }
        scheduledExecutorService.awaitTermination((long) i, timeUnit);
    }

    public final void tearDown() throws InterruptedException {
        ScheduledFuture scheduledFuture = this.cancelFuture;
        if (scheduledFuture != null) {
            if (scheduledFuture == null) {
                Intrinsics.throwNpe();
            }
            scheduledFuture.cancel(false);
        }
        ScheduledExecutorService scheduledExecutorService = this.executor;
        if (scheduledExecutorService == null) {
            Intrinsics.throwNpe();
        }
        scheduledExecutorService.shutdown();
        scheduledExecutorService = this.executor;
        if (scheduledExecutorService == null) {
            Intrinsics.throwNpe();
        }
        scheduledExecutorService.awaitTermination(10, TimeUnit.SECONDS);
    }

    public final synchronized int sentPingCount() {
        return this.sentPingCount;
    }

    public final synchronized int receivedPingCount() {
        return this.receivedPingCount;
    }

    public final synchronized int receivedPongCount() {
        return this.receivedPongCount;
    }

    public void onReadMessage(@NotNull String str) throws IOException {
        Intrinsics.checkParameterIsNotNull(str, "text");
        this.listener.onMessage((WebSocket) this, str);
    }

    public void onReadMessage(@NotNull ByteString byteString) throws IOException {
        Intrinsics.checkParameterIsNotNull(byteString, HttpHeaderValues.BYTES);
        this.listener.onMessage((WebSocket) this, byteString);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void onReadPing(@org.jetbrains.annotations.NotNull okio.ByteString r2) {
        /*
        r1 = this;
        monitor-enter(r1);
        r0 = "payload";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0);	 Catch:{ all -> 0x0029 }
        r0 = r1.failed;	 Catch:{ all -> 0x0029 }
        if (r0 != 0) goto L_0x0027;
    L_0x000a:
        r0 = r1.enqueuedClose;	 Catch:{ all -> 0x0029 }
        if (r0 == 0) goto L_0x0017;
    L_0x000e:
        r0 = r1.messageAndCloseQueue;	 Catch:{ all -> 0x0029 }
        r0 = r0.isEmpty();	 Catch:{ all -> 0x0029 }
        if (r0 == 0) goto L_0x0017;
    L_0x0016:
        goto L_0x0027;
    L_0x0017:
        r0 = r1.pongQueue;	 Catch:{ all -> 0x0029 }
        r0.add(r2);	 Catch:{ all -> 0x0029 }
        r1.runWriter();	 Catch:{ all -> 0x0029 }
        r2 = r1.receivedPingCount;	 Catch:{ all -> 0x0029 }
        r2 = r2 + 1;
        r1.receivedPingCount = r2;	 Catch:{ all -> 0x0029 }
        monitor-exit(r1);
        return;
    L_0x0027:
        monitor-exit(r1);
        return;
    L_0x0029:
        r2 = move-exception;
        monitor-exit(r1);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.RealWebSocket.onReadPing(okio.ByteString):void");
    }

    public synchronized void onReadPong(@NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, "payload");
        this.receivedPongCount++;
        this.awaitingPong = null;
    }

    public boolean send(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "text");
        return send(ByteString.Companion.encodeUtf8(str), 1);
    }

    public boolean send(@NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, HttpHeaderValues.BYTES);
        return send(byteString, 2);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final synchronized boolean send(okio.ByteString r7, int r8) {
        /*
        r6 = this;
        monitor-enter(r6);
        r0 = r6.failed;	 Catch:{ all -> 0x003e }
        r1 = 0;
        if (r0 != 0) goto L_0x003c;
    L_0x0006:
        r0 = r6.enqueuedClose;	 Catch:{ all -> 0x003e }
        if (r0 == 0) goto L_0x000b;
    L_0x000a:
        goto L_0x003c;
    L_0x000b:
        r2 = r6.queueSize;	 Catch:{ all -> 0x003e }
        r0 = r7.size();	 Catch:{ all -> 0x003e }
        r4 = (long) r0;	 Catch:{ all -> 0x003e }
        r2 = r2 + r4;
        r4 = 16777216; // 0x1000000 float:2.3509887E-38 double:8.289046E-317;
        r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1));
        if (r0 <= 0) goto L_0x0022;
    L_0x001a:
        r7 = 1001; // 0x3e9 float:1.403E-42 double:4.946E-321;
        r8 = 0;
        r6.close(r7, r8);	 Catch:{ all -> 0x003e }
        monitor-exit(r6);
        return r1;
    L_0x0022:
        r0 = r6.queueSize;	 Catch:{ all -> 0x003e }
        r2 = r7.size();	 Catch:{ all -> 0x003e }
        r2 = (long) r2;	 Catch:{ all -> 0x003e }
        r0 = r0 + r2;
        r6.queueSize = r0;	 Catch:{ all -> 0x003e }
        r0 = r6.messageAndCloseQueue;	 Catch:{ all -> 0x003e }
        r1 = new okhttp3.internal.ws.RealWebSocket$Message;	 Catch:{ all -> 0x003e }
        r1.<init>(r8, r7);	 Catch:{ all -> 0x003e }
        r0.add(r1);	 Catch:{ all -> 0x003e }
        r6.runWriter();	 Catch:{ all -> 0x003e }
        r7 = 1;
        monitor-exit(r6);
        return r7;
    L_0x003c:
        monitor-exit(r6);
        return r1;
    L_0x003e:
        r7 = move-exception;
        monitor-exit(r6);
        throw r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.RealWebSocket.send(okio.ByteString, int):boolean");
    }

    public final synchronized boolean pong(@NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, "payload");
        if (!this.failed) {
            if (!this.enqueuedClose || !this.messageAndCloseQueue.isEmpty()) {
                this.pongQueue.add(byteString);
                runWriter();
                return true;
            }
        }
        return null;
    }

    public boolean close(int i, @Nullable String str) {
        return close(i, str, 60000);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean close(int r9, @org.jetbrains.annotations.Nullable java.lang.String r10, long r11) {
        /*
        r8 = this;
        monitor-enter(r8);
        r0 = okhttp3.internal.ws.WebSocketProtocol.INSTANCE;	 Catch:{ all -> 0x0059 }
        r0.validateCloseCode(r9);	 Catch:{ all -> 0x0059 }
        r0 = 0;
        r1 = 0;
        r2 = 1;
        if (r10 == 0) goto L_0x003d;
    L_0x000b:
        r0 = okio.ByteString.Companion;	 Catch:{ all -> 0x0059 }
        r0 = r0.encodeUtf8(r10);	 Catch:{ all -> 0x0059 }
        r3 = r0.size();	 Catch:{ all -> 0x0059 }
        r3 = (long) r3;	 Catch:{ all -> 0x0059 }
        r5 = 123; // 0x7b float:1.72E-43 double:6.1E-322;
        r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1));
        if (r7 > 0) goto L_0x001e;
    L_0x001c:
        r3 = 1;
        goto L_0x001f;
    L_0x001e:
        r3 = 0;
    L_0x001f:
        if (r3 == 0) goto L_0x0022;
    L_0x0021:
        goto L_0x003d;
    L_0x0022:
        r9 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0059 }
        r9.<init>();	 Catch:{ all -> 0x0059 }
        r11 = "reason.size() > 123: ";
        r9.append(r11);	 Catch:{ all -> 0x0059 }
        r9.append(r10);	 Catch:{ all -> 0x0059 }
        r9 = r9.toString();	 Catch:{ all -> 0x0059 }
        r10 = new java.lang.IllegalArgumentException;	 Catch:{ all -> 0x0059 }
        r9 = r9.toString();	 Catch:{ all -> 0x0059 }
        r10.<init>(r9);	 Catch:{ all -> 0x0059 }
        throw r10;	 Catch:{ all -> 0x0059 }
    L_0x003d:
        r10 = r8.failed;	 Catch:{ all -> 0x0059 }
        if (r10 != 0) goto L_0x0057;
    L_0x0041:
        r10 = r8.enqueuedClose;	 Catch:{ all -> 0x0059 }
        if (r10 == 0) goto L_0x0046;
    L_0x0045:
        goto L_0x0057;
    L_0x0046:
        r8.enqueuedClose = r2;	 Catch:{ all -> 0x0059 }
        r10 = r8.messageAndCloseQueue;	 Catch:{ all -> 0x0059 }
        r1 = new okhttp3.internal.ws.RealWebSocket$Close;	 Catch:{ all -> 0x0059 }
        r1.<init>(r9, r0, r11);	 Catch:{ all -> 0x0059 }
        r10.add(r1);	 Catch:{ all -> 0x0059 }
        r8.runWriter();	 Catch:{ all -> 0x0059 }
        monitor-exit(r8);
        return r2;
    L_0x0057:
        monitor-exit(r8);
        return r1;
    L_0x0059:
        r9 = move-exception;
        monitor-exit(r8);
        throw r9;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.RealWebSocket.close(int, java.lang.String, long):boolean");
    }

    private final void runWriter() {
        boolean holdsLock = Thread.holdsLock(this);
        if (_Assertions.ENABLED) {
            if (!holdsLock) {
                throw new AssertionError("Assertion failed");
            }
        }
        ScheduledExecutorService scheduledExecutorService = this.executor;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.execute(this.writerRunnable);
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean writeOneFrame$okhttp() throws java.io.IOException {
        /*
        r11 = this;
        monitor-enter(r11);
        r0 = r11.failed;	 Catch:{ all -> 0x00da }
        r1 = 0;
        if (r0 == 0) goto L_0x0008;
    L_0x0006:
        monitor-exit(r11);
        return r1;
    L_0x0008:
        r0 = r11.writer;	 Catch:{ all -> 0x00da }
        r2 = r11.pongQueue;	 Catch:{ all -> 0x00da }
        r2 = r2.poll();	 Catch:{ all -> 0x00da }
        r2 = (okio.ByteString) r2;	 Catch:{ all -> 0x00da }
        r3 = -1;
        r4 = 0;
        if (r2 != 0) goto L_0x0058;
    L_0x0016:
        r5 = r11.messageAndCloseQueue;	 Catch:{ all -> 0x00da }
        r5 = r5.poll();	 Catch:{ all -> 0x00da }
        r6 = r5 instanceof okhttp3.internal.ws.RealWebSocket.Close;	 Catch:{ all -> 0x00da }
        if (r6 == 0) goto L_0x0052;
    L_0x0020:
        r1 = r11.receivedCloseCode;	 Catch:{ all -> 0x00da }
        r6 = r11.receivedCloseReason;	 Catch:{ all -> 0x00da }
        if (r1 == r3) goto L_0x0036;
    L_0x0026:
        r3 = r11.streams;	 Catch:{ all -> 0x00da }
        r11.streams = r4;	 Catch:{ all -> 0x00da }
        r4 = r11.executor;	 Catch:{ all -> 0x00da }
        if (r4 != 0) goto L_0x0031;
    L_0x002e:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x00da }
    L_0x0031:
        r4.shutdown();	 Catch:{ all -> 0x00da }
        r4 = r3;
        goto L_0x005b;
    L_0x0036:
        r3 = r11.executor;	 Catch:{ all -> 0x00da }
        if (r3 != 0) goto L_0x003d;
    L_0x003a:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x00da }
    L_0x003d:
        r7 = new okhttp3.internal.ws.RealWebSocket$CancelRunnable;	 Catch:{ all -> 0x00da }
        r7.<init>();	 Catch:{ all -> 0x00da }
        r8 = r5;
        r8 = (okhttp3.internal.ws.RealWebSocket.Close) r8;	 Catch:{ all -> 0x00da }
        r8 = r8.getCancelAfterCloseMillis();	 Catch:{ all -> 0x00da }
        r10 = java.util.concurrent.TimeUnit.MILLISECONDS;	 Catch:{ all -> 0x00da }
        r3 = r3.schedule(r7, r8, r10);	 Catch:{ all -> 0x00da }
        r11.cancelFuture = r3;	 Catch:{ all -> 0x00da }
        goto L_0x005b;
    L_0x0052:
        if (r5 != 0) goto L_0x0056;
    L_0x0054:
        monitor-exit(r11);
        return r1;
    L_0x0056:
        r6 = r4;
        goto L_0x005a;
    L_0x0058:
        r5 = r4;
        r6 = r5;
    L_0x005a:
        r1 = -1;
    L_0x005b:
        r3 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00da }
        monitor-exit(r11);
        if (r2 == 0) goto L_0x0069;
    L_0x0060:
        if (r0 != 0) goto L_0x0065;
    L_0x0062:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x00d3 }
    L_0x0065:
        r0.writePong(r2);	 Catch:{ all -> 0x00d3 }
        goto L_0x00c6;
    L_0x0069:
        r2 = r5 instanceof okhttp3.internal.ws.RealWebSocket.Message;	 Catch:{ all -> 0x00d3 }
        if (r2 == 0) goto L_0x00a4;
    L_0x006d:
        r1 = r5;
        r1 = (okhttp3.internal.ws.RealWebSocket.Message) r1;	 Catch:{ all -> 0x00d3 }
        r1 = r1.getData();	 Catch:{ all -> 0x00d3 }
        if (r0 != 0) goto L_0x0079;
    L_0x0076:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x00d3 }
    L_0x0079:
        r5 = (okhttp3.internal.ws.RealWebSocket.Message) r5;	 Catch:{ all -> 0x00d3 }
        r2 = r5.getFormatOpcode();	 Catch:{ all -> 0x00d3 }
        r3 = r1.size();	 Catch:{ all -> 0x00d3 }
        r5 = (long) r3;	 Catch:{ all -> 0x00d3 }
        r0 = r0.newMessageSink(r2, r5);	 Catch:{ all -> 0x00d3 }
        r0 = okio.Okio.buffer(r0);	 Catch:{ all -> 0x00d3 }
        r0.write(r1);	 Catch:{ all -> 0x00d3 }
        r0.close();	 Catch:{ all -> 0x00d3 }
        monitor-enter(r11);	 Catch:{ all -> 0x00d3 }
        r2 = r11.queueSize;	 Catch:{ all -> 0x00a1 }
        r0 = r1.size();	 Catch:{ all -> 0x00a1 }
        r0 = (long) r0;	 Catch:{ all -> 0x00a1 }
        r2 = r2 - r0;
        r11.queueSize = r2;	 Catch:{ all -> 0x00a1 }
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00a1 }
        monitor-exit(r11);	 Catch:{ all -> 0x00d3 }
        goto L_0x00c6;
    L_0x00a1:
        r0 = move-exception;
        monitor-exit(r11);	 Catch:{ all -> 0x00d3 }
        throw r0;	 Catch:{ all -> 0x00d3 }
    L_0x00a4:
        r2 = r5 instanceof okhttp3.internal.ws.RealWebSocket.Close;	 Catch:{ all -> 0x00d3 }
        if (r2 == 0) goto L_0x00cd;
    L_0x00a8:
        r5 = (okhttp3.internal.ws.RealWebSocket.Close) r5;	 Catch:{ all -> 0x00d3 }
        if (r0 != 0) goto L_0x00af;
    L_0x00ac:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x00d3 }
    L_0x00af:
        r2 = r5.getCode();	 Catch:{ all -> 0x00d3 }
        r3 = r5.getReason();	 Catch:{ all -> 0x00d3 }
        r0.writeClose(r2, r3);	 Catch:{ all -> 0x00d3 }
        if (r4 == 0) goto L_0x00c6;
    L_0x00bc:
        r0 = r11.listener;	 Catch:{ all -> 0x00d3 }
        if (r6 != 0) goto L_0x00c3;
    L_0x00c0:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x00d3 }
    L_0x00c3:
        r0.onClosed(r11, r1, r6);	 Catch:{ all -> 0x00d3 }
    L_0x00c6:
        r0 = 1;
        if (r4 == 0) goto L_0x00cc;
    L_0x00c9:
        okhttp3.internal.Util.closeQuietly(r4);
    L_0x00cc:
        return r0;
    L_0x00cd:
        r0 = new java.lang.AssertionError;	 Catch:{ all -> 0x00d3 }
        r0.<init>();	 Catch:{ all -> 0x00d3 }
        throw r0;	 Catch:{ all -> 0x00d3 }
    L_0x00d3:
        r0 = move-exception;
        if (r4 == 0) goto L_0x00d9;
    L_0x00d6:
        okhttp3.internal.Util.closeQuietly(r4);
    L_0x00d9:
        throw r0;
    L_0x00da:
        r0 = move-exception;
        monitor-exit(r11);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.RealWebSocket.writeOneFrame$okhttp():boolean");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void writePingFrame$okhttp() {
        /*
        r7 = this;
        monitor-enter(r7);
        r0 = r7.failed;	 Catch:{ all -> 0x005a }
        if (r0 == 0) goto L_0x0007;
    L_0x0005:
        monitor-exit(r7);
        return;
    L_0x0007:
        r0 = r7.writer;	 Catch:{ all -> 0x005a }
        r1 = r7.awaitingPong;	 Catch:{ all -> 0x005a }
        r2 = -1;
        if (r1 == 0) goto L_0x0011;
    L_0x000e:
        r1 = r7.sentPingCount;	 Catch:{ all -> 0x005a }
        goto L_0x0012;
    L_0x0011:
        r1 = -1;
    L_0x0012:
        r3 = r7.sentPingCount;	 Catch:{ all -> 0x005a }
        r4 = 1;
        r3 = r3 + r4;
        r7.sentPingCount = r3;	 Catch:{ all -> 0x005a }
        r7.awaitingPong = r4;	 Catch:{ all -> 0x005a }
        r3 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x005a }
        monitor-exit(r7);
        r3 = 0;
        if (r1 == r2) goto L_0x004a;
    L_0x0020:
        r0 = new java.net.SocketTimeoutException;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r5 = "sent ping but didn't receive pong within ";
        r2.append(r5);
        r5 = r7.pingIntervalMillis;
        r2.append(r5);
        r5 = "ms (after ";
        r2.append(r5);
        r1 = r1 - r4;
        r2.append(r1);
        r1 = " successful ping/pongs)";
        r2.append(r1);
        r1 = r2.toString();
        r0.<init>(r1);
        r7.failWebSocket(r0, r3);
        return;
    L_0x004a:
        if (r0 != 0) goto L_0x004f;
    L_0x004c:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ IOException -> 0x0055 }
    L_0x004f:
        r1 = okio.ByteString.EMPTY;	 Catch:{ IOException -> 0x0055 }
        r0.writePing(r1);	 Catch:{ IOException -> 0x0055 }
        goto L_0x0059;
    L_0x0055:
        r0 = move-exception;
        r7.failWebSocket(r0, r3);
    L_0x0059:
        return;
    L_0x005a:
        r0 = move-exception;
        monitor-exit(r7);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.RealWebSocket.writePingFrame$okhttp():void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void failWebSocket(@org.jetbrains.annotations.NotNull java.lang.Exception r4, @org.jetbrains.annotations.Nullable okhttp3.Response r5) {
        /*
        r3 = this;
        r0 = "e";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r4, r0);
        monitor-enter(r3);
        r0 = r3.failed;	 Catch:{ all -> 0x0038 }
        if (r0 == 0) goto L_0x000c;
    L_0x000a:
        monitor-exit(r3);
        return;
    L_0x000c:
        r0 = 1;
        r3.failed = r0;	 Catch:{ all -> 0x0038 }
        r0 = r3.streams;	 Catch:{ all -> 0x0038 }
        r1 = 0;
        r3.streams = r1;	 Catch:{ all -> 0x0038 }
        r1 = r3.cancelFuture;	 Catch:{ all -> 0x0038 }
        if (r1 == 0) goto L_0x001c;
    L_0x0018:
        r2 = 0;
        r1.cancel(r2);	 Catch:{ all -> 0x0038 }
    L_0x001c:
        r1 = r3.executor;	 Catch:{ all -> 0x0038 }
        if (r1 == 0) goto L_0x0025;
    L_0x0020:
        r1.shutdown();	 Catch:{ all -> 0x0038 }
        r1 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0038 }
    L_0x0025:
        monitor-exit(r3);
        r1 = r3.listener;	 Catch:{ all -> 0x0031 }
        r1.onFailure(r3, r4, r5);	 Catch:{ all -> 0x0031 }
        if (r0 == 0) goto L_0x0030;
    L_0x002d:
        okhttp3.internal.Util.closeQuietly(r0);
    L_0x0030:
        return;
    L_0x0031:
        r4 = move-exception;
        if (r0 == 0) goto L_0x0037;
    L_0x0034:
        okhttp3.internal.Util.closeQuietly(r0);
    L_0x0037:
        throw r4;
    L_0x0038:
        r4 = move-exception;
        monitor-exit(r3);
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.RealWebSocket.failWebSocket(java.lang.Exception, okhttp3.Response):void");
    }
}
