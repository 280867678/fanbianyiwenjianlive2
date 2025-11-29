package okhttp3.internal.connection;

import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin._Assertions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.CertificatePinner;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Interceptor.Chain;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.internal.Util;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.platform.Platform;
import okio.Timeout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001 \u0018\u00002\u00020\u0001:\u0001FB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010#\u001a\u00020$2\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010%\u001a\u00020$J\u0006\u0010&\u001a\u00020\tJ\u0006\u0010'\u001a\u00020$J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0002J\u0006\u0010,\u001a\u00020$J;\u0010-\u001a\u0002H.\"\n\b\u0000\u0010.*\u0004\u0018\u00010/2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00020\t2\u0006\u00102\u001a\u0002H.H\u0000¢\u0006\u0004\b3\u00104J\u0006\u00105\u001a\u00020\tJ)\u00106\u001a\u0002H.\"\n\b\u0000\u0010.*\u0004\u0018\u00010/2\u0006\u00102\u001a\u0002H.2\u0006\u00107\u001a\u00020\tH\u0002¢\u0006\u0002\u00108J\u001d\u00109\u001a\u00020\u00152\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\tH\u0000¢\u0006\u0002\b=J\u0012\u0010\u001c\u001a\u0004\u0018\u00010/2\b\u00102\u001a\u0004\u0018\u00010/J\u000e\u0010>\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u001eJ\b\u0010?\u001a\u0004\u0018\u00010@J\u0006\u0010\u001f\u001a\u00020AJ\u0006\u0010\"\u001a\u00020$J\u0006\u0010B\u001a\u00020$J!\u0010C\u001a\u0002H.\"\n\b\u0000\u0010.*\u0004\u0018\u00010/2\u0006\u0010D\u001a\u0002H.H\u0002¢\u0006\u0002\u0010ER\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0001X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001a\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u00020 X\u0004¢\u0006\u0004\n\u0002\u0010!R\u000e\u0010\"\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lokhttp3/internal/connection/Transmitter;", "", "client", "Lokhttp3/OkHttpClient;", "call", "Lokhttp3/Call;", "(Lokhttp3/OkHttpClient;Lokhttp3/Call;)V", "callStackTrace", "canceled", "", "connection", "Lokhttp3/internal/connection/RealConnection;", "getConnection", "()Lokhttp3/internal/connection/RealConnection;", "setConnection", "(Lokhttp3/internal/connection/RealConnection;)V", "connectionPool", "Lokhttp3/internal/connection/RealConnectionPool;", "eventListener", "Lokhttp3/EventListener;", "exchange", "Lokhttp3/internal/connection/Exchange;", "exchangeFinder", "Lokhttp3/internal/connection/ExchangeFinder;", "exchangeRequestDone", "exchangeResponseDone", "isCanceled", "()Z", "noMoreExchanges", "request", "Lokhttp3/Request;", "timeout", "okhttp3/internal/connection/Transmitter$timeout$1", "Lokhttp3/internal/connection/Transmitter$timeout$1;", "timeoutEarlyExit", "acquireConnectionNoEvents", "", "callStart", "canRetry", "cancel", "createAddress", "Lokhttp3/Address;", "url", "Lokhttp3/HttpUrl;", "exchangeDoneDueToException", "exchangeMessageDone", "E", "Ljava/io/IOException;", "requestDone", "responseDone", "e", "exchangeMessageDone$okhttp", "(Lokhttp3/internal/connection/Exchange;ZZLjava/io/IOException;)Ljava/io/IOException;", "hasExchange", "maybeReleaseConnection", "force", "(Ljava/io/IOException;Z)Ljava/io/IOException;", "newExchange", "chain", "Lokhttp3/Interceptor$Chain;", "doExtensiveHealthChecks", "newExchange$okhttp", "prepareToConnect", "releaseConnectionNoEvents", "Ljava/net/Socket;", "Lokio/Timeout;", "timeoutEnter", "timeoutExit", "cause", "(Ljava/io/IOException;)Ljava/io/IOException;", "TransmitterReference", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class Transmitter {
    private final Call call;
    private Object callStackTrace;
    private boolean canceled;
    private final OkHttpClient client;
    @Nullable
    private RealConnection connection;
    private final RealConnectionPool connectionPool = this.client.connectionPool().getDelegate$okhttp();
    private final EventListener eventListener = this.client.eventListenerFactory().create(this.call);
    private Exchange exchange;
    private ExchangeFinder exchangeFinder;
    private boolean exchangeRequestDone;
    private boolean exchangeResponseDone;
    private boolean noMoreExchanges;
    private Request request;
    private final Transmitter$timeout$1 timeout;
    private boolean timeoutEarlyExit;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lokhttp3/internal/connection/Transmitter$TransmitterReference;", "Ljava/lang/ref/WeakReference;", "Lokhttp3/internal/connection/Transmitter;", "referent", "callStackTrace", "", "(Lokhttp3/internal/connection/Transmitter;Ljava/lang/Object;)V", "getCallStackTrace", "()Ljava/lang/Object;", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class TransmitterReference extends WeakReference<Transmitter> {
        @Nullable
        private final Object callStackTrace;

        @Nullable
        public final Object getCallStackTrace() {
            return this.callStackTrace;
        }

        public TransmitterReference(@NotNull Transmitter transmitter, @Nullable Object obj) {
            Intrinsics.checkParameterIsNotNull(transmitter, "referent");
            super(transmitter);
            this.callStackTrace = obj;
        }
    }

    public Transmitter(@NotNull OkHttpClient okHttpClient, @NotNull Call call) {
        Intrinsics.checkParameterIsNotNull(okHttpClient, "client");
        Intrinsics.checkParameterIsNotNull(call, NotificationCompat.CATEGORY_CALL);
        this.client = okHttpClient;
        this.call = call;
        okHttpClient = new Transmitter$timeout$1(this);
        okHttpClient.timeout((long) this.client.callTimeoutMillis(), TimeUnit.MILLISECONDS);
        this.timeout = okHttpClient;
    }

    @Nullable
    public final RealConnection getConnection() {
        return this.connection;
    }

    public final void setConnection(@Nullable RealConnection realConnection) {
        this.connection = realConnection;
    }

    public final boolean isCanceled() {
        boolean z;
        synchronized (this.connectionPool) {
            z = this.canceled;
        }
        return z;
    }

    @NotNull
    public final Timeout timeout() {
        return this.timeout;
    }

    public final void timeoutEnter() {
        this.timeout.enter();
    }

    public final void timeoutEarlyExit() {
        if ((this.timeoutEarlyExit ^ 1) != 0) {
            this.timeoutEarlyExit = true;
            this.timeout.exit();
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    private final <E extends IOException> E timeoutExit(E e) {
        if (this.timeoutEarlyExit || !this.timeout.exit()) {
            return e;
        }
        E interruptedIOException = new InterruptedIOException("timeout");
        if (e != null) {
            interruptedIOException.initCause(e);
        }
        return interruptedIOException;
    }

    public final void callStart() {
        this.callStackTrace = Platform.Companion.get().getStackTraceForCloseable("response.body().close()");
        this.eventListener.callStart(this.call);
    }

    public final void prepareToConnect(@NotNull Request request) {
        Intrinsics.checkParameterIsNotNull(request, "request");
        Request request2 = this.request;
        if (request2 != null) {
            if (request2 == null) {
                Intrinsics.throwNpe();
            }
            if (Util.canReuseConnectionFor(request2.url(), request.url())) {
                ExchangeFinder exchangeFinder = this.exchangeFinder;
                if (exchangeFinder == null) {
                    Intrinsics.throwNpe();
                }
                if (exchangeFinder.hasRouteToTry()) {
                    return;
                }
            }
            if ((this.exchange == null ? 1 : null) == null) {
                throw new IllegalStateException("Check failed.".toString());
            } else if (this.exchangeFinder != null) {
                maybeReleaseConnection(null, true);
                this.exchangeFinder = null;
            }
        }
        this.request = request;
        this.exchangeFinder = new ExchangeFinder(this, this.connectionPool, createAddress(request.url()), this.call, this.eventListener);
    }

    private final Address createAddress(HttpUrl httpUrl) {
        HostnameVerifier hostnameVerifier;
        SSLSocketFactory sSLSocketFactory;
        CertificatePinner certificatePinner;
        Transmitter transmitter = this;
        if (httpUrl.isHttps()) {
            SSLSocketFactory sslSocketFactory = transmitter.client.sslSocketFactory();
            hostnameVerifier = transmitter.client.hostnameVerifier();
            sSLSocketFactory = sslSocketFactory;
            certificatePinner = transmitter.client.certificatePinner();
        } else {
            sSLSocketFactory = null;
            hostnameVerifier = sSLSocketFactory;
            certificatePinner = hostnameVerifier;
        }
        return new Address(httpUrl.host(), httpUrl.port(), transmitter.client.dns(), transmitter.client.socketFactory(), sSLSocketFactory, hostnameVerifier, certificatePinner, transmitter.client.proxyAuthenticator(), transmitter.client.proxy(), transmitter.client.protocols(), transmitter.client.connectionSpecs(), transmitter.client.proxySelector());
    }

    @NotNull
    public final Exchange newExchange$okhttp(@NotNull Chain chain, boolean z) {
        Intrinsics.checkParameterIsNotNull(chain, "chain");
        synchronized (this.connectionPool) {
            int i = 1;
            if ((this.noMoreExchanges ^ 1) != 0) {
                if (this.exchange != null) {
                    i = 0;
                }
                if (i != 0) {
                    Unit unit = Unit.INSTANCE;
                } else {
                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());
                }
            }
            throw new IllegalStateException("released".toString());
        }
        ExchangeFinder exchangeFinder = this.exchangeFinder;
        if (exchangeFinder == null) {
            Intrinsics.throwNpe();
        }
        ExchangeCodec find = exchangeFinder.find(this.client, chain, z);
        Call call = this.call;
        EventListener eventListener = this.eventListener;
        ExchangeFinder exchangeFinder2 = this.exchangeFinder;
        if (exchangeFinder2 == null) {
            Intrinsics.throwNpe();
        }
        Chain exchange = new Exchange(this, call, eventListener, exchangeFinder2, find);
        synchronized (this.connectionPool) {
            this.exchange = exchange;
            this.exchangeRequestDone = false;
            this.exchangeResponseDone = false;
        }
        return exchange;
    }

    public final void acquireConnectionNoEvents(@NotNull RealConnection realConnection) {
        Intrinsics.checkParameterIsNotNull(realConnection, "connection");
        boolean holdsLock = Thread.holdsLock(this.connectionPool);
        if (_Assertions.ENABLED) {
            if (!holdsLock) {
                throw new AssertionError("Assertion failed");
            }
        }
        if ((this.connection == null ? 1 : null) != null) {
            this.connection = realConnection;
            realConnection.getTransmitters().add(new TransmitterReference(this, this.callStackTrace));
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @Nullable
    public final Socket releaseConnectionNoEvents() {
        boolean holdsLock = Thread.holdsLock(this.connectionPool);
        if (_Assertions.ENABLED) {
            if (!holdsLock) {
                throw new AssertionError("Assertion failed");
            }
        }
        RealConnection realConnection = this.connection;
        if (realConnection == null) {
            Intrinsics.throwNpe();
        }
        Object obj = null;
        int i = 0;
        for (Reference reference : realConnection.getTransmitters()) {
            if (Intrinsics.areEqual((Transmitter) reference.get(), (Object) this)) {
                break;
            }
            i++;
        }
        i = -1;
        if (i != -1) {
            obj = 1;
        }
        if (obj != null) {
            realConnection = this.connection;
            if (realConnection == null) {
                Intrinsics.throwNpe();
            }
            realConnection.getTransmitters().remove(i);
            this.connection = null;
            if (realConnection.getTransmitters().isEmpty()) {
                realConnection.setIdleAtNanos$okhttp(System.nanoTime());
                if (this.connectionPool.connectionBecameIdle(realConnection)) {
                    return realConnection.socket();
                }
            }
            return null;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final void exchangeDoneDueToException() {
        synchronized (this.connectionPool) {
            if ((this.noMoreExchanges ^ 1) != 0) {
                this.exchange = null;
                Unit unit = Unit.INSTANCE;
            } else {
                throw new IllegalStateException("Check failed.".toString());
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <E extends java.io.IOException> E exchangeMessageDone$okhttp(@org.jetbrains.annotations.NotNull okhttp3.internal.connection.Exchange r3, boolean r4, boolean r5, E r6) {
        /*
        r2 = this;
        r0 = "exchange";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r3, r0);
        r0 = r2.connectionPool;
        monitor-enter(r0);
        r1 = r2.exchange;	 Catch:{ all -> 0x0058 }
        r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1);	 Catch:{ all -> 0x0058 }
        r1 = 1;
        r3 = r3 ^ r1;
        if (r3 == 0) goto L_0x0014;
    L_0x0012:
        monitor-exit(r0);
        return r6;
    L_0x0014:
        r3 = 0;
        if (r4 == 0) goto L_0x001d;
    L_0x0017:
        r4 = r2.exchangeRequestDone;	 Catch:{ all -> 0x0058 }
        r4 = r4 ^ r1;
        r2.exchangeRequestDone = r1;	 Catch:{ all -> 0x0058 }
        goto L_0x001e;
    L_0x001d:
        r4 = 0;
    L_0x001e:
        if (r5 == 0) goto L_0x0027;
    L_0x0020:
        r5 = r2.exchangeResponseDone;	 Catch:{ all -> 0x0058 }
        if (r5 != 0) goto L_0x0025;
    L_0x0024:
        r4 = 1;
    L_0x0025:
        r2.exchangeResponseDone = r1;	 Catch:{ all -> 0x0058 }
    L_0x0027:
        r5 = r2.exchangeRequestDone;	 Catch:{ all -> 0x0058 }
        if (r5 == 0) goto L_0x004d;
    L_0x002b:
        r5 = r2.exchangeResponseDone;	 Catch:{ all -> 0x0058 }
        if (r5 == 0) goto L_0x004d;
    L_0x002f:
        if (r4 == 0) goto L_0x004d;
    L_0x0031:
        r4 = r2.exchange;	 Catch:{ all -> 0x0058 }
        if (r4 != 0) goto L_0x0038;
    L_0x0035:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x0058 }
    L_0x0038:
        r4 = r4.connection();	 Catch:{ all -> 0x0058 }
        if (r4 != 0) goto L_0x0041;
    L_0x003e:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x0058 }
    L_0x0041:
        r5 = r4.getSuccessCount$okhttp();	 Catch:{ all -> 0x0058 }
        r5 = r5 + r1;
        r4.setSuccessCount$okhttp(r5);	 Catch:{ all -> 0x0058 }
        r4 = 0;
        r2.exchange = r4;	 Catch:{ all -> 0x0058 }
        goto L_0x004e;
    L_0x004d:
        r1 = 0;
    L_0x004e:
        r4 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0058 }
        monitor-exit(r0);
        if (r1 == 0) goto L_0x0057;
    L_0x0053:
        r6 = r2.maybeReleaseConnection(r6, r3);
    L_0x0057:
        return r6;
    L_0x0058:
        r3 = move-exception;
        monitor-exit(r0);
        throw r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.Transmitter.exchangeMessageDone$okhttp(okhttp3.internal.connection.Exchange, boolean, boolean, java.io.IOException):E");
    }

    @Nullable
    public final IOException noMoreExchanges(@Nullable IOException iOException) {
        synchronized (this.connectionPool) {
            this.noMoreExchanges = true;
            Unit unit = Unit.INSTANCE;
        }
        return maybeReleaseConnection(iOException, false);
    }

    private final <E extends IOException> E maybeReleaseConnection(E e, boolean z) {
        ObjectRef objectRef = new ObjectRef();
        synchronized (this.connectionPool) {
            Object obj;
            Object obj2 = null;
            if (z) {
                if (this.exchange != null) {
                    obj = null;
                    if (obj == null) {
                        objectRef.element = this.connection;
                        Socket releaseConnectionNoEvents = (this.connection == null && this.exchange == null && (z || this.noMoreExchanges)) ? releaseConnectionNoEvents() : false;
                        if (this.connection != null) {
                            objectRef.element = null;
                        }
                        obj = (this.noMoreExchanges || this.exchange != null) ? null : 1;
                        Unit unit = Unit.INSTANCE;
                    } else {
                        throw new IllegalStateException("cannot release connection while it is in use".toString());
                    }
                }
            }
            obj = 1;
            if (obj == null) {
                throw new IllegalStateException("cannot release connection while it is in use".toString());
            }
            objectRef.element = this.connection;
            if (this.connection == null) {
            }
            if (this.connection != null) {
                objectRef.element = null;
            }
            if (this.noMoreExchanges) {
            }
            Unit unit2 = Unit.INSTANCE;
        }
        if (releaseConnectionNoEvents == true) {
            Util.closeQuietly(releaseConnectionNoEvents);
        }
        z = objectRef.element;
        if (((Connection) z) != null) {
            EventListener eventListener = this.eventListener;
            Call call = this.call;
            Connection connection = (Connection) z;
            if (connection == null) {
                Intrinsics.throwNpe();
            }
            eventListener.connectionReleased(call, connection);
        }
        if (obj != null) {
            if (e != null) {
                obj2 = 1;
            }
            e = timeoutExit(e);
            if (obj2 != null) {
                z = this.eventListener;
                Call call2 = this.call;
                if (e == null) {
                    Intrinsics.throwNpe();
                }
                z.callFailed(call2, e);
            } else {
                this.eventListener.callEnd(this.call);
            }
        }
        return e;
    }

    public final boolean canRetry() {
        ExchangeFinder exchangeFinder = this.exchangeFinder;
        if (exchangeFinder == null) {
            Intrinsics.throwNpe();
        }
        if (exchangeFinder.hasStreamFailure()) {
            exchangeFinder = this.exchangeFinder;
            if (exchangeFinder == null) {
                Intrinsics.throwNpe();
            }
            if (exchangeFinder.hasRouteToTry()) {
                return true;
            }
        }
        return false;
    }

    public final boolean hasExchange() {
        boolean z;
        synchronized (this.connectionPool) {
            z = this.exchange != null;
        }
        return z;
    }

    public final void cancel() {
        RealConnection connectingConnection;
        synchronized (this.connectionPool) {
            Unit unit;
            this.canceled = true;
            Exchange exchange = this.exchange;
            ExchangeFinder exchangeFinder = this.exchangeFinder;
            if (exchangeFinder != null) {
                connectingConnection = exchangeFinder.connectingConnection();
                if (connectingConnection != null) {
                    unit = Unit.INSTANCE;
                }
            }
            connectingConnection = this.connection;
            unit = Unit.INSTANCE;
        }
        if (exchange != null) {
            exchange.cancel();
        } else if (connectingConnection != null) {
            connectingConnection.cancel();
        }
    }
}
