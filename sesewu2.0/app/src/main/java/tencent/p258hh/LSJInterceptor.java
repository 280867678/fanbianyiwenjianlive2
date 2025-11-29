package tencent.p258hh;

import android.text.TextUtils;
import android.util.Pair;
import com.umeng.commonsdk.proguard.UMCommonContent;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p127dc.C1547p;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.Request;
import tencent.p444nh.LSJUtil;
import tencent.p456nt.RealInterceptorChain;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;

/* renamed from: tencent.hh.f */
/* loaded from: classes.dex */
public final class LSJInterceptor implements Interceptor {
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        C5964j.m2153e(aVar, "chain");
        RealInterceptorChain fVar = (RealInterceptorChain) aVar;
        Request d0Var = fVar.f15039e;
        Objects.requireNonNull(d0Var);
        Request.C2780a aVar2 = new Request.C2780a(d0Var);
        aVar2.f12106c.m7594e("User-Agent");
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/json");
        hashMap.put("Accept", "application/json");
        hashMap.put("accept-language", "zh-CN,zh;q=0.8");
        hashMap.put("deviceId", C1547p.f7675b);
        Pair<String, String> p = LSJUtil.m6744p();
        hashMap.put(UMCommonContent.f4355ar, (String) p.first);
        hashMap.put(UMCommonContent.f4353ap, (String) p.second);
        if (!TextUtils.isEmpty(C1547p.f7676c)) {
            hashMap.put("Authorization", C1547p.f7676c);
        }
        hashMap.put("User-Agent", C1547p.m9082a());
        C5964j.m2154d(hashMap, "headers");
        for (Map.Entry entry : hashMap.entrySet()) {
            Object key = entry.getKey();
            C5964j.m2154d(key, "header.key");
            String lowerCase = ((String) key).toLowerCase();
            C5964j.m2154d(lowerCase, "this as java.lang.String).toLowerCase()");
            aVar2.f12106c.m7598a(lowerCase, (String) entry.getValue());
        }
        C2793i0 b = fVar.m6687b(aVar2.m7662a(), fVar.f15036b, fVar.f15037c);
        if (b.f12173c == 301) {
            Objects.requireNonNull(SPRepo.m1193e());
            SharedPreferencesUtil dVar = SPRepo.f25592c;
            dVar.f6190b.putString("sp_lsj_token", "");
            dVar.f6190b.apply();
            Objects.requireNonNull(SPRepo.m1193e());
            SharedPreferencesUtil dVar2 = SPRepo.f25592c;
            dVar2.f6190b.putString("sp_lsj_device_id", "");
            dVar2.f6190b.apply();
        }
        C5964j.m2154d(b, "response");
        return b;
    }
}
