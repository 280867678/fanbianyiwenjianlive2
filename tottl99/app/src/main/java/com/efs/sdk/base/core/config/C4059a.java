package com.efs.sdk.base.core.config;

import android.text.TextUtils;
import com.efs.sdk.base.core.p299a.C4028a;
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
public final class C4059a {

    /* renamed from: a */
    private Map<String, Object> f15203a = new ConcurrentHashMap();

    /* renamed from: a */
    public final List<AbsSection> mo14460a(String str) {
        ArrayList arrayList = new ArrayList();
        KVSection kVSection = new KVSection("global_head");
        KVSection put = kVSection.put("type", str).put("appid", this.f15203a.get("appid")).put("wid", this.f15203a.get("wid")).put("pid", this.f15203a.get("pid")).put("pkg", this.f15203a.get("pkg")).put("ver", this.f15203a.get("ver")).put("vcode", this.f15203a.get("vcode")).put("ps", this.f15203a.get("ps")).put("stime", this.f15203a.get("stime"));
        C4028a.m17721a();
        KVSection put2 = put.put("ctime", Long.valueOf(C4028a.m17724b() / 1000));
        C4028a.m17721a();
        put2.put("w_tm", Long.valueOf(C4028a.m17724b() / 1000)).put("sdk_ver", this.f15203a.get("sdk_ver"));
        String valueOf = String.valueOf(mo14463b("uid", ""));
        if (!TextUtils.isEmpty(valueOf)) {
            kVSection.put("uid", valueOf);
        }
        arrayList.add(kVSection);
        KVSection kVSection2 = new KVSection("device_info");
        kVSection2.put("lang", this.f15203a.get("lang")).put("brand", this.f15203a.get("brand")).put("model", this.f15203a.get("model")).put("build_model", this.f15203a.get("build_model")).put("rom", this.f15203a.get("rom")).put("sdk", this.f15203a.get("sdk")).put("dsp_h", this.f15203a.get("dsp_h")).put("dsp_w", this.f15203a.get("dsp_w")).put("tzone", this.f15203a.get("tzone")).put("net", this.f15203a.get("net")).put("fr", this.f15203a.get("fr"));
        try {
            if (this.f15203a.containsKey(UMCrash.KEY_HEADER_ACCESS)) {
                kVSection2.put(UMCrash.KEY_HEADER_ACCESS, this.f15203a.get(UMCrash.KEY_HEADER_ACCESS));
            }
            if (this.f15203a.containsKey(UMCrash.KEY_HEADER_ACCESS_SUBTYPE)) {
                kVSection2.put(UMCrash.KEY_HEADER_ACCESS_SUBTYPE, this.f15203a.get(UMCrash.KEY_HEADER_ACCESS_SUBTYPE));
            }
            if (this.f15203a.containsKey(UMCrash.KEY_HEADER_NETWORK_TYPE)) {
                kVSection2.put(UMCrash.KEY_HEADER_NETWORK_TYPE, this.f15203a.get(UMCrash.KEY_HEADER_NETWORK_TYPE));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        arrayList.add(kVSection2);
        return arrayList;
    }

    /* renamed from: a */
    public final Map<String, Object> mo14461a() {
        HashMap hashMap = new HashMap(this.f15203a);
        C4028a.m17721a();
        hashMap.put("ctime", Long.valueOf(C4028a.m17724b() / 1000));
        C4028a.m17721a();
        hashMap.put("w_tm", Long.valueOf(C4028a.m17724b() / 1000));
        return hashMap;
    }

    /* renamed from: a */
    public final void mo14462a(String str, Object obj) {
        this.f15203a.put(str, obj);
    }

    /* renamed from: b */
    public final Object mo14463b(String str, Object obj) {
        Object obj2 = this.f15203a.get(str);
        return (obj2 != null || this.f15203a.containsKey(str)) ? obj2 : obj;
    }
}
