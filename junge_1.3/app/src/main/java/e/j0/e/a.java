package e.j0.e;

import d.j.b.c;
import d.j.b.d;
import d.m.e;
import e.b0;
import e.c0;
import e.e0;
import e.g0;
import e.j0.h.g;
import e.v;
import e.w;
import e.y;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a implements y {

    /* renamed from: a  reason: collision with root package name */
    public static final C0065a f3047a = new C0065a(null);

    /* renamed from: e.j0.e.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0065a {
        public C0065a(c cVar) {
        }

        public static final e0 a(C0065a aVar, e0 e0Var) {
            if ((e0Var != null ? e0Var.h : null) == null) {
                return e0Var;
            }
            e0Var.getClass();
            d.d(e0Var, "response");
            c0 c0Var = e0Var.f2993b;
            b0 b0Var = e0Var.f2994c;
            int i = e0Var.f2996e;
            String str = e0Var.f2995d;
            v vVar = e0Var.f2997f;
            w.a c2 = e0Var.f2998g.c();
            e0 e0Var2 = e0Var.i;
            e0 e0Var3 = e0Var.j;
            e0 e0Var4 = e0Var.k;
            long j = e0Var.l;
            long j2 = e0Var.m;
            e.j0.g.c cVar = e0Var.n;
            if (!(i >= 0)) {
                throw new IllegalStateException(b.a.a.a.a.b("code < 0: ", i).toString());
            } else if (c0Var == null) {
                throw new IllegalStateException("request == null".toString());
            } else if (b0Var == null) {
                throw new IllegalStateException("protocol == null".toString());
            } else if (str != null) {
                return new e0(c0Var, b0Var, str, i, vVar, c2.b(), null, e0Var2, e0Var3, e0Var4, j, j2, cVar);
            } else {
                throw new IllegalStateException("message == null".toString());
            }
        }

        public final boolean b(String str) {
            return e.d("Content-Length", str, true) || e.d("Content-Encoding", str, true) || e.d("Content-Type", str, true);
        }

        public final boolean c(String str) {
            return !e.d("Connection", str, true) && !e.d("Keep-Alive", str, true) && !e.d("Proxy-Authenticate", str, true) && !e.d("Proxy-Authorization", str, true) && !e.d("TE", str, true) && !e.d("Trailers", str, true) && !e.d("Transfer-Encoding", str, true) && !e.d("Upgrade", str, true);
        }
    }

    @Override // e.y
    public e0 a(y.a aVar) {
        C0065a aVar2 = f3047a;
        d.d(aVar, "chain");
        g gVar = (g) aVar;
        e.j0.g.e eVar = gVar.f3143b;
        System.currentTimeMillis();
        c0 c0Var = gVar.f3147f;
        d.d(c0Var, "request");
        b bVar = new b(c0Var, null);
        if (c0Var != null && c0Var.a().j) {
            bVar = new b(null, null);
        }
        c0 c0Var2 = bVar.f3048a;
        e0 e0Var = bVar.f3049b;
        if (!(eVar instanceof e.j0.g.e)) {
        }
        if (c0Var2 == null && e0Var == null) {
            e0.a aVar3 = new e0.a();
            aVar3.g(gVar.f3147f);
            aVar3.f(b0.HTTP_1_1);
            aVar3.f3001c = 504;
            aVar3.e("Unsatisfiable Request (only-if-cached)");
            aVar3.f3005g = e.j0.c.f3040c;
            aVar3.k = -1L;
            aVar3.l = System.currentTimeMillis();
            e0 a2 = aVar3.a();
            d.d(eVar, "call");
            d.d(a2, "response");
            return a2;
        } else if (c0Var2 == null) {
            d.b(e0Var);
            e0.a aVar4 = new e0.a(e0Var);
            aVar4.b(C0065a.a(aVar2, e0Var));
            e0 a3 = aVar4.a();
            d.d(eVar, "call");
            d.d(a3, "response");
            return a3;
        } else {
            if (e0Var != null) {
                d.d(eVar, "call");
                d.d(e0Var, "cachedResponse");
            }
            e0 b2 = gVar.b(c0Var2);
            if (e0Var != null) {
                if (b2.f2996e == 304) {
                    e0.a aVar5 = new e0.a(e0Var);
                    w wVar = e0Var.f2998g;
                    w wVar2 = b2.f2998g;
                    ArrayList arrayList = new ArrayList(20);
                    int size = wVar.size();
                    for (int i = 0; i < size; i++) {
                        String b3 = wVar.b(i);
                        String d2 = wVar.d(i);
                        if (e.d("Warning", b3, true)) {
                            wVar = wVar;
                            if (e.v(d2, "1", false, 2)) {
                            }
                        } else {
                            wVar = wVar;
                        }
                        if (aVar2.b(b3) || !aVar2.c(b3) || wVar2.a(b3) == null) {
                            d.d(b3, "name");
                            d.d(d2, "value");
                            arrayList.add(b3);
                            arrayList.add(e.x(d2).toString());
                        }
                    }
                    int size2 = wVar2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        String b4 = wVar2.b(i2);
                        if (!aVar2.b(b4) && aVar2.c(b4)) {
                            String d3 = wVar2.d(i2);
                            d.d(b4, "name");
                            d.d(d3, "value");
                            arrayList.add(b4);
                            arrayList.add(e.x(d3).toString());
                        }
                    }
                    Object[] array = arrayList.toArray(new String[0]);
                    if (array != null) {
                        aVar5.d(new w((String[]) array, null));
                        aVar5.k = b2.l;
                        aVar5.l = b2.m;
                        aVar5.b(C0065a.a(aVar2, e0Var));
                        e0 a4 = C0065a.a(aVar2, b2);
                        aVar5.c("networkResponse", a4);
                        aVar5.h = a4;
                        aVar5.a();
                        g0 g0Var = b2.h;
                        d.b(g0Var);
                        g0Var.close();
                        e.d dVar = null;
                        d.b(null);
                        dVar.y();
                        throw null;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                g0 g0Var2 = e0Var.h;
                if (g0Var2 != null) {
                    e.j0.c.c(g0Var2);
                }
            }
            d.b(b2);
            e0.a aVar6 = new e0.a(b2);
            aVar6.b(C0065a.a(aVar2, e0Var));
            e0 a5 = C0065a.a(aVar2, b2);
            aVar6.c("networkResponse", a5);
            aVar6.h = a5;
            return aVar6.a();
        }
    }
}
