package e.j0.g;

import d.j.b.d;
import e.a0;
import e.e0;
import e.j0.h.g;
import e.y;
import java.io.IOException;

/* loaded from: classes.dex */
public final class a implements y {

    /* renamed from: a  reason: collision with root package name */
    public static final a f3070a = new a();

    @Override // e.y
    public e0 a(y.a aVar) {
        d.d(aVar, "chain");
        g gVar = (g) aVar;
        e eVar = gVar.f3143b;
        eVar.getClass();
        d.d(gVar, "chain");
        synchronized (eVar) {
            if (!eVar.m) {
                throw new IllegalStateException("released".toString());
            } else if (!(!eVar.l)) {
                throw new IllegalStateException("Check failed.".toString());
            } else if (!(!eVar.k)) {
                throw new IllegalStateException("Check failed.".toString());
            }
        }
        d dVar = eVar.f3104g;
        d.b(dVar);
        a0 a0Var = eVar.q;
        d.d(a0Var, "client");
        d.d(gVar, "chain");
        try {
            c cVar = new c(eVar, eVar.f3100c, dVar, dVar.a(gVar.f3148g, gVar.h, gVar.i, 0, a0Var.f2960g, !d.a(gVar.f3147f.f2977c, "GET")).k(a0Var, gVar));
            eVar.j = cVar;
            eVar.o = cVar;
            synchronized (eVar) {
                eVar.k = true;
                eVar.l = true;
            }
            if (!eVar.n) {
                return g.a(gVar, 0, cVar, null, 0, 0, 0, 61).b(gVar.f3147f);
            }
            throw new IOException("Canceled");
        } catch (l e2) {
            dVar.c(e2.f3124b);
            throw e2;
        } catch (IOException e3) {
            dVar.c(e3);
            throw new l(e3);
        }
    }
}
