package tencent.p388ln;

import java.util.Objects;
import tencent.p127dc.C1552r0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.Request;
import tencent.p456nt.RealInterceptorChain;

/* renamed from: tencent.ln.j */
/* loaded from: classes.dex */
public class XJInterceptor implements Interceptor {
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        Request d0Var = ((RealInterceptorChain) aVar).f15039e;
        Objects.requireNonNull(d0Var);
        Request.C2780a aVar2 = new Request.C2780a(d0Var);
        aVar2.f12106c.m7598a("Host", C1552r0.f7704c);
        aVar2.f12106c.m7594e("User-Agent");
        aVar2.f12106c.m7598a("User-Agent", C1552r0.f7705d);
        return ((RealInterceptorChain) aVar).m6688a(aVar2.m7662a());
    }
}
