package com.efs.sdk.base.core.config;

import android.text.TextUtils;
import com.efs.sdk.base.protocol.file.section.AbsSection;
import com.efs.sdk.base.protocol.file.section.KVSection;
import com.qq.e.comm.pi.ACTD;
import com.umeng.umcrash.UMCrash;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a */
    private Map<String, Object> f1190a = new ConcurrentHashMap();

    public final void a(String str, Object obj) {
        if (obj != null) {
            this.f1190a.put(str, obj);
        }
    }

    public final Object b(String str, Object obj) {
        Object obj2 = this.f1190a.get(str);
        return (obj2 != null || this.f1190a.containsKey(str)) ? obj2 : obj;
    }

    public final Map<String, Object> a() {
        HashMap hashMap = new HashMap(this.f1190a);
        com.efs.sdk.base.core.a.a.a();
        hashMap.put("ctime", Long.valueOf(com.efs.sdk.base.core.a.a.b() / 1000));
        com.efs.sdk.base.core.a.a.a();
        hashMap.put("w_tm", Long.valueOf(com.efs.sdk.base.core.a.a.b() / 1000));
        return hashMap;
    }

    public final List<AbsSection> a(String str) {
        ArrayList arrayList = new ArrayList();
        KVSection kVSection = new KVSection("global_head");
        KVSection put = kVSection.put("type", str).put(ACTD.APPID_KEY, this.f1190a.get(ACTD.APPID_KEY)).put("wid", this.f1190a.get("wid")).put("pid", this.f1190a.get("pid")).put("pkg", this.f1190a.get("pkg")).put("ver", this.f1190a.get("ver")).put("vcode", this.f1190a.get("vcode")).put("ps", this.f1190a.get("ps")).put("stime", this.f1190a.get("stime"));
        com.efs.sdk.base.core.a.a.a();
        KVSection put2 = put.put("ctime", Long.valueOf(com.efs.sdk.base.core.a.a.b() / 1000));
        com.efs.sdk.base.core.a.a.a();
        put2.put("w_tm", Long.valueOf(com.efs.sdk.base.core.a.a.b() / 1000)).put("sdk_ver", this.f1190a.get("sdk_ver"));
        String valueOf = String.valueOf(b("uid", ""));
        if (!TextUtils.isEmpty(valueOf)) {
            kVSection.put("uid", valueOf);
        }
        arrayList.add(kVSection);
        KVSection kVSection2 = new KVSection("device_info");
        kVSection2.put("lang", this.f1190a.get("lang")).put("brand", this.f1190a.get("brand")).put("model", this.f1190a.get("model")).put("build_model", this.f1190a.get("build_model")).put("rom", this.f1190a.get("rom")).put("sdk", this.f1190a.get("sdk")).put("dsp_h", this.f1190a.get("dsp_h")).put("dsp_w", this.f1190a.get("dsp_w")).put("tzone", this.f1190a.get("tzone")).put("net", this.f1190a.get("net")).put("fr", this.f1190a.get("fr"));
        try {
            if (this.f1190a.containsKey(UMCrash.KEY_HEADER_ACCESS)) {
                kVSection2.put(UMCrash.KEY_HEADER_ACCESS, this.f1190a.get(UMCrash.KEY_HEADER_ACCESS));
            }
            if (this.f1190a.containsKey(UMCrash.KEY_HEADER_ACCESS_SUBTYPE)) {
                kVSection2.put(UMCrash.KEY_HEADER_ACCESS_SUBTYPE, this.f1190a.get(UMCrash.KEY_HEADER_ACCESS_SUBTYPE));
            }
            if (this.f1190a.containsKey(UMCrash.KEY_HEADER_NETWORK_TYPE)) {
                kVSection2.put(UMCrash.KEY_HEADER_NETWORK_TYPE, this.f1190a.get(UMCrash.KEY_HEADER_NETWORK_TYPE));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        arrayList.add(kVSection2);
        return arrayList;
    }
}
