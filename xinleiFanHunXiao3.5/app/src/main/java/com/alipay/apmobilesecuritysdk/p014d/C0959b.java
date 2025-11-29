package com.alipay.apmobilesecuritysdk.p014d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p015e.C0970h;
import com.alipay.sdk.cons.C1002b;
import com.alipay.security.mobile.module.p017a.C1081a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.d.b */
/* loaded from: classes.dex */
public final class C0959b {
    /* renamed from: a */
    public static synchronized Map<String, String> m2394a(Context context, Map<String, String> map) {
        HashMap hashMap;
        synchronized (C0959b.class) {
            hashMap = new HashMap();
            String a = C1081a.m1888a(map, "tid", "");
            String a2 = C1081a.m1888a(map, C1002b.f438g, "");
            String a3 = C1081a.m1888a(map, "userId", "");
            String a4 = C1081a.m1888a(map, "appName", "");
            String a5 = C1081a.m1888a(map, "appKeyClient", "");
            String a6 = C1081a.m1888a(map, "tmxSessionId", "");
            String f = C0970h.m2343f(context);
            String a7 = C1081a.m1888a(map, "sessionId", "");
            hashMap.put("AC1", a);
            hashMap.put("AC2", a2);
            hashMap.put("AC3", "");
            hashMap.put("AC4", f);
            hashMap.put("AC5", a3);
            hashMap.put("AC6", a6);
            hashMap.put("AC7", "");
            hashMap.put("AC8", a4);
            hashMap.put("AC9", a5);
            if (C1081a.m1887b(a7)) {
                hashMap.put("AC10", a7);
            }
        }
        return hashMap;
    }
}
