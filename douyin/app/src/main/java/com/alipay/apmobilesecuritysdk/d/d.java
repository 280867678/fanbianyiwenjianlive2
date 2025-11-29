package com.alipay.apmobilesecuritysdk.d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.c.b;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class d {
    public static synchronized Map<String, String> a() {
        HashMap hashMap;
        synchronized (d.class) {
            hashMap = new HashMap();
            try {
                new b();
                hashMap.put("AE16", "");
            } catch (Throwable unused) {
            }
        }
        return hashMap;
    }

    public static synchronized Map<String, String> a(Context context) {
        HashMap hashMap;
        synchronized (d.class) {
            c.a.c.a.a.b.d.a();
            c.a.c.a.a.b.b.b();
            hashMap = new HashMap();
            hashMap.put("AE1", c.a.c.a.a.b.d.b());
            StringBuilder sb = new StringBuilder();
            sb.append(c.a.c.a.a.b.d.c() ? "1" : "0");
            hashMap.put("AE2", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(c.a.c.a.a.b.d.a(context) ? "1" : "0");
            hashMap.put("AE3", sb2.toString());
            hashMap.put("AE4", c.a.c.a.a.b.d.d());
            hashMap.put("AE5", c.a.c.a.a.b.d.e());
            hashMap.put("AE6", c.a.c.a.a.b.d.f());
            hashMap.put("AE7", c.a.c.a.a.b.d.g());
            hashMap.put("AE8", c.a.c.a.a.b.d.h());
            hashMap.put("AE9", c.a.c.a.a.b.d.i());
            hashMap.put("AE10", c.a.c.a.a.b.d.j());
            hashMap.put("AE11", c.a.c.a.a.b.d.k());
            hashMap.put("AE12", c.a.c.a.a.b.d.l());
            hashMap.put("AE13", c.a.c.a.a.b.d.m());
            hashMap.put("AE14", c.a.c.a.a.b.d.n());
            hashMap.put("AE15", c.a.c.a.a.b.d.o());
            hashMap.put("AE21", c.a.c.a.a.b.b.g());
        }
        return hashMap;
    }
}
