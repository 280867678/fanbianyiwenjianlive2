package com.alipay.apmobilesecuritysdk.p098d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p099e.C1596h;
import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import com.alipay.sdk.p113a.C1635b;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.d.b */
/* loaded from: classes.dex */
public final class C1585b {
    /* renamed from: a */
    public static synchronized Map<String, String> m33042a(Context context, Map<String, String> map) {
        HashMap hashMap;
        synchronized (C1585b.class) {
            hashMap = new HashMap();
            String a = C1603a.m32955a(map, "tid", "");
            String a2 = C1603a.m32955a(map, C1635b.f11124g, "");
            String a3 = C1603a.m32955a(map, "userId", "");
            String a4 = C1603a.m32955a(map, "appName", "");
            String a5 = C1603a.m32955a(map, "appKeyClient", "");
            String a6 = C1603a.m32955a(map, "tmxSessionId", "");
            String f = C1596h.m32991f(context);
            String a7 = C1603a.m32955a(map, "sessionId", "");
            hashMap.put("AC1", a);
            hashMap.put("AC2", a2);
            hashMap.put("AC3", "");
            hashMap.put("AC4", f);
            hashMap.put("AC5", a3);
            hashMap.put("AC6", a6);
            hashMap.put("AC7", "");
            hashMap.put("AC8", a4);
            hashMap.put("AC9", a5);
            if (C1603a.m32954b(a7)) {
                hashMap.put("AC10", a7);
            }
        }
        return hashMap;
    }
}
