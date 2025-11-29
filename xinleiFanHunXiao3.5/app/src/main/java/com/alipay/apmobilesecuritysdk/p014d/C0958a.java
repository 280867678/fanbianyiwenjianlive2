package com.alipay.apmobilesecuritysdk.p014d;

import android.content.Context;
import com.alipay.security.mobile.module.p017a.C1081a;
import com.alipay.security.mobile.module.p019b.C1086a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.d.a */
/* loaded from: classes.dex */
public final class C0958a {
    /* renamed from: a */
    public static synchronized Map<String, String> m2395a(Context context, Map<String, String> map) {
        HashMap hashMap;
        synchronized (C0958a.class) {
            String a = C1081a.m1888a(map, "appchannel", "");
            hashMap = new HashMap();
            hashMap.put("AA1", context.getPackageName());
            C1086a.m1871a();
            hashMap.put("AA2", C1086a.m1870a(context));
            hashMap.put("AA3", "APPSecuritySDK-ALIPAYSDK");
            hashMap.put("AA4", "3.4.0.201910161639");
            hashMap.put("AA6", a);
        }
        return hashMap;
    }
}
