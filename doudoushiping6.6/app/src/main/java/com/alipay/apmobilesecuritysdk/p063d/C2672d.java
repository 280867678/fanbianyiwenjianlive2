package com.alipay.apmobilesecuritysdk.p063d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p062c.C2667b;
import com.alipay.p066b.p067a.p068a.p071b.C2694b;
import com.alipay.p066b.p067a.p068a.p071b.C2696d;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.d.d */
/* loaded from: classes2.dex */
public final class C2672d {
    /* renamed from: a */
    public static synchronized Map<String, String> m67086a() {
        HashMap hashMap;
        synchronized (C2672d.class) {
            hashMap = new HashMap();
            try {
                new C2667b();
                hashMap.put("AE16", "");
            } catch (Throwable unused) {
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public static synchronized Map<String, String> m67085a(Context context) {
        HashMap hashMap;
        synchronized (C2672d.class) {
            C2696d.m66937a();
            C2694b.m66982a();
            hashMap = new HashMap();
            hashMap.put("AE1", C2696d.m66934b());
            StringBuilder sb = new StringBuilder();
            sb.append(C2696d.m66933c() ? "1" : "0");
            hashMap.put("AE2", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C2696d.m66936a(context) ? "1" : "0");
            hashMap.put("AE3", sb2.toString());
            hashMap.put("AE4", C2696d.m66932d());
            hashMap.put("AE5", C2696d.m66931e());
            hashMap.put("AE6", C2696d.m66930f());
            hashMap.put("AE7", C2696d.m66929g());
            hashMap.put("AE8", C2696d.m66928h());
            hashMap.put("AE9", C2696d.m66927i());
            hashMap.put("AE10", C2696d.m66926j());
            hashMap.put("AE11", C2696d.m66925k());
            hashMap.put("AE12", C2696d.m66924l());
            hashMap.put("AE13", C2696d.m66923m());
            hashMap.put("AE14", C2696d.m66922n());
            hashMap.put("AE15", C2696d.m66921o());
            hashMap.put("AE21", C2694b.m66969g());
        }
        return hashMap;
    }
}
