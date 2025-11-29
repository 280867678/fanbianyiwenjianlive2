package com.alipay.apmobilesecuritysdk.p014d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p013c.C0956b;
import com.alipay.security.mobile.module.p019b.C1087b;
import com.alipay.security.mobile.module.p019b.C1089d;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.d.d */
/* loaded from: classes.dex */
public final class C0961d {
    /* renamed from: a */
    public static synchronized Map<String, String> m2392a() {
        HashMap hashMap;
        synchronized (C0961d.class) {
            hashMap = new HashMap();
            try {
                new C0956b();
                hashMap.put("AE16", "");
            } catch (Throwable unused) {
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public static synchronized Map<String, String> m2391a(Context context) {
        HashMap hashMap;
        synchronized (C0961d.class) {
            C1089d.m1824a();
            C1087b.m1869a();
            hashMap = new HashMap();
            hashMap.put("AE1", C1089d.m1821b());
            StringBuilder sb = new StringBuilder();
            sb.append(C1089d.m1820c() ? "1" : "0");
            hashMap.put("AE2", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C1089d.m1823a(context) ? "1" : "0");
            hashMap.put("AE3", sb2.toString());
            hashMap.put("AE4", C1089d.m1819d());
            hashMap.put("AE5", C1089d.m1818e());
            hashMap.put("AE6", C1089d.m1817f());
            hashMap.put("AE7", C1089d.m1816g());
            hashMap.put("AE8", C1089d.m1815h());
            hashMap.put("AE9", C1089d.m1814i());
            hashMap.put("AE10", C1089d.m1813j());
            hashMap.put("AE11", C1089d.m1812k());
            hashMap.put("AE12", C1089d.m1811l());
            hashMap.put("AE13", C1089d.m1810m());
            hashMap.put("AE14", C1089d.m1809n());
            hashMap.put("AE15", C1089d.m1808o());
            hashMap.put("AE21", C1087b.m1856g());
        }
        return hashMap;
    }
}
