package tencent.p483op;

import java.io.IOException;
import java.util.Objects;
import tencent.p049at.C0969e;
import tencent.p127dc.C1521c1;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.Request;
import tencent.p456nt.RealInterceptorChain;
import tencent.p605sn.XJUtil;
import tencent.p703vs.C5964j;

/* renamed from: tencent.op.b */
/* loaded from: classes.dex */
public final class ZYDInterceptor implements Interceptor {
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        C5964j.m2153e(aVar, "chain");
        RealInterceptorChain fVar = (RealInterceptorChain) aVar;
        Request d0Var = fVar.f15039e;
        Objects.requireNonNull(d0Var);
        Request.C2780a aVar2 = new Request.C2780a(d0Var);
        aVar2.f12106c.m7594e("User-Agent");
        aVar2.f12106c.m7598a("User-Agent", "okhttp-okgo/jeasonlzy");
        aVar2.f12106c.m7598a("accept-language", "zh-CN,zh;q=0.8");
        String str = fVar.f15039e.f12098a.f12298i;
        C5964j.m2154d(str, "chain.request().url().toString()");
        if (!C0969e.m9850b(str, "login", false, 2)) {
            String str2 = fVar.f15039e.f12098a.f12298i;
            C5964j.m2154d(str2, "chain.request().url().toString()");
            if (C0969e.m9850b(str2, "get_ip", false, 2)) {
                aVar2.f12106c.m7598a("token", C1521c1.f7546d);
                aVar2.m7662a();
            }
        }
        C2793i0 a = fVar.m6688a(aVar2.m7662a());
        AbstractC2797k0 k0Var = a.f12177g;
        C5964j.m2155c(k0Var);
        try {
            String h = XJUtil.m3470h(k0Var.m7634W(), "AbpDspjkVNnnXVwg", "tSKANBW7rhGW5hN3");
            AbstractC2797k0 k0Var2 = a.f12177g;
            C5964j.m2155c(k0Var2);
            AbstractC2797k0 S = AbstractC2797k0.m7635S(k0Var2.mo5351Q(), h);
            C2793i0.C2794a aVar3 = new C2793i0.C2794a(a);
            aVar3.f12191g = S;
            C2793i0 a2 = aVar3.m7641a();
            C5964j.m2154d(a2, "response.newBuilder().body(body).build()");
            return a2;
        } catch (Exception e) {
            e.printStackTrace();
            throw new IOException();
        }
    }
}
