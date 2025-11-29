package p451h.p452k0.p456f;

import java.util.LinkedHashSet;
import java.util.Set;
import p426f.p440x.p442c.C7603l;
import p451h.C7675g0;

/* renamed from: h.k0.f.i */
/* loaded from: classes2.dex */
public final class C7737i {

    /* renamed from: a */
    private final Set<C7675g0> f30522a = new LinkedHashSet();

    /* renamed from: a */
    public final synchronized void m1365a(C7675g0 c7675g0) {
        C7603l.m1980e(c7675g0, "route");
        this.f30522a.remove(c7675g0);
    }

    /* renamed from: b */
    public final synchronized void m1364b(C7675g0 c7675g0) {
        C7603l.m1980e(c7675g0, "failedRoute");
        this.f30522a.add(c7675g0);
    }

    /* renamed from: c */
    public final synchronized boolean m1363c(C7675g0 c7675g0) {
        C7603l.m1980e(c7675g0, "route");
        return this.f30522a.contains(c7675g0);
    }
}
