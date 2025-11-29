package okhttp3.internal.http;

import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Interceptor;
import okhttp3.Interceptor.Chain;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Request$Builder;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.Response$Builder;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.Version;
import okio.GzipSource;
import okio.Okio;
import okio.Source;
import org.eclipse.jetty.http.HttpHeaderValues;
import org.eclipse.jetty.http.HttpHeaders;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lokhttp3/internal/http/BridgeInterceptor;", "Lokhttp3/Interceptor;", "cookieJar", "Lokhttp3/CookieJar;", "(Lokhttp3/CookieJar;)V", "cookieHeader", "", "cookies", "", "Lokhttp3/Cookie;", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class BridgeInterceptor implements Interceptor {
    private final CookieJar cookieJar;

    public BridgeInterceptor(@NotNull CookieJar cookieJar) {
        Intrinsics.checkParameterIsNotNull(cookieJar, "cookieJar");
        this.cookieJar = cookieJar;
    }

    @NotNull
    public Response intercept(@NotNull Chain chain) throws IOException {
        String str;
        Intrinsics.checkParameterIsNotNull(chain, "chain");
        Request request = chain.request();
        Request$Builder newBuilder = request.newBuilder();
        RequestBody body = request.body();
        String str2 = "Content-Type";
        String str3 = "Content-Length";
        if (body != null) {
            MediaType contentType = body.contentType();
            if (contentType != null) {
                newBuilder.header(str2, contentType.toString());
            }
            long contentLength = body.contentLength();
            str = "Transfer-Encoding";
            if (contentLength != -1) {
                newBuilder.header(str3, String.valueOf(contentLength));
                newBuilder.removeHeader(str);
            } else {
                newBuilder.header(str, "chunked");
                newBuilder.removeHeader(str3);
            }
        }
        str = "Host";
        boolean z = false;
        if (request.header(str) == null) {
            newBuilder.header(str, Util.toHostHeader$default(request.url(), false, 1, null));
        }
        str = "Connection";
        if (request.header(str) == null) {
            newBuilder.header(str, HttpHeaders.KEEP_ALIVE);
        }
        str = HttpHeaders.ACCEPT_ENCODING;
        String header = request.header(str);
        String str4 = HttpHeaderValues.GZIP;
        if (header == null && request.header("Range") == null) {
            newBuilder.header(str, str4);
            z = true;
        }
        Object loadForRequest = this.cookieJar.loadForRequest(request.url());
        if ((loadForRequest.isEmpty() ^ 1) != 0) {
            newBuilder.header(HttpHeaders.COOKIE, cookieHeader(loadForRequest));
        }
        str = "User-Agent";
        if (request.header(str) == null) {
            newBuilder.header(str, Version.userAgent);
        }
        chain = chain.proceed(newBuilder.build());
        HttpHeaders.receiveHeaders(this.cookieJar, request.url(), chain.headers());
        Response$Builder request2 = chain.newBuilder().request(request);
        if (z) {
            str = "Content-Encoding";
            if (StringsKt__StringsJVMKt.equals(str4, Response.header$default(chain, str, null, 2, null), true) && HttpHeaders.promisesBody(chain)) {
                ResponseBody body2 = chain.body();
                if (body2 != null) {
                    Source gzipSource = new GzipSource(body2.source());
                    request2.headers(chain.headers().newBuilder().removeAll(str).removeAll(str3).build());
                    request2.body(new RealResponseBody(Response.header$default(chain, str2, null, 2, null), -1, Okio.buffer(gzipSource)));
                }
            }
        }
        return request2.build();
    }

    private final String cookieHeader(List<Cookie> list) {
        StringBuilder stringBuilder = new StringBuilder();
        int i = 0;
        for (Object next : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Cookie cookie = (Cookie) next;
            if (i > 0) {
                stringBuilder.append("; ");
            }
            stringBuilder.append(cookie.name());
            stringBuilder.append('=');
            stringBuilder.append(cookie.value());
            i = i2;
        }
        list = stringBuilder.toString();
        Intrinsics.checkExpressionValueIsNotNull(list, "StringBuilder().apply(builderAction).toString()");
        return list;
    }
}
