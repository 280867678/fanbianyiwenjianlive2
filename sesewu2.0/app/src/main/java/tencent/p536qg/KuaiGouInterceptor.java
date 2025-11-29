package tencent.p536qg;

import java.util.Objects;
import tencent.p049at.C0969e;
import tencent.p127dc.C1545o;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.Request;
import tencent.p456nt.RealInterceptorChain;
import tencent.p703vs.C5964j;
import tencent.p722wg.KuaiGouDecryptUtil;

/* renamed from: tencent.qg.f */
/* loaded from: classes.dex */
public final class KuaiGouInterceptor implements Interceptor {
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        String str;
        C5964j.m2153e(aVar, "chain");
        RealInterceptorChain fVar = (RealInterceptorChain) aVar;
        Request d0Var = fVar.f15039e;
        Objects.requireNonNull(d0Var);
        Request.C2780a aVar2 = new Request.C2780a(d0Var);
        aVar2.f12106c.m7598a("Cache-Control", "max-age=600");
        aVar2.f12106c.m7594e("User-Agent");
        aVar2.f12106c.m7598a("User-Agent", C1545o.f7666e);
        C2793i0 a = fVar.m6688a(aVar2.m7662a());
        String str2 = d0Var.f12098a.f12298i;
        C5964j.m2154d(str2, "originalRequest.url().toString()");
        String str3 = C1545o.f7665d;
        C5964j.m2154d(str3, "SEARCH_API");
        if (C0969e.m9850b(str2, C0969e.m9833s(str3, "?", null, 2), false, 2)) {
            C5964j.m2154d(a, "response");
            return a;
        }
        AbstractC2797k0 k0Var = a.f12177g;
        C5964j.m2155c(k0Var);
        try {
            str = KuaiGouDecryptUtil.m1787b(k0Var.m7634W());
            C5964j.m2154d(str, "{\n            KuaiGouDec…encryptContent)\n        }");
        } catch (Exception unused) {
            str = "";
        }
        AbstractC2797k0 k0Var2 = a.f12177g;
        C5964j.m2155c(k0Var2);
        AbstractC2797k0 S = AbstractC2797k0.m7635S(k0Var2.mo5351Q(), str);
        C2793i0.C2794a aVar3 = new C2793i0.C2794a(a);
        aVar3.f12191g = S;
        C2793i0 a2 = aVar3.m7641a();
        C5964j.m2154d(a2, "responseBuilder.build()");
        return a2;
    }
}
