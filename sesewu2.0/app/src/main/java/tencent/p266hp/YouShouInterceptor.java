package tencent.p266hp;

import android.os.Build;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import tencent.p127dc.C1515a1;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.Request;
import tencent.p421mp.YouShouDecryptUtil;
import tencent.p456nt.RealInterceptorChain;
import tencent.p703vs.C5964j;

/* renamed from: tencent.hp.f */
/* loaded from: classes.dex */
public final class YouShouInterceptor implements Interceptor {
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        C5964j.m2153e(aVar, "chain");
        RealInterceptorChain fVar = (RealInterceptorChain) aVar;
        Request d0Var = fVar.f15039e;
        Objects.requireNonNull(d0Var);
        Request.C2780a aVar2 = new Request.C2780a(d0Var);
        aVar2.f12106c.m7594e("User-Agent");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("User-Agent", "okhttp/3.10.0");
        linkedHashMap.put("platform", "android");
        linkedHashMap.put("v", "vMH3KLaX");
        String str = Build.MANUFACTURER;
        C5964j.m2154d(str, "MANUFACTURER");
        linkedHashMap.put("phonemodel", str);
        linkedHashMap.put("systemversion", C5964j.m2149i("android:", Build.VERSION.RELEASE));
        linkedHashMap.put("channelID", "10000");
        String str2 = C1515a1.f7520c;
        C5964j.m2154d(str2, "DEVICE_ID");
        linkedHashMap.put("mac", str2);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            aVar2.f12106c.m7598a((String) entry.getKey(), (String) entry.getValue());
        }
        C2793i0 a = fVar.m6688a(aVar2.m7662a());
        AbstractC2797k0 k0Var = a.f12177g;
        C5964j.m2155c(k0Var);
        try {
            String a2 = YouShouDecryptUtil.m6997a(C1515a1.f7523f, C1515a1.f7522e, k0Var.m7634W());
            AbstractC2797k0 k0Var2 = a.f12177g;
            C5964j.m2155c(k0Var2);
            AbstractC2797k0 S = AbstractC2797k0.m7635S(k0Var2.mo5351Q(), a2);
            C2793i0.C2794a aVar3 = new C2793i0.C2794a(a);
            aVar3.f12191g = S;
            C2793i0 a3 = aVar3.m7641a();
            C5964j.m2154d(a3, "response.newBuilder().body(body).build()");
            return a3;
        } catch (Exception e) {
            e.printStackTrace();
            throw new IOException();
        }
    }
}
