package okhttp3;

import com.seven.movie.commonsdk.core.EventBusHub.RED;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.connection.Exchange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010I\u001a\u00020\u00002\u0006\u0010J\u001a\u00020)2\u0006\u0010K\u001a\u00020)H\u0016J\u0012\u0010\u0006\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010L\u001a\u00020\u0004H\u0016J\u0012\u0010\f\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010M\u001a\u00020N2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002J\u001a\u0010O\u001a\u00020N2\u0006\u0010J\u001a\u00020)2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0012\u0010\u001c\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0018\u0010P\u001a\u00020\u00002\u0006\u0010J\u001a\u00020)2\u0006\u0010K\u001a\u00020)H\u0016J\u0010\u0010\"\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020QH\u0016J\u0015\u0010R\u001a\u00020N2\u0006\u0010S\u001a\u00020\u0017H\u0000¢\u0006\u0002\bTJ\u0010\u0010(\u001a\u00020\u00002\u0006\u0010(\u001a\u00020)H\u0016J\u0012\u0010.\u001a\u00020\u00002\b\u0010.\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u00101\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010\u0004H\u0016J\u0010\u00104\u001a\u00020\u00002\u0006\u00104\u001a\u000205H\u0016J\u0010\u0010:\u001a\u00020\u00002\u0006\u0010:\u001a\u00020;H\u0016J\u0010\u0010U\u001a\u00020\u00002\u0006\u0010J\u001a\u00020)H\u0016J\u0010\u0010@\u001a\u00020\u00002\u0006\u0010@\u001a\u00020AH\u0016J\u0010\u0010F\u001a\u00020\u00002\u0006\u0010F\u001a\u00020;H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0005R\u001a\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020#X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010)X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010.\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u000e\"\u0004\b0\u0010\u0005R\u001c\u00101\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u000e\"\u0004\b3\u0010\u0005R\u001c\u00104\u001a\u0004\u0018\u000105X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001a\u0010:\u001a\u00020;X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010@\u001a\u0004\u0018\u00010AX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001a\u0010F\u001a\u00020;X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010=\"\u0004\bH\u0010?¨\u0006V"}, d2 = {"Lokhttp3/Response$Builder;", "", "()V", "response", "Lokhttp3/Response;", "(Lokhttp3/Response;)V", "body", "Lokhttp3/ResponseBody;", "getBody$okhttp", "()Lokhttp3/ResponseBody;", "setBody$okhttp", "(Lokhttp3/ResponseBody;)V", "cacheResponse", "getCacheResponse$okhttp", "()Lokhttp3/Response;", "setCacheResponse$okhttp", "code", "", "getCode$okhttp", "()I", "setCode$okhttp", "(I)V", "exchange", "Lokhttp3/internal/connection/Exchange;", "getExchange$okhttp", "()Lokhttp3/internal/connection/Exchange;", "setExchange$okhttp", "(Lokhttp3/internal/connection/Exchange;)V", "handshake", "Lokhttp3/Handshake;", "getHandshake$okhttp", "()Lokhttp3/Handshake;", "setHandshake$okhttp", "(Lokhttp3/Handshake;)V", "headers", "Lokhttp3/Headers$Builder;", "getHeaders$okhttp", "()Lokhttp3/Headers$Builder;", "setHeaders$okhttp", "(Lokhttp3/Headers$Builder;)V", "message", "", "getMessage$okhttp", "()Ljava/lang/String;", "setMessage$okhttp", "(Ljava/lang/String;)V", "networkResponse", "getNetworkResponse$okhttp", "setNetworkResponse$okhttp", "priorResponse", "getPriorResponse$okhttp", "setPriorResponse$okhttp", "protocol", "Lokhttp3/Protocol;", "getProtocol$okhttp", "()Lokhttp3/Protocol;", "setProtocol$okhttp", "(Lokhttp3/Protocol;)V", "receivedResponseAtMillis", "", "getReceivedResponseAtMillis$okhttp", "()J", "setReceivedResponseAtMillis$okhttp", "(J)V", "request", "Lokhttp3/Request;", "getRequest$okhttp", "()Lokhttp3/Request;", "setRequest$okhttp", "(Lokhttp3/Request;)V", "sentRequestAtMillis", "getSentRequestAtMillis$okhttp", "setSentRequestAtMillis$okhttp", "addHeader", "name", "value", "build", "checkPriorResponse", "", "checkSupportResponse", "header", "Lokhttp3/Headers;", "initExchange", "deferredTrailers", "initExchange$okhttp", "removeHeader", "okhttp"}, k = 1, mv = {1, 1, 15})
public class Response$Builder {
    @Nullable
    private ResponseBody body;
    @Nullable
    private Response cacheResponse;
    private int code;
    @Nullable
    private Exchange exchange;
    @Nullable
    private Handshake handshake;
    @NotNull
    private Headers$Builder headers;
    @Nullable
    private String message;
    @Nullable
    private Response networkResponse;
    @Nullable
    private Response priorResponse;
    @Nullable
    private Protocol protocol;
    private long receivedResponseAtMillis;
    @Nullable
    private Request request;
    private long sentRequestAtMillis;

    @Nullable
    public final Request getRequest$okhttp() {
        return this.request;
    }

    public final void setRequest$okhttp(@Nullable Request request) {
        this.request = request;
    }

    @Nullable
    public final Protocol getProtocol$okhttp() {
        return this.protocol;
    }

    public final void setProtocol$okhttp(@Nullable Protocol protocol) {
        this.protocol = protocol;
    }

    public final int getCode$okhttp() {
        return this.code;
    }

    public final void setCode$okhttp(int i) {
        this.code = i;
    }

    @Nullable
    public final String getMessage$okhttp() {
        return this.message;
    }

    public final void setMessage$okhttp(@Nullable String str) {
        this.message = str;
    }

    @Nullable
    public final Handshake getHandshake$okhttp() {
        return this.handshake;
    }

    public final void setHandshake$okhttp(@Nullable Handshake handshake) {
        this.handshake = handshake;
    }

    @NotNull
    public final Headers$Builder getHeaders$okhttp() {
        return this.headers;
    }

    public final void setHeaders$okhttp(@NotNull Headers$Builder headers$Builder) {
        Intrinsics.checkParameterIsNotNull(headers$Builder, "<set-?>");
        this.headers = headers$Builder;
    }

    @Nullable
    public final ResponseBody getBody$okhttp() {
        return this.body;
    }

    public final void setBody$okhttp(@Nullable ResponseBody responseBody) {
        this.body = responseBody;
    }

    @Nullable
    public final Response getNetworkResponse$okhttp() {
        return this.networkResponse;
    }

    public final void setNetworkResponse$okhttp(@Nullable Response response) {
        this.networkResponse = response;
    }

    @Nullable
    public final Response getCacheResponse$okhttp() {
        return this.cacheResponse;
    }

    public final void setCacheResponse$okhttp(@Nullable Response response) {
        this.cacheResponse = response;
    }

    @Nullable
    public final Response getPriorResponse$okhttp() {
        return this.priorResponse;
    }

    public final void setPriorResponse$okhttp(@Nullable Response response) {
        this.priorResponse = response;
    }

    public final long getSentRequestAtMillis$okhttp() {
        return this.sentRequestAtMillis;
    }

    public final void setSentRequestAtMillis$okhttp(long j) {
        this.sentRequestAtMillis = j;
    }

    public final long getReceivedResponseAtMillis$okhttp() {
        return this.receivedResponseAtMillis;
    }

    public final void setReceivedResponseAtMillis$okhttp(long j) {
        this.receivedResponseAtMillis = j;
    }

    @Nullable
    public final Exchange getExchange$okhttp() {
        return this.exchange;
    }

    public final void setExchange$okhttp(@Nullable Exchange exchange) {
        this.exchange = exchange;
    }

    public Response$Builder() {
        this.code = -1;
        this.headers = new Headers$Builder();
    }

    public Response$Builder(@NotNull Response response) {
        Intrinsics.checkParameterIsNotNull(response, "response");
        this.code = -1;
        this.request = response.request();
        this.protocol = response.protocol();
        this.code = response.code();
        this.message = response.message();
        this.handshake = response.handshake();
        this.headers = response.headers().newBuilder();
        this.body = response.body();
        this.networkResponse = response.networkResponse();
        this.cacheResponse = response.cacheResponse();
        this.priorResponse = response.priorResponse();
        this.sentRequestAtMillis = response.sentRequestAtMillis();
        this.receivedResponseAtMillis = response.receivedResponseAtMillis();
        this.exchange = response.exchange();
    }

    @NotNull
    public Response$Builder request(@NotNull Request request) {
        Intrinsics.checkParameterIsNotNull(request, "request");
        this.request = request;
        return this;
    }

    @NotNull
    public Response$Builder protocol(@NotNull Protocol protocol) {
        Intrinsics.checkParameterIsNotNull(protocol, "protocol");
        this.protocol = protocol;
        return this;
    }

    @NotNull
    public Response$Builder code(int i) {
        this.code = i;
        return this;
    }

    @NotNull
    public Response$Builder message(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, RED.MESSAGE);
        this.message = str;
        return this;
    }

    @NotNull
    public Response$Builder handshake(@Nullable Handshake handshake) {
        this.handshake = handshake;
        return this;
    }

    @NotNull
    public Response$Builder header(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        Intrinsics.checkParameterIsNotNull(str2, "value");
        this.headers.set(str, str2);
        return this;
    }

    @NotNull
    public Response$Builder addHeader(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        Intrinsics.checkParameterIsNotNull(str2, "value");
        this.headers.add(str, str2);
        return this;
    }

    @NotNull
    public Response$Builder removeHeader(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        this.headers.removeAll(str);
        return this;
    }

    @NotNull
    public Response$Builder headers(@NotNull Headers headers) {
        Intrinsics.checkParameterIsNotNull(headers, "headers");
        this.headers = headers.newBuilder();
        return this;
    }

    @NotNull
    public Response$Builder body(@Nullable ResponseBody responseBody) {
        this.body = responseBody;
        return this;
    }

    @NotNull
    public Response$Builder networkResponse(@Nullable Response response) {
        checkSupportResponse("networkResponse", response);
        this.networkResponse = response;
        return this;
    }

    @NotNull
    public Response$Builder cacheResponse(@Nullable Response response) {
        checkSupportResponse("cacheResponse", response);
        this.cacheResponse = response;
        return this;
    }

    private final void checkSupportResponse(String str, Response response) {
        if (response != null) {
            Object obj = 1;
            if ((response.body() == null ? 1 : null) != null) {
                if ((response.networkResponse() == null ? 1 : null) != null) {
                    if ((response.cacheResponse() == null ? 1 : null) != null) {
                        if (response.priorResponse() != null) {
                            obj = null;
                        }
                        if (obj == null) {
                            response = new StringBuilder();
                            response.append(str);
                            response.append(".priorResponse != null");
                            throw new IllegalArgumentException(response.toString().toString());
                        }
                        return;
                    }
                    response = new StringBuilder();
                    response.append(str);
                    response.append(".cacheResponse != null");
                    throw new IllegalArgumentException(response.toString().toString());
                }
                response = new StringBuilder();
                response.append(str);
                response.append(".networkResponse != null");
                throw new IllegalArgumentException(response.toString().toString());
            }
            response = new StringBuilder();
            response.append(str);
            response.append(".body != null");
            throw new IllegalArgumentException(response.toString().toString());
        }
    }

    @NotNull
    public Response$Builder priorResponse(@Nullable Response response) {
        checkPriorResponse(response);
        this.priorResponse = response;
        return this;
    }

    private final void checkPriorResponse(Response response) {
        if (response != null) {
            if ((response.body() == null ? true : null) == null) {
                throw new IllegalArgumentException("priorResponse.body != null".toString());
            }
        }
    }

    @NotNull
    public Response$Builder sentRequestAtMillis(long j) {
        this.sentRequestAtMillis = j;
        return this;
    }

    @NotNull
    public Response$Builder receivedResponseAtMillis(long j) {
        this.receivedResponseAtMillis = j;
        return this;
    }

    public final void initExchange$okhttp(@NotNull Exchange exchange) {
        Intrinsics.checkParameterIsNotNull(exchange, "deferredTrailers");
        this.exchange = exchange;
    }

    @NotNull
    public Response build() {
        if ((this.code >= 0 ? 1 : null) != null) {
            Request request = r0.request;
            if (request != null) {
                Protocol protocol = r0.protocol;
                if (protocol != null) {
                    String str = r0.message;
                    if (str != null) {
                        return new Response(request, protocol, str, r0.code, r0.handshake, r0.headers.build(), r0.body, r0.networkResponse, r0.cacheResponse, r0.priorResponse, r0.sentRequestAtMillis, r0.receivedResponseAtMillis, r0.exchange);
                    }
                    throw new IllegalStateException("message == null".toString());
                }
                throw new IllegalStateException("protocol == null".toString());
            }
            throw new IllegalStateException("request == null".toString());
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("code < 0: ");
        stringBuilder.append(r0.code);
        throw new IllegalStateException(stringBuilder.toString().toString());
    }
}
