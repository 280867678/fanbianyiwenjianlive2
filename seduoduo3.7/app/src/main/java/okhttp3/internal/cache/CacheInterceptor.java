package okhttp3.internal.cache;

import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheStrategy;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http.RealResponseBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* loaded from: classes3.dex */
public final class CacheInterceptor implements Interceptor {

    /* renamed from: a */
    public final InternalCache f41704a;

    public CacheInterceptor(InternalCache internalCache) {
        this.f41704a = internalCache;
    }

    /* renamed from: a */
    public static Response m3033a(Response response) {
        return (response == null || response.m3134a() == null) ? response : response.m3124i().m3111a((ResponseBody) null).m3122a();
    }

    /* renamed from: b */
    public static boolean m3031b(String str) {
        return !"Connection".equalsIgnoreCase(str) && !"Keep-Alive".equalsIgnoreCase(str) && !"Proxy-Authenticate".equalsIgnoreCase(str) && !"Proxy-Authorization".equalsIgnoreCase(str) && !"TE".equalsIgnoreCase(str) && !"Trailers".equalsIgnoreCase(str) && !"Transfer-Encoding".equalsIgnoreCase(str) && !"Upgrade".equalsIgnoreCase(str);
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        InternalCache internalCache = this.f41704a;
        Response b = internalCache != null ? internalCache.mo2986b(chain.mo2856y()) : null;
        CacheStrategy c = new CacheStrategy.Factory(System.currentTimeMillis(), chain.mo2856y(), b).m3025c();
        Request request = c.f41709a;
        Response response = c.f41710b;
        InternalCache internalCache2 = this.f41704a;
        if (internalCache2 != null) {
            internalCache2.mo2987a(c);
        }
        if (b != null && response == null) {
            Util.m3071a(b.m3134a());
        }
        if (request == null && response == null) {
            return new Response.Builder().m3113a(chain.mo2856y()).m3114a(Protocol.HTTP_1_1).m3121a(TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_FAILED).m3119a("Unsatisfiable Request (only-if-cached)").m3111a(Util.f41695d).m3109b(-1L).m3120a(System.currentTimeMillis()).m3122a();
        }
        if (request == null) {
            return response.m3124i().m3112a(m3033a(response)).m3122a();
        }
        try {
            Response a = chain.mo2863a(request);
            if (a == null && b != null) {
            }
            if (response != null) {
                if (a.m3130c() == 304) {
                    Response a2 = response.m3124i().m3115a(m3034a(response.m3128e(), a.m3128e())).m3109b(a.m3135V()).m3120a(a.m3137T()).m3112a(m3033a(response)).m3106c(m3033a(a)).m3122a();
                    a.m3134a().close();
                    this.f41704a.mo2991a();
                    this.f41704a.mo2988a(response, a2);
                    return a2;
                }
                Util.m3071a(response.m3134a());
            }
            Response a3 = a.m3124i().m3112a(m3033a(response)).m3106c(m3033a(a)).m3122a();
            if (this.f41704a != null) {
                if (HttpHeaders.m2874b(a3) && CacheStrategy.m3029a(a3, request)) {
                    return m3032a(this.f41704a.mo2989a(a3), a3);
                }
                if (HttpMethod.m2869a(request.m3158e())) {
                    try {
                        this.f41704a.mo2990a(request);
                    } catch (IOException unused) {
                    }
                }
            }
            return a3;
        } finally {
            if (b != null) {
                Util.m3071a(b.m3134a());
            }
        }
    }

    /* renamed from: a */
    public final Response m3032a(final CacheRequest cacheRequest, Response response) throws IOException {
        Sink a;
        if (cacheRequest == null || (a = cacheRequest.mo3030a()) == null) {
            return response;
        }
        final BufferedSource g = response.m3134a().mo222g();
        final BufferedSink a2 = Okio.m2499a(a);
        return response.m3124i().m3111a(new RealResponseBody(response.m3133a("Content-Type"), response.m3134a().mo224e(), Okio.m2498a(new Source() { // from class: okhttp3.internal.cache.CacheInterceptor.1

            /* renamed from: a */
            public boolean f41705a;

            @Override // okio.Source
            /* renamed from: c */
            public long mo225c(Buffer buffer, long j) throws IOException {
                try {
                    long c = g.mo225c(buffer, j);
                    if (c == -1) {
                        if (!this.f41705a) {
                            this.f41705a = true;
                            a2.close();
                        }
                        return -1L;
                    }
                    buffer.m2544a(a2.mo2466k(), buffer.size() - c, c);
                    a2.mo2478o();
                    return c;
                } catch (IOException e) {
                    if (!this.f41705a) {
                        this.f41705a = true;
                        cacheRequest.abort();
                    }
                    throw e;
                }
            }

            @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                if (!this.f41705a && !Util.m3049a(this, 100, TimeUnit.MILLISECONDS)) {
                    this.f41705a = true;
                    cacheRequest.abort();
                }
                g.close();
            }

            @Override // okio.Source
            /* renamed from: l */
            public Timeout mo2428l() {
                return g.mo2428l();
            }
        }))).m3122a();
    }

    /* renamed from: a */
    public static Headers m3034a(Headers headers, Headers headers2) {
        Headers.Builder builder = new Headers.Builder();
        int b = headers.m3300b();
        for (int i = 0; i < b; i++) {
            String a = headers.m3305a(i);
            String b2 = headers.m3299b(i);
            if ((!"Warning".equalsIgnoreCase(a) || !b2.startsWith("1")) && (m3035a(a) || !m3031b(a) || headers2.m3298b(a) == null)) {
                Internal.f41690a.mo3078a(builder, a, b2);
            }
        }
        int b3 = headers2.m3300b();
        for (int i2 = 0; i2 < b3; i2++) {
            String a2 = headers2.m3305a(i2);
            if (!m3035a(a2) && m3031b(a2)) {
                Internal.f41690a.mo3078a(builder, a2, headers2.m3299b(i2));
            }
        }
        return builder.m3296a();
    }

    /* renamed from: a */
    public static boolean m3035a(String str) {
        return "Content-Length".equalsIgnoreCase(str) || "Content-Encoding".equalsIgnoreCase(str) || "Content-Type".equalsIgnoreCase(str);
    }
}
