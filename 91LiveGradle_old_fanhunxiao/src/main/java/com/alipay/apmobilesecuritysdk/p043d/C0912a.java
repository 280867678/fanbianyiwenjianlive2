package com.alipay.apmobilesecuritysdk.p043d;

import android.content.Context;
import com.alipay.security.mobile.module.p046a.C1027a;
import com.alipay.security.mobile.module.p048b.C1032a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.d.a */
public final class C0912a {
    /* renamed from: a */
    public static synchronized Map<String, String> m957a(Context context, Map<String, String> map) {
        HashMap hashMap;
        synchronized (C0912a.class) {
            String a = C1027a.m1465a(map, "appchannel", "");
            hashMap = new HashMap();
            hashMap.put("AA1", context.getPackageName());
            C1032a.m1484a();
            hashMap.put("AA2", C1032a.m1485a(context));
            hashMap.put("AA3", "APPSecuritySDK-ALIPAYSDK");
            hashMap.put("AA4", "3.4.0.201910161639");
            hashMap.put("AA6", a);
        }
        return hashMap;
    }
}
