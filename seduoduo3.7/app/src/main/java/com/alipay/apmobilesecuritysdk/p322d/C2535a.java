package com.alipay.apmobilesecuritysdk.p322d;

import android.content.Context;
import com.alipay.security.mobile.module.p325a.C2654a;
import com.alipay.security.mobile.module.p327b.C2659a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.d.a */
/* loaded from: classes.dex */
public final class C2535a {
    /* renamed from: a */
    public static synchronized Map<String, String> m35806a(Context context, Map<String, String> map) {
        HashMap hashMap;
        synchronized (C2535a.class) {
            String a = C2654a.m35318a(map, "appchannel", "");
            hashMap = new HashMap();
            hashMap.put("AA1", context.getPackageName());
            C2659a.m35301a();
            hashMap.put("AA2", C2659a.m35300a(context));
            hashMap.put("AA3", "APPSecuritySDK-ALIPAYSDK");
            hashMap.put("AA4", "3.4.0.201910161639");
            hashMap.put("AA6", a);
        }
        return hashMap;
    }
}
