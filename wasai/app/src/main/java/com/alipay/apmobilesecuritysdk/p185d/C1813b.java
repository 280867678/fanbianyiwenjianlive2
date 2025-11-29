package com.alipay.apmobilesecuritysdk.p185d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p186e.C1824h;
import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.d.b */
/* loaded from: classes.dex */
public final class C1813b {
    /* renamed from: a */
    public static synchronized Map<String, String> m16713a(Context context, Map<String, String> map) {
        HashMap hashMap;
        synchronized (C1813b.class) {
            hashMap = new HashMap();
            String a = C1831a.m16618a(map, "tid", "");
            String a2 = C1831a.m16618a(map, "utdid", "");
            String a3 = C1831a.m16618a(map, "userId", "");
            String a4 = C1831a.m16618a(map, "appName", "");
            String a5 = C1831a.m16618a(map, "appKeyClient", "");
            String a6 = C1831a.m16618a(map, "tmxSessionId", "");
            String f = C1824h.m16654f(context);
            String a7 = C1831a.m16618a(map, "sessionId", "");
            hashMap.put("AC1", a);
            hashMap.put("AC2", a2);
            hashMap.put("AC3", "");
            hashMap.put("AC4", f);
            hashMap.put("AC5", a3);
            hashMap.put("AC6", a6);
            hashMap.put("AC7", "");
            hashMap.put("AC8", a4);
            hashMap.put("AC9", a5);
            if (C1831a.m16617b(a7)) {
                hashMap.put("AC10", a7);
            }
        }
        return hashMap;
    }
}
