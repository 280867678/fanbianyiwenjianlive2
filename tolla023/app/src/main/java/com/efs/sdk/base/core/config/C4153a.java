package com.efs.sdk.base.core.config;

import android.text.TextUtils;
import com.efs.sdk.base.core.p303a.C4122a;
import com.efs.sdk.base.protocol.file.section.AbsSection;
import com.efs.sdk.base.protocol.file.section.KVSection;
import com.umeng.umcrash.UMCrash;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.efs.sdk.base.core.config.a */
/* loaded from: classes.dex */
public final class C4153a {

    /* renamed from: a */
    private Map<String, Object> f15387a = new ConcurrentHashMap();

    /* renamed from: a */
    public final List<AbsSection> m13554a(String str) {
        ArrayList arrayList = new ArrayList();
        KVSection kVSection = new KVSection("global_head");
        KVSection put = kVSection.put("type", str).put("appid", this.f15387a.get("appid")).put("wid", this.f15387a.get("wid")).put("pid", this.f15387a.get("pid")).put("pkg", this.f15387a.get("pkg")).put("ver", this.f15387a.get("ver")).put("vcode", this.f15387a.get("vcode")).put("ps", this.f15387a.get("ps")).put("stime", this.f15387a.get("stime"));
        C4122a.m13604a();
        KVSection put2 = put.put("ctime", Long.valueOf(C4122a.m13600b() / 1000));
        C4122a.m13604a();
        put2.put("w_tm", Long.valueOf(C4122a.m13600b() / 1000)).put("sdk_ver", this.f15387a.get("sdk_ver"));
        String valueOf = String.valueOf(m13552b("uid", ""));
        if (!TextUtils.isEmpty(valueOf)) {
            kVSection.put("uid", valueOf);
        }
        arrayList.add(kVSection);
        KVSection kVSection2 = new KVSection("device_info");
        kVSection2.put("lang", this.f15387a.get("lang")).put("brand", this.f15387a.get("brand")).put("model", this.f15387a.get("model")).put("build_model", this.f15387a.get("build_model")).put("rom", this.f15387a.get("rom")).put("sdk", this.f15387a.get("sdk")).put("dsp_h", this.f15387a.get("dsp_h")).put("dsp_w", this.f15387a.get("dsp_w")).put("tzone", this.f15387a.get("tzone")).put("net", this.f15387a.get("net")).put("fr", this.f15387a.get("fr"));
        try {
            if (this.f15387a.containsKey(UMCrash.KEY_HEADER_ACCESS)) {
                kVSection2.put(UMCrash.KEY_HEADER_ACCESS, this.f15387a.get(UMCrash.KEY_HEADER_ACCESS));
            }
            if (this.f15387a.containsKey(UMCrash.KEY_HEADER_ACCESS_SUBTYPE)) {
                kVSection2.put(UMCrash.KEY_HEADER_ACCESS_SUBTYPE, this.f15387a.get(UMCrash.KEY_HEADER_ACCESS_SUBTYPE));
            }
            if (this.f15387a.containsKey(UMCrash.KEY_HEADER_NETWORK_TYPE)) {
                kVSection2.put(UMCrash.KEY_HEADER_NETWORK_TYPE, this.f15387a.get(UMCrash.KEY_HEADER_NETWORK_TYPE));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        arrayList.add(kVSection2);
        return arrayList;
    }

    /* renamed from: a */
    public final Map<String, Object> m13555a() {
        HashMap hashMap = new HashMap(this.f15387a);
        C4122a.m13604a();
        hashMap.put("ctime", Long.valueOf(C4122a.m13600b() / 1000));
        C4122a.m13604a();
        hashMap.put("w_tm", Long.valueOf(C4122a.m13600b() / 1000));
        return hashMap;
    }

    /* renamed from: a */
    public final void m13553a(String str, Object obj) {
        this.f15387a.put(str, obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final Object m13552b(String str, Object obj) {
        Object obj2 = this.f15387a.get(str);
        return (obj2 != null || this.f15387a.containsKey(str)) ? obj2 : obj;
    }
}
