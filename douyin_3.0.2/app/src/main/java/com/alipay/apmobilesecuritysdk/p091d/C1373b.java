package com.alipay.apmobilesecuritysdk.p091d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p092e.C1384h;
import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import com.alipay.sdk.p106a.C1423b;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.d.b */
/* loaded from: classes.dex */
public final class C1373b {
    /* renamed from: a */
    public static synchronized Map<String, String> m29198a(Context context, Map<String, String> map) {
        HashMap hashMap;
        synchronized (C1373b.class) {
            hashMap = new HashMap();
            String a = C1391a.m29111a(map, "tid", "");
            String a2 = C1391a.m29111a(map, C1423b.f9594g, "");
            String a3 = C1391a.m29111a(map, "userId", "");
            String a4 = C1391a.m29111a(map, "appName", "");
            String a5 = C1391a.m29111a(map, "appKeyClient", "");
            String a6 = C1391a.m29111a(map, "tmxSessionId", "");
            String f = C1384h.m29147f(context);
            String a7 = C1391a.m29111a(map, "sessionId", "");
            hashMap.put("AC1", a);
            hashMap.put("AC2", a2);
            hashMap.put("AC3", "");
            hashMap.put("AC4", f);
            hashMap.put("AC5", a3);
            hashMap.put("AC6", a6);
            hashMap.put("AC7", "");
            hashMap.put("AC8", a4);
            hashMap.put("AC9", a5);
            if (C1391a.m29110b(a7)) {
                hashMap.put("AC10", a7);
            }
        }
        return hashMap;
    }
}
