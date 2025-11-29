package okhttp3.internal.connection;

import androidx.core.app.NotificationCompat;
import com.seven.movie.commonservice.api.ApiConstant.PHONE;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin._Assertions;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Interceptor.Chain;
import okhttp3.OkHttpClient;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RouteSelector.Selection;
import okhttp3.internal.http.ExchangeCodec;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0010J0\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020\u0010H\u0002J8\u0010%\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010H\u0002J\u0006\u0010&\u001a\u00020\u0010J\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010'\u001a\u00020\u0010H\u0002J\u0006\u0010(\u001a\u00020)R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lokhttp3/internal/connection/ExchangeFinder;", "", "transmitter", "Lokhttp3/internal/connection/Transmitter;", "connectionPool", "Lokhttp3/internal/connection/RealConnectionPool;", "address", "Lokhttp3/Address;", "call", "Lokhttp3/Call;", "eventListener", "Lokhttp3/EventListener;", "(Lokhttp3/internal/connection/Transmitter;Lokhttp3/internal/connection/RealConnectionPool;Lokhttp3/Address;Lokhttp3/Call;Lokhttp3/EventListener;)V", "connectingConnection", "Lokhttp3/internal/connection/RealConnection;", "hasStreamFailure", "", "nextRouteToTry", "Lokhttp3/Route;", "routeSelection", "Lokhttp3/internal/connection/RouteSelector$Selection;", "routeSelector", "Lokhttp3/internal/connection/RouteSelector;", "find", "Lokhttp3/internal/http/ExchangeCodec;", "client", "Lokhttp3/OkHttpClient;", "chain", "Lokhttp3/Interceptor$Chain;", "doExtensiveHealthChecks", "findConnection", "connectTimeout", "", "readTimeout", "writeTimeout", "pingIntervalMillis", "connectionRetryEnabled", "findHealthyConnection", "hasRouteToTry", "retryCurrentRoute", "trackFailure", "", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class ExchangeFinder {
    private final Address address;
    private final Call call;
    private RealConnection connectingConnection;
    private final RealConnectionPool connectionPool;
    private final EventListener eventListener;
    private boolean hasStreamFailure;
    private Route nextRouteToTry;
    private Selection routeSelection;
    private final RouteSelector routeSelector = new RouteSelector(this.address, this.connectionPool.getRouteDatabase(), this.call, this.eventListener);
    private final Transmitter transmitter;

    public ExchangeFinder(@NotNull Transmitter transmitter, @NotNull RealConnectionPool realConnectionPool, @NotNull Address address, @NotNull Call call, @NotNull EventListener eventListener) {
        Intrinsics.checkParameterIsNotNull(transmitter, "transmitter");
        Intrinsics.checkParameterIsNotNull(realConnectionPool, "connectionPool");
        Intrinsics.checkParameterIsNotNull(address, PHONE.ADDRESS);
        Intrinsics.checkParameterIsNotNull(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkParameterIsNotNull(eventListener, "eventListener");
        this.transmitter = transmitter;
        this.connectionPool = realConnectionPool;
        this.address = address;
        this.call = call;
        this.eventListener = eventListener;
    }

    @NotNull
    public final ExchangeCodec find(@NotNull OkHttpClient okHttpClient, @NotNull Chain chain, boolean z) {
        Intrinsics.checkParameterIsNotNull(okHttpClient, "client");
        Intrinsics.checkParameterIsNotNull(chain, "chain");
        try {
            return findHealthyConnection(chain.connectTimeoutMillis(), chain.readTimeoutMillis(), chain.writeTimeoutMillis(), okHttpClient.pingIntervalMillis(), okHttpClient.retryOnConnectionFailure(), z).newCodec$okhttp(okHttpClient, chain);
        } catch (OkHttpClient okHttpClient2) {
            trackFailure();
            throw okHttpClient2;
        } catch (OkHttpClient okHttpClient22) {
            trackFailure();
            throw new RouteException(okHttpClient22);
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final okhttp3.internal.connection.RealConnection findHealthyConnection(int r4, int r5, int r6, int r7, boolean r8, boolean r9) throws java.io.IOException {
        /*
        r3 = this;
    L_0x0000:
        r0 = r3.findConnection(r4, r5, r6, r7, r8);
        r1 = r3.connectionPool;
        monitor-enter(r1);
        r2 = r0.getSuccessCount$okhttp();	 Catch:{ all -> 0x001d }
        if (r2 != 0) goto L_0x000f;
    L_0x000d:
        monitor-exit(r1);
        return r0;
    L_0x000f:
        r2 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x001d }
        monitor-exit(r1);
        r1 = r0.isHealthy(r9);
        if (r1 != 0) goto L_0x001c;
    L_0x0018:
        r0.noNewExchanges();
        goto L_0x0000;
    L_0x001c:
        return r0;
    L_0x001d:
        r4 = move-exception;
        monitor-exit(r1);
        goto L_0x0021;
    L_0x0020:
        throw r4;
    L_0x0021:
        goto L_0x0020;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.ExchangeFinder.findHealthyConnection(int, int, int, int, boolean, boolean):okhttp3.internal.connection.RealConnection");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final okhttp3.internal.connection.RealConnection findConnection(int r19, int r20, int r21, int r22, boolean r23) throws java.io.IOException {
        /*
        r18 = this;
        r1 = r18;
        r0 = new kotlin.jvm.internal.Ref$ObjectRef;
        r0.<init>();
        r2 = r1.connectionPool;
        monitor-enter(r2);
        r3 = r1.transmitter;	 Catch:{ all -> 0x01d7 }
        r3 = r3.isCanceled();	 Catch:{ all -> 0x01d7 }
        if (r3 != 0) goto L_0x01cf;
    L_0x0012:
        r3 = 0;
        r1.hasStreamFailure = r3;	 Catch:{ all -> 0x01d7 }
        r4 = r1.transmitter;	 Catch:{ all -> 0x01d7 }
        r4 = r4.getConnection();	 Catch:{ all -> 0x01d7 }
        r0.element = r4;	 Catch:{ all -> 0x01d7 }
        r4 = r1.transmitter;	 Catch:{ all -> 0x01d7 }
        r4 = r4.getConnection();	 Catch:{ all -> 0x01d7 }
        r5 = 0;
        if (r4 == 0) goto L_0x003e;
    L_0x0026:
        r4 = r1.transmitter;	 Catch:{ all -> 0x01d7 }
        r4 = r4.getConnection();	 Catch:{ all -> 0x01d7 }
        if (r4 != 0) goto L_0x0031;
    L_0x002e:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x01d7 }
    L_0x0031:
        r4 = r4.getNoNewExchanges();	 Catch:{ all -> 0x01d7 }
        if (r4 == 0) goto L_0x003e;
    L_0x0037:
        r4 = r1.transmitter;	 Catch:{ all -> 0x01d7 }
        r4 = r4.releaseConnectionNoEvents();	 Catch:{ all -> 0x01d7 }
        goto L_0x003f;
    L_0x003e:
        r4 = r5;
    L_0x003f:
        r6 = r1.transmitter;	 Catch:{ all -> 0x01d7 }
        r6 = r6.getConnection();	 Catch:{ all -> 0x01d7 }
        if (r6 == 0) goto L_0x0050;
    L_0x0047:
        r6 = r1.transmitter;	 Catch:{ all -> 0x01d7 }
        r6 = r6.getConnection();	 Catch:{ all -> 0x01d7 }
        r0.element = r5;	 Catch:{ all -> 0x01d7 }
        goto L_0x0051;
    L_0x0050:
        r6 = r5;
    L_0x0051:
        r7 = 1;
        if (r6 != 0) goto L_0x0089;
    L_0x0054:
        r8 = r1.connectionPool;	 Catch:{ all -> 0x01d7 }
        r9 = r1.address;	 Catch:{ all -> 0x01d7 }
        r10 = r1.transmitter;	 Catch:{ all -> 0x01d7 }
        r8 = r8.transmitterAcquirePooledConnection(r9, r10, r5, r3);	 Catch:{ all -> 0x01d7 }
        if (r8 == 0) goto L_0x0069;
    L_0x0060:
        r6 = r1.transmitter;	 Catch:{ all -> 0x01d7 }
        r6 = r6.getConnection();	 Catch:{ all -> 0x01d7 }
        r9 = r5;
        r8 = 1;
        goto L_0x008b;
    L_0x0069:
        r8 = r1.nextRouteToTry;	 Catch:{ all -> 0x01d7 }
        if (r8 == 0) goto L_0x0073;
    L_0x006d:
        r8 = r1.nextRouteToTry;	 Catch:{ all -> 0x01d7 }
        r1.nextRouteToTry = r5;	 Catch:{ all -> 0x01d7 }
    L_0x0071:
        r9 = r8;
        goto L_0x008a;
    L_0x0073:
        r8 = r18.retryCurrentRoute();	 Catch:{ all -> 0x01d7 }
        if (r8 == 0) goto L_0x0089;
    L_0x0079:
        r8 = r1.transmitter;	 Catch:{ all -> 0x01d7 }
        r8 = r8.getConnection();	 Catch:{ all -> 0x01d7 }
        if (r8 != 0) goto L_0x0084;
    L_0x0081:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x01d7 }
    L_0x0084:
        r8 = r8.route();	 Catch:{ all -> 0x01d7 }
        goto L_0x0071;
    L_0x0089:
        r9 = r5;
    L_0x008a:
        r8 = 0;
    L_0x008b:
        r10 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x01d7 }
        monitor-exit(r2);
        if (r4 == 0) goto L_0x0093;
    L_0x0090:
        okhttp3.internal.Util.closeQuietly(r4);
    L_0x0093:
        r0 = r0.element;
        r2 = r0;
        r2 = (okhttp3.internal.connection.RealConnection) r2;
        if (r2 == 0) goto L_0x00a8;
    L_0x009a:
        r2 = r1.eventListener;
        r4 = r1.call;
        r0 = (okhttp3.internal.connection.RealConnection) r0;
        if (r0 != 0) goto L_0x00a5;
    L_0x00a2:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x00a5:
        r2.connectionReleased(r4, r0);
    L_0x00a8:
        if (r8 == 0) goto L_0x00b6;
    L_0x00aa:
        r0 = r1.eventListener;
        r2 = r1.call;
        if (r6 != 0) goto L_0x00b3;
    L_0x00b0:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x00b3:
        r0.connectionAcquired(r2, r6);
    L_0x00b6:
        if (r6 == 0) goto L_0x00be;
    L_0x00b8:
        if (r6 != 0) goto L_0x00bd;
    L_0x00ba:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x00bd:
        return r6;
    L_0x00be:
        if (r9 != 0) goto L_0x00d9;
    L_0x00c0:
        r0 = r1.routeSelection;
        if (r0 == 0) goto L_0x00cf;
    L_0x00c4:
        if (r0 != 0) goto L_0x00c9;
    L_0x00c6:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x00c9:
        r0 = r0.hasNext();
        if (r0 != 0) goto L_0x00d9;
    L_0x00cf:
        r0 = r1.routeSelector;
        r0 = r0.next();
        r1.routeSelection = r0;
        r0 = 1;
        goto L_0x00da;
    L_0x00d9:
        r0 = 0;
    L_0x00da:
        r2 = r1.connectionPool;
        monitor-enter(r2);
        r4 = r1.transmitter;	 Catch:{ all -> 0x01cc }
        r4 = r4.isCanceled();	 Catch:{ all -> 0x01cc }
        if (r4 != 0) goto L_0x01c4;
    L_0x00e5:
        if (r0 == 0) goto L_0x0106;
    L_0x00e7:
        r0 = r1.routeSelection;	 Catch:{ all -> 0x01cc }
        if (r0 != 0) goto L_0x00ee;
    L_0x00eb:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x01cc }
    L_0x00ee:
        r0 = r0.getRoutes();	 Catch:{ all -> 0x01cc }
        r4 = r1.connectionPool;	 Catch:{ all -> 0x01cc }
        r10 = r1.address;	 Catch:{ all -> 0x01cc }
        r11 = r1.transmitter;	 Catch:{ all -> 0x01cc }
        r3 = r4.transmitterAcquirePooledConnection(r10, r11, r0, r3);	 Catch:{ all -> 0x01cc }
        if (r3 == 0) goto L_0x0107;
    L_0x00fe:
        r3 = r1.transmitter;	 Catch:{ all -> 0x01cc }
        r6 = r3.getConnection();	 Catch:{ all -> 0x01cc }
        r8 = 1;
        goto L_0x0107;
    L_0x0106:
        r0 = r5;
    L_0x0107:
        if (r8 != 0) goto L_0x0124;
    L_0x0109:
        if (r9 != 0) goto L_0x0116;
    L_0x010b:
        r3 = r1.routeSelection;	 Catch:{ all -> 0x01cc }
        if (r3 != 0) goto L_0x0112;
    L_0x010f:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x01cc }
    L_0x0112:
        r9 = r3.next();	 Catch:{ all -> 0x01cc }
    L_0x0116:
        r6 = new okhttp3.internal.connection.RealConnection;	 Catch:{ all -> 0x01cc }
        r3 = r1.connectionPool;	 Catch:{ all -> 0x01cc }
        if (r9 != 0) goto L_0x011f;
    L_0x011c:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x01cc }
    L_0x011f:
        r6.<init>(r3, r9);	 Catch:{ all -> 0x01cc }
        r1.connectingConnection = r6;	 Catch:{ all -> 0x01cc }
    L_0x0124:
        r3 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x01cc }
        monitor-exit(r2);
        if (r8 == 0) goto L_0x013b;
    L_0x0129:
        r0 = r1.eventListener;
        r2 = r1.call;
        if (r6 != 0) goto L_0x0132;
    L_0x012f:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x0132:
        r0.connectionAcquired(r2, r6);
        if (r6 != 0) goto L_0x013a;
    L_0x0137:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x013a:
        return r6;
    L_0x013b:
        if (r6 != 0) goto L_0x0140;
    L_0x013d:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x0140:
        r2 = r1.call;
        r3 = r1.eventListener;
        r10 = r6;
        r11 = r19;
        r12 = r20;
        r13 = r21;
        r14 = r22;
        r15 = r23;
        r16 = r2;
        r17 = r3;
        r10.connect(r11, r12, r13, r14, r15, r16, r17);
        r2 = r1.connectionPool;
        r2 = r2.getRouteDatabase();
        if (r6 != 0) goto L_0x0161;
    L_0x015e:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x0161:
        r3 = r6.route();
        r2.connected(r3);
        r2 = r1.connectionPool;
        monitor-enter(r2);
        r1.connectingConnection = r5;	 Catch:{ all -> 0x01c1 }
        r3 = r1.connectionPool;	 Catch:{ all -> 0x01c1 }
        r4 = r1.address;	 Catch:{ all -> 0x01c1 }
        r8 = r1.transmitter;	 Catch:{ all -> 0x01c1 }
        r0 = r3.transmitterAcquirePooledConnection(r4, r8, r0, r7);	 Catch:{ all -> 0x01c1 }
        if (r0 == 0) goto L_0x0193;
    L_0x0179:
        if (r6 != 0) goto L_0x017e;
    L_0x017b:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x01c1 }
    L_0x017e:
        r6.setNoNewExchanges(r7);	 Catch:{ all -> 0x01c1 }
        if (r6 != 0) goto L_0x0186;
    L_0x0183:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x01c1 }
    L_0x0186:
        r5 = r6.socket();	 Catch:{ all -> 0x01c1 }
        r0 = r1.transmitter;	 Catch:{ all -> 0x01c1 }
        r6 = r0.getConnection();	 Catch:{ all -> 0x01c1 }
        r1.nextRouteToTry = r9;	 Catch:{ all -> 0x01c1 }
        goto L_0x01a7;
    L_0x0193:
        r0 = r1.connectionPool;	 Catch:{ all -> 0x01c1 }
        if (r6 != 0) goto L_0x019a;
    L_0x0197:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x01c1 }
    L_0x019a:
        r0.put(r6);	 Catch:{ all -> 0x01c1 }
        r0 = r1.transmitter;	 Catch:{ all -> 0x01c1 }
        if (r6 != 0) goto L_0x01a4;
    L_0x01a1:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x01c1 }
    L_0x01a4:
        r0.acquireConnectionNoEvents(r6);	 Catch:{ all -> 0x01c1 }
    L_0x01a7:
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x01c1 }
        monitor-exit(r2);
        if (r5 == 0) goto L_0x01af;
    L_0x01ac:
        okhttp3.internal.Util.closeQuietly(r5);
    L_0x01af:
        r0 = r1.eventListener;
        r2 = r1.call;
        if (r6 != 0) goto L_0x01b8;
    L_0x01b5:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x01b8:
        r0.connectionAcquired(r2, r6);
        if (r6 != 0) goto L_0x01c0;
    L_0x01bd:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x01c0:
        return r6;
    L_0x01c1:
        r0 = move-exception;
        monitor-exit(r2);
        throw r0;
    L_0x01c4:
        r0 = new java.io.IOException;	 Catch:{ all -> 0x01cc }
        r3 = "Canceled";
        r0.<init>(r3);	 Catch:{ all -> 0x01cc }
        throw r0;	 Catch:{ all -> 0x01cc }
    L_0x01cc:
        r0 = move-exception;
        monitor-exit(r2);
        throw r0;
    L_0x01cf:
        r0 = new java.io.IOException;	 Catch:{ all -> 0x01d7 }
        r3 = "Canceled";
        r0.<init>(r3);	 Catch:{ all -> 0x01d7 }
        throw r0;	 Catch:{ all -> 0x01d7 }
    L_0x01d7:
        r0 = move-exception;
        monitor-exit(r2);
        goto L_0x01db;
    L_0x01da:
        throw r0;
    L_0x01db:
        goto L_0x01da;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.ExchangeFinder.findConnection(int, int, int, int, boolean):okhttp3.internal.connection.RealConnection");
    }

    @Nullable
    public final RealConnection connectingConnection() {
        boolean holdsLock = Thread.holdsLock(this.connectionPool);
        if (_Assertions.ENABLED) {
            if (!holdsLock) {
                throw new AssertionError("Assertion failed");
            }
        }
        return this.connectingConnection;
    }

    public final void trackFailure() {
        int holdsLock = Thread.holdsLock(this.connectionPool) ^ 1;
        if (_Assertions.ENABLED) {
            if (holdsLock == 0) {
                throw new AssertionError("Assertion failed");
            }
        }
        synchronized (this.connectionPool) {
            this.hasStreamFailure = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean hasStreamFailure() {
        boolean z;
        synchronized (this.connectionPool) {
            z = this.hasStreamFailure;
        }
        return z;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean hasRouteToTry() {
        /*
        r4 = this;
        r0 = r4.connectionPool;
        monitor-enter(r0);
        r1 = r4.nextRouteToTry;	 Catch:{ all -> 0x003c }
        r2 = 1;
        if (r1 == 0) goto L_0x000a;
    L_0x0008:
        monitor-exit(r0);
        return r2;
    L_0x000a:
        r1 = r4.retryCurrentRoute();	 Catch:{ all -> 0x003c }
        if (r1 == 0) goto L_0x0023;
    L_0x0010:
        r1 = r4.transmitter;	 Catch:{ all -> 0x003c }
        r1 = r1.getConnection();	 Catch:{ all -> 0x003c }
        if (r1 != 0) goto L_0x001b;
    L_0x0018:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x003c }
    L_0x001b:
        r1 = r1.route();	 Catch:{ all -> 0x003c }
        r4.nextRouteToTry = r1;	 Catch:{ all -> 0x003c }
        monitor-exit(r0);
        return r2;
    L_0x0023:
        r1 = r4.routeSelection;	 Catch:{ all -> 0x003c }
        r3 = 0;
        if (r1 == 0) goto L_0x002d;
    L_0x0028:
        r1 = r1.hasNext();	 Catch:{ all -> 0x003c }
        goto L_0x002e;
    L_0x002d:
        r1 = 0;
    L_0x002e:
        if (r1 != 0) goto L_0x003a;
    L_0x0030:
        r1 = r4.routeSelector;	 Catch:{ all -> 0x003c }
        r1 = r1.hasNext();	 Catch:{ all -> 0x003c }
        if (r1 == 0) goto L_0x0039;
    L_0x0038:
        goto L_0x003a;
    L_0x0039:
        r2 = 0;
    L_0x003a:
        monitor-exit(r0);
        return r2;
    L_0x003c:
        r1 = move-exception;
        monitor-exit(r0);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.ExchangeFinder.hasRouteToTry():boolean");
    }

    private final boolean retryCurrentRoute() {
        if (this.transmitter.getConnection() != null) {
            RealConnection connection = this.transmitter.getConnection();
            if (connection == null) {
                Intrinsics.throwNpe();
            }
            if (connection.getRouteFailureCount$okhttp() == 0) {
                connection = this.transmitter.getConnection();
                if (connection == null) {
                    Intrinsics.throwNpe();
                }
                if (Util.canReuseConnectionFor(connection.route().address().url(), this.address.url())) {
                    return true;
                }
            }
        }
        return false;
    }
}
