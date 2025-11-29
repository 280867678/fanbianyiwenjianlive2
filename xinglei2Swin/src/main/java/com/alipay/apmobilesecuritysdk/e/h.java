package com.alipay.apmobilesecuritysdk.e;

import android.content.Context;
import android.content.SharedPreferences.Editor;
import com.alipay.security.mobile.module.a.a.b;
import com.alipay.security.mobile.module.c.a;
import com.alipay.security.mobile.module.c.e;
import java.util.UUID;

public class h {
    private static String a = "";

    public static long a(android.content.Context r3) {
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
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "update_time_interval";
        r1 = "vkeyid_settings";
        r3 = com.alipay.security.mobile.module.c.a.a(r3, r1, r0);
        r0 = com.alipay.security.mobile.module.a.a.b(r3);
        r1 = 86400000; // 0x5265c00 float:7.82218E-36 double:4.2687272E-316;
        if (r0 == 0) goto L_0x0016;
    L_0x0012:
        r1 = java.lang.Long.parseLong(r3);	 Catch:{ Exception -> 0x0016 }
    L_0x0016:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.e.h.a(android.content.Context):long");
    }

    public static void a(Context context, String str) {
        a(context, "update_time_interval", str);
    }

    public static void a(Context context, String str, long j) {
        StringBuilder stringBuilder = new StringBuilder("vkey_valid");
        stringBuilder.append(str);
        a.a(context, "vkeyid_settings", stringBuilder.toString(), String.valueOf(j));
    }

    private static void a(Context context, String str, String str2) {
        a.a(context, "vkeyid_settings", str, str2);
    }

    public static void a(Context context, boolean z) {
        a(context, "log_switch", z ? "1" : "0");
    }

    public static String b(Context context) {
        return a.a(context, "vkeyid_settings", "last_apdid_env");
    }

    public static void b(Context context, String str) {
        a(context, "last_machine_boot_time", str);
    }

    public static void c(Context context, String str) {
        a(context, "last_apdid_env", str);
    }

    public static boolean c(Context context) {
        String a = a.a(context, "vkeyid_settings", "log_switch");
        return a != null && "1".equals(a);
    }

    public static String d(Context context) {
        return a.a(context, "vkeyid_settings", "dynamic_key");
    }

    public static void d(Context context, String str) {
        a(context, "agent_switch", str);
    }

    public static String e(Context context) {
        return a.a(context, "vkeyid_settings", "apse_degrade");
    }

    public static void e(Context context, String str) {
        a(context, "dynamic_key", str);
    }

    public static String f(Context context) {
        String str;
        synchronized (h.class) {
            if (com.alipay.security.mobile.module.a.a.a(a)) {
                String a = e.a(context, "alipay_vkey_random", "random", "");
                a = a;
                if (com.alipay.security.mobile.module.a.a.a(a)) {
                    a = b.a(UUID.randomUUID().toString());
                    a = "alipay_vkey_random";
                    String str2 = "random";
                    String str3 = a;
                    if (str3 != null) {
                        Editor edit = context.getSharedPreferences(a, 0).edit();
                        if (edit != null) {
                            edit.putString(str2, str3);
                            edit.commit();
                        }
                    }
                }
            }
            str = a;
        }
        return str;
    }

    public static void f(Context context, String str) {
        a(context, "webrtc_url", str);
    }

    public static void g(Context context, String str) {
        a(context, "apse_degrade", str);
    }

    public static long h(android.content.Context r5, java.lang.String r6) {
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
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = 0;
        r2 = "vkeyid_settings";	 Catch:{ all -> 0x0024 }
        r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0024 }
        r4 = "vkey_valid";	 Catch:{ all -> 0x0024 }
        r3.<init>(r4);	 Catch:{ all -> 0x0024 }
        r3.append(r6);	 Catch:{ all -> 0x0024 }
        r6 = r3.toString();	 Catch:{ all -> 0x0024 }
        r5 = com.alipay.security.mobile.module.c.a.a(r5, r2, r6);	 Catch:{ all -> 0x0024 }
        r6 = com.alipay.security.mobile.module.a.a.a(r5);	 Catch:{ all -> 0x0024 }
        if (r6 == 0) goto L_0x001f;	 Catch:{ all -> 0x0024 }
    L_0x001e:
        return r0;	 Catch:{ all -> 0x0024 }
    L_0x001f:
        r5 = java.lang.Long.parseLong(r5);	 Catch:{ all -> 0x0024 }
        return r5;
    L_0x0024:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.e.h.h(android.content.Context, java.lang.String):long");
    }
}
