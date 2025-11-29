package g.k0.i;

import f.d.h.a;
import g.c0;
import g.d0;
import g.e0;
import g.k0.c;
import g.k0.d;
import g.m;
import g.n;
import g.w;
import g.x;
import h.l;
import h.p;
import java.io.IOException;
import java.util.List;

/* compiled from: BridgeInterceptor.java */
/* loaded from: classes.dex */
public final class a implements w {

    /* renamed from: a  reason: collision with root package name */
    private final n f12006a;

    public a(n nVar) {
        this.f12006a = nVar;
    }

    @Override // g.w
    public e0 a(w.a aVar) throws IOException {
        c0 W = aVar.W();
        c0.a f2 = W.f();
        d0 a2 = W.a();
        if (a2 != null) {
            x b2 = a2.b();
            if (b2 != null) {
                f2.b("Content-Type", b2.toString());
            }
            long a3 = a2.a();
            if (a3 != -1) {
                f2.b(a.b.CONTENT_LENGTH, Long.toString(a3));
                f2.a("Transfer-Encoding");
            } else {
                f2.b("Transfer-Encoding", "chunked");
                f2.a(a.b.CONTENT_LENGTH);
            }
        }
        boolean z = false;
        if (W.a("Host") == null) {
            f2.b("Host", c.a(W.h(), false));
        }
        if (W.a("Connection") == null) {
            f2.b("Connection", "Keep-Alive");
        }
        if (W.a(d.g.a.a.a.HEADER_ACCEPT_ENCODING) == null && W.a("Range") == null) {
            z = true;
            f2.b(d.g.a.a.a.HEADER_ACCEPT_ENCODING, "gzip");
        }
        List<m> a4 = this.f12006a.a(W.h());
        if (!a4.isEmpty()) {
            f2.b("Cookie", a(a4));
        }
        if (W.a("User-Agent") == null) {
            f2.b("User-Agent", d.a());
        }
        e0 a5 = aVar.a(f2.a());
        e.a(this.f12006a, W.h(), a5.F());
        e0.a a6 = a5.K().a(W);
        if (z && "gzip".equalsIgnoreCase(a5.e(a.b.CONTENT_ENCODING)) && e.b(a5)) {
            l lVar = new l(a5.z().E());
            a6.a(a5.F().c().d(a.b.CONTENT_ENCODING).d(a.b.CONTENT_LENGTH).a());
            a6.a(new h(a5.e("Content-Type"), -1L, p.a(lVar)));
        }
        return a6.a();
    }

    private String a(List<m> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 > 0) {
                sb.append("; ");
            }
            m mVar = list.get(i2);
            sb.append(mVar.e());
            sb.append('=');
            sb.append(mVar.i());
        }
        return sb.toString();
    }
}
