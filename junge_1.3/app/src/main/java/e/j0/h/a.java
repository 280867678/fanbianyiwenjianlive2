package e.j0.h;

import d.g.e;
import d.j.b.d;
import e.c0;
import e.d0;
import e.e0;
import e.g0;
import e.j0.c;
import e.n;
import e.p;
import e.w;
import e.y;
import e.z;
import f.l;
import java.util.List;

/* loaded from: classes.dex */
public final class a implements y {

    /* renamed from: a  reason: collision with root package name */
    public final p f3135a;

    public a(p pVar) {
        d.d(pVar, "cookieJar");
        this.f3135a = pVar;
    }

    @Override // e.y
    public e0 a(y.a aVar) {
        boolean z;
        g0 g0Var;
        d.d(aVar, "chain");
        g gVar = (g) aVar;
        c0 c0Var = gVar.f3147f;
        c0Var.getClass();
        c0.a aVar2 = new c0.a(c0Var);
        d0 d0Var = c0Var.f2979e;
        if (d0Var != null) {
            z b2 = d0Var.b();
            if (b2 != null) {
                aVar2.b("Content-Type", b2.f3423a);
            }
            long a2 = d0Var.a();
            if (a2 != -1) {
                aVar2.b("Content-Length", String.valueOf(a2));
                aVar2.d("Transfer-Encoding");
            } else {
                aVar2.b("Transfer-Encoding", "chunked");
                aVar2.d("Content-Length");
            }
        }
        int i = 0;
        if (c0Var.b("Host") == null) {
            aVar2.b("Host", c.v(c0Var.f2976b, false));
        }
        if (c0Var.b("Connection") == null) {
            aVar2.b("Connection", "Keep-Alive");
        }
        if (c0Var.b("Accept-Encoding") == null && c0Var.b("Range") == null) {
            aVar2.b("Accept-Encoding", "gzip");
            z = true;
        } else {
            z = false;
        }
        List<n> a3 = this.f3135a.a(c0Var.f2976b);
        if (!a3.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Object obj : a3) {
                i++;
                if (i >= 0) {
                    n nVar = (n) obj;
                    if (i > 0) {
                        sb.append("; ");
                    }
                    sb.append(nVar.f3383a);
                    sb.append('=');
                    sb.append(nVar.f3384b);
                } else {
                    e.i();
                    throw null;
                }
            }
            String sb2 = sb.toString();
            d.c(sb2, "StringBuilder().apply(builderAction).toString()");
            aVar2.b("Cookie", sb2);
        }
        if (c0Var.b("User-Agent") == null) {
            aVar2.b("User-Agent", "okhttp/5.0.0-alpha.2");
        }
        e0 b3 = gVar.b(aVar2.a());
        e.d(this.f3135a, c0Var.f2976b, b3.f2998g);
        e0.a aVar3 = new e0.a(b3);
        aVar3.g(c0Var);
        if (z && d.m.e.d("gzip", e0.y(b3, "Content-Encoding", null, 2), true) && e.a(b3) && (g0Var = b3.h) != null) {
            l lVar = new l(g0Var.B());
            w.a c2 = b3.f2998g.c();
            c2.c("Content-Encoding");
            c2.c("Content-Length");
            aVar3.d(c2.b());
            aVar3.f3005g = new h(e0.y(b3, "Content-Type", null, 2), -1L, b.b.a.a.a.g(lVar));
        }
        return aVar3.a();
    }
}
