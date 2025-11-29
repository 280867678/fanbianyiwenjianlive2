package p446h.p447i0.p451f;

import java.util.LinkedHashSet;
import java.util.Set;
import p421f.p435x.p437c.C7261l;
import p446h.C7332g0;

/* renamed from: h.i0.f.i */
/* loaded from: classes2.dex */
public final class C7389i {

    /* renamed from: a */
    private final Set<C7332g0> f29759a = new LinkedHashSet();

    /* renamed from: a */
    public final synchronized void m1266a(C7332g0 c7332g0) {
        C7261l.m1863e(c7332g0, "route");
        this.f29759a.remove(c7332g0);
    }

    /* renamed from: b */
    public final synchronized void m1265b(C7332g0 c7332g0) {
        C7261l.m1863e(c7332g0, "failedRoute");
        this.f29759a.add(c7332g0);
    }

    /* renamed from: c */
    public final synchronized boolean m1264c(C7332g0 c7332g0) {
        C7261l.m1863e(c7332g0, "route");
        return this.f29759a.contains(c7332g0);
    }
}
