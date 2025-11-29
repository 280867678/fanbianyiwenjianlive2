package okhttp3.internal.http;

import java.io.IOException;
import java.util.List;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.Version;
import okio.GzipSource;
import okio.Okio;

/* loaded from: classes3.dex */
public final class BridgeInterceptor implements Interceptor {

    /* renamed from: a */
    public final CookieJar f41860a;

    public BridgeInterceptor(CookieJar cookieJar) {
        this.f41860a = cookieJar;
    }

    /* renamed from: a */
    public final String m2887a(List<Cookie> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            Cookie cookie = list.get(i);
            sb.append(cookie.m3367a());
            sb.append('=');
            sb.append(cookie.m3358b());
        }
        return sb.toString();
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request y = chain.mo2856y();
        Request.Builder f = y.m3157f();
        RequestBody a = y.m3165a();
        if (a != null) {
            MediaType b = a.mo187b();
            if (b != null) {
                f.m3146b("Content-Type", b.toString());
            }
            long a2 = a.mo189a();
            if (a2 != -1) {
                f.m3146b("Content-Length", Long.toString(a2));
                f.m3153a("Transfer-Encoding");
            } else {
                f.m3146b("Transfer-Encoding", "chunked");
                f.m3153a("Content-Length");
            }
        }
        boolean z = false;
        if (y.m3163a("Host") == null) {
            f.m3146b("Host", Util.m3051a(y.m3156g(), false));
        }
        if (y.m3163a("Connection") == null) {
            f.m3146b("Connection", "Keep-Alive");
        }
        if (y.m3163a("Accept-Encoding") == null && y.m3163a("Range") == null) {
            z = true;
            f.m3146b("Accept-Encoding", "gzip");
        }
        List<Cookie> a3 = this.f41860a.mo3356a(y.m3156g());
        if (!a3.isEmpty()) {
            f.m3146b("Cookie", m2887a(a3));
        }
        if (y.m3163a("User-Agent") == null) {
            f.m3146b("User-Agent", Version.m3036a());
        }
        Response a4 = chain.mo2863a(f.m3155a());
        HttpHeaders.m2881a(this.f41860a, y.m3156g(), a4.m3128e());
        Response.Builder a5 = a4.m3124i().m3113a(y);
        if (z && "gzip".equalsIgnoreCase(a4.m3133a("Content-Encoding")) && HttpHeaders.m2874b(a4)) {
            GzipSource gzipSource = new GzipSource(a4.m3134a().mo222g());
            a5.m3115a(a4.m3128e().m3306a().m3290c("Content-Encoding").m3290c("Content-Length").m3296a());
            a5.m3111a(new RealResponseBody(a4.m3133a("Content-Type"), -1L, Okio.m2498a(gzipSource)));
        }
        return a5.m3122a();
    }
}
