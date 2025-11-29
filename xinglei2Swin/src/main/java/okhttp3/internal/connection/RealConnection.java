package okhttp3.internal.connection;

import androidx.core.app.NotificationCompat;
import com.seven.movie.smallweb.plugin.AppToolsPlugin;
import io.reactivex.annotations.SchedulerSupport;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Proxy.Type;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownServiceException;
import java.security.Principal;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin._Assertions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.CertificatePinner;
import okhttp3.Connection;
import okhttp3.ConnectionSpec;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Interceptor.Chain;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Request$Builder;
import okhttp3.Response;
import okhttp3.Response$Builder;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.Version;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http1.Http1ExchangeCodec;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2Connection.Builder;
import okhttp3.internal.http2.Http2Connection.Listener;
import okhttp3.internal.http2.Http2ExchangeCodec;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.tls.OkHostnameVerifier;
import okhttp3.internal.ws.RealWebSocket.Streams;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import org.eclipse.jetty.http.HttpHeaders;
import org.eclipse.jetty.http.HttpMethods;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 p2\u00020\u00012\u00020\u0002:\u0001pB\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0006\u00105\u001a\u000206J>\u00107\u001a\u0002062\u0006\u00108\u001a\u00020\t2\u0006\u00109\u001a\u00020\t2\u0006\u0010:\u001a\u00020\t2\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\u00172\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@J(\u0010A\u001a\u0002062\u0006\u00108\u001a\u00020\t2\u0006\u00109\u001a\u00020\t2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@H\u0002J\u0010\u0010B\u001a\u0002062\u0006\u0010C\u001a\u00020DH\u0002J0\u0010E\u001a\u0002062\u0006\u00108\u001a\u00020\t2\u0006\u00109\u001a\u00020\t2\u0006\u0010:\u001a\u00020\t2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@H\u0002J*\u0010F\u001a\u0004\u0018\u00010G2\u0006\u00109\u001a\u00020\t2\u0006\u0010:\u001a\u00020\t2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020JH\u0002J\b\u0010K\u001a\u00020GH\u0002J(\u0010L\u001a\u0002062\u0006\u0010C\u001a\u00020D2\u0006\u0010;\u001a\u00020\t2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@H\u0002J\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J%\u0010M\u001a\u00020\u00172\u0006\u0010N\u001a\u00020O2\u000e\u0010P\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010QH\u0000¢\u0006\u0002\bRJ\u000e\u0010S\u001a\u00020\u00172\u0006\u0010T\u001a\u00020\u0017J\u001d\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020ZH\u0000¢\u0006\u0002\b[J\u0015\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020_H\u0000¢\u0006\u0002\b`J\u0006\u0010\u0019\u001a\u000206J\u0010\u0010a\u001a\u0002062\u0006\u0010b\u001a\u00020\u000fH\u0016J\u0010\u0010c\u001a\u0002062\u0006\u0010d\u001a\u00020eH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0016\u0010f\u001a\u00020\u00172\f\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00060QH\u0002J\b\u0010)\u001a\u00020 H\u0016J\u0010\u0010h\u001a\u0002062\u0006\u0010;\u001a\u00020\tH\u0002J\u000e\u0010i\u001a\u00020\u00172\u0006\u0010I\u001a\u00020JJ\b\u0010j\u001a\u00020kH\u0016J\u0017\u0010l\u001a\u0002062\b\u0010m\u001a\u0004\u0018\u00010nH\u0000¢\u0006\u0002\boR\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0017X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0018\"\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010,\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010$\"\u0004\b.\u0010&R\u001d\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020100¢\u0006\b\n\u0000\u001a\u0004\b3\u00104¨\u0006q"}, d2 = {"Lokhttp3/internal/connection/RealConnection;", "Lokhttp3/internal/http2/Http2Connection$Listener;", "Lokhttp3/Connection;", "connectionPool", "Lokhttp3/internal/connection/RealConnectionPool;", "route", "Lokhttp3/Route;", "(Lokhttp3/internal/connection/RealConnectionPool;Lokhttp3/Route;)V", "allocationLimit", "", "getConnectionPool", "()Lokhttp3/internal/connection/RealConnectionPool;", "handshake", "Lokhttp3/Handshake;", "http2Connection", "Lokhttp3/internal/http2/Http2Connection;", "idleAtNanos", "", "getIdleAtNanos$okhttp", "()J", "setIdleAtNanos$okhttp", "(J)V", "isMultiplexed", "", "()Z", "noNewExchanges", "getNoNewExchanges", "setNoNewExchanges", "(Z)V", "protocol", "Lokhttp3/Protocol;", "rawSocket", "Ljava/net/Socket;", "refusedStreamCount", "routeFailureCount", "getRouteFailureCount$okhttp", "()I", "setRouteFailureCount$okhttp", "(I)V", "sink", "Lokio/BufferedSink;", "socket", "source", "Lokio/BufferedSource;", "successCount", "getSuccessCount$okhttp", "setSuccessCount$okhttp", "transmitters", "", "Ljava/lang/ref/Reference;", "Lokhttp3/internal/connection/Transmitter;", "getTransmitters", "()Ljava/util/List;", "cancel", "", "connect", "connectTimeout", "readTimeout", "writeTimeout", "pingIntervalMillis", "connectionRetryEnabled", "call", "Lokhttp3/Call;", "eventListener", "Lokhttp3/EventListener;", "connectSocket", "connectTls", "connectionSpecSelector", "Lokhttp3/internal/connection/ConnectionSpecSelector;", "connectTunnel", "createTunnel", "Lokhttp3/Request;", "tunnelRequest", "url", "Lokhttp3/HttpUrl;", "createTunnelRequest", "establishProtocol", "isEligible", "address", "Lokhttp3/Address;", "routes", "", "isEligible$okhttp", "isHealthy", "doExtensiveChecks", "newCodec", "Lokhttp3/internal/http/ExchangeCodec;", "client", "Lokhttp3/OkHttpClient;", "chain", "Lokhttp3/Interceptor$Chain;", "newCodec$okhttp", "newWebSocketStreams", "Lokhttp3/internal/ws/RealWebSocket$Streams;", "exchange", "Lokhttp3/internal/connection/Exchange;", "newWebSocketStreams$okhttp", "onSettings", "connection", "onStream", "stream", "Lokhttp3/internal/http2/Http2Stream;", "routeMatchesAny", "candidates", "startHttp2", "supportsUrl", "toString", "", "trackFailure", "e", "Ljava/io/IOException;", "trackFailure$okhttp", "Companion", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class RealConnection extends Listener implements Connection {
    public static final Companion Companion = new Companion();
    private static final int MAX_TUNNEL_ATTEMPTS = 21;
    private static final String NPE_THROW_WITH_NULL = "throw with null exception";
    private int allocationLimit = 1;
    @NotNull
    private final RealConnectionPool connectionPool;
    private Handshake handshake;
    private Http2Connection http2Connection;
    private long idleAtNanos = -1;
    private boolean noNewExchanges;
    private Protocol protocol;
    private Socket rawSocket;
    private int refusedStreamCount;
    private final Route route;
    private int routeFailureCount;
    private BufferedSink sink;
    private Socket socket;
    private BufferedSource source;
    private int successCount;
    @NotNull
    private final List<Reference<Transmitter>> transmitters = new ArrayList();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lokhttp3/internal/connection/RealConnection$Companion;", "", "()V", "MAX_TUNNEL_ATTEMPTS", "", "NPE_THROW_WITH_NULL", "", "newTestConnection", "Lokhttp3/internal/connection/RealConnection;", "connectionPool", "Lokhttp3/internal/connection/RealConnectionPool;", "route", "Lokhttp3/Route;", "socket", "Ljava/net/Socket;", "idleAtNanos", "", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final RealConnection newTestConnection(@NotNull RealConnectionPool realConnectionPool, @NotNull Route route, @NotNull Socket socket, long j) {
            Intrinsics.checkParameterIsNotNull(realConnectionPool, "connectionPool");
            Intrinsics.checkParameterIsNotNull(route, "route");
            Intrinsics.checkParameterIsNotNull(socket, "socket");
            RealConnection realConnection = new RealConnection(realConnectionPool, route);
            realConnection.socket = socket;
            realConnection.setIdleAtNanos$okhttp(j);
            return realConnection;
        }
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[Type.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = new int[ErrorCode.values().length];

        static {
            $EnumSwitchMapping$0[Type.DIRECT.ordinal()] = 1;
            $EnumSwitchMapping$0[Type.HTTP.ordinal()] = 2;
            $EnumSwitchMapping$1[ErrorCode.REFUSED_STREAM.ordinal()] = 1;
            $EnumSwitchMapping$1[ErrorCode.CANCEL.ordinal()] = 2;
        }
    }

    @NotNull
    public final RealConnectionPool getConnectionPool() {
        return this.connectionPool;
    }

    public RealConnection(@NotNull RealConnectionPool realConnectionPool, @NotNull Route route) {
        Intrinsics.checkParameterIsNotNull(realConnectionPool, "connectionPool");
        Intrinsics.checkParameterIsNotNull(route, "route");
        this.connectionPool = realConnectionPool;
        this.route = route;
    }

    public final boolean getNoNewExchanges() {
        return this.noNewExchanges;
    }

    public final void setNoNewExchanges(boolean z) {
        this.noNewExchanges = z;
    }

    public final int getRouteFailureCount$okhttp() {
        return this.routeFailureCount;
    }

    public final void setRouteFailureCount$okhttp(int i) {
        this.routeFailureCount = i;
    }

    public final int getSuccessCount$okhttp() {
        return this.successCount;
    }

    public final void setSuccessCount$okhttp(int i) {
        this.successCount = i;
    }

    @NotNull
    public final List<Reference<Transmitter>> getTransmitters() {
        return this.transmitters;
    }

    public final long getIdleAtNanos$okhttp() {
        return this.idleAtNanos;
    }

    public final void setIdleAtNanos$okhttp(long j) {
        this.idleAtNanos = j;
    }

    public final boolean isMultiplexed() {
        return this.http2Connection != null;
    }

    public final void noNewExchanges() {
        int holdsLock = Thread.holdsLock(this.connectionPool) ^ 1;
        if (_Assertions.ENABLED) {
            if (holdsLock == 0) {
                throw new AssertionError("Assertion failed");
            }
        }
        synchronized (this.connectionPool) {
            this.noNewExchanges = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void connect(int i, int i2, int i3, int i4, boolean z, @NotNull Call call, @NotNull EventListener eventListener) {
        IOException e;
        int i5;
        Socket socket;
        Call call2 = call;
        EventListener eventListener2 = eventListener;
        Intrinsics.checkParameterIsNotNull(call2, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkParameterIsNotNull(eventListener2, "eventListener");
        if ((this.protocol == null ? 1 : null) != null) {
            List connectionSpecs = r7.route.address().connectionSpecs();
            ConnectionSpecSelector connectionSpecSelector = new ConnectionSpecSelector(connectionSpecs);
            if (r7.route.address().sslSocketFactory() == null) {
                if (connectionSpecs.contains(ConnectionSpec.CLEARTEXT)) {
                    String host = r7.route.address().url().host();
                    if (!Platform.Companion.get().isCleartextTrafficPermitted(host)) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("CLEARTEXT communication to ");
                        stringBuilder.append(host);
                        stringBuilder.append(" not permitted by network security policy");
                        throw new RouteException(new UnknownServiceException(stringBuilder.toString()));
                    }
                } else {
                    throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
                }
            } else if (r7.route.address().protocols().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
                throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
            }
            RouteException routeException = null;
            while (true) {
                int i6;
                int i7;
                try {
                    if (r7.route.requiresTunnel()) {
                        connectTunnel(i, i2, i3, call, eventListener);
                        if (r7.rawSocket == null) {
                            break;
                        }
                        i6 = i;
                        i7 = i2;
                    } else {
                        try {
                            connectSocket(i, i2, call2, eventListener2);
                        } catch (IOException e2) {
                            e = e2;
                            i5 = i4;
                            socket = r7.socket;
                            if (socket != null) {
                                Util.closeQuietly(socket);
                            }
                            socket = r7.rawSocket;
                            if (socket != null) {
                                Util.closeQuietly(socket);
                            }
                            r7.socket = null;
                            r7.rawSocket = null;
                            r7.source = null;
                            r7.sink = null;
                            r7.handshake = null;
                            r7.protocol = null;
                            r7.http2Connection = null;
                            eventListener.connectFailed(call, r7.route.socketAddress(), r7.route.proxy(), null, e);
                            if (routeException != null) {
                                routeException.addConnectException(e);
                            } else {
                                routeException = new RouteException(e);
                            }
                            if (!z) {
                                break;
                            }
                            break;
                            throw routeException;
                        }
                    }
                    try {
                        establishProtocol(connectionSpecSelector, i4, call2, eventListener2);
                        eventListener2.connectEnd(call2, r7.route.socketAddress(), r7.route.proxy(), r7.protocol);
                        break;
                    } catch (IOException e3) {
                        e = e3;
                    }
                } catch (IOException e4) {
                    e = e4;
                    i6 = i;
                    i7 = i2;
                    i5 = i4;
                    socket = r7.socket;
                    if (socket != null) {
                        Util.closeQuietly(socket);
                    }
                    socket = r7.rawSocket;
                    if (socket != null) {
                        Util.closeQuietly(socket);
                    }
                    r7.socket = null;
                    r7.rawSocket = null;
                    r7.source = null;
                    r7.sink = null;
                    r7.handshake = null;
                    r7.protocol = null;
                    r7.http2Connection = null;
                    eventListener.connectFailed(call, r7.route.socketAddress(), r7.route.proxy(), null, e);
                    if (routeException != null) {
                        routeException = new RouteException(e);
                    } else {
                        routeException.addConnectException(e);
                    }
                    if (!z || !connectionSpecSelector.connectionFailed(e)) {
                        throw routeException;
                    }
                }
            }
            if (r7.route.requiresTunnel()) {
                if (r7.rawSocket == null) {
                    throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
                }
            }
            Http2Connection http2Connection = r7.http2Connection;
            if (http2Connection != null) {
                synchronized (r7.connectionPool) {
                    r7.allocationLimit = http2Connection.maxConcurrentStreams();
                    Unit unit = Unit.INSTANCE;
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("already connected".toString());
    }

    private final void connectTunnel(int i, int i2, int i3, Call call, EventListener eventListener) throws IOException {
        Request createTunnelRequest = createTunnelRequest();
        HttpUrl url = createTunnelRequest.url();
        int i4 = 0;
        while (i4 < 21) {
            connectSocket(i, i2, call, eventListener);
            createTunnelRequest = createTunnel(i2, i3, createTunnelRequest, url);
            if (createTunnelRequest != null) {
                Socket socket = this.rawSocket;
                if (socket != null) {
                    Util.closeQuietly(socket);
                }
                this.rawSocket = null;
                this.sink = null;
                this.source = null;
                eventListener.connectEnd(call, this.route.socketAddress(), this.route.proxy(), null);
                i4++;
            } else {
                return;
            }
        }
    }

    private final void connectSocket(int i, int i2, Call call, EventListener eventListener) throws IOException {
        Socket createSocket;
        Proxy proxy = this.route.proxy();
        Address address = this.route.address();
        Type type = proxy.type();
        if (type != null) {
            int i3 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            if (i3 == 1 || i3 == 2) {
                createSocket = address.socketFactory().createSocket();
                if (createSocket == null) {
                    Intrinsics.throwNpe();
                }
                this.rawSocket = createSocket;
                eventListener.connectStart(call, this.route.socketAddress(), proxy);
                createSocket.setSoTimeout(i2);
                Platform.Companion.get().connectSocket(createSocket, this.route.socketAddress(), i);
                this.source = Okio.buffer(Okio.source(createSocket));
                this.sink = Okio.buffer(Okio.sink(createSocket));
            }
        }
        createSocket = new Socket(proxy);
        this.rawSocket = createSocket;
        eventListener.connectStart(call, this.route.socketAddress(), proxy);
        createSocket.setSoTimeout(i2);
        try {
            Platform.Companion.get().connectSocket(createSocket, this.route.socketAddress(), i);
            try {
                this.source = Okio.buffer(Okio.source(createSocket));
                this.sink = Okio.buffer(Okio.sink(createSocket));
            } catch (int i4) {
                if (Intrinsics.areEqual(i4.getMessage(), NPE_THROW_WITH_NULL) != 0) {
                    throw new IOException(i4);
                }
            }
        } catch (int i42) {
            call = new StringBuilder();
            call.append("Failed to connect to ");
            call.append(this.route.socketAddress());
            i2 = new ConnectException(call.toString());
            i2.initCause(i42);
            throw i2;
        }
    }

    private final void establishProtocol(ConnectionSpecSelector connectionSpecSelector, int i, Call call, EventListener eventListener) throws IOException {
        if (this.route.address().sslSocketFactory() != null) {
            eventListener.secureConnectStart(call);
            connectTls(connectionSpecSelector);
            eventListener.secureConnectEnd(call, this.handshake);
            if (this.protocol == Protocol.HTTP_2) {
                startHttp2(i);
            }
        } else if (this.route.address().protocols().contains(Protocol.H2_PRIOR_KNOWLEDGE) != null) {
            this.socket = this.rawSocket;
            this.protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            startHttp2(i);
        } else {
            this.socket = this.rawSocket;
            this.protocol = Protocol.HTTP_1_1;
        }
    }

    private final void startHttp2(int i) throws IOException {
        Socket socket = this.socket;
        if (socket == null) {
            Intrinsics.throwNpe();
        }
        BufferedSource bufferedSource = this.source;
        if (bufferedSource == null) {
            Intrinsics.throwNpe();
        }
        BufferedSink bufferedSink = this.sink;
        if (bufferedSink == null) {
            Intrinsics.throwNpe();
        }
        socket.setSoTimeout(0);
        i = new Builder(true).socket(socket, this.route.address().url().host(), bufferedSource, bufferedSink).listener(this).pingIntervalMillis(i).build();
        this.http2Connection = i;
        Http2Connection.start$default(i, false, 1, null);
    }

    private final void connectTls(ConnectionSpecSelector connectionSpecSelector) throws IOException {
        Socket socket;
        Address address = this.route.address();
        SSLSocketFactory sslSocketFactory = address.sslSocketFactory();
        String str = null;
        if (sslSocketFactory == null) {
            try {
                Intrinsics.throwNpe();
            } catch (Throwable th) {
                connectionSpecSelector = th;
                socket = null;
                if (socket != null) {
                    Platform.Companion.get().afterHandshake(socket);
                }
                if (socket != null) {
                    Util.closeQuietly(socket);
                }
                throw connectionSpecSelector;
            }
        }
        socket = sslSocketFactory.createSocket(this.rawSocket, address.url().host(), address.url().port(), true);
        if (socket != null) {
            socket = (SSLSocket) socket;
            try {
                connectionSpecSelector = connectionSpecSelector.configureSecureSocket(socket);
                if (connectionSpecSelector.supportsTlsExtensions()) {
                    Platform.Companion.get().configureTlsExtensions(socket, address.url().host(), address.protocols());
                }
                socket.startHandshake();
                SSLSession session = socket.getSession();
                okhttp3.Handshake.Companion companion = Handshake.Companion;
                Intrinsics.checkExpressionValueIsNotNull(session, "sslSocketSession");
                Handshake handshake = companion.get(session);
                HostnameVerifier hostnameVerifier = address.hostnameVerifier();
                if (hostnameVerifier == null) {
                    Intrinsics.throwNpe();
                }
                if (hostnameVerifier.verify(address.url().host(), session)) {
                    CertificatePinner certificatePinner = address.certificatePinner();
                    if (certificatePinner == null) {
                        Intrinsics.throwNpe();
                    }
                    this.handshake = new Handshake(handshake.tlsVersion(), handshake.cipherSuite(), handshake.localCertificates(), new RealConnection$connectTls$1(certificatePinner, handshake, address));
                    certificatePinner.check$okhttp(address.url().host(), new RealConnection$connectTls$2(this));
                    if (connectionSpecSelector.supportsTlsExtensions() != null) {
                        str = Platform.Companion.get().getSelectedProtocol(socket);
                    }
                    this.socket = socket;
                    this.source = Okio.buffer(Okio.source(socket));
                    this.sink = Okio.buffer(Okio.sink(socket));
                    this.protocol = str != null ? Protocol.Companion.get(str) : Protocol.HTTP_1_1;
                    if (socket != null) {
                        Platform.Companion.get().afterHandshake(socket);
                        return;
                    }
                    return;
                }
                connectionSpecSelector = handshake.peerCertificates();
                if ((connectionSpecSelector.isEmpty() ^ 1) != 0) {
                    connectionSpecSelector = connectionSpecSelector.get(0);
                    if (connectionSpecSelector == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                    }
                    X509Certificate x509Certificate = (X509Certificate) connectionSpecSelector;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("\n              |Hostname ");
                    stringBuilder.append(address.url().host());
                    stringBuilder.append(" not verified:\n              |    certificate: ");
                    stringBuilder.append(CertificatePinner.Companion.pin(x509Certificate));
                    stringBuilder.append("\n              |    DN: ");
                    Principal subjectDN = x509Certificate.getSubjectDN();
                    Intrinsics.checkExpressionValueIsNotNull(subjectDN, "cert.subjectDN");
                    stringBuilder.append(subjectDN.getName());
                    stringBuilder.append("\n              |    subjectAltNames: ");
                    stringBuilder.append(OkHostnameVerifier.INSTANCE.allSubjectAltNames(x509Certificate));
                    stringBuilder.append("\n              ");
                    throw new SSLPeerUnverifiedException(StringsKt__IndentKt.trimMargin$default(stringBuilder.toString(), null, 1, null));
                }
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Hostname ");
                stringBuilder2.append(address.url().host());
                stringBuilder2.append(" not verified (no certificates)");
                throw new SSLPeerUnverifiedException(stringBuilder2.toString());
            } catch (Throwable th2) {
                connectionSpecSelector = th2;
                if (socket != null) {
                    Platform.Companion.get().afterHandshake(socket);
                }
                if (socket != null) {
                    Util.closeQuietly(socket);
                }
                throw connectionSpecSelector;
            }
        }
        throw new TypeCastException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
    }

    private final Request createTunnel(int i, int i2, Request request, HttpUrl httpUrl) throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CONNECT ");
        stringBuilder.append(Util.toHostHeader(httpUrl, true));
        stringBuilder.append(" HTTP/1.1");
        httpUrl = stringBuilder.toString();
        while (true) {
            Object obj = this.source;
            if (obj == null) {
                Intrinsics.throwNpe();
            }
            Object obj2 = this.sink;
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            Http1ExchangeCodec http1ExchangeCodec = new Http1ExchangeCodec(null, null, obj, obj2);
            obj.timeout().timeout((long) i, TimeUnit.MILLISECONDS);
            obj2.timeout().timeout((long) i2, TimeUnit.MILLISECONDS);
            http1ExchangeCodec.writeRequest(request.headers(), httpUrl);
            http1ExchangeCodec.finishRequest();
            Response$Builder readResponseHeaders = http1ExchangeCodec.readResponseHeaders(false);
            if (readResponseHeaders == null) {
                Intrinsics.throwNpe();
            }
            request = readResponseHeaders.request(request).build();
            http1ExchangeCodec.skipConnectBody(request);
            int code = request.code();
            if (code == 200) {
                break;
            } else if (code == 407) {
                Request authenticate = this.route.address().proxyAuthenticator().authenticate(this.route, request);
                if (authenticate != null) {
                    if (StringsKt__StringsJVMKt.equals("close", Response.header$default(request, "Connection", null, 2, null), true) != null) {
                        return authenticate;
                    }
                    request = authenticate;
                } else {
                    throw new IOException("Failed to authenticate with proxy");
                }
            } else {
                i2 = new StringBuilder();
                i2.append("Unexpected response code for CONNECT: ");
                i2.append(request.code());
                throw new IOException(i2.toString());
            }
        }
        if (obj.getBuffer().exhausted() != 0 && obj2.getBuffer().exhausted() != 0) {
            return null;
        }
        throw new IOException("TLS tunnel buffered too many bytes!");
    }

    private final Request createTunnelRequest() throws IOException {
        Request build = new Request$Builder().url(this.route.address().url()).method(HttpMethods.CONNECT, null).header("Host", Util.toHostHeader(this.route.address().url(), true)).header(HttpHeaders.PROXY_CONNECTION, HttpHeaders.KEEP_ALIVE).header("User-Agent", Version.userAgent).build();
        Request authenticate = this.route.address().proxyAuthenticator().authenticate(this.route, new Response$Builder().request(build).protocol(Protocol.HTTP_1_1).code(407).message("Preemptive Authenticate").body(Util.EMPTY_RESPONSE).sentRequestAtMillis(-1).receivedResponseAtMillis(-1).header(HttpHeaders.PROXY_AUTHENTICATE, "OkHttp-Preemptive").build());
        return authenticate != null ? authenticate : build;
    }

    public final boolean isEligible$okhttp(@org.jetbrains.annotations.NotNull okhttp3.Address r4, @org.jetbrains.annotations.Nullable java.util.List<okhttp3.Route> r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = "address";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r4, r0);
        r0 = r3.transmitters;
        r0 = r0.size();
        r1 = r3.allocationLimit;
        r2 = 0;
        if (r0 >= r1) goto L_0x0086;
    L_0x0010:
        r0 = r3.noNewExchanges;
        if (r0 == 0) goto L_0x0015;
    L_0x0014:
        goto L_0x0086;
    L_0x0015:
        r0 = r3.route;
        r0 = r0.address();
        r0 = r0.equalsNonHost$okhttp(r4);
        if (r0 != 0) goto L_0x0022;
    L_0x0021:
        return r2;
    L_0x0022:
        r0 = r4.url();
        r0 = r0.host();
        r1 = r3.route();
        r1 = r1.address();
        r1 = r1.url();
        r1 = r1.host();
        r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1);
        r1 = 1;
        if (r0 == 0) goto L_0x0042;
    L_0x0041:
        return r1;
    L_0x0042:
        r0 = r3.http2Connection;
        if (r0 != 0) goto L_0x0047;
    L_0x0046:
        return r2;
    L_0x0047:
        if (r5 == 0) goto L_0x0086;
    L_0x0049:
        r5 = r3.routeMatchesAny(r5);
        if (r5 != 0) goto L_0x0050;
    L_0x004f:
        goto L_0x0086;
    L_0x0050:
        r5 = r4.hostnameVerifier();
        r0 = okhttp3.internal.tls.OkHostnameVerifier.INSTANCE;
        if (r5 == r0) goto L_0x0059;
    L_0x0058:
        return r2;
    L_0x0059:
        r5 = r4.url();
        r5 = r3.supportsUrl(r5);
        if (r5 != 0) goto L_0x0064;
    L_0x0063:
        return r2;
    L_0x0064:
        r5 = r4.certificatePinner();	 Catch:{ SSLPeerUnverifiedException -> 0x0086 }
        if (r5 != 0) goto L_0x006d;	 Catch:{ SSLPeerUnverifiedException -> 0x0086 }
    L_0x006a:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ SSLPeerUnverifiedException -> 0x0086 }
    L_0x006d:
        r4 = r4.url();	 Catch:{ SSLPeerUnverifiedException -> 0x0086 }
        r4 = r4.host();	 Catch:{ SSLPeerUnverifiedException -> 0x0086 }
        r0 = r3.handshake();	 Catch:{ SSLPeerUnverifiedException -> 0x0086 }
        if (r0 != 0) goto L_0x007e;	 Catch:{ SSLPeerUnverifiedException -> 0x0086 }
    L_0x007b:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ SSLPeerUnverifiedException -> 0x0086 }
    L_0x007e:
        r0 = r0.peerCertificates();	 Catch:{ SSLPeerUnverifiedException -> 0x0086 }
        r5.check(r4, r0);	 Catch:{ SSLPeerUnverifiedException -> 0x0086 }
        return r1;
    L_0x0086:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RealConnection.isEligible$okhttp(okhttp3.Address, java.util.List):boolean");
    }

    public final boolean supportsUrl(@NotNull HttpUrl httpUrl) {
        Intrinsics.checkParameterIsNotNull(httpUrl, "url");
        HttpUrl url = this.route.address().url();
        if (httpUrl.port() != url.port()) {
            return false;
        }
        boolean z = true;
        if (Intrinsics.areEqual(httpUrl.host(), url.host())) {
            return true;
        }
        if (this.handshake != null) {
            OkHostnameVerifier okHostnameVerifier = OkHostnameVerifier.INSTANCE;
            String host = httpUrl.host();
            Handshake handshake = this.handshake;
            if (handshake == null) {
                Intrinsics.throwNpe();
            }
            Object obj = handshake.peerCertificates().get(0);
            if (obj == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.security.cert.X509Certificate");
            } else if (okHostnameVerifier.verify(host, (X509Certificate) obj) != null) {
                return z;
            }
        }
        z = false;
        return z;
    }

    @NotNull
    public final ExchangeCodec newCodec$okhttp(@NotNull OkHttpClient okHttpClient, @NotNull Chain chain) throws SocketException {
        Intrinsics.checkParameterIsNotNull(okHttpClient, "client");
        Intrinsics.checkParameterIsNotNull(chain, "chain");
        Socket socket = this.socket;
        if (socket == null) {
            Intrinsics.throwNpe();
        }
        Object obj = this.source;
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        Object obj2 = this.sink;
        if (obj2 == null) {
            Intrinsics.throwNpe();
        }
        Http2Connection http2Connection = this.http2Connection;
        if (http2Connection != null) {
            return new Http2ExchangeCodec(okHttpClient, this, chain, http2Connection);
        }
        socket.setSoTimeout(chain.readTimeoutMillis());
        obj.timeout().timeout((long) chain.readTimeoutMillis(), TimeUnit.MILLISECONDS);
        obj2.timeout().timeout((long) chain.writeTimeoutMillis(), TimeUnit.MILLISECONDS);
        return new Http1ExchangeCodec(okHttpClient, this, obj, obj2);
    }

    @NotNull
    public final Streams newWebSocketStreams$okhttp(@NotNull Exchange exchange) throws SocketException {
        Intrinsics.checkParameterIsNotNull(exchange, AppToolsPlugin.EXCHANGE);
        Socket socket = this.socket;
        if (socket == null) {
            Intrinsics.throwNpe();
        }
        BufferedSource bufferedSource = this.source;
        if (bufferedSource == null) {
            Intrinsics.throwNpe();
        }
        BufferedSink bufferedSink = this.sink;
        if (bufferedSink == null) {
            Intrinsics.throwNpe();
        }
        socket.setSoTimeout(0);
        noNewExchanges();
        return new RealConnection$newWebSocketStreams$1(exchange, bufferedSource, bufferedSink, true, bufferedSource, bufferedSink);
    }

    @NotNull
    public Route route() {
        return this.route;
    }

    public final void cancel() {
        Socket socket = this.rawSocket;
        if (socket != null) {
            Util.closeQuietly(socket);
        }
    }

    @NotNull
    public Socket socket() {
        Socket socket = this.socket;
        if (socket == null) {
            Intrinsics.throwNpe();
        }
        return socket;
    }

    public final boolean isHealthy(boolean r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = r5.socket;
        if (r0 != 0) goto L_0x0007;
    L_0x0004:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x0007:
        r1 = r5.source;
        if (r1 != 0) goto L_0x000e;
    L_0x000b:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x000e:
        r2 = r0.isClosed();
        r3 = 0;
        if (r2 != 0) goto L_0x004a;
    L_0x0015:
        r2 = r0.isInputShutdown();
        if (r2 != 0) goto L_0x004a;
    L_0x001b:
        r2 = r0.isOutputShutdown();
        if (r2 == 0) goto L_0x0022;
    L_0x0021:
        goto L_0x004a;
    L_0x0022:
        r2 = r5.http2Connection;
        r4 = 1;
        if (r2 == 0) goto L_0x002d;
    L_0x0027:
        r6 = r2.isShutdown();
        r6 = r6 ^ r4;
        return r6;
    L_0x002d:
        if (r6 == 0) goto L_0x0049;
    L_0x002f:
        r6 = r0.getSoTimeout();	 Catch:{ SocketTimeoutException -> 0x0049, IOException -> 0x0048 }
        r0.setSoTimeout(r4);	 Catch:{ all -> 0x0043 }
        r1 = r1.exhausted();	 Catch:{ all -> 0x0043 }
        if (r1 != 0) goto L_0x003e;
    L_0x003c:
        r1 = 1;
        goto L_0x003f;
    L_0x003e:
        r1 = 0;
    L_0x003f:
        r0.setSoTimeout(r6);	 Catch:{ SocketTimeoutException -> 0x0049, IOException -> 0x0048 }
        return r1;	 Catch:{ SocketTimeoutException -> 0x0049, IOException -> 0x0048 }
    L_0x0043:
        r1 = move-exception;	 Catch:{ SocketTimeoutException -> 0x0049, IOException -> 0x0048 }
        r0.setSoTimeout(r6);	 Catch:{ SocketTimeoutException -> 0x0049, IOException -> 0x0048 }
        throw r1;	 Catch:{ SocketTimeoutException -> 0x0049, IOException -> 0x0048 }
    L_0x0048:
        return r3;
    L_0x0049:
        return r4;
    L_0x004a:
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RealConnection.isHealthy(boolean):boolean");
    }

    public void onStream(@NotNull Http2Stream http2Stream) throws IOException {
        Intrinsics.checkParameterIsNotNull(http2Stream, "stream");
        http2Stream.close(ErrorCode.REFUSED_STREAM, null);
    }

    public void onSettings(@NotNull Http2Connection http2Connection) {
        Intrinsics.checkParameterIsNotNull(http2Connection, "connection");
        synchronized (this.connectionPool) {
            this.allocationLimit = http2Connection.maxConcurrentStreams();
            http2Connection = Unit.INSTANCE;
        }
    }

    @Nullable
    public Handshake handshake() {
        return this.handshake;
    }

    public final void trackFailure$okhttp(@Nullable IOException iOException) {
        int holdsLock = Thread.holdsLock(this.connectionPool) ^ 1;
        if (_Assertions.ENABLED) {
            if (holdsLock == 0) {
                throw new AssertionError("Assertion failed");
            }
        }
        synchronized (this.connectionPool) {
            if (iOException instanceof StreamResetException) {
                iOException = WhenMappings.$EnumSwitchMapping$1[((StreamResetException) iOException).errorCode.ordinal()];
                if (iOException == 1) {
                    this.refusedStreamCount += 1;
                    if (this.refusedStreamCount > 1) {
                        this.noNewExchanges = true;
                        this.routeFailureCount += 1;
                    }
                } else if (iOException != 2) {
                    this.noNewExchanges = true;
                    this.routeFailureCount += 1;
                }
            } else if (!isMultiplexed() || (iOException instanceof ConnectionShutdownException)) {
                this.noNewExchanges = true;
                if (this.successCount == 0) {
                    if (iOException != null) {
                        this.connectionPool.connectFailed(this.route, iOException);
                    }
                    this.routeFailureCount += 1;
                }
            }
            iOException = Unit.INSTANCE;
        }
    }

    @NotNull
    public Protocol protocol() {
        Protocol protocol = this.protocol;
        if (protocol == null) {
            Intrinsics.throwNpe();
        }
        return protocol;
    }

    @NotNull
    public String toString() {
        Object cipherSuite;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Connection{");
        stringBuilder.append(this.route.address().url().host());
        stringBuilder.append(':');
        stringBuilder.append(this.route.address().url().port());
        stringBuilder.append(',');
        stringBuilder.append(" proxy=");
        stringBuilder.append(this.route.proxy());
        stringBuilder.append(" hostAddress=");
        stringBuilder.append(this.route.socketAddress());
        stringBuilder.append(" cipherSuite=");
        Handshake handshake = this.handshake;
        if (handshake != null) {
            cipherSuite = handshake.cipherSuite();
            if (cipherSuite != null) {
                stringBuilder.append(cipherSuite);
                stringBuilder.append(" protocol=");
                stringBuilder.append(this.protocol);
                stringBuilder.append('}');
                return stringBuilder.toString();
            }
        }
        cipherSuite = SchedulerSupport.NONE;
        stringBuilder.append(cipherSuite);
        stringBuilder.append(" protocol=");
        stringBuilder.append(this.protocol);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    private final boolean routeMatchesAny(List<Route> list) {
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (Route route : list) {
            Object obj;
            if (route.proxy().type() == Type.DIRECT && this.route.proxy().type() == Type.DIRECT && Intrinsics.areEqual(this.route.socketAddress(), route.socketAddress())) {
                obj = 1;
                continue;
            } else {
                obj = null;
                continue;
            }
            if (obj != null) {
                return true;
            }
        }
        return false;
    }
}
