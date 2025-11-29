package okhttp3.internal.connection;

import com.seven.movie.commonservice.api.ApiConstant.PHONE;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.Proxy.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin._Assertions;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Address;
import okhttp3.ConnectionPool;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Transmitter.TransmitterReference;
import okhttp3.internal.platform.Platform;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000i\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003*\u0001\n\u0018\u0000 12\u00020\u0001:\u00011B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\u0014J\u0006\u0010$\u001a\u00020\u0003J\u0006\u0010%\u001a\u00020\u001dJ\u0006\u0010&\u001a\u00020\u0003J\u0018\u0010'\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u000e\u0010(\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u0014J.\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010/2\u0006\u00100\u001a\u00020\rR\u0010\u0010\t\u001a\u00020\nX\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u00062"}, d2 = {"Lokhttp3/internal/connection/RealConnectionPool;", "", "maxIdleConnections", "", "keepAliveDuration", "", "timeUnit", "Ljava/util/concurrent/TimeUnit;", "(IJLjava/util/concurrent/TimeUnit;)V", "cleanupRunnable", "okhttp3/internal/connection/RealConnectionPool$cleanupRunnable$1", "Lokhttp3/internal/connection/RealConnectionPool$cleanupRunnable$1;", "cleanupRunning", "", "getCleanupRunning", "()Z", "setCleanupRunning", "(Z)V", "connections", "Ljava/util/ArrayDeque;", "Lokhttp3/internal/connection/RealConnection;", "keepAliveDurationNs", "routeDatabase", "Lokhttp3/internal/connection/RouteDatabase;", "getRouteDatabase", "()Lokhttp3/internal/connection/RouteDatabase;", "cleanup", "now", "connectFailed", "", "failedRoute", "Lokhttp3/Route;", "failure", "Ljava/io/IOException;", "connectionBecameIdle", "connection", "connectionCount", "evictAll", "idleConnectionCount", "pruneAndGetAllocationCount", "put", "transmitterAcquirePooledConnection", "address", "Lokhttp3/Address;", "transmitter", "Lokhttp3/internal/connection/Transmitter;", "routes", "", "requireMultiplexed", "Companion", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class RealConnectionPool {
    public static final Companion Companion = new Companion();
    private static final ThreadPoolExecutor executor = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("OkHttp ConnectionPool", true));
    private final RealConnectionPool$cleanupRunnable$1 cleanupRunnable = new RealConnectionPool$cleanupRunnable$1(this);
    private boolean cleanupRunning;
    private final ArrayDeque<RealConnection> connections = new ArrayDeque();
    private final long keepAliveDurationNs;
    private final int maxIdleConnections;
    @NotNull
    private final RouteDatabase routeDatabase = new RouteDatabase();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lokhttp3/internal/connection/RealConnectionPool$Companion;", "", "()V", "executor", "Ljava/util/concurrent/ThreadPoolExecutor;", "get", "Lokhttp3/internal/connection/RealConnectionPool;", "connectionPool", "Lokhttp3/ConnectionPool;", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final RealConnectionPool get(@NotNull ConnectionPool connectionPool) {
            Intrinsics.checkParameterIsNotNull(connectionPool, "connectionPool");
            return connectionPool.getDelegate$okhttp();
        }
    }

    public RealConnectionPool(int i, long j, @NotNull TimeUnit timeUnit) {
        Intrinsics.checkParameterIsNotNull(timeUnit, "timeUnit");
        this.maxIdleConnections = i;
        this.keepAliveDurationNs = timeUnit.toNanos(j);
        if ((j > 0 ? 1 : 0) == 0) {
            i = new StringBuilder();
            i.append("keepAliveDuration <= 0: ");
            i.append(j);
            throw new IllegalArgumentException(i.toString().toString());
        }
    }

    @NotNull
    public final RouteDatabase getRouteDatabase() {
        return this.routeDatabase;
    }

    public final boolean getCleanupRunning() {
        return this.cleanupRunning;
    }

    public final void setCleanupRunning(boolean z) {
        this.cleanupRunning = z;
    }

    public final synchronized int idleConnectionCount() {
        int i;
        Iterable<RealConnection> iterable = this.connections;
        i = 0;
        if (!(iterable instanceof Collection) || !iterable.isEmpty()) {
            for (RealConnection transmitters : iterable) {
                if (transmitters.getTransmitters().isEmpty()) {
                    i++;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        return i;
    }

    public final synchronized int connectionCount() {
        return this.connections.size();
    }

    public final boolean transmitterAcquirePooledConnection(@NotNull Address address, @NotNull Transmitter transmitter, @Nullable List<Route> list, boolean z) {
        Intrinsics.checkParameterIsNotNull(address, PHONE.ADDRESS);
        Intrinsics.checkParameterIsNotNull(transmitter, "transmitter");
        boolean holdsLock = Thread.holdsLock(this);
        if (_Assertions.ENABLED) {
            if (!holdsLock) {
                throw new AssertionError("Assertion failed");
            }
        }
        Iterator it = this.connections.iterator();
        while (it.hasNext()) {
            RealConnection realConnection = (RealConnection) it.next();
            if (!z || realConnection.isMultiplexed()) {
                if (realConnection.isEligible$okhttp(address, list)) {
                    Intrinsics.checkExpressionValueIsNotNull(realConnection, "connection");
                    transmitter.acquireConnectionNoEvents(realConnection);
                    return true;
                }
            }
        }
        return null;
    }

    public final void put(@NotNull RealConnection realConnection) {
        Intrinsics.checkParameterIsNotNull(realConnection, "connection");
        boolean holdsLock = Thread.holdsLock(this);
        if (_Assertions.ENABLED) {
            if (!holdsLock) {
                throw new AssertionError("Assertion failed");
            }
        }
        if (!this.cleanupRunning) {
            this.cleanupRunning = true;
            executor.execute(this.cleanupRunnable);
        }
        this.connections.add(realConnection);
    }

    public final boolean connectionBecameIdle(@NotNull RealConnection realConnection) {
        Intrinsics.checkParameterIsNotNull(realConnection, "connection");
        boolean holdsLock = Thread.holdsLock(this);
        if (_Assertions.ENABLED) {
            if (!holdsLock) {
                throw new AssertionError("Assertion failed");
            }
        }
        if (!realConnection.getNoNewExchanges()) {
            if (this.maxIdleConnections != 0) {
                notifyAll();
                return null;
            }
        }
        this.connections.remove(realConnection);
        return true;
    }

    public final void evictAll() {
        List<RealConnection> arrayList = new ArrayList();
        synchronized (this) {
            Iterator it = this.connections.iterator();
            Intrinsics.checkExpressionValueIsNotNull(it, "connections.iterator()");
            while (it.hasNext()) {
                RealConnection realConnection = (RealConnection) it.next();
                if (realConnection.getTransmitters().isEmpty()) {
                    realConnection.setNoNewExchanges(true);
                    Intrinsics.checkExpressionValueIsNotNull(realConnection, "connection");
                    arrayList.add(realConnection);
                    it.remove();
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        for (RealConnection socket : arrayList) {
            Util.closeQuietly(socket.socket());
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long cleanup(long r12) {
        /*
        r11 = this;
        monitor-enter(r11);
        r0 = r11.connections;	 Catch:{ all -> 0x006a }
        r0 = r0.iterator();	 Catch:{ all -> 0x006a }
        r1 = 0;
        r2 = 0;
        r3 = -9223372036854775808;
        r5 = r2;
        r2 = 0;
        r6 = 0;
    L_0x000e:
        r7 = r0.hasNext();	 Catch:{ all -> 0x006a }
        if (r7 == 0) goto L_0x0037;
    L_0x0014:
        r7 = r0.next();	 Catch:{ all -> 0x006a }
        r7 = (okhttp3.internal.connection.RealConnection) r7;	 Catch:{ all -> 0x006a }
        r8 = "connection";
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r7, r8);	 Catch:{ all -> 0x006a }
        r8 = r11.pruneAndGetAllocationCount(r7, r12);	 Catch:{ all -> 0x006a }
        if (r8 <= 0) goto L_0x0028;
    L_0x0025:
        r6 = r6 + 1;
        goto L_0x000e;
    L_0x0028:
        r2 = r2 + 1;
        r8 = r7.getIdleAtNanos$okhttp();	 Catch:{ all -> 0x006a }
        r8 = r12 - r8;
        r10 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1));
        if (r10 <= 0) goto L_0x000e;
    L_0x0034:
        r5 = r7;
        r3 = r8;
        goto L_0x000e;
    L_0x0037:
        r12 = r11.keepAliveDurationNs;	 Catch:{ all -> 0x006a }
        r0 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1));
        if (r0 >= 0) goto L_0x0055;
    L_0x003d:
        r12 = r11.maxIdleConnections;	 Catch:{ all -> 0x006a }
        if (r2 <= r12) goto L_0x0042;
    L_0x0041:
        goto L_0x0055;
    L_0x0042:
        if (r2 <= 0) goto L_0x0049;
    L_0x0044:
        r12 = r11.keepAliveDurationNs;	 Catch:{ all -> 0x006a }
        r12 = r12 - r3;
        monitor-exit(r11);
        return r12;
    L_0x0049:
        if (r6 <= 0) goto L_0x004f;
    L_0x004b:
        r12 = r11.keepAliveDurationNs;	 Catch:{ all -> 0x006a }
        monitor-exit(r11);
        return r12;
    L_0x004f:
        r11.cleanupRunning = r1;	 Catch:{ all -> 0x006a }
        r12 = -1;
        monitor-exit(r11);
        return r12;
    L_0x0055:
        r12 = r11.connections;	 Catch:{ all -> 0x006a }
        r12.remove(r5);	 Catch:{ all -> 0x006a }
        monitor-exit(r11);
        if (r5 != 0) goto L_0x0060;
    L_0x005d:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x0060:
        r12 = r5.socket();
        okhttp3.internal.Util.closeQuietly(r12);
        r12 = 0;
        return r12;
    L_0x006a:
        r12 = move-exception;
        monitor-exit(r11);
        goto L_0x006e;
    L_0x006d:
        throw r12;
    L_0x006e:
        goto L_0x006d;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RealConnectionPool.cleanup(long):long");
    }

    private final int pruneAndGetAllocationCount(RealConnection realConnection, long j) {
        List transmitters = realConnection.getTransmitters();
        int i = 0;
        while (i < transmitters.size()) {
            Reference reference = (Reference) transmitters.get(i);
            if (reference.get() != null) {
                i++;
            } else if (reference != null) {
                TransmitterReference transmitterReference = (TransmitterReference) reference;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("A connection to ");
                stringBuilder.append(realConnection.route().address().url());
                stringBuilder.append(" was leaked. ");
                stringBuilder.append("Did you forget to close a response body?");
                Platform.Companion.get().logCloseableLeak(stringBuilder.toString(), transmitterReference.getCallStackTrace());
                transmitters.remove(i);
                realConnection.setNoNewExchanges(true);
                if (transmitters.isEmpty()) {
                    realConnection.setIdleAtNanos$okhttp(j - this.keepAliveDurationNs);
                    return 0;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type okhttp3.internal.connection.Transmitter.TransmitterReference");
            }
        }
        return transmitters.size();
    }

    public final void connectFailed(@NotNull Route route, @NotNull IOException iOException) {
        Intrinsics.checkParameterIsNotNull(route, "failedRoute");
        Intrinsics.checkParameterIsNotNull(iOException, "failure");
        if (route.proxy().type() != Type.DIRECT) {
            Address address = route.address();
            address.proxySelector().connectFailed(address.url().uri(), route.proxy().address(), iOException);
        }
        this.routeDatabase.failed(route);
    }
}
