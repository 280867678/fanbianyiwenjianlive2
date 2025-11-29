package tencent.p474og;

import com.openssl.utils.EncryptUtil;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;
import tencent.p127dc.C1543n;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.Request;
import tencent.p456nt.RealInterceptorChain;

/* renamed from: tencent.og.b */
/* loaded from: classes.dex */
public class KSInterceptor implements Interceptor {
    public KSInterceptor(boolean z) {
    }

    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        Request d0Var = ((RealInterceptorChain) aVar).f15039e;
        Objects.requireNonNull(d0Var);
        Request.C2780a aVar2 = new Request.C2780a(d0Var);
        aVar2.f12106c.m7594e("User-Agent");
        for (Map.Entry<String, String> entry : C1543n.f7658h.entrySet()) {
            aVar2.f12106c.m7598a(entry.getKey(), entry.getValue());
        }
        C2793i0 a = ((RealInterceptorChain) aVar).m6688a(aVar2.m7662a());
        try {
            AbstractC2797k0 S = AbstractC2797k0.m7635S(a.f12177g.mo5351Q(), EncryptUtil.decode(new JSONObject(a.f12177g.m7634W()).getString("data")));
            C2793i0.C2794a aVar3 = new C2793i0.C2794a(a);
            aVar3.f12191g = S;
            return aVar3.m7641a();
        } catch (Exception e) {
            e.printStackTrace();
            throw new IOException();
        }
    }

    public KSInterceptor() {
    }
}
