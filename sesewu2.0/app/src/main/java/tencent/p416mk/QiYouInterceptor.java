package tencent.p416mk;

import java.io.IOException;
import java.util.Objects;
import org.json.JSONObject;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.Request;
import tencent.p456nt.RealInterceptorChain;
import tencent.p562rb.OkHttpUtils;

/* renamed from: tencent.mk.b */
/* loaded from: classes.dex */
public class QiYouInterceptor implements Interceptor {
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        Request d0Var = ((RealInterceptorChain) aVar).f15039e;
        Objects.requireNonNull(d0Var);
        Request.C2780a aVar2 = new Request.C2780a(d0Var);
        aVar2.f12106c.m7594e("User-Agent");
        aVar2.f12106c.m7598a("Accept-Language", "zh-CN,zh;q=0.8");
        aVar2.f12106c.m7598a("User-Agent", "okhttp-okgo/jeasonlzy");
        C2793i0 a = ((RealInterceptorChain) aVar).m6688a(aVar2.m7662a());
        try {
            AbstractC2797k0 S = AbstractC2797k0.m7635S(a.f12177g.mo5351Q(), OkHttpUtils.m3781n(new JSONObject(a.f12177g.m7634W()).getString("data"), "e79465cfbb39cjdusihcuekd3b066a6e"));
            C2793i0.C2794a aVar3 = new C2793i0.C2794a(a);
            aVar3.f12191g = S;
            return aVar3.m7641a();
        } catch (Exception e) {
            e.printStackTrace();
            throw new IOException();
        }
    }
}
