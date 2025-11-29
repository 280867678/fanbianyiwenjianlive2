package com.efs.sdk.base.core.config;

import android.text.TextUtils;
import com.efs.sdk.base.core.p298a.C4049a;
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
public final class C4080a {

    /* renamed from: a */
    private Map<String, Object> f15214a = new ConcurrentHashMap();

    /* renamed from: a */
    public final List<AbsSection> m12643a(String str) {
        ArrayList arrayList = new ArrayList();
        KVSection kVSection = new KVSection("global_head");
        KVSection put = kVSection.put("type", str).put("appid", this.f15214a.get("appid")).put("wid", this.f15214a.get("wid")).put("pid", this.f15214a.get("pid")).put("pkg", this.f15214a.get("pkg")).put("ver", this.f15214a.get("ver")).put("vcode", this.f15214a.get("vcode")).put("ps", this.f15214a.get("ps")).put("stime", this.f15214a.get("stime"));
        C4049a.m12693a();
        KVSection put2 = put.put("ctime", Long.valueOf(C4049a.m12689b() / 1000));
        C4049a.m12693a();
        put2.put("w_tm", Long.valueOf(C4049a.m12689b() / 1000)).put("sdk_ver", this.f15214a.get("sdk_ver"));
        String valueOf = String.valueOf(m12641b("uid", ""));
        if (!TextUtils.isEmpty(valueOf)) {
            kVSection.put("uid", valueOf);
        }
        arrayList.add(kVSection);
        KVSection kVSection2 = new KVSection("device_info");
        kVSection2.put("lang", this.f15214a.get("lang")).put("brand", this.f15214a.get("brand")).put("model", this.f15214a.get("model")).put("build_model", this.f15214a.get("build_model")).put("rom", this.f15214a.get("rom")).put("sdk", this.f15214a.get("sdk")).put("dsp_h", this.f15214a.get("dsp_h")).put("dsp_w", this.f15214a.get("dsp_w")).put("tzone", this.f15214a.get("tzone")).put("net", this.f15214a.get("net")).put("fr", this.f15214a.get("fr"));
        try {
            if (this.f15214a.containsKey(UMCrash.KEY_HEADER_ACCESS)) {
                kVSection2.put(UMCrash.KEY_HEADER_ACCESS, this.f15214a.get(UMCrash.KEY_HEADER_ACCESS));
            }
            if (this.f15214a.containsKey(UMCrash.KEY_HEADER_ACCESS_SUBTYPE)) {
                kVSection2.put(UMCrash.KEY_HEADER_ACCESS_SUBTYPE, this.f15214a.get(UMCrash.KEY_HEADER_ACCESS_SUBTYPE));
            }
            if (this.f15214a.containsKey(UMCrash.KEY_HEADER_NETWORK_TYPE)) {
                kVSection2.put(UMCrash.KEY_HEADER_NETWORK_TYPE, this.f15214a.get(UMCrash.KEY_HEADER_NETWORK_TYPE));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        arrayList.add(kVSection2);
        return arrayList;
    }

    /* renamed from: a */
    public final Map<String, Object> m12644a() {
        HashMap hashMap = new HashMap(this.f15214a);
        C4049a.m12693a();
        hashMap.put("ctime", Long.valueOf(C4049a.m12689b() / 1000));
        C4049a.m12693a();
        hashMap.put("w_tm", Long.valueOf(C4049a.m12689b() / 1000));
        return hashMap;
    }

    /* renamed from: a */
    public final void m12642a(String str, Object obj) {
        this.f15214a.put(str, obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final Object m12641b(String str, Object obj) {
        Object obj2 = this.f15214a.get(str);
        return (obj2 != null || this.f15214a.containsKey(str)) ? obj2 : obj;
    }
}
