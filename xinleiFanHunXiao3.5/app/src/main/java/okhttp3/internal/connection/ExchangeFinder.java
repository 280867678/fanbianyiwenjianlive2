package okhttp3.internal.connection;

import androidx.core.app.NotificationCompat;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin._Assertions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RouteSelector;
import okhttp3.internal.http.ExchangeCodec;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0010J0\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020\u0010H\u0002J8\u0010%\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010H\u0002J\u0006\u0010&\u001a\u00020\u0010J\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010'\u001a\u00020\u0010H\u0002J\u0006\u0010(\u001a\u00020)R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, m104d2 = {"Lokhttp3/internal/connection/ExchangeFinder;", "", "transmitter", "Lokhttp3/internal/connection/Transmitter;", "connectionPool", "Lokhttp3/internal/connection/RealConnectionPool;", ApiConstant.PHONE.ADDRESS, "Lokhttp3/Address;", NotificationCompat.CATEGORY_CALL, "Lokhttp3/Call;", "eventListener", "Lokhttp3/EventListener;", "(Lokhttp3/internal/connection/Transmitter;Lokhttp3/internal/connection/RealConnectionPool;Lokhttp3/Address;Lokhttp3/Call;Lokhttp3/EventListener;)V", "connectingConnection", "Lokhttp3/internal/connection/RealConnection;", "hasStreamFailure", "", "nextRouteToTry", "Lokhttp3/Route;", "routeSelection", "Lokhttp3/internal/connection/RouteSelector$Selection;", "routeSelector", "Lokhttp3/internal/connection/RouteSelector;", EventBusHub.RED.FIND, "Lokhttp3/internal/http/ExchangeCodec;", "client", "Lokhttp3/OkHttpClient;", "chain", "Lokhttp3/Interceptor$Chain;", "doExtensiveHealthChecks", "findConnection", "connectTimeout", "", "readTimeout", "writeTimeout", "pingIntervalMillis", "connectionRetryEnabled", "findHealthyConnection", "hasRouteToTry", "retryCurrentRoute", "trackFailure", "", "okhttp"}, m103k = 1, m102mv = {1, 1, 15})
/* loaded from: classes12.dex */
public final class ExchangeFinder {
    private final Address address;
    private final Call call;
    private RealConnection connectingConnection;
    private final RealConnectionPool connectionPool;
    private final EventListener eventListener;
    private boolean hasStreamFailure;
    private Route nextRouteToTry;
    private RouteSelector.Selection routeSelection;
    private final RouteSelector routeSelector;
    private final Transmitter transmitter;

    public ExchangeFinder(@NotNull Transmitter transmitter, @NotNull RealConnectionPool connectionPool, @NotNull Address address, @NotNull Call call, @NotNull EventListener eventListener) {
        Intrinsics.checkParameterIsNotNull(transmitter, "transmitter");
        Intrinsics.checkParameterIsNotNull(connectionPool, "connectionPool");
        Intrinsics.checkParameterIsNotNull(address, "address");
        Intrinsics.checkParameterIsNotNull(call, "call");
        Intrinsics.checkParameterIsNotNull(eventListener, "eventListener");
        this.transmitter = transmitter;
        this.connectionPool = connectionPool;
        this.address = address;
        this.call = call;
        this.eventListener = eventListener;
        this.routeSelector = new RouteSelector(this.address, this.connectionPool.getRouteDatabase(), this.call, this.eventListener);
    }

    @NotNull
    public final ExchangeCodec find(@NotNull OkHttpClient client, @NotNull Interceptor.Chain chain, boolean z) {
        Intrinsics.checkParameterIsNotNull(client, "client");
        Intrinsics.checkParameterIsNotNull(chain, "chain");
        try {
            return findHealthyConnection(chain.connectTimeoutMillis(), chain.readTimeoutMillis(), chain.writeTimeoutMillis(), client.pingIntervalMillis(), client.retryOnConnectionFailure(), z).newCodec$okhttp(client, chain);
        } catch (IOException e) {
            trackFailure();
            throw new RouteException(e);
        } catch (RouteException e2) {
            trackFailure();
            throw e2;
        }
    }

    private final RealConnection findHealthyConnection(int i, int i2, int i3, int i4, boolean z, boolean z2) throws IOException {
        while (true) {
            RealConnection findConnection = findConnection(i, i2, i3, i4, z);
            synchronized (this.connectionPool) {
                if (findConnection.getSuccessCount$okhttp() == 0) {
                    return findConnection;
                }
                Unit unit = Unit.INSTANCE;
                if (findConnection.isHealthy(z2)) {
                    return findConnection;
                }
                findConnection.noNewExchanges();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00cd, code lost:
        if (r0.hasNext() == false) goto L_0x00cf;
     */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0047 A[Catch: all -> 0x01d7, TryCatch #1 {, blocks: (B:4:0x000a, B:6:0x0012, B:8:0x0026, B:10:0x002e, B:11:0x0031, B:13:0x0037, B:15:0x003f, B:17:0x0047, B:21:0x0054, B:23:0x0060, B:24:0x0069, B:26:0x006d, B:28:0x0073, B:30:0x0079, B:32:0x0081, B:33:0x0084, B:36:0x008b, B:135:0x01cf, B:136:0x01d6), top: B:141:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0054 A[Catch: all -> 0x01d7, TryCatch #1 {, blocks: (B:4:0x000a, B:6:0x0012, B:8:0x0026, B:10:0x002e, B:11:0x0031, B:13:0x0037, B:15:0x003f, B:17:0x0047, B:21:0x0054, B:23:0x0060, B:24:0x0069, B:26:0x006d, B:28:0x0073, B:30:0x0079, B:32:0x0081, B:33:0x0084, B:36:0x008b, B:135:0x01cf, B:136:0x01d6), top: B:141:0x000a }] */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, okhttp3.internal.connection.RealConnection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final RealConnection findConnection(int i, int i2, int i3, int i4, boolean z) throws IOException {
        Socket socket;
        Socket socket2;
        RealConnection realConnection;
        Route route;
        boolean z2;
        boolean z3;
        List<Route> list;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.connectionPool) {
            if (!this.transmitter.isCanceled()) {
                this.hasStreamFailure = false;
                objectRef.element = this.transmitter.getConnection();
                socket = null;
                if (this.transmitter.getConnection() != null) {
                    RealConnection connection = this.transmitter.getConnection();
                    if (connection == null) {
                        Intrinsics.throwNpe();
                    }
                    if (connection.getNoNewExchanges()) {
                        socket2 = this.transmitter.releaseConnectionNoEvents();
                        if (this.transmitter.getConnection() == null) {
                            realConnection = this.transmitter.getConnection();
                            objectRef.element = null;
                        } else {
                            realConnection = null;
                        }
                        if (realConnection == null) {
                            if (this.connectionPool.transmitterAcquirePooledConnection(this.address, this.transmitter, null, false)) {
                                realConnection = this.transmitter.getConnection();
                                route = null;
                                z2 = true;
                                Unit unit = Unit.INSTANCE;
                            } else {
                                if (this.nextRouteToTry != null) {
                                    route = this.nextRouteToTry;
                                    this.nextRouteToTry = null;
                                } else if (retryCurrentRoute()) {
                                    RealConnection connection2 = this.transmitter.getConnection();
                                    if (connection2 == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    route = connection2.route();
                                }
                                z2 = false;
                                Unit unit2 = Unit.INSTANCE;
                            }
                        }
                        route = null;
                        z2 = false;
                        Unit unit22 = Unit.INSTANCE;
                    }
                }
                socket2 = null;
                if (this.transmitter.getConnection() == null) {
                }
                if (realConnection == null) {
                }
                route = null;
                z2 = false;
                Unit unit222 = Unit.INSTANCE;
            } else {
                throw new IOException("Canceled");
            }
        }
        if (socket2 != null) {
            Util.closeQuietly(socket2);
        }
        T t = objectRef.element;
        if (((RealConnection) t) != null) {
            EventListener eventListener = this.eventListener;
            Call call = this.call;
            RealConnection realConnection2 = (RealConnection) t;
            if (realConnection2 == null) {
                Intrinsics.throwNpe();
            }
            eventListener.connectionReleased(call, realConnection2);
        }
        if (z2) {
            EventListener eventListener2 = this.eventListener;
            Call call2 = this.call;
            if (realConnection == null) {
                Intrinsics.throwNpe();
            }
            eventListener2.connectionAcquired(call2, realConnection);
        }
        if (realConnection != null) {
            if (realConnection == null) {
                Intrinsics.throwNpe();
            }
            return realConnection;
        }
        if (route == null) {
            RouteSelector.Selection selection = this.routeSelection;
            if (selection != null) {
                if (selection == null) {
                    Intrinsics.throwNpe();
                }
            }
            this.routeSelection = this.routeSelector.next();
            z3 = true;
            synchronized (this.connectionPool) {
                if (!this.transmitter.isCanceled()) {
                    if (z3) {
                        RouteSelector.Selection selection2 = this.routeSelection;
                        if (selection2 == null) {
                            Intrinsics.throwNpe();
                        }
                        list = selection2.getRoutes();
                        if (this.connectionPool.transmitterAcquirePooledConnection(this.address, this.transmitter, list, false)) {
                            realConnection = this.transmitter.getConnection();
                            z2 = true;
                        }
                    } else {
                        list = null;
                    }
                    if (!z2) {
                        if (route == null) {
                            RouteSelector.Selection selection3 = this.routeSelection;
                            if (selection3 == null) {
                                Intrinsics.throwNpe();
                            }
                            route = selection3.next();
                        }
                        RealConnectionPool realConnectionPool = this.connectionPool;
                        if (route == null) {
                            Intrinsics.throwNpe();
                        }
                        realConnection = new RealConnection(realConnectionPool, route);
                        this.connectingConnection = realConnection;
                    }
                    Unit unit3 = Unit.INSTANCE;
                } else {
                    throw new IOException("Canceled");
                }
            }
            if (z2) {
                EventListener eventListener3 = this.eventListener;
                Call call3 = this.call;
                if (realConnection == null) {
                    Intrinsics.throwNpe();
                }
                eventListener3.connectionAcquired(call3, realConnection);
                if (realConnection == null) {
                    Intrinsics.throwNpe();
                }
                return realConnection;
            }
            if (realConnection == null) {
                Intrinsics.throwNpe();
            }
            realConnection.connect(i, i2, i3, i4, z, this.call, this.eventListener);
            RouteDatabase routeDatabase = this.connectionPool.getRouteDatabase();
            if (realConnection == null) {
                Intrinsics.throwNpe();
            }
            routeDatabase.connected(realConnection.route());
            synchronized (this.connectionPool) {
                this.connectingConnection = null;
                if (this.connectionPool.transmitterAcquirePooledConnection(this.address, this.transmitter, list, true)) {
                    if (realConnection == null) {
                        Intrinsics.throwNpe();
                    }
                    realConnection.setNoNewExchanges(true);
                    if (realConnection == null) {
                        Intrinsics.throwNpe();
                    }
                    socket = realConnection.socket();
                    realConnection = this.transmitter.getConnection();
                    this.nextRouteToTry = route;
                } else {
                    RealConnectionPool realConnectionPool2 = this.connectionPool;
                    if (realConnection == null) {
                        Intrinsics.throwNpe();
                    }
                    realConnectionPool2.put(realConnection);
                    Transmitter transmitter = this.transmitter;
                    if (realConnection == null) {
                        Intrinsics.throwNpe();
                    }
                    transmitter.acquireConnectionNoEvents(realConnection);
                }
                Unit unit4 = Unit.INSTANCE;
            }
            if (socket != null) {
                Util.closeQuietly(socket);
            }
            EventListener eventListener4 = this.eventListener;
            Call call4 = this.call;
            if (realConnection == null) {
                Intrinsics.throwNpe();
            }
            eventListener4.connectionAcquired(call4, realConnection);
            if (realConnection == null) {
                Intrinsics.throwNpe();
            }
            return realConnection;
        }
        z3 = false;
        synchronized (this.connectionPool) {
        }
    }

    @Nullable
    public final RealConnection connectingConnection() {
        boolean holdsLock = Thread.holdsLock(this.connectionPool);
        if (!_Assertions.ENABLED || holdsLock) {
            return this.connectingConnection;
        }
        throw new AssertionError("Assertion failed");
    }

    public final void trackFailure() {
        boolean z = !Thread.holdsLock(this.connectionPool);
        if (!_Assertions.ENABLED || z) {
            synchronized (this.connectionPool) {
                this.hasStreamFailure = true;
                Unit unit = Unit.INSTANCE;
            }
            return;
        }
        throw new AssertionError("Assertion failed");
    }

    public final boolean hasStreamFailure() {
        boolean z;
        synchronized (this.connectionPool) {
            z = this.hasStreamFailure;
        }
        return z;
    }

    public final boolean hasRouteToTry() {
        synchronized (this.connectionPool) {
            boolean z = true;
            if (this.nextRouteToTry != null) {
                return true;
            }
            if (retryCurrentRoute()) {
                RealConnection connection = this.transmitter.getConnection();
                if (connection == null) {
                    Intrinsics.throwNpe();
                }
                this.nextRouteToTry = connection.route();
                return true;
            }
            RouteSelector.Selection selection = this.routeSelection;
            if (!(selection != null ? selection.hasNext() : false) && !this.routeSelector.hasNext()) {
                z = false;
            }
            return z;
        }
    }

    private final boolean retryCurrentRoute() {
        if (this.transmitter.getConnection() != null) {
            RealConnection connection = this.transmitter.getConnection();
            if (connection == null) {
                Intrinsics.throwNpe();
            }
            if (connection.getRouteFailureCount$okhttp() == 0) {
                RealConnection connection2 = this.transmitter.getConnection();
                if (connection2 == null) {
                    Intrinsics.throwNpe();
                }
                if (Util.canReuseConnectionFor(connection2.route().address().url(), this.address.url())) {
                    return true;
                }
            }
        }
        return false;
    }
}
