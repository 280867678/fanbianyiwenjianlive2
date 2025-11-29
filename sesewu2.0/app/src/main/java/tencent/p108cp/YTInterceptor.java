package tencent.p108cp;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import tencent.p127dc.C1564x0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.Request;
import tencent.p456nt.RealInterceptorChain;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p703vs.C5964j;

/* renamed from: tencent.cp.j */
/* loaded from: classes.dex */
public final class YTInterceptor implements Interceptor {
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        C5964j.m2153e(aVar, "chain");
        RealInterceptorChain fVar = (RealInterceptorChain) aVar;
        Request d0Var = fVar.f15039e;
        Objects.requireNonNull(d0Var);
        Request.C2780a aVar2 = new Request.C2780a(d0Var);
        aVar2.f12106c.m7594e("User-Agent");
        aVar2.f12106c.m7598a("User-Agent", "okhttp/3.9.1");
        HashMap hashMap = new HashMap();
        String str = C1564x0.f7777b;
        String str2 = C1564x0.f7778c;
        String substring = (System.currentTimeMillis() + "").substring(0, 10);
        String str3 = C1564x0.f7779d;
        StringBuilder X = outline.m3642X("key=", str2, "&random=", str, "&timestamp=");
        X.append(substring);
        String sb = X.toString();
        StringBuilder T = outline.m3646T("http_build_query：");
        T.append(XJUtil.m3481E(sb + str3));
        String E = XJUtil.m3481E(sb + str3);
        hashMap.put("random", str);
        hashMap.put("key", str2);
        hashMap.put("timestamp", substring);
        hashMap.put("sign", E);
        C5964j.m2154d(hashMap, "headers");
        for (Map.Entry entry : hashMap.entrySet()) {
            aVar2.f12106c.m7598a((String) entry.getKey(), (String) entry.getValue());
        }
        C2793i0 a = fVar.m6688a(aVar2.m7662a());
        C5964j.m2154d(a, "chain.proceed(newRequestBuilder.build())");
        return a;
    }
}
