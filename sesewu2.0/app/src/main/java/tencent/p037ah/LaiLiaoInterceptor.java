package tencent.p037ah;

import java.util.Objects;
import tencent.p127dc.C1549q;
import tencent.p164eh.LaiLiaoHeaderEncryptUtil;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.Request;
import tencent.p456nt.RealInterceptorChain;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.ah.b */
/* loaded from: classes.dex */
public final class LaiLiaoInterceptor implements Interceptor {
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        C5964j.m2153e(aVar, "chain");
        RealInterceptorChain fVar = (RealInterceptorChain) aVar;
        Request d0Var = fVar.f15039e;
        Objects.requireNonNull(d0Var);
        Request.C2780a aVar2 = new Request.C2780a(d0Var);
        aVar2.f12106c.m7594e("User-Agent");
        aVar2.f12106c.m7598a("User-Agent", C1549q.f7685b);
        aVar2.f12106c.m7598a("Time", String.valueOf(System.currentTimeMillis() / ((long) IjkMediaCodecInfo.RANK_MAX)));
        aVar2.f12106c.m7598a("Rand", C1549q.f7689f);
        String str = C1549q.f7688e;
        String str2 = C1549q.f7689f;
        StringBuilder V = outline.m3644V(str, "-");
        V.append(System.currentTimeMillis() / 1000);
        V.append("-");
        V.append(str2.substring(5, 15));
        V.append("-z1ouvgl0qpknh6uwmxod");
        aVar2.f12106c.m7598a("Sign", LaiLiaoHeaderEncryptUtil.m8881a(V.toString()));
        aVar2.f12106c.m7598a("Referer", C1549q.f7688e);
        C2793i0 a = fVar.m6688a(aVar2.m7662a());
        C5964j.m2154d(a, "chain.proceed(newRequestBuilder.build())");
        return a;
    }
}
