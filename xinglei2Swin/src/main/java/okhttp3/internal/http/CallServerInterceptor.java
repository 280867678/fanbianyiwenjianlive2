package okhttp3.internal.http;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Interceptor.Chain;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.Response$Builder;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealConnection;
import okio.Okio;
import okio.Sink;
import org.eclipse.jetty.http.HttpHeaderValues;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lokhttp3/internal/http/CallServerInterceptor;", "Lokhttp3/Interceptor;", "forWebSocket", "", "(Z)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class CallServerInterceptor implements Interceptor {
    private final boolean forWebSocket;

    public CallServerInterceptor(boolean z) {
        this.forWebSocket = z;
    }

    @NotNull
    public Response intercept(@NotNull Chain chain) throws IOException {
        Response$Builder response$Builder;
        Object obj;
        Intrinsics.checkParameterIsNotNull(chain, "chain");
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Exchange exchange = realInterceptorChain.exchange();
        chain = realInterceptorChain.request();
        RequestBody body = chain.body();
        long currentTimeMillis = System.currentTimeMillis();
        exchange.writeRequestHeaders(chain);
        Object obj2 = null;
        if (!HttpMethod.permitsRequestBody(chain.method()) || body == null) {
            exchange.noRequestBody();
            response$Builder = null;
            obj = null;
        } else {
            if (StringsKt__StringsJVMKt.equals(HttpHeaderValues.CONTINUE, chain.header("Expect"), true)) {
                exchange.flushRequest();
                exchange.responseHeadersStart();
                response$Builder = exchange.readResponseHeaders(true);
                obj = 1;
            } else {
                response$Builder = null;
                obj = null;
            }
            if (response$Builder != null) {
                exchange.noRequestBody();
                RealConnection connection = exchange.connection();
                if (connection == null) {
                    Intrinsics.throwNpe();
                }
                if (!connection.isMultiplexed()) {
                    exchange.noNewExchangesOnConnection();
                }
            } else if (body.isDuplex()) {
                exchange.flushRequest();
                body.writeTo(Okio.buffer(exchange.createRequestBody(chain, true)));
            } else {
                Sink buffer = Okio.buffer(exchange.createRequestBody(chain, false));
                body.writeTo(buffer);
                buffer.close();
            }
        }
        if (body == null || !body.isDuplex()) {
            exchange.finishRequest();
        }
        if (obj == null) {
            exchange.responseHeadersStart();
        }
        if (response$Builder == null) {
            response$Builder = exchange.readResponseHeaders(false);
            if (response$Builder == null) {
                Intrinsics.throwNpe();
            }
        }
        Response$Builder request = response$Builder.request(chain);
        RealConnection connection2 = exchange.connection();
        if (connection2 == null) {
            Intrinsics.throwNpe();
        }
        Response build = request.handshake(connection2.handshake()).sentRequestAtMillis(currentTimeMillis).receivedResponseAtMillis(System.currentTimeMillis()).build();
        int code = build.code();
        if (code == 100) {
            request = exchange.readResponseHeaders(false);
            if (request == null) {
                Intrinsics.throwNpe();
            }
            chain = request.request(chain);
            RealConnection connection3 = exchange.connection();
            if (connection3 == null) {
                Intrinsics.throwNpe();
            }
            build = chain.handshake(connection3.handshake()).sentRequestAtMillis(currentTimeMillis).receivedResponseAtMillis(System.currentTimeMillis()).build();
            code = build.code();
        }
        exchange.responseHeadersEnd(build);
        if (this.forWebSocket == null || code != 101) {
            chain = build.newBuilder().body(exchange.openResponseBody(build)).build();
        } else {
            chain = build.newBuilder().body(Util.EMPTY_RESPONSE).build();
        }
        String str = "Connection";
        String str2 = "close";
        if (StringsKt__StringsJVMKt.equals(str2, chain.request().header(str), true) || StringsKt__StringsJVMKt.equals(str2, Response.header$default(chain, str, null, 2, null), true)) {
            exchange.noNewExchangesOnConnection();
        }
        if (code == 204 || code == 205) {
            ResponseBody body2 = chain.body();
            if ((body2 != null ? body2.contentLength() : -1) > 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("HTTP ");
                stringBuilder.append(code);
                stringBuilder.append(" had non-zero Content-Length: ");
                chain = chain.body();
                if (chain != null) {
                    obj2 = Long.valueOf(chain.contentLength());
                }
                stringBuilder.append(obj2);
                throw new ProtocolException(stringBuilder.toString());
            }
        }
        return chain;
    }
}
