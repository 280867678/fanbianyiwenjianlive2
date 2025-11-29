package com.alipay.apmobilesecuritysdk.d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.e.h;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class b {
    public static synchronized Map<String, String> a(Context context, Map<String, String> map) {
        HashMap hashMap;
        synchronized (b.class) {
            hashMap = new HashMap();
            String a2 = c.a.c.a.a.a.b.a(map, "tid", "");
            String a3 = c.a.c.a.a.a.b.a(map, c.a.b.c.b.g, "");
            String a4 = c.a.c.a.a.a.b.a(map, "userId", "");
            String a5 = c.a.c.a.a.a.b.a(map, "appName", "");
            String a6 = c.a.c.a.a.a.b.a(map, "appKeyClient", "");
            String a7 = c.a.c.a.a.a.b.a(map, "tmxSessionId", "");
            String f = h.f(context);
            String a8 = c.a.c.a.a.a.b.a(map, "sessionId", "");
            hashMap.put("AC1", a2);
            hashMap.put("AC2", a3);
            hashMap.put("AC3", "");
            hashMap.put("AC4", f);
            hashMap.put("AC5", a4);
            hashMap.put("AC6", a7);
            hashMap.put("AC7", "");
            hashMap.put("AC8", a5);
            hashMap.put("AC9", a6);
            if (c.a.c.a.a.a.b.b(a8)) {
                hashMap.put("AC10", a8);
            }
        }
        return hashMap;
    }
}
