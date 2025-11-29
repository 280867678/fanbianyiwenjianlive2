package okhttp3;

import androidx.core.app.NotificationCompat;
import com.seven.movie.commonservice.api.ApiConstant.SEARCH_RESULT;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin._Assertions;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheInterceptor;
import okhttp3.internal.connection.ConnectInterceptor;
import okhttp3.internal.connection.Transmitter;
import okhttp3.internal.http.BridgeInterceptor;
import okhttp3.internal.http.CallServerInterceptor;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http.RetryAndFollowUpInterceptor;
import okhttp3.internal.platform.Platform;
import okio.Timeout;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 '2\u00020\u0001:\u0002&'B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0000H\u0016J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0006\u0010\u001d\u001a\u00020\u001cJ\b\u0010\u001e\u001a\u00020\u0007H\u0016J\b\u0010\u001f\u001a\u00020\u0007H\u0016J\u0006\u0010 \u001a\u00020!J\b\u0010\"\u001a\u00020\u0005H\u0016J\b\u0010#\u001a\u00020$H\u0016J\u0006\u0010%\u001a\u00020!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X.¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lokhttp3/RealCall;", "Lokhttp3/Call;", "client", "Lokhttp3/OkHttpClient;", "originalRequest", "Lokhttp3/Request;", "forWebSocket", "", "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Z)V", "getClient", "()Lokhttp3/OkHttpClient;", "executed", "getExecuted", "()Z", "setExecuted", "(Z)V", "getForWebSocket", "getOriginalRequest", "()Lokhttp3/Request;", "transmitter", "Lokhttp3/internal/connection/Transmitter;", "cancel", "", "clone", "enqueue", "responseCallback", "Lokhttp3/Callback;", "execute", "Lokhttp3/Response;", "getResponseWithInterceptorChain", "isCanceled", "isExecuted", "redactedUrl", "", "request", "timeout", "Lokio/Timeout;", "toLoggableString", "AsyncCall", "Companion", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class RealCall implements Call {
    public static final Companion Companion = new Companion();
    @NotNull
    private final OkHttpClient client;
    private boolean executed;
    private final boolean forWebSocket;
    @NotNull
    private final Request originalRequest;
    private Transmitter transmitter;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0012\u0010\u0011\u001a\u00020\b2\n\u0010\u0012\u001a\u00060\u0000R\u00020\fJ\b\u0010\u0013\u001a\u00020\bH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lokhttp3/RealCall$AsyncCall;", "Ljava/lang/Runnable;", "responseCallback", "Lokhttp3/Callback;", "(Lokhttp3/RealCall;Lokhttp3/Callback;)V", "callsPerHost", "Ljava/util/concurrent/atomic/AtomicInteger;", "executeOn", "", "executorService", "Ljava/util/concurrent/ExecutorService;", "get", "Lokhttp3/RealCall;", "host", "", "request", "Lokhttp3/Request;", "reuseCallsPerHostFrom", "other", "run", "okhttp"}, k = 1, mv = {1, 1, 15})
    public final class AsyncCall implements Runnable {
        private volatile AtomicInteger callsPerHost = new AtomicInteger(null);
        private final Callback responseCallback;
        final /* synthetic */ RealCall this$0;

        public AsyncCall(@NotNull RealCall realCall, Callback callback) {
            Intrinsics.checkParameterIsNotNull(callback, "responseCallback");
            this.this$0 = realCall;
            this.responseCallback = callback;
        }

        @NotNull
        public final AtomicInteger callsPerHost() {
            return this.callsPerHost;
        }

        public final void reuseCallsPerHostFrom(@NotNull AsyncCall asyncCall) {
            Intrinsics.checkParameterIsNotNull(asyncCall, SEARCH_RESULT.OTHER);
            this.callsPerHost = asyncCall.callsPerHost;
        }

        @NotNull
        public final String host() {
            return this.this$0.getOriginalRequest().url().host();
        }

        @NotNull
        public final Request request() {
            return this.this$0.getOriginalRequest();
        }

        @NotNull
        public final RealCall get() {
            return this.this$0;
        }

        public final void executeOn(@NotNull ExecutorService executorService) {
            Intrinsics.checkParameterIsNotNull(executorService, "executorService");
            int holdsLock = Thread.holdsLock(this.this$0.getClient().dispatcher()) ^ 1;
            if (_Assertions.ENABLED) {
                if (holdsLock == 0) {
                    throw new AssertionError("Assertion failed");
                }
            }
            try {
                executorService.execute(this);
            } catch (ExecutorService executorService2) {
                IOException interruptedIOException = new InterruptedIOException("executor rejected");
                interruptedIOException.initCause(executorService2);
                RealCall.access$getTransmitter$p(this.this$0).noMoreExchanges(interruptedIOException);
                this.responseCallback.onFailure(this.this$0, interruptedIOException);
            } finally {
                this.this$0.getClient().dispatcher().finished$okhttp(this);
            }
        }

        public void run() {
            Object obj;
            Throwable e;
            Platform platform;
            StringBuilder stringBuilder;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("OkHttp ");
            stringBuilder2.append(this.this$0.redactedUrl());
            String stringBuilder3 = stringBuilder2.toString();
            Thread currentThread = Thread.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(currentThread, "currentThread");
            String name = currentThread.getName();
            currentThread.setName(stringBuilder3);
            try {
                Dispatcher dispatcher;
                RealCall.access$getTransmitter$p(this.this$0).timeoutEnter();
                try {
                    obj = 1;
                    try {
                        this.responseCallback.onResponse(this.this$0, this.this$0.getResponseWithInterceptorChain());
                        dispatcher = this.this$0.getClient().dispatcher();
                    } catch (IOException e2) {
                        e = e2;
                        if (obj == null) {
                            platform = Platform.Companion.get();
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("Callback failure for ");
                            stringBuilder.append(this.this$0.toLoggableString());
                            platform.log(4, stringBuilder.toString(), e);
                        } else {
                            this.responseCallback.onFailure(this.this$0, e);
                        }
                        dispatcher = this.this$0.getClient().dispatcher();
                        dispatcher.finished$okhttp(this);
                        currentThread.setName(name);
                    }
                } catch (Throwable e3) {
                    e = e3;
                    obj = null;
                    if (obj == null) {
                        this.responseCallback.onFailure(this.this$0, e);
                    } else {
                        platform = Platform.Companion.get();
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Callback failure for ");
                        stringBuilder.append(this.this$0.toLoggableString());
                        platform.log(4, stringBuilder.toString(), e);
                    }
                    dispatcher = this.this$0.getClient().dispatcher();
                    dispatcher.finished$okhttp(this);
                    currentThread.setName(name);
                }
                dispatcher.finished$okhttp(this);
                currentThread.setName(name);
            } catch (Throwable th) {
                currentThread.setName(name);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lokhttp3/RealCall$Companion;", "", "()V", "newRealCall", "Lokhttp3/RealCall;", "client", "Lokhttp3/OkHttpClient;", "originalRequest", "Lokhttp3/Request;", "forWebSocket", "", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final RealCall newRealCall(@NotNull OkHttpClient okHttpClient, @NotNull Request request, boolean z) {
            Intrinsics.checkParameterIsNotNull(okHttpClient, "client");
            Intrinsics.checkParameterIsNotNull(request, "originalRequest");
            RealCall realCall = new RealCall(okHttpClient, request, z);
            realCall.transmitter = new Transmitter(okHttpClient, realCall);
            return realCall;
        }
    }

    private RealCall(OkHttpClient okHttpClient, Request request, boolean z) {
        this.client = okHttpClient;
        this.originalRequest = request;
        this.forWebSocket = z;
    }

    public static final /* synthetic */ Transmitter access$getTransmitter$p(RealCall realCall) {
        realCall = realCall.transmitter;
        if (realCall == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transmitter");
        }
        return realCall;
    }

    @NotNull
    public final OkHttpClient getClient() {
        return this.client;
    }

    @NotNull
    public final Request getOriginalRequest() {
        return this.originalRequest;
    }

    public final boolean getForWebSocket() {
        return this.forWebSocket;
    }

    public final boolean getExecuted() {
        return this.executed;
    }

    public final void setExecuted(boolean z) {
        this.executed = z;
    }

    public synchronized boolean isExecuted() {
        return this.executed;
    }

    public boolean isCanceled() {
        Transmitter transmitter = this.transmitter;
        if (transmitter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transmitter");
        }
        return transmitter.isCanceled();
    }

    @NotNull
    public Request request() {
        return this.originalRequest;
    }

    @NotNull
    public Response execute() {
        synchronized (this) {
            if ((this.executed ^ 1) != 0) {
                this.executed = true;
                Unit unit = Unit.INSTANCE;
            } else {
                throw new IllegalStateException("Already Executed".toString());
            }
        }
        Transmitter transmitter = this.transmitter;
        if (transmitter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transmitter");
        }
        transmitter.timeoutEnter();
        transmitter = this.transmitter;
        if (transmitter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transmitter");
        }
        transmitter.callStart();
        try {
            this.client.dispatcher().executed$okhttp(this);
            Response responseWithInterceptorChain = getResponseWithInterceptorChain();
            return responseWithInterceptorChain;
        } finally {
            this.client.dispatcher().finished$okhttp(this);
        }
    }

    public void enqueue(@NotNull Callback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "responseCallback");
        synchronized (this) {
            if ((this.executed ^ 1) != 0) {
                this.executed = true;
                Unit unit = Unit.INSTANCE;
            } else {
                throw new IllegalStateException("Already Executed".toString());
            }
        }
        Transmitter transmitter = this.transmitter;
        if (transmitter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transmitter");
        }
        transmitter.callStart();
        this.client.dispatcher().enqueue$okhttp(new AsyncCall(this, callback));
    }

    public void cancel() {
        Transmitter transmitter = this.transmitter;
        if (transmitter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transmitter");
        }
        transmitter.cancel();
    }

    @NotNull
    public Timeout timeout() {
        Transmitter transmitter = this.transmitter;
        if (transmitter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transmitter");
        }
        return transmitter.timeout();
    }

    @NotNull
    public RealCall clone() {
        return Companion.newRealCall(this.client, this.originalRequest, this.forWebSocket);
    }

    @NotNull
    public final String toLoggableString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(isCanceled() ? "canceled " : "");
        stringBuilder.append(this.forWebSocket ? "web socket" : NotificationCompat.CATEGORY_CALL);
        stringBuilder.append(" to ");
        stringBuilder.append(redactedUrl());
        return stringBuilder.toString();
    }

    @NotNull
    public final String redactedUrl() {
        return this.originalRequest.url().redact();
    }

    @NotNull
    public final Response getResponseWithInterceptorChain() throws IOException {
        Transmitter transmitter;
        Throwable th;
        Collection arrayList = new ArrayList();
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, this.client.interceptors());
        arrayList.add(new RetryAndFollowUpInterceptor(this.client));
        arrayList.add(new BridgeInterceptor(this.client.cookieJar()));
        arrayList.add(new CacheInterceptor(this.client.cache()));
        arrayList.add(ConnectInterceptor.INSTANCE);
        if (!this.forWebSocket) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, this.client.networkInterceptors());
        }
        arrayList.add(new CallServerInterceptor(this.forWebSocket));
        Transmitter transmitter2 = this.transmitter;
        String str = "transmitter";
        if (transmitter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        RealInterceptorChain realInterceptorChain = new RealInterceptorChain(arrayList, transmitter2, null, 0, this.originalRequest, this, this.client.connectTimeoutMillis(), this.client.readTimeoutMillis(), this.client.writeTimeoutMillis());
        Object obj = null;
        Transmitter transmitter3;
        try {
            Closeable proceed = realInterceptorChain.proceed(this.originalRequest);
            transmitter3 = this.transmitter;
            if (transmitter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
            }
            if (transmitter3.isCanceled()) {
                Util.closeQuietly(proceed);
                throw new IOException("Canceled");
            }
            transmitter = this.transmitter;
            if (transmitter == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
            }
            transmitter.noMoreExchanges(null);
            return proceed;
        } catch (IOException iOException) {
            transmitter3 = this.transmitter;
            if (transmitter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
            }
            IOException iOException2 = transmitter3.noMoreExchanges(iOException2);
            if (iOException2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Throwable");
            }
            throw iOException2;
        } catch (Throwable th2) {
            th = th2;
            obj = 1;
            if (obj == null) {
                transmitter = this.transmitter;
                if (transmitter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str);
                }
                transmitter.noMoreExchanges(null);
            }
            throw th;
        }
    }
}
