package tencent.p791yn;

import java.util.Objects;
import tencent.p118d3.ContentLengthInputStream;
import tencent.p127dc.C1556t0;
import tencent.p171eo.XiaoHuangGua_AESUtils;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.MediaType;
import tencent.p332jt.Request;
import tencent.p456nt.RealInterceptorChain;
import tencent.p562rb.OkHttpUtils;
import tencent.p703vs.C5964j;

/* renamed from: tencent.yn.b */
/* loaded from: classes.dex */
public final class XiaoHuangShuInterceptor implements Interceptor {
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        String str;
        C5964j.m2153e(aVar, "chain");
        RealInterceptorChain fVar = (RealInterceptorChain) aVar;
        Request d0Var = fVar.f15039e;
        Objects.requireNonNull(d0Var);
        Request.C2780a aVar2 = new Request.C2780a(d0Var);
        aVar2.f12106c.m7594e("User-Agent");
        aVar2.m7661b("User-Agent", C1556t0.f7722d);
        aVar2.m7661b("Accept", "application/octet-stream");
        aVar2.m7661b("Content-Type", "application/json; charset=utf-8");
        aVar2.m7661b("User-Id", C1556t0.f7719a);
        aVar2.m7661b("Client-Type", "1");
        aVar2.m7661b("Client-Version", C1556t0.f7721c);
        aVar2.m7661b("Client-Channel", "1001");
        String str2 = C1556t0.f7719a;
        aVar2.m7661b("Accept-Language", "zh-hk");
        C2793i0 a = fVar.m6688a(aVar2.m7662a());
        if (a.m7642q()) {
            AbstractC2797k0 k0Var = a.f12177g;
            C5964j.m2155c(k0Var);
            long s = k0Var.mo5349s();
            AbstractC2797k0 k0Var2 = a.f12177g;
            C5964j.m2155c(k0Var2);
            ContentLengthInputStream cVar = new ContentLengthInputStream(k0Var2.m7632q(), s);
            C5964j.m2154d(cVar, "obtain(response.body()!!…eStream(), contentLength)");
            str = XiaoHuangGua_AESUtils.m8871a(OkHttpUtils.m3796F(cVar));
            C5964j.m2154d(str, "decrypt(MeiMengPicDecoder.toByteArray(stream))");
            Objects.requireNonNull(a);
            C2793i0.C2794a aVar3 = new C2793i0.C2794a(a);
            aVar3.f12191g = AbstractC2797k0.m7635S(MediaType.m7568c("application/json; charset=UTF-8"), str);
            C2793i0 a2 = aVar3.m7641a();
            C5964j.m2154d(a2, "response.newBuilder().bo…      )\n        ).build()");
            return a2;
        }
        str = "";
        Objects.requireNonNull(a);
        C2793i0.C2794a aVar32 = new C2793i0.C2794a(a);
        aVar32.f12191g = AbstractC2797k0.m7635S(MediaType.m7568c("application/json; charset=UTF-8"), str);
        C2793i0 a22 = aVar32.m7641a();
        C5964j.m2154d(a22, "response.newBuilder().bo…      )\n        ).build()");
        return a22;
    }
}
