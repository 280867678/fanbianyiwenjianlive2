package tencent.p203fo;

import java.util.Objects;
import tencent.p127dc.C1558u0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.Request;
import tencent.p456nt.RealInterceptorChain;
import tencent.p703vs.C5964j;

/* renamed from: tencent.fo.f */
/* loaded from: classes.dex */
public final class XiaoZhuInterceptor implements Interceptor {
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        C5964j.m2153e(aVar, "chain");
        RealInterceptorChain fVar = (RealInterceptorChain) aVar;
        Request d0Var = fVar.f15039e;
        Objects.requireNonNull(d0Var);
        Request.C2780a aVar2 = new Request.C2780a(d0Var);
        aVar2.f12106c.m7598a("Origin", C1558u0.f7740b);
        aVar2.f12106c.m7598a("Referer", C1558u0.f7740b);
        aVar2.f12106c.m7598a("pv", C1558u0.f7743e);
        C2793i0 a = fVar.m6688a(aVar2.m7662a());
        C5964j.m2154d(a, "chain.proceed(requestBuilder.build())");
        return a;
    }
}
