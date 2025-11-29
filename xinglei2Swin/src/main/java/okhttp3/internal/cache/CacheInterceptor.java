package okhttp3.internal.cache;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cache;
import okhttp3.Headers;
import okhttp3.Headers$Builder;
import okhttp3.Interceptor;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.RealResponseBody;
import okio.Okio;
import okio.Sink;
import okio.Source;
import org.eclipse.jetty.http.HttpHeaders;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\bH\u0002J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lokhttp3/internal/cache/CacheInterceptor;", "Lokhttp3/Interceptor;", "cache", "Lokhttp3/Cache;", "(Lokhttp3/Cache;)V", "getCache$okhttp", "()Lokhttp3/Cache;", "cacheWritingResponse", "Lokhttp3/Response;", "cacheRequest", "Lokhttp3/internal/cache/CacheRequest;", "response", "intercept", "chain", "Lokhttp3/Interceptor$Chain;", "Companion", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class CacheInterceptor implements Interceptor {
    public static final Companion Companion = new Companion();
    @Nullable
    private final Cache cache;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0014\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¨\u0006\u000f"}, d2 = {"Lokhttp3/internal/cache/CacheInterceptor$Companion;", "", "()V", "combine", "Lokhttp3/Headers;", "cachedHeaders", "networkHeaders", "isContentSpecificHeader", "", "fieldName", "", "isEndToEnd", "stripBody", "Lokhttp3/Response;", "response", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        private final Response stripBody(Response response) {
            return (response != null ? response.body() : null) != null ? response.newBuilder().body(null).build() : response;
        }

        private final Headers combine(Headers headers, Headers headers2) {
            Headers$Builder headers$Builder = new Headers$Builder();
            int size = headers.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                String name = headers.name(i2);
                String value = headers.value(i2);
                if (!StringsKt__StringsJVMKt.equals(HttpHeaders.WARNING, name, true) || !StringsKt__StringsJVMKt.startsWith$default(value, "1", false, 2, null)) {
                    if (isContentSpecificHeader(name) || !isEndToEnd(name) || headers2.get(name) == null) {
                        headers$Builder.addLenient$okhttp(name, value);
                    }
                }
            }
            headers = headers2.size();
            while (i < headers) {
                String name2 = headers2.name(i);
                if (!isContentSpecificHeader(name2) && isEndToEnd(name2)) {
                    headers$Builder.addLenient$okhttp(name2, headers2.value(i));
                }
                i++;
            }
            return headers$Builder.build();
        }

        private final boolean isEndToEnd(String str) {
            if (StringsKt__StringsJVMKt.equals("Connection", str, true) || StringsKt__StringsJVMKt.equals(HttpHeaders.KEEP_ALIVE, str, true) || StringsKt__StringsJVMKt.equals(HttpHeaders.PROXY_AUTHENTICATE, str, true) || StringsKt__StringsJVMKt.equals(HttpHeaders.PROXY_AUTHORIZATION, str, true) || StringsKt__StringsJVMKt.equals("TE", str, true) || StringsKt__StringsJVMKt.equals("Trailers", str, true) || StringsKt__StringsJVMKt.equals("Transfer-Encoding", str, true) || StringsKt__StringsJVMKt.equals("Upgrade", str, true) != null) {
                return false;
            }
            return true;
        }

        private final boolean isContentSpecificHeader(String str) {
            if (StringsKt__StringsJVMKt.equals("Content-Length", str, true) || StringsKt__StringsJVMKt.equals("Content-Encoding", str, true)) {
                return true;
            }
            if (StringsKt__StringsJVMKt.equals("Content-Type", str, true) != null) {
                return true;
            }
            return false;
        }
    }

    public CacheInterceptor(@Nullable Cache cache) {
        this.cache = cache;
    }

    @Nullable
    public final Cache getCache$okhttp() {
        return this.cache;
    }

    @org.jetbrains.annotations.NotNull
    public okhttp3.Response intercept(@org.jetbrains.annotations.NotNull okhttp3.Interceptor.Chain r6) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = "chain";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r6, r0);
        r0 = r5.cache;
        if (r0 == 0) goto L_0x0012;
    L_0x0009:
        r1 = r6.request();
        r0 = r0.get$okhttp(r1);
        goto L_0x0013;
    L_0x0012:
        r0 = 0;
    L_0x0013:
        r1 = java.lang.System.currentTimeMillis();
        r3 = new okhttp3.internal.cache.CacheStrategy$Factory;
        r4 = r6.request();
        r3.<init>(r1, r4, r0);
        r1 = r3.compute();
        r2 = r1.getNetworkRequest();
        r3 = r1.getCacheResponse();
        r4 = r5.cache;
        if (r4 == 0) goto L_0x0033;
    L_0x0030:
        r4.trackResponse$okhttp(r1);
    L_0x0033:
        if (r0 == 0) goto L_0x0040;
    L_0x0035:
        if (r3 != 0) goto L_0x0040;
    L_0x0037:
        r1 = r0.body();
        if (r1 == 0) goto L_0x0040;
    L_0x003d:
        okhttp3.internal.Util.closeQuietly(r1);
    L_0x0040:
        if (r2 != 0) goto L_0x007c;
    L_0x0042:
        if (r3 != 0) goto L_0x007c;
    L_0x0044:
        r0 = new okhttp3.Response$Builder;
        r0.<init>();
        r6 = r6.request();
        r6 = r0.request(r6);
        r0 = okhttp3.Protocol.HTTP_1_1;
        r6 = r6.protocol(r0);
        r0 = 504; // 0x1f8 float:7.06E-43 double:2.49E-321;
        r6 = r6.code(r0);
        r0 = "Unsatisfiable Request (only-if-cached)";
        r6 = r6.message(r0);
        r0 = okhttp3.internal.Util.EMPTY_RESPONSE;
        r6 = r6.body(r0);
        r0 = -1;
        r6 = r6.sentRequestAtMillis(r0);
        r0 = java.lang.System.currentTimeMillis();
        r6 = r6.receivedResponseAtMillis(r0);
        r6 = r6.build();
        return r6;
    L_0x007c:
        if (r2 != 0) goto L_0x0096;
    L_0x007e:
        if (r3 != 0) goto L_0x0083;
    L_0x0080:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x0083:
        r6 = r3.newBuilder();
        r0 = Companion;
        r0 = r0.stripBody(r3);
        r6 = r6.cacheResponse(r0);
        r6 = r6.build();
        return r6;
    L_0x0096:
        r6 = r6.proceed(r2);	 Catch:{ all -> 0x0166 }
        if (r6 != 0) goto L_0x00a7;
    L_0x009c:
        if (r0 == 0) goto L_0x00a7;
    L_0x009e:
        r0 = r0.body();
        if (r0 == 0) goto L_0x00a7;
    L_0x00a4:
        okhttp3.internal.Util.closeQuietly(r0);
    L_0x00a7:
        if (r3 == 0) goto L_0x0116;
    L_0x00a9:
        if (r6 == 0) goto L_0x010d;
    L_0x00ab:
        r0 = r6.code();
        r1 = 304; // 0x130 float:4.26E-43 double:1.5E-321;
        if (r0 != r1) goto L_0x010d;
    L_0x00b3:
        r0 = r3.newBuilder();
        r1 = Companion;
        r2 = r3.headers();
        r4 = r6.headers();
        r1 = r1.combine(r2, r4);
        r0 = r0.headers(r1);
        r1 = r6.sentRequestAtMillis();
        r0 = r0.sentRequestAtMillis(r1);
        r1 = r6.receivedResponseAtMillis();
        r0 = r0.receivedResponseAtMillis(r1);
        r1 = Companion;
        r1 = r1.stripBody(r3);
        r0 = r0.cacheResponse(r1);
        r1 = Companion;
        r1 = r1.stripBody(r6);
        r0 = r0.networkResponse(r1);
        r0 = r0.build();
        r6 = r6.body();
        if (r6 != 0) goto L_0x00fa;
    L_0x00f7:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x00fa:
        r6.close();
        r6 = r5.cache;
        if (r6 != 0) goto L_0x0104;
    L_0x0101:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x0104:
        r6.trackConditionalCacheHit$okhttp();
        r6 = r5.cache;
        r6.update$okhttp(r3, r0);
        return r0;
    L_0x010d:
        r0 = r3.body();
        if (r0 == 0) goto L_0x0116;
    L_0x0113:
        okhttp3.internal.Util.closeQuietly(r0);
    L_0x0116:
        if (r6 != 0) goto L_0x011b;
    L_0x0118:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x011b:
        r0 = r6.newBuilder();
        r1 = Companion;
        r1 = r1.stripBody(r3);
        r0 = r0.cacheResponse(r1);
        r1 = Companion;
        r6 = r1.stripBody(r6);
        r6 = r0.networkResponse(r6);
        r6 = r6.build();
        r0 = r5.cache;
        if (r0 == 0) goto L_0x0165;
    L_0x013b:
        r0 = okhttp3.internal.http.HttpHeaders.promisesBody(r6);
        if (r0 == 0) goto L_0x0154;
    L_0x0141:
        r0 = okhttp3.internal.cache.CacheStrategy.Companion;
        r0 = r0.isCacheable(r6, r2);
        if (r0 == 0) goto L_0x0154;
    L_0x0149:
        r0 = r5.cache;
        r0 = r0.put$okhttp(r6);
        r6 = r5.cacheWritingResponse(r0, r6);
        return r6;
    L_0x0154:
        r0 = okhttp3.internal.http.HttpMethod.INSTANCE;
        r1 = r2.method();
        r0 = r0.invalidatesCache(r1);
        if (r0 == 0) goto L_0x0165;
    L_0x0160:
        r0 = r5.cache;	 Catch:{ IOException -> 0x0165 }
        r0.remove$okhttp(r2);	 Catch:{ IOException -> 0x0165 }
    L_0x0165:
        return r6;
    L_0x0166:
        r6 = move-exception;
        if (r0 == 0) goto L_0x0172;
    L_0x0169:
        r0 = r0.body();
        if (r0 == 0) goto L_0x0172;
    L_0x016f:
        okhttp3.internal.Util.closeQuietly(r0);
    L_0x0172:
        throw r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.CacheInterceptor.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }

    private final Response cacheWritingResponse(CacheRequest cacheRequest, Response response) throws IOException {
        if (cacheRequest == null) {
            return response;
        }
        Sink body = cacheRequest.body();
        ResponseBody body2 = response.body();
        if (body2 == null) {
            Intrinsics.throwNpe();
        }
        Source cacheInterceptor$cacheWritingResponse$cacheWritingSource$1 = new CacheInterceptor$cacheWritingResponse$cacheWritingSource$1(body2.source(), cacheRequest, Okio.buffer(body));
        return response.newBuilder().body(new RealResponseBody(Response.header$default(response, "Content-Type", null, 2, null), response.body().contentLength(), Okio.buffer(cacheInterceptor$cacheWritingResponse$cacheWritingSource$1))).build();
    }
}
