package com.alipay.security.mobile.module.b;

import android.content.Context;
import com.alipay.security.mobile.module.a.a;
import java.util.LinkedHashMap;
import java.util.Map;

public final class b {
    private static b a = new b();

    private b() {
    }

    public static b a() {
        return a;
    }

    public static java.lang.String a(android.content.Context r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.alipay.security.mobile.module.b.b.a(android.content.Context):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = "android.permission.READ_PHONE_STATE";
        r0 = a(r3, r0);
        r1 = "";
        if (r0 == 0) goto L_0x000b;
        return r1;
        r0 = 0;
        if (r3 == 0) goto L_0x001e;
        r2 = "phone";
        r3 = r3.getSystemService(r2);
        r3 = (android.telephony.TelephonyManager) r3;
        if (r3 == 0) goto L_0x001e;
        r0 = r3.getDeviceId();
        goto L_0x001e;
        if (r0 != 0) goto L_0x0021;
        r0 = r1;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.a(android.content.Context):java.lang.String");
    }

    private static boolean a(Context context, String str) {
        return (context.getPackageManager().checkPermission(str, context.getPackageName()) == 0 ? 1 : null) == null;
    }

    public static java.lang.String b() {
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
        r0 = android.os.Environment.getDataDirectory();	 Catch:{ all -> 0x001a }
        r1 = new android.os.StatFs;	 Catch:{ all -> 0x001a }
        r0 = r0.getPath();	 Catch:{ all -> 0x001a }
        r1.<init>(r0);	 Catch:{ all -> 0x001a }
        r0 = r1.getBlockSize();	 Catch:{ all -> 0x001a }
        r2 = (long) r0;	 Catch:{ all -> 0x001a }
        r0 = r1.getAvailableBlocks();	 Catch:{ all -> 0x001a }
        r0 = (long) r0;
        r0 = r0 * r2;
        goto L_0x001c;
    L_0x001a:
        r0 = 0;
    L_0x001c:
        r0 = java.lang.String.valueOf(r0);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.b():java.lang.String");
    }

    public static java.lang.String b(android.content.Context r2) {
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
        r0 = "android.permission.READ_PHONE_STATE";
        r0 = a(r2, r0);
        r1 = "";
        if (r0 == 0) goto L_0x000b;
    L_0x000a:
        return r1;
    L_0x000b:
        if (r2 == 0) goto L_0x001c;
    L_0x000d:
        r0 = "phone";	 Catch:{ all -> 0x001c }
        r2 = r2.getSystemService(r0);	 Catch:{ all -> 0x001c }
        r2 = (android.telephony.TelephonyManager) r2;	 Catch:{ all -> 0x001c }
        if (r2 == 0) goto L_0x001c;	 Catch:{ all -> 0x001c }
    L_0x0017:
        r2 = r2.getSubscriberId();	 Catch:{ all -> 0x001c }
        goto L_0x001d;
    L_0x001c:
        r2 = r1;
    L_0x001d:
        if (r2 != 0) goto L_0x0020;
    L_0x001f:
        r2 = r1;
    L_0x0020:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.b(android.content.Context):java.lang.String");
    }

    public static java.lang.String c() {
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
        r2 = android.os.Environment.getExternalStorageState();	 Catch:{ all -> 0x0028 }
        r3 = "mounted";	 Catch:{ all -> 0x0028 }
        r2 = r3.equals(r2);	 Catch:{ all -> 0x0028 }
        if (r2 == 0) goto L_0x0028;	 Catch:{ all -> 0x0028 }
    L_0x000e:
        r2 = com.alipay.security.mobile.module.a.a.a();	 Catch:{ all -> 0x0028 }
        r3 = new android.os.StatFs;	 Catch:{ all -> 0x0028 }
        r2 = r2.getPath();	 Catch:{ all -> 0x0028 }
        r3.<init>(r2);	 Catch:{ all -> 0x0028 }
        r2 = r3.getBlockSize();	 Catch:{ all -> 0x0028 }
        r4 = (long) r2;	 Catch:{ all -> 0x0028 }
        r0 = r3.getAvailableBlocks();	 Catch:{ all -> 0x0028 }
        r0 = (long) r0;
        r4 = r4 * r0;
        r0 = r4;
    L_0x0028:
        r0 = java.lang.String.valueOf(r0);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.c():java.lang.String");
    }

    public static java.lang.String c(android.content.Context r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.alipay.security.mobile.module.b.b.c(android.content.Context):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r2 = r2.getContentResolver();
        r1 = "airplane_mode_on";
        r0 = android.provider.Settings.System.getInt(r2, r1, r0);
        goto L_0x000d;
        r2 = 1;
        if (r0 != r2) goto L_0x0013;
        r2 = "1";
        return r2;
        r2 = "0";
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.c(android.content.Context):java.lang.String");
    }

    public static java.lang.String d() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.alipay.security.mobile.module.b.b.d():java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = "0000000000000000";
        r1 = 0;
        r2 = new java.io.FileInputStream;
        r3 = new java.io.File;
        r4 = "/proc/cpuinfo";
        r3.<init>(r4);
        r2.<init>(r3);
        r3 = new java.io.InputStreamReader;
        r3.<init>(r2);
        r4 = new java.io.LineNumberReader;
        r4.<init>(r3);
        r1 = 1;
        r5 = 1;
        r6 = 100;
        if (r5 >= r6) goto L_0x0046;
        r6 = r4.readLine();
        if (r6 == 0) goto L_0x0046;
        r7 = "Serial";
        r7 = r6.indexOf(r7);
        if (r7 < 0) goto L_0x0041;
        r5 = ":";
        r5 = r6.indexOf(r5);
        r5 = r5 + r1;
        r1 = r6.length();
        r1 = r6.substring(r5, r1);
        r0 = r1.trim();
        goto L_0x0046;
        r5 = r5 + 1;
        goto L_0x001b;
        r1 = r4;
        goto L_0x0058;
        r4.close();
        r3.close();
        r2.close();
        goto L_0x0069;
        goto L_0x0069;
        goto L_0x0058;
    L_0x0054:
        r3 = r1;
        goto L_0x0058;
    L_0x0056:
        r2 = r1;
        r3 = r2;
        if (r1 == 0) goto L_0x005f;
        r1.close();
        goto L_0x005f;
        if (r3 == 0) goto L_0x0066;
        r3.close();
        goto L_0x0066;
        if (r2 == 0) goto L_0x0069;
        goto L_0x004c;
        if (r0 != 0) goto L_0x006d;
        r0 = "";
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.d():java.lang.String");
    }

    public static java.lang.String d(android.content.Context r7) {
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
        r0 = new org.json.JSONObject;
        r0.<init>();
        r1 = "audio";	 Catch:{ all -> 0x0065 }
        r7 = r7.getSystemService(r1);	 Catch:{ all -> 0x0065 }
        r7 = (android.media.AudioManager) r7;	 Catch:{ all -> 0x0065 }
        r1 = r7.getRingerMode();	 Catch:{ all -> 0x0065 }
        r2 = 1;	 Catch:{ all -> 0x0065 }
        r3 = 0;	 Catch:{ all -> 0x0065 }
        if (r1 != 0) goto L_0x0017;	 Catch:{ all -> 0x0065 }
    L_0x0015:
        r1 = 1;	 Catch:{ all -> 0x0065 }
        goto L_0x0018;	 Catch:{ all -> 0x0065 }
    L_0x0017:
        r1 = 0;	 Catch:{ all -> 0x0065 }
    L_0x0018:
        r3 = r7.getStreamVolume(r3);	 Catch:{ all -> 0x0065 }
        r2 = r7.getStreamVolume(r2);	 Catch:{ all -> 0x0065 }
        r4 = 2;	 Catch:{ all -> 0x0065 }
        r4 = r7.getStreamVolume(r4);	 Catch:{ all -> 0x0065 }
        r5 = 3;	 Catch:{ all -> 0x0065 }
        r5 = r7.getStreamVolume(r5);	 Catch:{ all -> 0x0065 }
        r6 = 4;	 Catch:{ all -> 0x0065 }
        r7 = r7.getStreamVolume(r6);	 Catch:{ all -> 0x0065 }
        r6 = "ringermode";	 Catch:{ all -> 0x0065 }
        r1 = java.lang.String.valueOf(r1);	 Catch:{ all -> 0x0065 }
        r0.put(r6, r1);	 Catch:{ all -> 0x0065 }
        r1 = "call";	 Catch:{ all -> 0x0065 }
        r3 = java.lang.String.valueOf(r3);	 Catch:{ all -> 0x0065 }
        r0.put(r1, r3);	 Catch:{ all -> 0x0065 }
        r1 = "system";	 Catch:{ all -> 0x0065 }
        r2 = java.lang.String.valueOf(r2);	 Catch:{ all -> 0x0065 }
        r0.put(r1, r2);	 Catch:{ all -> 0x0065 }
        r1 = "ring";	 Catch:{ all -> 0x0065 }
        r2 = java.lang.String.valueOf(r4);	 Catch:{ all -> 0x0065 }
        r0.put(r1, r2);	 Catch:{ all -> 0x0065 }
        r1 = "music";	 Catch:{ all -> 0x0065 }
        r2 = java.lang.String.valueOf(r5);	 Catch:{ all -> 0x0065 }
        r0.put(r1, r2);	 Catch:{ all -> 0x0065 }
        r1 = "alarm";	 Catch:{ all -> 0x0065 }
        r7 = java.lang.String.valueOf(r7);	 Catch:{ all -> 0x0065 }
        r0.put(r1, r7);	 Catch:{ all -> 0x0065 }
    L_0x0065:
        r7 = r0.toString();
        return r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.d(android.content.Context):java.lang.String");
    }

    public static java.lang.String e(android.content.Context r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.alipay.security.mobile.module.b.b.e(android.content.Context):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r2 == 0) goto L_0x0014;
        r1 = "phone";
        r2 = r2.getSystemService(r1);
        r2 = (android.telephony.TelephonyManager) r2;
        if (r2 == 0) goto L_0x0014;
        r2 = r2.getNetworkOperatorName();
        r0 = r2;
        goto L_0x0014;
        if (r0 == 0) goto L_0x001e;
        r2 = "null";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x0020;
        r0 = "";
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.e(android.content.Context):java.lang.String");
    }

    public static String f() {
        String v = v();
        return !a.a(v) ? v : w();
    }

    public static java.lang.String f(android.content.Context r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.alipay.security.mobile.module.b.b.f(android.content.Context):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r4 == 0) goto L_0x004f;
        r1 = "sensor";
        r4 = r4.getSystemService(r1);
        r4 = (android.hardware.SensorManager) r4;
        if (r4 == 0) goto L_0x004f;
        r1 = -1;
        r4 = r4.getSensorList(r1);
        if (r4 == 0) goto L_0x004f;
        r1 = r4.size();
        if (r1 <= 0) goto L_0x004f;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r4 = r4.iterator();
        r2 = r4.hasNext();
        if (r2 == 0) goto L_0x0045;
        r2 = r4.next();
        r2 = (android.hardware.Sensor) r2;
        r3 = r2.getName();
        r1.append(r3);
        r3 = r2.getVersion();
        r1.append(r3);
        r2 = r2.getVendor();
        r1.append(r2);
        goto L_0x0023;
        r4 = r1.toString();
        r0 = com.alipay.security.mobile.module.a.a.e(r4);
        goto L_0x004f;
        if (r0 != 0) goto L_0x0053;
        r0 = "";
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.f(android.content.Context):java.lang.String");
    }

    public static java.lang.String g() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.alipay.security.mobile.module.b.b.g():java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r1 = new java.io.FileReader;
        r2 = "/proc/cpuinfo";
        r1.<init>(r2);
        r2 = new java.io.BufferedReader;
        r2.<init>(r1);
        r0 = r2.readLine();
        r3 = ":\\s+";
        r4 = 2;
        r0 = r0.split(r3, r4);
        if (r0 == 0) goto L_0x0027;
        r3 = r0.length;
        r4 = 1;
        if (r3 <= r4) goto L_0x0027;
        r0 = r0[r4];
        r1.close();
        r2.close();
        return r0;
        r1.close();
        r2.close();
        goto L_0x003f;
        r0 = r2;
        goto L_0x0033;
        goto L_0x0033;
    L_0x0032:
        r1 = r0;
        if (r1 == 0) goto L_0x003a;
        r1.close();
        goto L_0x003a;
        if (r0 == 0) goto L_0x003f;
        r0.close();
        r0 = "";
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.g():java.lang.String");
    }

    public static java.lang.String g(android.content.Context r5) {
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
        r0 = new org.json.JSONArray;
        r0.<init>();
        if (r5 == 0) goto L_0x0056;
    L_0x0007:
        r1 = "sensor";	 Catch:{ all -> 0x0056 }
        r5 = r5.getSystemService(r1);	 Catch:{ all -> 0x0056 }
        r5 = (android.hardware.SensorManager) r5;	 Catch:{ all -> 0x0056 }
        if (r5 == 0) goto L_0x0056;	 Catch:{ all -> 0x0056 }
    L_0x0011:
        r1 = -1;	 Catch:{ all -> 0x0056 }
        r5 = r5.getSensorList(r1);	 Catch:{ all -> 0x0056 }
        if (r5 == 0) goto L_0x0056;	 Catch:{ all -> 0x0056 }
    L_0x0018:
        r1 = r5.size();	 Catch:{ all -> 0x0056 }
        if (r1 <= 0) goto L_0x0056;	 Catch:{ all -> 0x0056 }
    L_0x001e:
        r5 = r5.iterator();	 Catch:{ all -> 0x0056 }
    L_0x0022:
        r1 = r5.hasNext();	 Catch:{ all -> 0x0056 }
        if (r1 == 0) goto L_0x0056;	 Catch:{ all -> 0x0056 }
    L_0x0028:
        r1 = r5.next();	 Catch:{ all -> 0x0056 }
        r1 = (android.hardware.Sensor) r1;	 Catch:{ all -> 0x0056 }
        if (r1 == 0) goto L_0x0022;	 Catch:{ all -> 0x0056 }
    L_0x0030:
        r2 = new org.json.JSONObject;	 Catch:{ all -> 0x0056 }
        r2.<init>();	 Catch:{ all -> 0x0056 }
        r3 = "name";	 Catch:{ all -> 0x0056 }
        r4 = r1.getName();	 Catch:{ all -> 0x0056 }
        r2.put(r3, r4);	 Catch:{ all -> 0x0056 }
        r3 = "version";	 Catch:{ all -> 0x0056 }
        r4 = r1.getVersion();	 Catch:{ all -> 0x0056 }
        r2.put(r3, r4);	 Catch:{ all -> 0x0056 }
        r3 = "vendor";	 Catch:{ all -> 0x0056 }
        r1 = r1.getVendor();	 Catch:{ all -> 0x0056 }
        r2.put(r3, r1);	 Catch:{ all -> 0x0056 }
        r0.put(r2);	 Catch:{ all -> 0x0056 }
        goto L_0x0022;
    L_0x0056:
        r5 = r0.toString();
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.g(android.content.Context):java.lang.String");
    }

    public static java.lang.String h() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.alipay.security.mobile.module.b.b.h():java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = "/proc/meminfo";
        r1 = 0;
        r2 = 0;
        r4 = new java.io.FileReader;
        r4.<init>(r0);
        r0 = new java.io.BufferedReader;
        r5 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;
        r0.<init>(r4, r5);
        r1 = r0.readLine();
        if (r1 == 0) goto L_0x0026;
        r5 = "\\s+";
        r1 = r1.split(r5);
        r5 = 1;
        r1 = r1[r5];
        r1 = java.lang.Integer.parseInt(r1);
        r1 = (long) r1;
        r2 = r1;
        r4.close();
        r0.close();
        goto L_0x003e;
        r1 = r0;
        goto L_0x0032;
        goto L_0x0032;
    L_0x0031:
        r4 = r1;
        if (r4 == 0) goto L_0x0039;
        r4.close();
        goto L_0x0039;
        if (r1 == 0) goto L_0x003e;
        r1.close();
        r0 = java.lang.String.valueOf(r2);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.h():java.lang.String");
    }

    public static java.lang.String h(android.content.Context r2) {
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
        r2 = r2.getResources();	 Catch:{ all -> 0x0029 }
        r2 = r2.getDisplayMetrics();	 Catch:{ all -> 0x0029 }
        r0 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0029 }
        r0.<init>();	 Catch:{ all -> 0x0029 }
        r1 = r2.widthPixels;	 Catch:{ all -> 0x0029 }
        r1 = java.lang.Integer.toString(r1);	 Catch:{ all -> 0x0029 }
        r0.append(r1);	 Catch:{ all -> 0x0029 }
        r1 = "*";	 Catch:{ all -> 0x0029 }
        r0.append(r1);	 Catch:{ all -> 0x0029 }
        r2 = r2.heightPixels;	 Catch:{ all -> 0x0029 }
        r2 = java.lang.Integer.toString(r2);	 Catch:{ all -> 0x0029 }
        r0.append(r2);	 Catch:{ all -> 0x0029 }
        r2 = r0.toString();	 Catch:{ all -> 0x0029 }
        return r2;
    L_0x0029:
        r2 = "";
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.h(android.content.Context):java.lang.String");
    }

    public static java.lang.String i() {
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
        r0 = android.os.Environment.getDataDirectory();	 Catch:{ all -> 0x001a }
        r1 = new android.os.StatFs;	 Catch:{ all -> 0x001a }
        r0 = r0.getPath();	 Catch:{ all -> 0x001a }
        r1.<init>(r0);	 Catch:{ all -> 0x001a }
        r0 = r1.getBlockSize();	 Catch:{ all -> 0x001a }
        r2 = (long) r0;	 Catch:{ all -> 0x001a }
        r0 = r1.getBlockCount();	 Catch:{ all -> 0x001a }
        r0 = (long) r0;
        r0 = r0 * r2;
        goto L_0x001c;
    L_0x001a:
        r0 = 0;
    L_0x001c:
        r0 = java.lang.String.valueOf(r0);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.i():java.lang.String");
    }

    public static java.lang.String i(android.content.Context r1) {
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
        r1 = r1.getResources();	 Catch:{ all -> 0x0017 }
        r1 = r1.getDisplayMetrics();	 Catch:{ all -> 0x0017 }
        r0 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0017 }
        r0.<init>();	 Catch:{ all -> 0x0017 }
        r1 = r1.widthPixels;	 Catch:{ all -> 0x0017 }
        r0.append(r1);	 Catch:{ all -> 0x0017 }
        r1 = r0.toString();	 Catch:{ all -> 0x0017 }
        return r1;
    L_0x0017:
        r1 = "";
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.i(android.content.Context):java.lang.String");
    }

    public static java.lang.String j() {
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
        r2 = android.os.Environment.getExternalStorageState();	 Catch:{ all -> 0x0028 }
        r3 = "mounted";	 Catch:{ all -> 0x0028 }
        r2 = r3.equals(r2);	 Catch:{ all -> 0x0028 }
        if (r2 == 0) goto L_0x0028;	 Catch:{ all -> 0x0028 }
    L_0x000e:
        r2 = android.os.Environment.getExternalStorageDirectory();	 Catch:{ all -> 0x0028 }
        r3 = new android.os.StatFs;	 Catch:{ all -> 0x0028 }
        r2 = r2.getPath();	 Catch:{ all -> 0x0028 }
        r3.<init>(r2);	 Catch:{ all -> 0x0028 }
        r2 = r3.getBlockSize();	 Catch:{ all -> 0x0028 }
        r4 = (long) r2;	 Catch:{ all -> 0x0028 }
        r0 = r3.getBlockCount();	 Catch:{ all -> 0x0028 }
        r0 = (long) r0;
        r4 = r4 * r0;
        r0 = r4;
    L_0x0028:
        r0 = java.lang.String.valueOf(r0);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.j():java.lang.String");
    }

    public static java.lang.String j(android.content.Context r1) {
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
        r1 = r1.getResources();	 Catch:{ all -> 0x0017 }
        r1 = r1.getDisplayMetrics();	 Catch:{ all -> 0x0017 }
        r0 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0017 }
        r0.<init>();	 Catch:{ all -> 0x0017 }
        r1 = r1.heightPixels;	 Catch:{ all -> 0x0017 }
        r0.append(r1);	 Catch:{ all -> 0x0017 }
        r1 = r0.toString();	 Catch:{ all -> 0x0017 }
        return r1;
    L_0x0017:
        r1 = "";
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.j(android.content.Context):java.lang.String");
    }

    public static java.lang.String k() {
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
        r0 = "";
        r1 = "android.os.SystemProperties";	 Catch:{ all -> 0x0030 }
        r1 = java.lang.Class.forName(r1);	 Catch:{ all -> 0x0030 }
        r2 = r1.newInstance();	 Catch:{ all -> 0x0030 }
        r3 = "get";	 Catch:{ all -> 0x0030 }
        r4 = 2;	 Catch:{ all -> 0x0030 }
        r5 = new java.lang.Class[r4];	 Catch:{ all -> 0x0030 }
        r6 = java.lang.String.class;	 Catch:{ all -> 0x0030 }
        r7 = 0;	 Catch:{ all -> 0x0030 }
        r5[r7] = r6;	 Catch:{ all -> 0x0030 }
        r6 = java.lang.String.class;	 Catch:{ all -> 0x0030 }
        r8 = 1;	 Catch:{ all -> 0x0030 }
        r5[r8] = r6;	 Catch:{ all -> 0x0030 }
        r1 = r1.getMethod(r3, r5);	 Catch:{ all -> 0x0030 }
        r3 = new java.lang.Object[r4];	 Catch:{ all -> 0x0030 }
        r4 = "gsm.version.baseband";	 Catch:{ all -> 0x0030 }
        r3[r7] = r4;	 Catch:{ all -> 0x0030 }
        r4 = "no message";	 Catch:{ all -> 0x0030 }
        r3[r8] = r4;	 Catch:{ all -> 0x0030 }
        r1 = r1.invoke(r2, r3);	 Catch:{ all -> 0x0030 }
        r1 = (java.lang.String) r1;	 Catch:{ all -> 0x0030 }
        goto L_0x0031;
    L_0x0030:
        r1 = r0;
    L_0x0031:
        if (r1 != 0) goto L_0x0034;
    L_0x0033:
        goto L_0x0035;
    L_0x0034:
        r0 = r1;
    L_0x0035:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.k():java.lang.String");
    }

    public static java.lang.String k(android.content.Context r2) {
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
        r0 = "android.permission.ACCESS_WIFI_STATE";
        r0 = a(r2, r0);
        r1 = "";
        if (r0 == 0) goto L_0x000b;
    L_0x000a:
        return r1;
    L_0x000b:
        r0 = "wifi";	 Catch:{ all -> 0x0031 }
        r2 = r2.getSystemService(r0);	 Catch:{ all -> 0x0031 }
        r2 = (android.net.wifi.WifiManager) r2;	 Catch:{ all -> 0x0031 }
        r2 = r2.getConnectionInfo();	 Catch:{ all -> 0x0031 }
        r1 = r2.getMacAddress();	 Catch:{ all -> 0x0031 }
        if (r1 == 0) goto L_0x002c;	 Catch:{ all -> 0x0031 }
    L_0x001e:
        r2 = r1.length();	 Catch:{ all -> 0x0031 }
        if (r2 == 0) goto L_0x002c;	 Catch:{ all -> 0x0031 }
    L_0x0024:
        r2 = "02:00:00:00:00:00";	 Catch:{ all -> 0x0031 }
        r2 = r2.equals(r1);	 Catch:{ all -> 0x0031 }
        if (r2 == 0) goto L_0x0031;	 Catch:{ all -> 0x0031 }
    L_0x002c:
        r2 = u();	 Catch:{ all -> 0x0031 }
        return r2;
    L_0x0031:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.k(android.content.Context):java.lang.String");
    }

    public static java.lang.String l() {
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
        r0 = "";
        r1 = java.util.Locale.getDefault();	 Catch:{ all -> 0x000b }
        r1 = r1.toString();	 Catch:{ all -> 0x000b }
        goto L_0x000c;
    L_0x000b:
        r1 = r0;
    L_0x000c:
        if (r1 != 0) goto L_0x000f;
    L_0x000e:
        goto L_0x0010;
    L_0x000f:
        r0 = r1;
    L_0x0010:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.l():java.lang.String");
    }

    public static java.lang.String l(android.content.Context r2) {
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
        r0 = "android.permission.READ_PHONE_STATE";
        r0 = a(r2, r0);
        r1 = "";
        if (r0 == 0) goto L_0x000b;
    L_0x000a:
        return r1;
    L_0x000b:
        r0 = "phone";	 Catch:{ all -> 0x0021 }
        r2 = r2.getSystemService(r0);	 Catch:{ all -> 0x0021 }
        r2 = (android.telephony.TelephonyManager) r2;	 Catch:{ all -> 0x0021 }
        r2 = r2.getSimSerialNumber();	 Catch:{ all -> 0x0021 }
        if (r2 == 0) goto L_0x0021;
    L_0x0019:
        if (r2 == 0) goto L_0x0022;
    L_0x001b:
        r0 = r2.length();	 Catch:{ all -> 0x0022 }
        if (r0 != 0) goto L_0x0022;
    L_0x0021:
        r2 = r1;
    L_0x0022:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.l(android.content.Context):java.lang.String");
    }

    public static java.lang.String m() {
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
        r0 = "";
        r1 = java.util.TimeZone.getDefault();	 Catch:{ all -> 0x000c }
        r2 = 0;	 Catch:{ all -> 0x000c }
        r1 = r1.getDisplayName(r2, r2);	 Catch:{ all -> 0x000c }
        goto L_0x000d;
    L_0x000c:
        r1 = r0;
    L_0x000d:
        if (r1 != 0) goto L_0x0010;
    L_0x000f:
        goto L_0x0011;
    L_0x0010:
        r0 = r1;
    L_0x0011:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.m():java.lang.String");
    }

    public static java.lang.String m(android.content.Context r2) {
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
        r0 = "";
        r2 = r2.getContentResolver();	 Catch:{ all -> 0x000d }
        r1 = "android_id";	 Catch:{ all -> 0x000d }
        r2 = android.provider.Settings.Secure.getString(r2, r1);	 Catch:{ all -> 0x000d }
        goto L_0x000e;
    L_0x000d:
        r2 = r0;
    L_0x000e:
        if (r2 != 0) goto L_0x0011;
    L_0x0010:
        r2 = r0;
    L_0x0011:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.m(android.content.Context):java.lang.String");
    }

    public static java.lang.String n() {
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
        r0 = java.lang.System.currentTimeMillis();	 Catch:{ all -> 0x001b }
        r2 = android.os.SystemClock.elapsedRealtime();	 Catch:{ all -> 0x001b }
        r0 = r0 - r2;	 Catch:{ all -> 0x001b }
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x001b }
        r2.<init>();	 Catch:{ all -> 0x001b }
        r3 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;	 Catch:{ all -> 0x001b }
        r3 = r0 % r3;	 Catch:{ all -> 0x001b }
        r0 = r0 - r3;	 Catch:{ all -> 0x001b }
        r2.append(r0);	 Catch:{ all -> 0x001b }
        r0 = r2.toString();	 Catch:{ all -> 0x001b }
        return r0;
    L_0x001b:
        r0 = "";
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.n():java.lang.String");
    }

    public static java.lang.String n(android.content.Context r1) {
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
        r0 = "phone";	 Catch:{ all -> 0x0013 }
        r1 = r1.getSystemService(r0);	 Catch:{ all -> 0x0013 }
        r1 = (android.telephony.TelephonyManager) r1;	 Catch:{ all -> 0x0013 }
        if (r1 == 0) goto L_0x0013;	 Catch:{ all -> 0x0013 }
    L_0x000a:
        r1 = r1.getNetworkType();	 Catch:{ all -> 0x0013 }
        r1 = java.lang.String.valueOf(r1);	 Catch:{ all -> 0x0013 }
        return r1;
    L_0x0013:
        r1 = "";
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.n(android.content.Context):java.lang.String");
    }

    public static java.lang.String o() {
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
        r0 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0011 }
        r0.<init>();	 Catch:{ all -> 0x0011 }
        r1 = android.os.SystemClock.elapsedRealtime();	 Catch:{ all -> 0x0011 }
        r0.append(r1);	 Catch:{ all -> 0x0011 }
        r0 = r0.toString();	 Catch:{ all -> 0x0011 }
        return r0;
    L_0x0011:
        r0 = "";
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.o():java.lang.String");
    }

    public static java.lang.String o(android.content.Context r2) {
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
        r0 = "android.permission.ACCESS_WIFI_STATE";
        r0 = a(r2, r0);
        r1 = "";
        if (r0 == 0) goto L_0x000b;
    L_0x000a:
        return r1;
    L_0x000b:
        r0 = "wifi";	 Catch:{ all -> 0x0023 }
        r2 = r2.getSystemService(r0);	 Catch:{ all -> 0x0023 }
        r2 = (android.net.wifi.WifiManager) r2;	 Catch:{ all -> 0x0023 }
        r0 = r2.isWifiEnabled();	 Catch:{ all -> 0x0023 }
        if (r0 == 0) goto L_0x0023;	 Catch:{ all -> 0x0023 }
    L_0x001a:
        r2 = r2.getConnectionInfo();	 Catch:{ all -> 0x0023 }
        r2 = r2.getBSSID();	 Catch:{ all -> 0x0023 }
        goto L_0x0024;
    L_0x0023:
        r2 = r1;
    L_0x0024:
        if (r2 != 0) goto L_0x0027;
    L_0x0026:
        r2 = r1;
    L_0x0027:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.o(android.content.Context):java.lang.String");
    }

    public static java.lang.String p() {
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
        r0 = "00";	 Catch:{ all -> 0x004f }
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x004f }
        r1.<init>();	 Catch:{ all -> 0x004f }
        r2 = "/dev/qemu_pipe";	 Catch:{ all -> 0x004f }
        r3 = "/dev/socket/qemud";	 Catch:{ all -> 0x004f }
        r4 = "/system/lib/libc_malloc_debug_qemu.so";	 Catch:{ all -> 0x004f }
        r5 = "/sys/qemu_trace";	 Catch:{ all -> 0x004f }
        r6 = "/system/bin/qemu-props";	 Catch:{ all -> 0x004f }
        r7 = "/dev/socket/genyd";	 Catch:{ all -> 0x004f }
        r8 = "/dev/socket/baseband_genyd";	 Catch:{ all -> 0x004f }
        r2 = new java.lang.String[]{r2, r3, r4, r5, r6, r7, r8};	 Catch:{ all -> 0x004f }
        r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x004f }
        r3.<init>();	 Catch:{ all -> 0x004f }
        r3.append(r0);	 Catch:{ all -> 0x004f }
        r0 = ":";	 Catch:{ all -> 0x004f }
        r3.append(r0);	 Catch:{ all -> 0x004f }
        r0 = r3.toString();	 Catch:{ all -> 0x004f }
        r1.append(r0);	 Catch:{ all -> 0x004f }
        r0 = 0;	 Catch:{ all -> 0x004f }
    L_0x002e:
        r3 = 7;	 Catch:{ all -> 0x004f }
        if (r0 >= r3) goto L_0x004a;	 Catch:{ all -> 0x004f }
    L_0x0031:
        r3 = r2[r0];	 Catch:{ all -> 0x004f }
        r4 = new java.io.File;	 Catch:{ all -> 0x004f }
        r4.<init>(r3);	 Catch:{ all -> 0x004f }
        r3 = r4.exists();	 Catch:{ all -> 0x004f }
        if (r3 == 0) goto L_0x0044;	 Catch:{ all -> 0x004f }
    L_0x003e:
        r3 = "1";	 Catch:{ all -> 0x004f }
    L_0x0040:
        r1.append(r3);	 Catch:{ all -> 0x004f }
        goto L_0x0047;	 Catch:{ all -> 0x004f }
    L_0x0044:
        r3 = "0";	 Catch:{ all -> 0x004f }
        goto L_0x0040;	 Catch:{ all -> 0x004f }
    L_0x0047:
        r0 = r0 + 1;	 Catch:{ all -> 0x004f }
        goto L_0x002e;	 Catch:{ all -> 0x004f }
    L_0x004a:
        r0 = r1.toString();	 Catch:{ all -> 0x004f }
        return r0;
    L_0x004f:
        r0 = "";
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.p():java.lang.String");
    }

    public static java.lang.String p(android.content.Context r3) {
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
        r0 = "";
        r3 = r3.getApplicationInfo();
        r3 = r3.targetSdkVersion;
        r1 = android.os.Build.VERSION.SDK_INT;	 Catch:{ all -> 0x0021 }
        r2 = 29;	 Catch:{ all -> 0x0021 }
        if (r1 < r2) goto L_0x000f;	 Catch:{ all -> 0x0021 }
    L_0x000e:
        goto L_0x0021;	 Catch:{ all -> 0x0021 }
    L_0x000f:
        r1 = android.os.Build.VERSION.SDK_INT;	 Catch:{ all -> 0x0021 }
        r2 = 26;	 Catch:{ all -> 0x0021 }
        if (r1 < r2) goto L_0x001e;	 Catch:{ all -> 0x0021 }
    L_0x0015:
        r1 = 28;	 Catch:{ all -> 0x0021 }
        if (r3 < r1) goto L_0x001e;	 Catch:{ all -> 0x0021 }
    L_0x0019:
        r3 = android.os.Build.getSerial();	 Catch:{ all -> 0x0021 }
        goto L_0x0022;	 Catch:{ all -> 0x0021 }
    L_0x001e:
        r3 = android.os.Build.SERIAL;	 Catch:{ all -> 0x0021 }
        goto L_0x0022;
    L_0x0021:
        r3 = r0;
    L_0x0022:
        if (r3 != 0) goto L_0x0025;
    L_0x0024:
        r3 = r0;
    L_0x0025:
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.p(android.content.Context):java.lang.String");
    }

    public static java.lang.String q() {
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
        r0 = "dalvik.system.Taint";
        r0 = new java.lang.String[]{r0};
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "00";
        r1.append(r2);
        r2 = ":";
        r1.append(r2);
        r2 = 0;
        r3 = 0;
    L_0x0017:
        if (r3 > 0) goto L_0x002c;
    L_0x0019:
        r4 = r0[r2];
        java.lang.Class.forName(r4);	 Catch:{ all -> 0x0024 }
        r4 = "1";	 Catch:{ all -> 0x0024 }
        r1.append(r4);	 Catch:{ all -> 0x0024 }
        goto L_0x0029;
    L_0x0024:
        r4 = "0";
        r1.append(r4);
    L_0x0029:
        r3 = r3 + 1;
        goto L_0x0017;
    L_0x002c:
        r0 = r1.toString();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.q():java.lang.String");
    }

    public static java.lang.String q(android.content.Context r3) {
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
        r0 = "";
        r3 = t(r3);	 Catch:{ all -> 0x002f }
        r1 = x();	 Catch:{ all -> 0x002f }
        r2 = com.alipay.security.mobile.module.a.a.b(r3);	 Catch:{ all -> 0x002f }
        if (r2 == 0) goto L_0x002f;	 Catch:{ all -> 0x002f }
    L_0x0010:
        r1 = com.alipay.security.mobile.module.a.a.b(r1);	 Catch:{ all -> 0x002f }
        if (r1 == 0) goto L_0x002f;	 Catch:{ all -> 0x002f }
    L_0x0016:
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x002f }
        r1.<init>();	 Catch:{ all -> 0x002f }
        r1.append(r3);	 Catch:{ all -> 0x002f }
        r3 = ":";	 Catch:{ all -> 0x002f }
        r1.append(r3);	 Catch:{ all -> 0x002f }
        r3 = x();	 Catch:{ all -> 0x002f }
        r1.append(r3);	 Catch:{ all -> 0x002f }
        r3 = r1.toString();	 Catch:{ all -> 0x002f }
        r0 = r3;
    L_0x002f:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.q(android.content.Context):java.lang.String");
    }

    public static java.lang.String r() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.alipay.security.mobile.module.b.b.r():java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = new java.util.LinkedHashMap;
        r1.<init>();
        r2 = "/system/build.prop";
        r3 = "ro.product.name=sdk";
        r1.put(r2, r3);
        r2 = "goldfish";
        r3 = "/proc/tty/drivers";
        r1.put(r3, r2);
        r3 = "/proc/cpuinfo";
        r1.put(r3, r2);
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "00";
        r2.append(r3);
        r3 = ":";
        r2.append(r3);
        r2 = r2.toString();
        r0.append(r2);
        r2 = r1.keySet();
        r2 = r2.iterator();
        r3 = r2.hasNext();
        if (r3 == 0) goto L_0x0084;
        r3 = r2.next();
        r3 = (java.lang.String) r3;
        r4 = 0;
        r5 = 48;
        r6 = new java.io.LineNumberReader;
        r7 = new java.io.InputStreamReader;
        r8 = new java.io.FileInputStream;
        r8.<init>(r3);
        r7.<init>(r8);
        r6.<init>(r7);
        r4 = r6.readLine();
        if (r4 == 0) goto L_0x0071;
        r4 = r4.toLowerCase();
        r7 = r1.get(r3);
        r7 = (java.lang.CharSequence) r7;
        r4 = r4.contains(r7);
        if (r4 == 0) goto L_0x0059;
        r5 = 49;
        r0.append(r5);
        r6.close();
        goto L_0x003b;
        goto L_0x003b;
    L_0x007a:
        r4 = r6;
    L_0x007b:
        r0.append(r5);
        if (r4 == 0) goto L_0x003b;
        r4.close();
        goto L_0x003b;
        r0 = r0.toString();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.r():java.lang.String");
    }

    public static java.lang.String r(android.content.Context r7) {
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
        r0 = "keyguard";	 Catch:{ all -> 0x0048 }
        r7 = r7.getSystemService(r0);	 Catch:{ all -> 0x0048 }
        r7 = (android.app.KeyguardManager) r7;	 Catch:{ all -> 0x0048 }
        r7 = r7.isKeyguardSecure();	 Catch:{ all -> 0x0048 }
        r0 = 0;	 Catch:{ all -> 0x0048 }
        if (r7 != 0) goto L_0x0013;	 Catch:{ all -> 0x0048 }
    L_0x0010:
        r7 = "0:0";	 Catch:{ all -> 0x0048 }
        return r7;	 Catch:{ all -> 0x0048 }
    L_0x0013:
        r7 = "/data/system/password.key";	 Catch:{ all -> 0x0048 }
        r2 = "/data/system/gesture.key";	 Catch:{ all -> 0x0048 }
        r3 = "/data/system/gatekeeper.password.key";	 Catch:{ all -> 0x0048 }
        r4 = "/data/system/gatekeeper.gesture.key";	 Catch:{ all -> 0x0048 }
        r5 = "/data/system/gatekeeper.pattern.key";	 Catch:{ all -> 0x0048 }
        r7 = new java.lang.String[]{r7, r2, r3, r4, r5};	 Catch:{ all -> 0x0048 }
        r2 = 0;	 Catch:{ all -> 0x0048 }
    L_0x0022:
        r3 = 5;	 Catch:{ all -> 0x0048 }
        if (r2 >= r3) goto L_0x0039;	 Catch:{ all -> 0x0048 }
    L_0x0025:
        r3 = r7[r2];	 Catch:{ all -> 0x0048 }
        r4 = -1;
        r6 = new java.io.File;	 Catch:{ all -> 0x0032 }
        r6.<init>(r3);	 Catch:{ all -> 0x0032 }
        r4 = r6.lastModified();	 Catch:{ all -> 0x0032 }
    L_0x0032:
        r0 = java.lang.Math.max(r4, r0);	 Catch:{ all -> 0x0048 }
        r2 = r2 + 1;	 Catch:{ all -> 0x0048 }
        goto L_0x0022;	 Catch:{ all -> 0x0048 }
    L_0x0039:
        r7 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0048 }
        r2 = "1:";	 Catch:{ all -> 0x0048 }
        r7.<init>(r2);	 Catch:{ all -> 0x0048 }
        r7.append(r0);	 Catch:{ all -> 0x0048 }
        r7 = r7.toString();	 Catch:{ all -> 0x0048 }
        return r7;
    L_0x0048:
        r7 = "";
        return r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.r(android.content.Context):java.lang.String");
    }

    public static java.lang.String s() {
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
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "00";
        r1.append(r2);
        r2 = ":";
        r1.append(r2);
        r1 = r1.toString();
        r0.append(r1);
        r1 = new java.util.LinkedHashMap;
        r1.<init>();
        r2 = "generic";
        r3 = "BRAND";
        r1.put(r3, r2);
        r3 = "BOARD";
        r4 = "unknown";
        r1.put(r3, r4);
        r3 = "DEVICE";
        r1.put(r3, r2);
        r2 = "HARDWARE";
        r3 = "goldfish";
        r1.put(r2, r3);
        r2 = "sdk";
        r3 = "PRODUCT";
        r1.put(r3, r2);
        r3 = "MODEL";
        r1.put(r3, r2);
        r2 = r1.keySet();
        r2 = r2.iterator();
    L_0x004e:
        r3 = r2.hasNext();
        if (r3 == 0) goto L_0x0083;
    L_0x0054:
        r3 = r2.next();
        r3 = (java.lang.String) r3;
        r4 = 48;
        r5 = android.os.Build.class;	 Catch:{ all -> 0x007f }
        r5 = r5.getField(r3);	 Catch:{ all -> 0x007f }
        r6 = 0;	 Catch:{ all -> 0x007f }
        r5 = r5.get(r6);	 Catch:{ all -> 0x007f }
        r5 = (java.lang.String) r5;	 Catch:{ all -> 0x007f }
        r3 = r1.get(r3);	 Catch:{ all -> 0x007f }
        r3 = (java.lang.String) r3;	 Catch:{ all -> 0x007f }
        if (r5 == 0) goto L_0x0075;	 Catch:{ all -> 0x007f }
    L_0x0071:
        r6 = r5.toLowerCase();	 Catch:{ all -> 0x007f }
    L_0x0075:
        if (r6 == 0) goto L_0x007f;	 Catch:{ all -> 0x007f }
    L_0x0077:
        r3 = r6.contains(r3);	 Catch:{ all -> 0x007f }
        if (r3 == 0) goto L_0x007f;
    L_0x007d:
        r4 = 49;
    L_0x007f:
        r0.append(r4);
        goto L_0x004e;
    L_0x0083:
        r0 = r0.toString();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.s():java.lang.String");
    }

    public static java.lang.String s(android.content.Context r3) {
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
        r0 = new android.content.IntentFilter;	 Catch:{ all -> 0x003f }
        r1 = "android.intent.action.BATTERY_CHANGED";	 Catch:{ all -> 0x003f }
        r0.<init>(r1);	 Catch:{ all -> 0x003f }
        r1 = 0;	 Catch:{ all -> 0x003f }
        r3 = r3.registerReceiver(r1, r0);	 Catch:{ all -> 0x003f }
        r0 = "level";	 Catch:{ all -> 0x003f }
        r1 = -1;	 Catch:{ all -> 0x003f }
        r0 = r3.getIntExtra(r0, r1);	 Catch:{ all -> 0x003f }
        r2 = "status";	 Catch:{ all -> 0x003f }
        r3 = r3.getIntExtra(r2, r1);	 Catch:{ all -> 0x003f }
        r1 = 2;	 Catch:{ all -> 0x003f }
        if (r3 == r1) goto L_0x0022;	 Catch:{ all -> 0x003f }
    L_0x001c:
        r1 = 5;	 Catch:{ all -> 0x003f }
        if (r3 != r1) goto L_0x0020;	 Catch:{ all -> 0x003f }
    L_0x001f:
        goto L_0x0022;	 Catch:{ all -> 0x003f }
    L_0x0020:
        r3 = 0;	 Catch:{ all -> 0x003f }
        goto L_0x0023;	 Catch:{ all -> 0x003f }
    L_0x0022:
        r3 = 1;	 Catch:{ all -> 0x003f }
    L_0x0023:
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x003f }
        r1.<init>();	 Catch:{ all -> 0x003f }
        if (r3 == 0) goto L_0x002d;	 Catch:{ all -> 0x003f }
    L_0x002a:
        r3 = "1";	 Catch:{ all -> 0x003f }
        goto L_0x002f;	 Catch:{ all -> 0x003f }
    L_0x002d:
        r3 = "0";	 Catch:{ all -> 0x003f }
    L_0x002f:
        r1.append(r3);	 Catch:{ all -> 0x003f }
        r3 = ":";	 Catch:{ all -> 0x003f }
        r1.append(r3);	 Catch:{ all -> 0x003f }
        r1.append(r0);	 Catch:{ all -> 0x003f }
        r3 = r1.toString();	 Catch:{ all -> 0x003f }
        return r3;
    L_0x003f:
        r3 = "";
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.s(android.content.Context):java.lang.String");
    }

    public static String t() {
        StringBuilder stringBuilder = new StringBuilder();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("00");
        stringBuilder2.append(":");
        stringBuilder.append(stringBuilder2.toString());
        Map linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("ro.hardware", "goldfish");
        linkedHashMap.put("ro.kernel.qemu", "1");
        String str = "generic";
        linkedHashMap.put("ro.product.device", str);
        String str2 = "sdk";
        linkedHashMap.put("ro.product.model", str2);
        linkedHashMap.put("ro.product.brand", str);
        linkedHashMap.put("ro.product.name", str2);
        linkedHashMap.put("ro.build.fingerprint", "test-keys");
        linkedHashMap.put("ro.product.manufacturer", "unknow");
        for (String str22 : linkedHashMap.keySet()) {
            char c = '0';
            String str3 = (String) linkedHashMap.get(str22);
            str22 = a.b(str22, "");
            if (str22 != null && str22.contains(str3)) {
                c = '1';
            }
            stringBuilder.append(c);
        }
        return stringBuilder.toString();
    }

    private static java.lang.String t(android.content.Context r3) {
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
        r0 = "android.permission.ACCESS_NETWORK_STATE";
        r0 = a(r3, r0);
        if (r0 == 0) goto L_0x000b;
    L_0x0008:
        r3 = "";
        return r3;
    L_0x000b:
        r0 = 0;
        r1 = "connectivity";	 Catch:{ all -> 0x0070 }
        r3 = r3.getSystemService(r1);	 Catch:{ all -> 0x0070 }
        r3 = (android.net.ConnectivityManager) r3;	 Catch:{ all -> 0x0070 }
        r3 = r3.getActiveNetworkInfo();	 Catch:{ all -> 0x0070 }
        if (r3 != 0) goto L_0x001b;	 Catch:{ all -> 0x0070 }
    L_0x001a:
        goto L_0x0070;	 Catch:{ all -> 0x0070 }
    L_0x001b:
        r1 = r3.getType();	 Catch:{ all -> 0x0070 }
        r2 = 1;	 Catch:{ all -> 0x0070 }
        if (r1 != r2) goto L_0x0025;	 Catch:{ all -> 0x0070 }
    L_0x0022:
        r0 = "WIFI";	 Catch:{ all -> 0x0070 }
        goto L_0x0070;	 Catch:{ all -> 0x0070 }
    L_0x0025:
        r1 = r3.getType();	 Catch:{ all -> 0x0070 }
        if (r1 != 0) goto L_0x0070;	 Catch:{ all -> 0x0070 }
    L_0x002b:
        r3 = r3.getSubtype();	 Catch:{ all -> 0x0070 }
        r1 = 4;	 Catch:{ all -> 0x0070 }
        if (r3 == r1) goto L_0x006e;	 Catch:{ all -> 0x0070 }
    L_0x0032:
        if (r3 == r2) goto L_0x006e;	 Catch:{ all -> 0x0070 }
    L_0x0034:
        r1 = 2;	 Catch:{ all -> 0x0070 }
        if (r3 == r1) goto L_0x006e;	 Catch:{ all -> 0x0070 }
    L_0x0037:
        r1 = 7;	 Catch:{ all -> 0x0070 }
        if (r3 == r1) goto L_0x006e;	 Catch:{ all -> 0x0070 }
    L_0x003a:
        r1 = 11;	 Catch:{ all -> 0x0070 }
        if (r3 != r1) goto L_0x003f;	 Catch:{ all -> 0x0070 }
    L_0x003e:
        goto L_0x006e;	 Catch:{ all -> 0x0070 }
    L_0x003f:
        r1 = 3;	 Catch:{ all -> 0x0070 }
        if (r3 == r1) goto L_0x006b;	 Catch:{ all -> 0x0070 }
    L_0x0042:
        r1 = 5;	 Catch:{ all -> 0x0070 }
        if (r3 == r1) goto L_0x006b;	 Catch:{ all -> 0x0070 }
    L_0x0045:
        r1 = 6;	 Catch:{ all -> 0x0070 }
        if (r3 == r1) goto L_0x006b;	 Catch:{ all -> 0x0070 }
    L_0x0048:
        r1 = 8;	 Catch:{ all -> 0x0070 }
        if (r3 == r1) goto L_0x006b;	 Catch:{ all -> 0x0070 }
    L_0x004c:
        r1 = 9;	 Catch:{ all -> 0x0070 }
        if (r3 == r1) goto L_0x006b;	 Catch:{ all -> 0x0070 }
    L_0x0050:
        r1 = 10;	 Catch:{ all -> 0x0070 }
        if (r3 == r1) goto L_0x006b;	 Catch:{ all -> 0x0070 }
    L_0x0054:
        r1 = 12;	 Catch:{ all -> 0x0070 }
        if (r3 == r1) goto L_0x006b;	 Catch:{ all -> 0x0070 }
    L_0x0058:
        r1 = 14;	 Catch:{ all -> 0x0070 }
        if (r3 == r1) goto L_0x006b;	 Catch:{ all -> 0x0070 }
    L_0x005c:
        r1 = 15;	 Catch:{ all -> 0x0070 }
        if (r3 != r1) goto L_0x0061;	 Catch:{ all -> 0x0070 }
    L_0x0060:
        goto L_0x006b;	 Catch:{ all -> 0x0070 }
    L_0x0061:
        r1 = 13;	 Catch:{ all -> 0x0070 }
        if (r3 != r1) goto L_0x0068;	 Catch:{ all -> 0x0070 }
    L_0x0065:
        r0 = "4G";	 Catch:{ all -> 0x0070 }
        goto L_0x0070;	 Catch:{ all -> 0x0070 }
    L_0x0068:
        r0 = "UNKNOW";	 Catch:{ all -> 0x0070 }
        goto L_0x0070;	 Catch:{ all -> 0x0070 }
    L_0x006b:
        r0 = "3G";	 Catch:{ all -> 0x0070 }
        goto L_0x0070;	 Catch:{ all -> 0x0070 }
    L_0x006e:
        r0 = "2G";	 Catch:{ all -> 0x0070 }
    L_0x0070:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.t(android.content.Context):java.lang.String");
    }

    private static java.lang.String u() {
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
        r0 = "02:00:00:00:00:00";
        r1 = java.net.NetworkInterface.getNetworkInterfaces();	 Catch:{ all -> 0x006d }
        r1 = java.util.Collections.list(r1);	 Catch:{ all -> 0x006d }
        if (r1 == 0) goto L_0x006d;	 Catch:{ all -> 0x006d }
    L_0x000c:
        r1 = r1.iterator();	 Catch:{ all -> 0x006d }
    L_0x0010:
        r2 = r1.hasNext();	 Catch:{ all -> 0x006d }
        if (r2 == 0) goto L_0x006d;	 Catch:{ all -> 0x006d }
    L_0x0016:
        r2 = r1.next();	 Catch:{ all -> 0x006d }
        r2 = (java.net.NetworkInterface) r2;	 Catch:{ all -> 0x006d }
        if (r2 == 0) goto L_0x0010;	 Catch:{ all -> 0x006d }
    L_0x001e:
        r3 = r2.getName();	 Catch:{ all -> 0x006d }
        if (r3 == 0) goto L_0x0010;	 Catch:{ all -> 0x006d }
    L_0x0024:
        r3 = r2.getName();	 Catch:{ all -> 0x006d }
        r4 = "wlan0";	 Catch:{ all -> 0x006d }
        r3 = r3.equalsIgnoreCase(r4);	 Catch:{ all -> 0x006d }
        if (r3 == 0) goto L_0x0010;	 Catch:{ all -> 0x006d }
    L_0x0031:
        r1 = r2.getHardwareAddress();	 Catch:{ all -> 0x006d }
        if (r1 != 0) goto L_0x0038;	 Catch:{ all -> 0x006d }
    L_0x0037:
        return r0;	 Catch:{ all -> 0x006d }
    L_0x0038:
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x006d }
        r2.<init>();	 Catch:{ all -> 0x006d }
        r3 = r1.length;	 Catch:{ all -> 0x006d }
        r4 = 0;	 Catch:{ all -> 0x006d }
        r5 = 0;	 Catch:{ all -> 0x006d }
    L_0x0040:
        r6 = 1;	 Catch:{ all -> 0x006d }
        if (r5 >= r3) goto L_0x005b;	 Catch:{ all -> 0x006d }
    L_0x0043:
        r7 = r1[r5];	 Catch:{ all -> 0x006d }
        r8 = "%02X:";	 Catch:{ all -> 0x006d }
        r6 = new java.lang.Object[r6];	 Catch:{ all -> 0x006d }
        r7 = r7 & 255;	 Catch:{ all -> 0x006d }
        r7 = java.lang.Integer.valueOf(r7);	 Catch:{ all -> 0x006d }
        r6[r4] = r7;	 Catch:{ all -> 0x006d }
        r6 = java.lang.String.format(r8, r6);	 Catch:{ all -> 0x006d }
        r2.append(r6);	 Catch:{ all -> 0x006d }
        r5 = r5 + 1;	 Catch:{ all -> 0x006d }
        goto L_0x0040;	 Catch:{ all -> 0x006d }
    L_0x005b:
        r1 = r2.length();	 Catch:{ all -> 0x006d }
        if (r1 <= 0) goto L_0x0069;	 Catch:{ all -> 0x006d }
    L_0x0061:
        r1 = r2.length();	 Catch:{ all -> 0x006d }
        r1 = r1 - r6;	 Catch:{ all -> 0x006d }
        r2.deleteCharAt(r1);	 Catch:{ all -> 0x006d }
    L_0x0069:
        r0 = r2.toString();	 Catch:{ all -> 0x006d }
    L_0x006d:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.u():java.lang.String");
    }

    private static java.lang.String v() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.alipay.security.mobile.module.b.b.v():java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = "/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq";
        r1 = 0;
        r2 = new java.io.FileReader;
        r2.<init>(r0);
        r0 = new java.io.BufferedReader;
        r3 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;
        r0.<init>(r2, r3);
        r1 = r0.readLine();
        r3 = com.alipay.security.mobile.module.a.a.a(r1);
        if (r3 != 0) goto L_0x0024;
        r1 = r1.trim();
        r0.close();
    L_0x0020:
        r2.close();
    L_0x0023:
        return r1;
        r0.close();
    L_0x0027:
        r2.close();
        goto L_0x0038;
    L_0x002b:
        r1 = r0;
        goto L_0x002e;
    L_0x002d:
        r2 = r1;
    L_0x002e:
        if (r1 == 0) goto L_0x0035;
        r1.close();
        goto L_0x0035;
        if (r2 == 0) goto L_0x0038;
        goto L_0x0027;
    L_0x0038:
        r0 = "";
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.v():java.lang.String");
    }

    private static java.lang.String w() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.alipay.security.mobile.module.b.b.w():java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = "/proc/cpuinfo";
        r1 = "";
        r2 = 0;
        r3 = new java.io.FileReader;
        r3.<init>(r0);
        r0 = new java.io.BufferedReader;
        r4 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;
        r0.<init>(r3, r4);
        r2 = r0.readLine();
        if (r2 == 0) goto L_0x003a;
        r4 = com.alipay.security.mobile.module.a.a.a(r2);
        if (r4 != 0) goto L_0x0011;
        r4 = ":";
        r2 = r2.split(r4);
        if (r2 == 0) goto L_0x0011;
        r4 = r2.length;
        r5 = 1;
        if (r4 <= r5) goto L_0x0011;
        r4 = 0;
        r4 = r2[r4];
        r6 = "BogoMIPS";
        r4 = r4.contains(r6);
        if (r4 == 0) goto L_0x0011;
        r2 = r2[r5];
        r1 = r2.trim();
        r3.close();
        r0.close();
        goto L_0x0052;
        r2 = r0;
        goto L_0x0046;
        goto L_0x0046;
    L_0x0045:
        r3 = r2;
        if (r3 == 0) goto L_0x004d;
        r3.close();
        goto L_0x004d;
        if (r2 == 0) goto L_0x0052;
        r2.close();
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.w():java.lang.String");
    }

    private static java.lang.String x() {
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
        r0 = java.net.NetworkInterface.getNetworkInterfaces();	 Catch:{ all -> 0x0033 }
    L_0x0004:
        r1 = r0.hasMoreElements();	 Catch:{ all -> 0x0033 }
        if (r1 == 0) goto L_0x0033;	 Catch:{ all -> 0x0033 }
    L_0x000a:
        r1 = r0.nextElement();	 Catch:{ all -> 0x0033 }
        r1 = (java.net.NetworkInterface) r1;	 Catch:{ all -> 0x0033 }
        r1 = r1.getInetAddresses();	 Catch:{ all -> 0x0033 }
    L_0x0014:
        r2 = r1.hasMoreElements();	 Catch:{ all -> 0x0033 }
        if (r2 == 0) goto L_0x0004;	 Catch:{ all -> 0x0033 }
    L_0x001a:
        r2 = r1.nextElement();	 Catch:{ all -> 0x0033 }
        r2 = (java.net.InetAddress) r2;	 Catch:{ all -> 0x0033 }
        r3 = r2.isLoopbackAddress();	 Catch:{ all -> 0x0033 }
        if (r3 != 0) goto L_0x0014;	 Catch:{ all -> 0x0033 }
    L_0x0026:
        r3 = r2 instanceof java.net.Inet4Address;	 Catch:{ all -> 0x0033 }
        if (r3 == 0) goto L_0x0014;	 Catch:{ all -> 0x0033 }
    L_0x002a:
        r0 = r2.getHostAddress();	 Catch:{ all -> 0x0033 }
        r0 = r0.toString();	 Catch:{ all -> 0x0033 }
        return r0;
    L_0x0033:
        r0 = "";
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.x():java.lang.String");
    }

    public final java.lang.String e() {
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
        r2 = this;
        r0 = new java.io.File;	 Catch:{ all -> 0x0016 }
        r1 = "/sys/devices/system/cpu/";	 Catch:{ all -> 0x0016 }
        r0.<init>(r1);	 Catch:{ all -> 0x0016 }
        r1 = new com.alipay.security.mobile.module.b.c;	 Catch:{ all -> 0x0016 }
        r1.<init>(r2);	 Catch:{ all -> 0x0016 }
        r0 = r0.listFiles(r1);	 Catch:{ all -> 0x0016 }
        r0 = r0.length;	 Catch:{ all -> 0x0016 }
        r0 = java.lang.String.valueOf(r0);	 Catch:{ all -> 0x0016 }
        return r0;
    L_0x0016:
        r0 = "1";
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.b.b.e():java.lang.String");
    }
}
