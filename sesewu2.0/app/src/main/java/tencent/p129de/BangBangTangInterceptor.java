package tencent.p129de;

import tencent.p049at.C0969e;
import tencent.p224ge.BangBangTang_n;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p456nt.RealInterceptorChain;
import tencent.p703vs.C5964j;

/* renamed from: tencent.de.e */
/* loaded from: classes.dex */
public final class BangBangTangInterceptor implements Interceptor {
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        String str;
        String str2 = "";
        C5964j.m2153e(aVar, "chain");
        RealInterceptorChain fVar = (RealInterceptorChain) aVar;
        C2793i0 a = fVar.m6688a(fVar.f15039e);
        AbstractC2797k0 k0Var = a.f12177g;
        C5964j.m2155c(k0Var);
        try {
            str = BangBangTang_n.m8433a(k0Var.m7634W());
        } catch (Exception unused) {
            str = str2;
        }
        try {
            C5964j.m2154d(str, "{\n            BangBangTa…encryptContent)\n        }");
            str2 = str;
        } catch (Exception unused2) {
        }
        if (!C0969e.m9843i(str2)) {
            str2 = C5964j.m2149i(C0969e.m9832t(str2, "}", null, 2), "}");
        }
        AbstractC2797k0 k0Var2 = a.f12177g;
        C5964j.m2155c(k0Var2);
        AbstractC2797k0 S = AbstractC2797k0.m7635S(k0Var2.mo5351Q(), str2);
        C2793i0.C2794a aVar2 = new C2793i0.C2794a(a);
        aVar2.f12191g = S;
        C2793i0 a2 = aVar2.m7641a();
        C5964j.m2154d(a2, "response.newBuilder().body(body).build()");
        return a2;
    }
}
