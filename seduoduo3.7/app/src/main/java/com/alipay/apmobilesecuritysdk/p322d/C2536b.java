package com.alipay.apmobilesecuritysdk.p322d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p323e.C2547h;
import com.alipay.security.mobile.module.p325a.C2654a;
import com.lody.virtual.client.stub.ChooseTypeAndAccountActivity;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.d.b */
/* loaded from: classes.dex */
public final class C2536b {
    /* renamed from: a */
    public static synchronized Map<String, String> m35805a(Context context, Map<String, String> map) {
        HashMap hashMap;
        synchronized (C2536b.class) {
            hashMap = new HashMap();
            String a = C2654a.m35318a(map, "tid", "");
            String a2 = C2654a.m35318a(map, "utdid", "");
            String a3 = C2654a.m35318a(map, ChooseTypeAndAccountActivity.KEY_USER_ID, "");
            String a4 = C2654a.m35318a(map, "appName", "");
            String a5 = C2654a.m35318a(map, "appKeyClient", "");
            String a6 = C2654a.m35318a(map, "tmxSessionId", "");
            String f = C2547h.m35754f(context);
            String a7 = C2654a.m35318a(map, "sessionId", "");
            hashMap.put("AC1", a);
            hashMap.put("AC2", a2);
            hashMap.put("AC3", "");
            hashMap.put("AC4", f);
            hashMap.put("AC5", a3);
            hashMap.put("AC6", a6);
            hashMap.put("AC7", "");
            hashMap.put("AC8", a4);
            hashMap.put("AC9", a5);
            if (C2654a.m35317b(a7)) {
                hashMap.put("AC10", a7);
            }
        }
        return hashMap;
    }
}
