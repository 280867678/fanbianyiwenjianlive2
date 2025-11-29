package tencent.p820zl;

import java.util.Objects;
import tencent.p127dc.C1538k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.Request;
import tencent.p456nt.RealInterceptorChain;

/* renamed from: tencent.zl.j */
/* loaded from: classes.dex */
public class TianMeiFakeInterceptor implements Interceptor {
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        Request d0Var = ((RealInterceptorChain) aVar).f15039e;
        Objects.requireNonNull(d0Var);
        Request.C2780a aVar2 = new Request.C2780a(d0Var);
        aVar2.f12106c.m7594e("user-agent");
        aVar2.f12106c.m7598a("User-Agent", C1538k0.f7629d);
        aVar2.f12106c.m7598a("Referer", C1538k0.f7630e);
        aVar2.f12106c.m7598a("and_ver", C1538k0.f7631f);
        return ((RealInterceptorChain) aVar).m6688a(aVar2.m7662a());
    }
}
