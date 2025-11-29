package okhttp3.internal.p349c;

import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import java.util.List;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.internal.C7516c;
import okhttp3.internal.C7524d;
import okio.GzipSource;
import okio.Okio;

/* renamed from: okhttp3.internal.c.a */
/* loaded from: classes2.dex */
public final class BridgeInterceptor implements Interceptor {

    /* renamed from: a */
    private final CookieJar f36766a;

    public BridgeInterceptor(CookieJar nVar) {
        this.f36766a = nVar;
    }

    @Override // okhttp3.Interceptor
    /* renamed from: a */
    public C7483ad mo544a(Interceptor.AbstractC7583a aVar) throws IOException {
        C7478ab a = aVar.mo951a();
        C7478ab.C7479a f = a.m1884f();
        RequestBody d = a.m1886d();
        if (d != null) {
            MediaType a2 = d.mo935a();
            if (a2 != null) {
                f.m1877a(HttpHeaders.HEAD_KEY_CONTENT_TYPE, a2.toString());
            }
            long b = d.mo930b();
            if (b != -1) {
                f.m1877a(HttpHeaders.HEAD_KEY_CONTENT_LENGTH, Long.toString(b));
                f.m1869b("Transfer-Encoding");
            } else {
                f.m1877a("Transfer-Encoding", "chunked");
                f.m1869b(HttpHeaders.HEAD_KEY_CONTENT_LENGTH);
            }
        }
        boolean z = false;
        if (a.m1890a("Host") == null) {
            f.m1877a("Host", C7516c.m1622a(a.m1892a(), false));
        }
        if (a.m1890a(HttpHeaders.HEAD_KEY_CONNECTION) == null) {
            f.m1877a(HttpHeaders.HEAD_KEY_CONNECTION, "Keep-Alive");
        }
        if (a.m1890a(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING) == null && a.m1890a(HttpHeaders.HEAD_KEY_RANGE) == null) {
            z = true;
            f.m1877a(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "gzip");
        }
        List<Cookie> a3 = this.f36766a.mo1127a(a.m1892a());
        if (!a3.isEmpty()) {
            f.m1877a(HttpHeaders.HEAD_KEY_COOKIE, m1606a(a3));
        }
        if (a.m1890a(HttpHeaders.HEAD_KEY_USER_AGENT) == null) {
            f.m1877a(HttpHeaders.HEAD_KEY_USER_AGENT, C7524d.m1502a());
        }
        C7483ad a4 = aVar.mo949a(f.m1864d());
        HttpHeaders.m1595a(this.f36766a, a.m1892a(), a4.m1847g());
        C7483ad.C7484a a5 = a4.m1845i().m1829a(a);
        if (z && "gzip".equalsIgnoreCase(a4.m1852b(HttpHeaders.HEAD_KEY_CONTENT_ENCODING)) && HttpHeaders.m1582d(a4)) {
            GzipSource kVar = new GzipSource(a4.m1846h().mo1569c());
            a5.m1825a(a4.m1847g().m1053d().m1042c(HttpHeaders.HEAD_KEY_CONTENT_ENCODING).m1042c(HttpHeaders.HEAD_KEY_CONTENT_LENGTH).m1050a());
            a5.m1827a(new RealResponseBody(a4.m1852b(HttpHeaders.HEAD_KEY_CONTENT_TYPE), -1L, Okio.m707a(kVar)));
        }
        return a5.m1836a();
    }

    /* renamed from: a */
    private String m1606a(List<Cookie> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            Cookie mVar = list.get(i);
            sb.append(mVar.m1157a());
            sb.append('=');
            sb.append(mVar.m1147b());
        }
        return sb.toString();
    }
}
