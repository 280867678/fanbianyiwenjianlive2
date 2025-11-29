package tencent.p755xi;

import android.util.Pair;
import java.util.List;
import java.util.Objects;
import tencent.p127dc.C1563x;
import tencent.p159ec.InMemoryRepo;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.Request;
import tencent.p456nt.RealInterceptorChain;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: tencent.xi.b */
/* loaded from: classes.dex */
public final class MieHuoGuanInterceptor implements Interceptor {
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        C5964j.m2153e(aVar, "chain");
        RealInterceptorChain fVar = (RealInterceptorChain) aVar;
        Request d0Var = fVar.f15039e;
        Objects.requireNonNull(d0Var);
        Request.C2780a aVar2 = new Request.C2780a(d0Var);
        aVar2.f12106c.m7594e("User-Agent");
        List<Pair<String, String>> list = C1563x.f7774a;
        aVar2.f12106c.m7598a("User-Agent", outline.m3653M(new StringBuilder(), InMemoryRepo.m8890a().f8449a, " Html5Plus/1.0 (Immersed/24.0)"));
        aVar2.f12106c.m7598a("Authorization", "");
        C2793i0 a = fVar.m6688a(aVar2.m7662a());
        C5964j.m2154d(a, "chain.proceed(requestBuilder.build())");
        return a;
    }
}
