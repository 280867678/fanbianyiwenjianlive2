package com.alipay.security.mobile.module.b;

import android.os.Build;
import android.os.Build.VERSION;
import com.eclipsesource.v8.Platform;

public final class d {
    private static d a = new d();

    private d() {
    }

    public static d a() {
        return a;
    }

    private static java.lang.String a(java.lang.String r7, java.lang.String r8) {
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
        r0 = "android.os.SystemProperties";	 Catch:{ Exception -> 0x0027 }
        r0 = java.lang.Class.forName(r0);	 Catch:{ Exception -> 0x0027 }
        r1 = "get";	 Catch:{ Exception -> 0x0027 }
        r2 = 2;	 Catch:{ Exception -> 0x0027 }
        r3 = new java.lang.Class[r2];	 Catch:{ Exception -> 0x0027 }
        r4 = java.lang.String.class;	 Catch:{ Exception -> 0x0027 }
        r5 = 0;	 Catch:{ Exception -> 0x0027 }
        r3[r5] = r4;	 Catch:{ Exception -> 0x0027 }
        r4 = java.lang.String.class;	 Catch:{ Exception -> 0x0027 }
        r6 = 1;	 Catch:{ Exception -> 0x0027 }
        r3[r6] = r4;	 Catch:{ Exception -> 0x0027 }
        r0 = r0.getMethod(r1, r3);	 Catch:{ Exception -> 0x0027 }
        r1 = 0;	 Catch:{ Exception -> 0x0027 }
        r2 = new java.lang.Object[r2];	 Catch:{ Exception -> 0x0027 }
        r2[r5] = r7;	 Catch:{ Exception -> 0x0027 }
        r2[r6] = r8;	 Catch:{ Exception -> 0x0027 }
        r7 = r0.invoke(r1, r2);	 Catch:{ Exception -> 0x0027 }
        r7 = (java.lang.String) r7;	 Catch:{ Exception -> 0x0027 }
        return r7;
    L_0x0027:
        return r8;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.d.a(java.lang.String, java.lang.String):java.lang.String");
    }

    public static boolean a(android.content.Context r7) {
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
        r1 = android.os.Build.HARDWARE;	 Catch:{ Exception -> 0x0066 }
        r2 = "goldfish";	 Catch:{ Exception -> 0x0066 }
        r1 = r1.contains(r2);	 Catch:{ Exception -> 0x0066 }
        r2 = 1;	 Catch:{ Exception -> 0x0066 }
        if (r1 != 0) goto L_0x0065;	 Catch:{ Exception -> 0x0066 }
    L_0x000c:
        r1 = android.os.Build.PRODUCT;	 Catch:{ Exception -> 0x0066 }
        r3 = "sdk";	 Catch:{ Exception -> 0x0066 }
        r1 = r1.contains(r3);	 Catch:{ Exception -> 0x0066 }
        if (r1 != 0) goto L_0x0065;	 Catch:{ Exception -> 0x0066 }
    L_0x0016:
        r1 = android.os.Build.FINGERPRINT;	 Catch:{ Exception -> 0x0066 }
        r3 = "generic";	 Catch:{ Exception -> 0x0066 }
        r1 = r1.contains(r3);	 Catch:{ Exception -> 0x0066 }
        if (r1 == 0) goto L_0x0021;	 Catch:{ Exception -> 0x0066 }
    L_0x0020:
        goto L_0x0065;	 Catch:{ Exception -> 0x0066 }
    L_0x0021:
        r1 = "phone";	 Catch:{ Exception -> 0x0066 }
        r1 = r7.getSystemService(r1);	 Catch:{ Exception -> 0x0066 }
        r1 = (android.telephony.TelephonyManager) r1;	 Catch:{ Exception -> 0x0066 }
        if (r1 == 0) goto L_0x0056;	 Catch:{ Exception -> 0x0066 }
    L_0x002b:
        r1 = r1.getDeviceId();	 Catch:{ Exception -> 0x0066 }
        if (r1 == 0) goto L_0x0052;	 Catch:{ Exception -> 0x0066 }
    L_0x0031:
        r3 = r1.length();	 Catch:{ Exception -> 0x0066 }
        if (r3 != 0) goto L_0x0038;	 Catch:{ Exception -> 0x0066 }
    L_0x0037:
        goto L_0x0052;	 Catch:{ Exception -> 0x0066 }
    L_0x0038:
        r4 = 0;	 Catch:{ Exception -> 0x0066 }
    L_0x0039:
        if (r4 >= r3) goto L_0x0052;	 Catch:{ Exception -> 0x0066 }
    L_0x003b:
        r5 = r1.charAt(r4);	 Catch:{ Exception -> 0x0066 }
        r5 = java.lang.Character.isWhitespace(r5);	 Catch:{ Exception -> 0x0066 }
        if (r5 != 0) goto L_0x004f;	 Catch:{ Exception -> 0x0066 }
    L_0x0045:
        r5 = r1.charAt(r4);	 Catch:{ Exception -> 0x0066 }
        r6 = 48;	 Catch:{ Exception -> 0x0066 }
        if (r5 == r6) goto L_0x004f;	 Catch:{ Exception -> 0x0066 }
    L_0x004d:
        r1 = 0;	 Catch:{ Exception -> 0x0066 }
        goto L_0x0053;	 Catch:{ Exception -> 0x0066 }
    L_0x004f:
        r4 = r4 + 1;	 Catch:{ Exception -> 0x0066 }
        goto L_0x0039;	 Catch:{ Exception -> 0x0066 }
    L_0x0052:
        r1 = 1;	 Catch:{ Exception -> 0x0066 }
    L_0x0053:
        if (r1 == 0) goto L_0x0056;	 Catch:{ Exception -> 0x0066 }
    L_0x0055:
        return r2;	 Catch:{ Exception -> 0x0066 }
    L_0x0056:
        r7 = r7.getContentResolver();	 Catch:{ Exception -> 0x0066 }
        r1 = "android_id";	 Catch:{ Exception -> 0x0066 }
        r7 = android.provider.Settings.Secure.getString(r7, r1);	 Catch:{ Exception -> 0x0066 }
        r7 = com.alipay.security.mobile.module.a.a.a(r7);	 Catch:{ Exception -> 0x0066 }
        return r7;
    L_0x0065:
        return r2;
    L_0x0066:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.d.a(android.content.Context):boolean");
    }

    public static String b() {
        return Platform.ANDROID;
    }

    public static boolean c() {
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
        r0 = "/system/bin/";
        r1 = "/system/xbin/";
        r2 = "/system/sbin/";
        r3 = "/sbin/";
        r4 = "/vendor/bin/";
        r0 = new java.lang.String[]{r0, r1, r2, r3, r4};
        r1 = 0;
        r2 = 0;
    L_0x0010:
        r3 = 5;
        if (r2 >= r3) goto L_0x0036;
    L_0x0013:
        r3 = new java.io.File;	 Catch:{ Exception -> 0x0036 }
        r4 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0036 }
        r4.<init>();	 Catch:{ Exception -> 0x0036 }
        r5 = r0[r2];	 Catch:{ Exception -> 0x0036 }
        r4.append(r5);	 Catch:{ Exception -> 0x0036 }
        r5 = "su";	 Catch:{ Exception -> 0x0036 }
        r4.append(r5);	 Catch:{ Exception -> 0x0036 }
        r4 = r4.toString();	 Catch:{ Exception -> 0x0036 }
        r3.<init>(r4);	 Catch:{ Exception -> 0x0036 }
        r3 = r3.exists();	 Catch:{ Exception -> 0x0036 }
        if (r3 == 0) goto L_0x0033;
    L_0x0031:
        r0 = 1;
        return r0;
    L_0x0033:
        r2 = r2 + 1;
        goto L_0x0010;
    L_0x0036:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.d.c():boolean");
    }

    public static String d() {
        return Build.BOARD;
    }

    public static String e() {
        return Build.BRAND;
    }

    public static String f() {
        return Build.DEVICE;
    }

    public static String g() {
        return Build.DISPLAY;
    }

    public static String h() {
        return VERSION.INCREMENTAL;
    }

    public static String i() {
        return Build.MANUFACTURER;
    }

    public static String j() {
        return Build.MODEL;
    }

    public static String k() {
        return Build.PRODUCT;
    }

    public static String l() {
        return VERSION.RELEASE;
    }

    public static String m() {
        return VERSION.SDK;
    }

    public static String n() {
        return Build.TAGS;
    }

    public static String o() {
        return a("ro.kernel.qemu", "0");
    }
}
