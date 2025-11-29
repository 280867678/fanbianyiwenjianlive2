package tencent.p821zm;

import android.text.TextUtils;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Objects;
import tencent.p202fn.WQSQResponseUtil;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.Request;
import tencent.p456nt.RealInterceptorChain;
import tencent.p703vs.C5964j;

/* renamed from: tencent.zm.f */
/* loaded from: classes.dex */
public final class WQSQInterceptor implements Interceptor {
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        byte[] bArr;
        C5964j.m2153e(aVar, "chain");
        RealInterceptorChain fVar = (RealInterceptorChain) aVar;
        Request d0Var = fVar.f15039e;
        Objects.requireNonNull(d0Var);
        Request.C2780a aVar2 = new Request.C2780a(d0Var);
        aVar2.f12106c.m7598a("accessToken", "");
        aVar2.m7662a();
        C2793i0 a = fVar.m6688a(aVar2.m7662a());
        AbstractC2797k0 k0Var = a.f12177g;
        C5964j.m2155c(k0Var);
        String W = k0Var.m7634W();
        try {
            String str = null;
            if (!TextUtils.isEmpty(W)) {
                try {
                    try {
                        bArr = WQSQResponseUtil.m8548c(WQSQResponseUtil.m8549b(W), "weichats".getBytes("UTF-8"));
                    } catch (UnsupportedEncodingException unused) {
                        bArr = null;
                    }
                    if (bArr != null) {
                        str = new String(bArr, "UTF-8");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (str != null) {
                    W = str;
                }
                str = W;
            }
            AbstractC2797k0 k0Var2 = a.f12177g;
            C5964j.m2155c(k0Var2);
            AbstractC2797k0 S = AbstractC2797k0.m7635S(k0Var2.mo5351Q(), str);
            C2793i0.C2794a aVar3 = new C2793i0.C2794a(a);
            aVar3.f12191g = S;
            C2793i0 a2 = aVar3.m7641a();
            C5964j.m2154d(a2, "response.newBuilder().body(body).build()");
            return a2;
        } catch (Exception e2) {
            e2.printStackTrace();
            throw new IOException();
        }
    }
}
