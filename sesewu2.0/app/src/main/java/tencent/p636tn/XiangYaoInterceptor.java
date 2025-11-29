package tencent.p636tn;

import java.util.Objects;
import tencent.p127dc.C1554s0;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.Request;
import tencent.p456nt.RealInterceptorChain;
import tencent.p605sn.XJUtil;
import tencent.p703vs.C5964j;

/* renamed from: tencent.tn.b */
/* loaded from: classes.dex */
public final class XiangYaoInterceptor implements Interceptor {
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        String W;
        C5964j.m2153e(aVar, "chain");
        RealInterceptorChain fVar = (RealInterceptorChain) aVar;
        Request d0Var = fVar.f15039e;
        Objects.requireNonNull(d0Var);
        Request.C2780a aVar2 = new Request.C2780a(d0Var);
        aVar2.f12106c.m7594e("User-Agent");
        String str = C1554s0.f7715a;
        aVar2.f12106c.m7598a("User-Agent", "okhttp/3.9.1");
        C2793i0 a = fVar.m6688a(aVar2.m7662a());
        String str2 = "";
        AbstractC2797k0 k0Var = a.f12177g;
        if (!(k0Var == null || (W = k0Var.m7634W()) == null)) {
            try {
                String g = XJUtil.m3471g(W);
                C5964j.m2154d(g, "decrypt(this)");
                str2 = g;
            } catch (Exception unused) {
            }
        }
        C2793i0.C2794a aVar3 = new C2793i0.C2794a(a);
        AbstractC2797k0 k0Var2 = a.f12177g;
        C5964j.m2155c(k0Var2);
        aVar3.f12191g = AbstractC2797k0.m7635S(k0Var2.mo5351Q(), str2);
        C2793i0 a2 = aVar3.m7641a();
        C5964j.m2154d(a2, "response.newBuilder().bo…      )\n        ).build()");
        return a2;
    }
}
