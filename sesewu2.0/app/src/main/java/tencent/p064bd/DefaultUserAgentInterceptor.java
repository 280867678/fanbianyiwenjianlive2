package tencent.p064bd;

import java.util.Objects;
import tencent.p159ec.InMemoryRepo;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.Request;
import tencent.p456nt.RealInterceptorChain;

/* renamed from: tencent.bd.a */
/* loaded from: classes.dex */
public class DefaultUserAgentInterceptor implements Interceptor {
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        Request d0Var = ((RealInterceptorChain) aVar).f15039e;
        Objects.requireNonNull(d0Var);
        Request.C2780a aVar2 = new Request.C2780a(d0Var);
        if (d0Var.f12100c.m7605c("User-Agent") == null) {
            aVar2.m7661b("User-Agent", InMemoryRepo.m8890a().f8449a + "okhttp/3.14.9");
        }
        return ((RealInterceptorChain) aVar).m6688a(aVar2.m7662a());
    }
}
