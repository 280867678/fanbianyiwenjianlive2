package tencent.p536qg;

import java.util.Objects;
import tencent.p049at.C0969e;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.Request;
import tencent.p456nt.RealInterceptorChain;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.qg.e */
/* loaded from: classes.dex */
public final class KuaiGouCacheInterceptor implements Interceptor {
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        C5964j.m2153e(aVar, "chain");
        RealInterceptorChain fVar = (RealInterceptorChain) aVar;
        Request d0Var = fVar.f15039e;
        String str = d0Var.f12098a.f12298i;
        C5964j.m2154d(str, "request.url().toString()");
        String str2 = d0Var.f12098a.f12298i;
        C5964j.m2154d(str2, "request.url().toString()");
        if (C0969e.m9850b(str2, "json", false, 2)) {
            Request.C2780a aVar2 = new Request.C2780a(d0Var);
            aVar2.m7657f(d0Var.f12098a.f12298i + "?time=" + (System.currentTimeMillis() / ((long) IjkMediaCodecInfo.RANK_MAX)));
            d0Var = aVar2.m7662a();
        }
        C2793i0 a = fVar.m6688a(d0Var);
        Objects.requireNonNull(a);
        C2793i0.C2794a aVar3 = new C2793i0.C2794a(a);
        Request.C2780a aVar4 = new Request.C2780a(d0Var);
        aVar4.m7657f(str);
        aVar3.f12185a = aVar4.m7662a();
        aVar3.f12190f.m7598a("Cache-Control", "max-age=600");
        C2793i0 a2 = aVar3.m7641a();
        C5964j.m2154d(a2, "responseBuilder.build()");
        return a2;
    }
}
