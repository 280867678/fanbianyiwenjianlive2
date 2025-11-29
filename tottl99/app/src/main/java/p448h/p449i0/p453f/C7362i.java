package p448h.p449i0.p453f;

import java.util.LinkedHashSet;
import java.util.Set;
import p423f.p437x.p439c.C7234l;
import p448h.C7305g0;

/* renamed from: h.i0.f.i */
/* loaded from: classes2.dex */
public final class C7362i {

    /* renamed from: a */
    private final Set<C7305g0> f26910a = new LinkedHashSet();

    /* renamed from: a */
    public final synchronized void mo25501a(C7305g0 c7305g0) {
        C7234l.m30617e(c7305g0, "route");
        this.f26910a.remove(c7305g0);
    }

    /* renamed from: b */
    public final synchronized void mo25502b(C7305g0 c7305g0) {
        C7234l.m30617e(c7305g0, "failedRoute");
        this.f26910a.add(c7305g0);
    }

    /* renamed from: c */
    public final synchronized boolean mo25503c(C7305g0 c7305g0) {
        C7234l.m30617e(c7305g0, "route");
        return this.f26910a.contains(c7305g0);
    }
}
