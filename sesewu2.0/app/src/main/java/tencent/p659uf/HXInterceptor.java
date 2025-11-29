package tencent.p659uf;

import java.io.IOException;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p456nt.RealInterceptorChain;
import tencent.p562rb.OkHttpUtils;

/* renamed from: tencent.uf.c */
/* loaded from: classes.dex */
public class HXInterceptor implements Interceptor {
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        C2793i0 a = ((RealInterceptorChain) aVar).m6688a(((RealInterceptorChain) aVar).f15039e);
        try {
            AbstractC2797k0 S = AbstractC2797k0.m7635S(a.f12177g.mo5351Q(), OkHttpUtils.m3783l(a.f12177g.m7634W()));
            C2793i0.C2794a aVar2 = new C2793i0.C2794a(a);
            aVar2.f12191g = S;
            return aVar2.m7641a();
        } catch (Exception e) {
            e.printStackTrace();
            throw new IOException();
        }
    }
}
