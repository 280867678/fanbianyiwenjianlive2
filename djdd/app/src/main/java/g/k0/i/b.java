package g.k0.i;

import g.c0;
import g.e0;
import g.k0.h.g;
import g.w;
import h.c;
import h.d;
import h.h;
import h.p;
import h.x;
import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: CallServerInterceptor.java */
/* loaded from: classes.dex */
public final class b implements w {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f12007a;

    /* compiled from: CallServerInterceptor.java */
    /* loaded from: classes.dex */
    static final class a extends h {

        /* renamed from: b  reason: collision with root package name */
        long f12008b;

        a(x xVar) {
            super(xVar);
        }

        @Override // h.h, h.x
        public void b(c cVar, long j2) throws IOException {
            super.b(cVar, j2);
            this.f12008b += j2;
        }
    }

    public b(boolean z) {
        this.f12007a = z;
    }

    @Override // g.w
    public e0 a(w.a aVar) throws IOException {
        e0 e0Var;
        g gVar = (g) aVar;
        c f2 = gVar.f();
        g g2 = gVar.g();
        g.k0.h.c cVar = (g.k0.h.c) gVar.c();
        c0 W = gVar.W();
        long currentTimeMillis = System.currentTimeMillis();
        gVar.e().d(gVar.call());
        f2.a(W);
        gVar.e().a(gVar.call(), W);
        e0.a aVar2 = null;
        if (f.b(W.e()) && W.a() != null) {
            if ("100-continue".equalsIgnoreCase(W.a("Expect"))) {
                f2.b();
                gVar.e().f(gVar.call());
                aVar2 = f2.a(true);
            }
            if (aVar2 == null) {
                gVar.e().c(gVar.call());
                a aVar3 = new a(f2.a(W, W.a().a()));
                d a2 = p.a(aVar3);
                W.a().a(a2);
                a2.close();
                gVar.e().a(gVar.call(), aVar3.f12008b);
            } else if (!cVar.f()) {
                g2.e();
            }
        }
        f2.a();
        if (aVar2 == null) {
            gVar.e().f(gVar.call());
            aVar2 = f2.a(false);
        }
        e0 a3 = aVar2.a(W).a(g2.c().c()).b(currentTimeMillis).a(System.currentTimeMillis()).a();
        int D = a3.D();
        if (D == 100) {
            a3 = f2.a(false).a(W).a(g2.c().c()).b(currentTimeMillis).a(System.currentTimeMillis()).a();
            D = a3.D();
        }
        gVar.e().a(gVar.call(), a3);
        if (!this.f12007a || D != 101) {
            e0Var = a3.K().a(f2.a(a3)).a();
        } else {
            e0Var = a3.K().a(g.k0.c.EMPTY_RESPONSE).a();
        }
        if ("close".equalsIgnoreCase(e0Var.O().a("Connection")) || "close".equalsIgnoreCase(e0Var.e("Connection"))) {
            g2.e();
        }
        if ((D != 204 && D != 205) || e0Var.z().C() <= 0) {
            return e0Var;
        }
        throw new ProtocolException("HTTP " + D + " had non-zero Content-Length: " + e0Var.z().C());
    }
}
