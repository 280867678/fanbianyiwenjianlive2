package com.alipay.apmobilesecuritysdk.p185d;

import android.content.Context;
import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import com.alipay.p188b.p189a.p190a.p193b.C1836a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.d.a */
/* loaded from: classes.dex */
public final class C1812a {
    /* renamed from: a */
    public static synchronized Map<String, String> m16714a(Context context, Map<String, String> map) {
        HashMap hashMap;
        synchronized (C1812a.class) {
            String a = C1831a.m16618a(map, "appchannel", "");
            hashMap = new HashMap();
            hashMap.put("AA1", context.getPackageName());
            C1836a.m16599a();
            hashMap.put("AA2", C1836a.m16598a(context));
            hashMap.put("AA3", "APPSecuritySDK-ALIPAY");
            hashMap.put("AA4", "3.2.2-20180331");
            hashMap.put("AA6", a);
        }
        return hashMap;
    }
}
