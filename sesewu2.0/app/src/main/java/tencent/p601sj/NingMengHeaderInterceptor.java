package tencent.p601sj;

import android.os.Build;
import java.util.Objects;
import tencent.p127dc.C1567z;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.Request;
import tencent.p456nt.RealInterceptorChain;
import tencent.p703vs.C5964j;

/* renamed from: tencent.sj.a */
/* loaded from: classes.dex */
public final class NingMengHeaderInterceptor implements Interceptor {
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        C5964j.m2153e(aVar, "chain");
        RealInterceptorChain fVar = (RealInterceptorChain) aVar;
        Request d0Var = fVar.f15039e;
        Objects.requireNonNull(d0Var);
        Request.C2780a aVar2 = new Request.C2780a(d0Var);
        aVar2.f12106c.m7594e("User-Agent");
        aVar2.f12106c.m7598a("App-Type", C1567z.f7800d);
        String str = C1567z.f7799c;
        C5964j.m2154d(str, "TOKEN");
        if (str.length() > 0) {
            aVar2.f12106c.m7598a("token", C1567z.f7799c);
            aVar2.f12106c.m7598a("App-Version", C1567z.f7799c);
            aVar2.f12106c.m7598a("User-Agent", C5964j.m2149i("Android", Build.VERSION.RELEASE));
        }
        C2793i0 a = fVar.m6688a(aVar2.m7662a());
        C5964j.m2154d(a, "chain.proceed(requestBuilder.build())");
        return a;
    }
}
