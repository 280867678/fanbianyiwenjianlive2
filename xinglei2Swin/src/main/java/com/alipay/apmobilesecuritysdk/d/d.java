package com.alipay.apmobilesecuritysdk.d;

import android.content.Context;
import com.alipay.security.mobile.module.b.b;
import java.util.HashMap;
import java.util.Map;

public final class d {
    public static synchronized java.util.Map<java.lang.String, java.lang.String> a() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = com.alipay.apmobilesecuritysdk.d.d.class;
        monitor-enter(r0);
        r1 = new java.util.HashMap;	 Catch:{ all -> 0x0016 }
        r1.<init>();	 Catch:{ all -> 0x0016 }
        r2 = "AE16";	 Catch:{ all -> 0x0014 }
        r3 = new com.alipay.apmobilesecuritysdk.c.b;	 Catch:{ all -> 0x0014 }
        r3.<init>();	 Catch:{ all -> 0x0014 }
        r3 = "";	 Catch:{ all -> 0x0014 }
        r1.put(r2, r3);	 Catch:{ all -> 0x0014 }
    L_0x0014:
        monitor-exit(r0);
        return r1;
    L_0x0016:
        r1 = move-exception;
        monitor-exit(r0);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.d.d.a():java.util.Map<java.lang.String, java.lang.String>");
    }

    public static synchronized Map<String, String> a(Context context) {
        Map<String, String> hashMap;
        synchronized (d.class) {
            com.alipay.security.mobile.module.b.d.a();
            b.a();
            hashMap = new HashMap();
            hashMap.put("AE1", com.alipay.security.mobile.module.b.d.b());
            String str = "AE2";
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(com.alipay.security.mobile.module.b.d.c() ? "1" : "0");
            hashMap.put(str, stringBuilder.toString());
            str = "AE3";
            stringBuilder = new StringBuilder();
            stringBuilder.append(com.alipay.security.mobile.module.b.d.a(context) ? "1" : "0");
            hashMap.put(str, stringBuilder.toString());
            hashMap.put("AE4", com.alipay.security.mobile.module.b.d.d());
            hashMap.put("AE5", com.alipay.security.mobile.module.b.d.e());
            hashMap.put("AE6", com.alipay.security.mobile.module.b.d.f());
            hashMap.put("AE7", com.alipay.security.mobile.module.b.d.g());
            hashMap.put("AE8", com.alipay.security.mobile.module.b.d.h());
            hashMap.put("AE9", com.alipay.security.mobile.module.b.d.i());
            hashMap.put("AE10", com.alipay.security.mobile.module.b.d.j());
            hashMap.put("AE11", com.alipay.security.mobile.module.b.d.k());
            hashMap.put("AE12", com.alipay.security.mobile.module.b.d.l());
            hashMap.put("AE13", com.alipay.security.mobile.module.b.d.m());
            hashMap.put("AE14", com.alipay.security.mobile.module.b.d.n());
            hashMap.put("AE15", com.alipay.security.mobile.module.b.d.o());
            hashMap.put("AE21", b.g());
        }
        return hashMap;
    }
}
