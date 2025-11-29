package com.amap.api.p215b.p216a;

import com.amap.api.p215b.p216a.C2366r;
import com.amap.api.p215b.p219d.ServiceSettings;

/* compiled from: ConfigableConst.java */
/* renamed from: com.amap.api.b.a.cn */
/* loaded from: classes.dex */
public class C2324cn {

    /* renamed from: a */
    public static final String[] f11235a = {"com.amap.api.services", "com.amap.api.search.admic"};

    /* renamed from: a */
    public static String m13323a() {
        return ServiceSettings.m13005c().m13003e() == 1 ? "http://restapi.amap.com/v3" : "https://restapi.amap.com/v3";
    }

    /* renamed from: a */
    public static C2366r m13322a(boolean z) {
        try {
            return new C2366r.C2368a("sea", "6.5.0", "AMAP SDK Android Search 6.5.0").m13101a(f11235a).m13102a(z).m13103a("6.5.0").m13105a();
        } catch (C2343i e) {
            C2325co.m13318a(e, "ConfigableConst", "getSDKInfo");
            return null;
        }
    }
}
