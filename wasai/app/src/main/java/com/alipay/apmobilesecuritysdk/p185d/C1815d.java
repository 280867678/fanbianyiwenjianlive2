package com.alipay.apmobilesecuritysdk.p185d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p184c.C1810b;
import com.alipay.p188b.p189a.p190a.p193b.C1837b;
import com.alipay.p188b.p189a.p190a.p193b.C1839d;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.d.d */
/* loaded from: classes.dex */
public final class C1815d {
    /* renamed from: a */
    public static synchronized Map<String, String> m16711a() {
        HashMap hashMap;
        synchronized (C1815d.class) {
            hashMap = new HashMap();
            try {
                new C1810b();
                hashMap.put("AE16", "");
            } catch (Throwable unused) {
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public static synchronized Map<String, String> m16710a(Context context) {
        HashMap hashMap;
        synchronized (C1815d.class) {
            C1839d.m16548a();
            C1837b.m16596a();
            hashMap = new HashMap();
            hashMap.put("AE1", C1839d.m16545b());
            StringBuilder sb = new StringBuilder();
            sb.append(C1839d.m16544c() ? "1" : "0");
            hashMap.put("AE2", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C1839d.m16547a(context) ? "1" : "0");
            hashMap.put("AE3", sb2.toString());
            hashMap.put("AE4", C1839d.m16543d());
            hashMap.put("AE5", C1839d.m16542e());
            hashMap.put("AE6", C1839d.m16541f());
            hashMap.put("AE7", C1839d.m16540g());
            hashMap.put("AE8", C1839d.m16539h());
            hashMap.put("AE9", C1839d.m16538i());
            hashMap.put("AE10", C1839d.m16537j());
            hashMap.put("AE11", C1839d.m16536k());
            hashMap.put("AE12", C1839d.m16535l());
            hashMap.put("AE13", C1839d.m16534m());
            hashMap.put("AE14", C1839d.m16533n());
            hashMap.put("AE15", C1839d.m16532o());
            hashMap.put("AE21", C1837b.m16580h());
        }
        return hashMap;
    }
}
