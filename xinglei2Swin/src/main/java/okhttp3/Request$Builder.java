package okhttp3;

import com.alipay.sdk.packet.e;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl.Companion;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpMethod;
import org.eclipse.jetty.http.HttpMethods;
import org.eclipse.jetty.util.URIUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0013H\u0016J\b\u0010(\u001a\u00020\u0004H\u0016J\u0010\u0010)\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*H\u0016J\u0014\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0017J\b\u0010,\u001a\u00020\u0000H\u0016J\b\u0010-\u001a\u00020\u0000H\u0016J\u0018\u0010.\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0013H\u0016J\u0010\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020/H\u0016J\u001a\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u00100\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u00101\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u00102\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u00103\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u0013H\u0016J-\u00104\u001a\u00020\u0000\"\u0004\b\u0000\u001052\u000e\u00106\u001a\n\u0012\u0006\b\u0000\u0012\u0002H50\u001a2\b\u00104\u001a\u0004\u0018\u0001H5H\u0016¢\u0006\u0002\u00107J\u0012\u00104\u001a\u00020\u00002\b\u00104\u001a\u0004\u0018\u00010\u0001H\u0016J\u0010\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u000208H\u0016J\u0010\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0013H\u0016J\u0010\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u0018\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a\u0012\u0004\u0012\u00020\u00010\u0019X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u00069"}, d2 = {"Lokhttp3/Request$Builder;", "", "()V", "request", "Lokhttp3/Request;", "(Lokhttp3/Request;)V", "body", "Lokhttp3/RequestBody;", "getBody$okhttp", "()Lokhttp3/RequestBody;", "setBody$okhttp", "(Lokhttp3/RequestBody;)V", "headers", "Lokhttp3/Headers$Builder;", "getHeaders$okhttp", "()Lokhttp3/Headers$Builder;", "setHeaders$okhttp", "(Lokhttp3/Headers$Builder;)V", "method", "", "getMethod$okhttp", "()Ljava/lang/String;", "setMethod$okhttp", "(Ljava/lang/String;)V", "tags", "", "Ljava/lang/Class;", "getTags$okhttp", "()Ljava/util/Map;", "setTags$okhttp", "(Ljava/util/Map;)V", "url", "Lokhttp3/HttpUrl;", "getUrl$okhttp", "()Lokhttp3/HttpUrl;", "setUrl$okhttp", "(Lokhttp3/HttpUrl;)V", "addHeader", "name", "value", "build", "cacheControl", "Lokhttp3/CacheControl;", "delete", "get", "head", "header", "Lokhttp3/Headers;", "patch", "post", "put", "removeHeader", "tag", "T", "type", "(Ljava/lang/Class;Ljava/lang/Object;)Lokhttp3/Request$Builder;", "Ljava/net/URL;", "okhttp"}, k = 1, mv = {1, 1, 15})
public class Request$Builder {
    @Nullable
    private RequestBody body;
    @NotNull
    private Headers$Builder headers;
    @NotNull
    private String method;
    @NotNull
    private Map<Class<?>, Object> tags;
    @Nullable
    private HttpUrl url;

    @NotNull
    @JvmOverloads
    public Request$Builder delete() {
        return delete$default(this, null, 1, null);
    }

    @Nullable
    public final HttpUrl getUrl$okhttp() {
        return this.url;
    }

    public final void setUrl$okhttp(@Nullable HttpUrl httpUrl) {
        this.url = httpUrl;
    }

    @NotNull
    public final String getMethod$okhttp() {
        return this.method;
    }

    public final void setMethod$okhttp(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.method = str;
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
    public final RequestBody getBody$okhttp() {
        return this.body;
    }

    public final void setBody$okhttp(@Nullable RequestBody requestBody) {
        this.body = requestBody;
    }

    @NotNull
    public final Map<Class<?>, Object> getTags$okhttp() {
        return this.tags;
    }

    public final void setTags$okhttp(@NotNull Map<Class<?>, Object> map) {
        Intrinsics.checkParameterIsNotNull(map, "<set-?>");
        this.tags = map;
    }

    public Request$Builder() {
        this.tags = new LinkedHashMap();
        this.method = HttpMethods.GET;
        this.headers = new Headers$Builder();
    }

    public Request$Builder(@NotNull Request request) {
        Map linkedHashMap;
        Intrinsics.checkParameterIsNotNull(request, "request");
        this.tags = new LinkedHashMap();
        this.url = request.url();
        this.method = request.method();
        this.body = request.body();
        if (request.getTags$okhttp().isEmpty()) {
            linkedHashMap = new LinkedHashMap();
        } else {
            linkedHashMap = MapsKt__MapsKt.toMutableMap(request.getTags$okhttp());
        }
        this.tags = linkedHashMap;
        this.headers = request.headers().newBuilder();
    }

    @NotNull
    public Request$Builder url(@NotNull HttpUrl httpUrl) {
        Intrinsics.checkParameterIsNotNull(httpUrl, "url");
        this.url = httpUrl;
        return this;
    }

    @NotNull
    public Request$Builder url(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "url");
        String str2 = "(this as java.lang.String).substring(startIndex)";
        StringBuilder stringBuilder;
        if (StringsKt__StringsJVMKt.startsWith(str, "ws:", true)) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(URIUtil.HTTP_COLON);
            str = str.substring(3);
            Intrinsics.checkExpressionValueIsNotNull(str, str2);
            stringBuilder.append(str);
            str = stringBuilder.toString();
        } else if (StringsKt__StringsJVMKt.startsWith(str, "wss:", true)) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(URIUtil.HTTPS_COLON);
            str = str.substring(4);
            Intrinsics.checkExpressionValueIsNotNull(str, str2);
            stringBuilder.append(str);
            str = stringBuilder.toString();
        }
        return url(HttpUrl.Companion.get(str));
    }

    @NotNull
    public Request$Builder url(@NotNull URL url) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        Companion companion = HttpUrl.Companion;
        url = url.toString();
        Intrinsics.checkExpressionValueIsNotNull(url, "url.toString()");
        return url(companion.get(url));
    }

    @NotNull
    public Request$Builder header(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        Intrinsics.checkParameterIsNotNull(str2, "value");
        this.headers.set(str, str2);
        return this;
    }

    @NotNull
    public Request$Builder addHeader(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        Intrinsics.checkParameterIsNotNull(str2, "value");
        this.headers.add(str, str2);
        return this;
    }

    @NotNull
    public Request$Builder removeHeader(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        this.headers.removeAll(str);
        return this;
    }

    @NotNull
    public Request$Builder headers(@NotNull Headers headers) {
        Intrinsics.checkParameterIsNotNull(headers, "headers");
        this.headers = headers.newBuilder();
        return this;
    }

    @NotNull
    public Request$Builder cacheControl(@NotNull CacheControl cacheControl) {
        Intrinsics.checkParameterIsNotNull(cacheControl, "cacheControl");
        cacheControl = cacheControl.toString();
        String str = "Cache-Control";
        if ((cacheControl.length() == 0 ? 1 : null) != null) {
            return removeHeader(str);
        }
        return header(str, cacheControl);
    }

    @NotNull
    public Request$Builder get() {
        return method(HttpMethods.GET, null);
    }

    @NotNull
    public Request$Builder head() {
        return method("HEAD", null);
    }

    @NotNull
    public Request$Builder post(@NotNull RequestBody requestBody) {
        Intrinsics.checkParameterIsNotNull(requestBody, TtmlNode.TAG_BODY);
        return method(HttpMethods.POST, requestBody);
    }

    public static /* synthetic */ Request$Builder delete$default(Request$Builder request$Builder, RequestBody requestBody, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                requestBody = Util.EMPTY_REQUEST;
            }
            return request$Builder.delete(requestBody);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
    }

    @NotNull
    @JvmOverloads
    public Request$Builder delete(@Nullable RequestBody requestBody) {
        return method(HttpMethods.DELETE, requestBody);
    }

    @NotNull
    public Request$Builder put(@NotNull RequestBody requestBody) {
        Intrinsics.checkParameterIsNotNull(requestBody, TtmlNode.TAG_BODY);
        return method(HttpMethods.PUT, requestBody);
    }

    @NotNull
    public Request$Builder patch(@NotNull RequestBody requestBody) {
        Intrinsics.checkParameterIsNotNull(requestBody, TtmlNode.TAG_BODY);
        return method("PATCH", requestBody);
    }

    @NotNull
    public Request$Builder method(@NotNull String str, @Nullable RequestBody requestBody) {
        Intrinsics.checkParameterIsNotNull(str, e.q);
        if ((str.length() > 0 ? 1 : null) != null) {
            String str2 = "method ";
            if (requestBody == null) {
                if ((1 ^ HttpMethod.requiresRequestBody(str)) == 0) {
                    requestBody = new StringBuilder();
                    requestBody.append(str2);
                    requestBody.append(str);
                    requestBody.append(" must have a request body.");
                    throw new IllegalArgumentException(requestBody.toString().toString());
                }
            } else if (!HttpMethod.permitsRequestBody(str)) {
                requestBody = new StringBuilder();
                requestBody.append(str2);
                requestBody.append(str);
                requestBody.append(" must not have a request body.");
                throw new IllegalArgumentException(requestBody.toString().toString());
            }
            this.method = str;
            this.body = requestBody;
            return this;
        }
        throw new IllegalArgumentException("method.isEmpty() == true".toString());
    }

    @NotNull
    public Request$Builder tag(@Nullable Object obj) {
        return tag(Object.class, obj);
    }

    @NotNull
    public <T> Request$Builder tag(@NotNull Class<? super T> cls, @Nullable T t) {
        Intrinsics.checkParameterIsNotNull(cls, "type");
        if (t == null) {
            this.tags.remove(cls);
        } else {
            if (this.tags.isEmpty()) {
                this.tags = new LinkedHashMap();
            }
            Map map = this.tags;
            t = cls.cast(t);
            if (t == null) {
                Intrinsics.throwNpe();
            }
            map.put(cls, t);
        }
        return this;
    }

    @NotNull
    public Request build() {
        HttpUrl httpUrl = this.url;
        if (httpUrl != null) {
            return new Request(httpUrl, this.method, this.headers.build(), this.body, Util.toImmutableMap(this.tags));
        }
        throw new IllegalStateException("url == null".toString());
    }
}
