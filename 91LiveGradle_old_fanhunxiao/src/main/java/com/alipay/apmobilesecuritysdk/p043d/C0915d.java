package com.alipay.apmobilesecuritysdk.p043d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p042c.C0910b;
import com.alipay.security.mobile.module.p048b.C1033b;
import com.alipay.security.mobile.module.p048b.C1035d;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.d.d */
public final class C0915d {
    /* renamed from: a */
    public static synchronized Map<String, String> m960a() {
        HashMap hashMap;
        synchronized (C0915d.class) {
            hashMap = new HashMap();
            try {
                new C0910b();
                hashMap.put("AE16", "");
            } catch (Throwable unused) {
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public static synchronized Map<String, String> m961a(Context context) {
        HashMap hashMap;
        synchronized (C0915d.class) {
            C1035d.m1531a();
            C1033b.m1486a();
            hashMap = new HashMap();
            hashMap.put("AE1", C1035d.m1534b());
            StringBuilder sb = new StringBuilder();
            sb.append(C1035d.m1535c() ? "1" : "0");
            hashMap.put("AE2", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C1035d.m1533a(context) ? "1" : "0");
            hashMap.put("AE3", sb2.toString());
            hashMap.put("AE4", C1035d.m1536d());
            hashMap.put("AE5", C1035d.m1537e());
            hashMap.put("AE6", C1035d.m1538f());
            hashMap.put("AE7", C1035d.m1539g());
            hashMap.put("AE8", C1035d.m1540h());
            hashMap.put("AE9", C1035d.m1541i());
            hashMap.put("AE10", C1035d.m1542j());
            hashMap.put("AE11", C1035d.m1543k());
            hashMap.put("AE12", C1035d.m1544l());
            hashMap.put("AE13", C1035d.m1545m());
            hashMap.put("AE14", C1035d.m1546n());
            hashMap.put("AE15", C1035d.m1547o());
            hashMap.put("AE21", C1033b.m1498g());
        }
        return hashMap;
    }
}
