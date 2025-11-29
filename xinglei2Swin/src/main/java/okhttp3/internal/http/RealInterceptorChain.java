package okhttp3.internal.http;

import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.Interceptor;
import okhttp3.Interceptor.Chain;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.Transmitter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BU\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0002\u0010\u0012J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\nH\u0016J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\b\u0010\u0019\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0006\u0010\u0005\u001a\u00020\u0006J\u0018\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0018\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0018\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010 \u001a\u00020\nH\u0016R\u000e\u0010\r\u001a\u00020\u000eX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lokhttp3/internal/http/RealInterceptorChain;", "Lokhttp3/Interceptor$Chain;", "interceptors", "", "Lokhttp3/Interceptor;", "transmitter", "Lokhttp3/internal/connection/Transmitter;", "exchange", "Lokhttp3/internal/connection/Exchange;", "index", "", "request", "Lokhttp3/Request;", "call", "Lokhttp3/Call;", "connectTimeout", "readTimeout", "writeTimeout", "(Ljava/util/List;Lokhttp3/internal/connection/Transmitter;Lokhttp3/internal/connection/Exchange;ILokhttp3/Request;Lokhttp3/Call;III)V", "calls", "connectTimeoutMillis", "connection", "Lokhttp3/Connection;", "proceed", "Lokhttp3/Response;", "readTimeoutMillis", "withConnectTimeout", "timeout", "unit", "Ljava/util/concurrent/TimeUnit;", "withReadTimeout", "withWriteTimeout", "writeTimeoutMillis", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class RealInterceptorChain implements Chain {
    private final Call call;
    private int calls;
    private final int connectTimeout;
    private final Exchange exchange;
    private final int index;
    private final List<Interceptor> interceptors;
    private final int readTimeout;
    private final Request request;
    private final Transmitter transmitter;
    private final int writeTimeout;

    public RealInterceptorChain(@NotNull List<? extends Interceptor> list, @NotNull Transmitter transmitter, @Nullable Exchange exchange, int i, @NotNull Request request, @NotNull Call call, int i2, int i3, int i4) {
        Intrinsics.checkParameterIsNotNull(list, "interceptors");
        Intrinsics.checkParameterIsNotNull(transmitter, "transmitter");
        Intrinsics.checkParameterIsNotNull(request, "request");
        Intrinsics.checkParameterIsNotNull(call, NotificationCompat.CATEGORY_CALL);
        this.interceptors = list;
        this.transmitter = transmitter;
        this.exchange = exchange;
        this.index = i;
        this.request = request;
        this.call = call;
        this.connectTimeout = i2;
        this.readTimeout = i3;
        this.writeTimeout = i4;
    }

    @Nullable
    public Connection connection() {
        Exchange exchange = this.exchange;
        return exchange != null ? exchange.connection() : null;
    }

    public int connectTimeoutMillis() {
        return this.connectTimeout;
    }

    @NotNull
    public Chain withConnectTimeout(int i, @NotNull TimeUnit timeUnit) {
        Intrinsics.checkParameterIsNotNull(timeUnit, "unit");
        return new RealInterceptorChain(this.interceptors, this.transmitter, this.exchange, this.index, this.request, this.call, Util.checkDuration("timeout", (long) i, timeUnit), this.readTimeout, this.writeTimeout);
    }

    public int readTimeoutMillis() {
        return this.readTimeout;
    }

    @NotNull
    public Chain withReadTimeout(int i, @NotNull TimeUnit timeUnit) {
        Intrinsics.checkParameterIsNotNull(timeUnit, "unit");
        return new RealInterceptorChain(this.interceptors, this.transmitter, this.exchange, this.index, this.request, this.call, this.connectTimeout, Util.checkDuration("timeout", (long) i, timeUnit), this.writeTimeout);
    }

    public int writeTimeoutMillis() {
        return this.writeTimeout;
    }

    @NotNull
    public Chain withWriteTimeout(int i, @NotNull TimeUnit timeUnit) {
        Intrinsics.checkParameterIsNotNull(timeUnit, "unit");
        return new RealInterceptorChain(this.interceptors, this.transmitter, this.exchange, this.index, this.request, this.call, this.connectTimeout, this.readTimeout, Util.checkDuration("timeout", (long) i, timeUnit));
    }

    @NotNull
    public final Transmitter transmitter() {
        return this.transmitter;
    }

    @NotNull
    public final Exchange exchange() {
        Exchange exchange = this.exchange;
        if (exchange == null) {
            Intrinsics.throwNpe();
        }
        return exchange;
    }

    @NotNull
    public Call call() {
        return this.call;
    }

    @NotNull
    public Request request() {
        return this.request;
    }

    @NotNull
    public Response proceed(@NotNull Request request) {
        Intrinsics.checkParameterIsNotNull(request, "request");
        return proceed(request, this.transmitter, this.exchange);
    }

    @NotNull
    public final Response proceed(@NotNull Request request, @NotNull Transmitter transmitter, @Nullable Exchange exchange) throws IOException {
        Intrinsics.checkParameterIsNotNull(request, "request");
        Intrinsics.checkParameterIsNotNull(transmitter, "transmitter");
        if (this.index < this.interceptors.size()) {
            Object obj;
            String str;
            String str2;
            RealInterceptorChain realInterceptorChain;
            Interceptor interceptor;
            Response intercept;
            String str3;
            StringBuilder stringBuilder;
            StringBuilder stringBuilder2;
            int i = 1;
            r0.calls++;
            Exchange exchange2 = r0.exchange;
            if (exchange2 != null) {
                RealConnection connection = exchange2.connection();
                if (connection == null) {
                    Intrinsics.throwNpe();
                }
                if (!connection.supportsUrl(request.url())) {
                    obj = null;
                    str = "network interceptor ";
                    if (obj == null) {
                        if (r0.exchange != null) {
                            if (r0.calls <= 1) {
                                obj = null;
                                str2 = " must call proceed() exactly once";
                                if (obj == null) {
                                    realInterceptorChain = new RealInterceptorChain(r0.interceptors, transmitter, exchange, r0.index + 1, request, r0.call, r0.connectTimeout, r0.readTimeout, r0.writeTimeout);
                                    interceptor = (Interceptor) r0.interceptors.get(r0.index);
                                    intercept = interceptor.intercept(realInterceptorChain);
                                    str3 = "interceptor ";
                                    if (intercept != null) {
                                        if (exchange != null && r0.index + 1 < r0.interceptors.size()) {
                                            if (realInterceptorChain.calls == 1) {
                                                obj = null;
                                                if (obj == null) {
                                                    if (intercept.body() == null) {
                                                        i = 0;
                                                    }
                                                    if (i == 0) {
                                                        return intercept;
                                                    }
                                                    stringBuilder = new StringBuilder();
                                                    stringBuilder.append(str3);
                                                    stringBuilder.append(interceptor);
                                                    stringBuilder.append(" returned a response with no body");
                                                    throw new IllegalStateException(stringBuilder.toString().toString());
                                                }
                                                stringBuilder = new StringBuilder();
                                                stringBuilder.append(str);
                                                stringBuilder.append(interceptor);
                                                stringBuilder.append(str2);
                                                throw new IllegalStateException(stringBuilder.toString().toString());
                                            }
                                        }
                                        obj = 1;
                                        if (obj == null) {
                                            stringBuilder = new StringBuilder();
                                            stringBuilder.append(str);
                                            stringBuilder.append(interceptor);
                                            stringBuilder.append(str2);
                                            throw new IllegalStateException(stringBuilder.toString().toString());
                                        }
                                        if (intercept.body() == null) {
                                            i = 0;
                                        }
                                        if (i == 0) {
                                            return intercept;
                                        }
                                        stringBuilder = new StringBuilder();
                                        stringBuilder.append(str3);
                                        stringBuilder.append(interceptor);
                                        stringBuilder.append(" returned a response with no body");
                                        throw new IllegalStateException(stringBuilder.toString().toString());
                                    }
                                    stringBuilder2 = new StringBuilder();
                                    stringBuilder2.append(str3);
                                    stringBuilder2.append(interceptor);
                                    stringBuilder2.append(" returned null");
                                    throw new NullPointerException(stringBuilder2.toString());
                                }
                                stringBuilder = new StringBuilder();
                                stringBuilder.append(str);
                                stringBuilder.append((Interceptor) r0.interceptors.get(r0.index - 1));
                                stringBuilder.append(str2);
                                throw new IllegalStateException(stringBuilder.toString().toString());
                            }
                        }
                        obj = 1;
                        str2 = " must call proceed() exactly once";
                        if (obj == null) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append(str);
                            stringBuilder.append((Interceptor) r0.interceptors.get(r0.index - 1));
                            stringBuilder.append(str2);
                            throw new IllegalStateException(stringBuilder.toString().toString());
                        }
                        realInterceptorChain = new RealInterceptorChain(r0.interceptors, transmitter, exchange, r0.index + 1, request, r0.call, r0.connectTimeout, r0.readTimeout, r0.writeTimeout);
                        interceptor = (Interceptor) r0.interceptors.get(r0.index);
                        intercept = interceptor.intercept(realInterceptorChain);
                        str3 = "interceptor ";
                        if (intercept != null) {
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(str3);
                            stringBuilder2.append(interceptor);
                            stringBuilder2.append(" returned null");
                            throw new NullPointerException(stringBuilder2.toString());
                        } else if (realInterceptorChain.calls == 1) {
                            obj = null;
                            if (obj == null) {
                                if (intercept.body() == null) {
                                    i = 0;
                                }
                                if (i == 0) {
                                    return intercept;
                                }
                                stringBuilder = new StringBuilder();
                                stringBuilder.append(str3);
                                stringBuilder.append(interceptor);
                                stringBuilder.append(" returned a response with no body");
                                throw new IllegalStateException(stringBuilder.toString().toString());
                            }
                            stringBuilder = new StringBuilder();
                            stringBuilder.append(str);
                            stringBuilder.append(interceptor);
                            stringBuilder.append(str2);
                            throw new IllegalStateException(stringBuilder.toString().toString());
                        } else {
                            obj = 1;
                            if (obj == null) {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append(str);
                                stringBuilder.append(interceptor);
                                stringBuilder.append(str2);
                                throw new IllegalStateException(stringBuilder.toString().toString());
                            }
                            if (intercept.body() == null) {
                                i = 0;
                            }
                            if (i == 0) {
                                return intercept;
                            }
                            stringBuilder = new StringBuilder();
                            stringBuilder.append(str3);
                            stringBuilder.append(interceptor);
                            stringBuilder.append(" returned a response with no body");
                            throw new IllegalStateException(stringBuilder.toString().toString());
                        }
                    }
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append((Interceptor) r0.interceptors.get(r0.index - 1));
                    stringBuilder.append(" must retain the same host and port");
                    throw new IllegalStateException(stringBuilder.toString().toString());
                }
            }
            obj = 1;
            str = "network interceptor ";
            if (obj == null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append((Interceptor) r0.interceptors.get(r0.index - 1));
                stringBuilder.append(" must retain the same host and port");
                throw new IllegalStateException(stringBuilder.toString().toString());
            }
            if (r0.exchange != null) {
                if (r0.calls <= 1) {
                    obj = null;
                    str2 = " must call proceed() exactly once";
                    if (obj == null) {
                        realInterceptorChain = new RealInterceptorChain(r0.interceptors, transmitter, exchange, r0.index + 1, request, r0.call, r0.connectTimeout, r0.readTimeout, r0.writeTimeout);
                        interceptor = (Interceptor) r0.interceptors.get(r0.index);
                        intercept = interceptor.intercept(realInterceptorChain);
                        str3 = "interceptor ";
                        if (intercept != null) {
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(str3);
                            stringBuilder2.append(interceptor);
                            stringBuilder2.append(" returned null");
                            throw new NullPointerException(stringBuilder2.toString());
                        } else if (realInterceptorChain.calls == 1) {
                            obj = 1;
                            if (obj == null) {
                                if (intercept.body() == null) {
                                    i = 0;
                                }
                                if (i == 0) {
                                    return intercept;
                                }
                                stringBuilder = new StringBuilder();
                                stringBuilder.append(str3);
                                stringBuilder.append(interceptor);
                                stringBuilder.append(" returned a response with no body");
                                throw new IllegalStateException(stringBuilder.toString().toString());
                            }
                            stringBuilder = new StringBuilder();
                            stringBuilder.append(str);
                            stringBuilder.append(interceptor);
                            stringBuilder.append(str2);
                            throw new IllegalStateException(stringBuilder.toString().toString());
                        } else {
                            obj = null;
                            if (obj == null) {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append(str);
                                stringBuilder.append(interceptor);
                                stringBuilder.append(str2);
                                throw new IllegalStateException(stringBuilder.toString().toString());
                            }
                            if (intercept.body() == null) {
                                i = 0;
                            }
                            if (i == 0) {
                                return intercept;
                            }
                            stringBuilder = new StringBuilder();
                            stringBuilder.append(str3);
                            stringBuilder.append(interceptor);
                            stringBuilder.append(" returned a response with no body");
                            throw new IllegalStateException(stringBuilder.toString().toString());
                        }
                    }
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append((Interceptor) r0.interceptors.get(r0.index - 1));
                    stringBuilder.append(str2);
                    throw new IllegalStateException(stringBuilder.toString().toString());
                }
            }
            obj = 1;
            str2 = " must call proceed() exactly once";
            if (obj == null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append((Interceptor) r0.interceptors.get(r0.index - 1));
                stringBuilder.append(str2);
                throw new IllegalStateException(stringBuilder.toString().toString());
            }
            realInterceptorChain = new RealInterceptorChain(r0.interceptors, transmitter, exchange, r0.index + 1, request, r0.call, r0.connectTimeout, r0.readTimeout, r0.writeTimeout);
            interceptor = (Interceptor) r0.interceptors.get(r0.index);
            intercept = interceptor.intercept(realInterceptorChain);
            str3 = "interceptor ";
            if (intercept != null) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str3);
                stringBuilder2.append(interceptor);
                stringBuilder2.append(" returned null");
                throw new NullPointerException(stringBuilder2.toString());
            } else if (realInterceptorChain.calls == 1) {
                obj = null;
                if (obj == null) {
                    if (intercept.body() == null) {
                        i = 0;
                    }
                    if (i == 0) {
                        return intercept;
                    }
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str3);
                    stringBuilder.append(interceptor);
                    stringBuilder.append(" returned a response with no body");
                    throw new IllegalStateException(stringBuilder.toString().toString());
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(interceptor);
                stringBuilder.append(str2);
                throw new IllegalStateException(stringBuilder.toString().toString());
            } else {
                obj = 1;
                if (obj == null) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(interceptor);
                    stringBuilder.append(str2);
                    throw new IllegalStateException(stringBuilder.toString().toString());
                }
                if (intercept.body() == null) {
                    i = 0;
                }
                if (i == 0) {
                    return intercept;
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append(str3);
                stringBuilder.append(interceptor);
                stringBuilder.append(" returned a response with no body");
                throw new IllegalStateException(stringBuilder.toString().toString());
            }
        }
        throw new AssertionError();
    }
}
