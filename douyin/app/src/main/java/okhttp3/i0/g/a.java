package okhttp3.i0.g;

import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import java.util.List;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.i0.c;
import okhttp3.i0.d;
import okhttp3.m;
import okhttp3.n;
import okhttp3.w;
import okhttp3.x;
import okio.k;
import okio.o;

/* compiled from: BridgeInterceptor.java */
/* loaded from: classes2.dex */
public final class a implements w {

    /* renamed from: a  reason: collision with root package name */
    private final n f10372a;

    public a(n nVar) {
        this.f10372a = nVar;
    }

    @Override // okhttp3.w
    public d0 a(w.a aVar) throws IOException {
        b0 x = aVar.x();
        b0.a f = x.f();
        c0 a2 = x.a();
        if (a2 != null) {
            x b2 = a2.b();
            if (b2 != null) {
                f.b(HttpHeaders.HEAD_KEY_CONTENT_TYPE, b2.toString());
            }
            long a3 = a2.a();
            if (a3 != -1) {
                f.b(HttpHeaders.HEAD_KEY_CONTENT_LENGTH, Long.toString(a3));
                f.a("Transfer-Encoding");
            } else {
                f.b("Transfer-Encoding", "chunked");
                f.a(HttpHeaders.HEAD_KEY_CONTENT_LENGTH);
            }
        }
        boolean z = false;
        if (x.a("Host") == null) {
            f.b("Host", c.a(x.h(), false));
        }
        if (x.a(HttpHeaders.HEAD_KEY_CONNECTION) == null) {
            f.b(HttpHeaders.HEAD_KEY_CONNECTION, "Keep-Alive");
        }
        if (x.a(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING) == null && x.a(HttpHeaders.HEAD_KEY_RANGE) == null) {
            z = true;
            f.b(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "gzip");
        }
        List<m> a4 = this.f10372a.a(x.h());
        if (!a4.isEmpty()) {
            f.b(HttpHeaders.HEAD_KEY_COOKIE, a(a4));
        }
        if (x.a(HttpHeaders.HEAD_KEY_USER_AGENT) == null) {
            f.b(HttpHeaders.HEAD_KEY_USER_AGENT, d.a());
        }
        d0 a5 = aVar.a(f.a());
        e.a(this.f10372a, x.h(), a5.W());
        d0.a a6 = a5.b0().a(x);
        if (z && "gzip".equalsIgnoreCase(a5.e(HttpHeaders.HEAD_KEY_CONTENT_ENCODING)) && e.b(a5)) {
            k kVar = new k(a5.Q().V());
            a6.a(a5.W().c().d(HttpHeaders.HEAD_KEY_CONTENT_ENCODING).d(HttpHeaders.HEAD_KEY_CONTENT_LENGTH).a());
            a6.a(new h(a5.e(HttpHeaders.HEAD_KEY_CONTENT_TYPE), -1L, o.a(kVar)));
        }
        return a6.a();
    }

    private String a(List<m> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            m mVar = list.get(i);
            sb.append(mVar.e());
            sb.append('=');
            sb.append(mVar.i());
        }
        return sb.toString();
    }
}
