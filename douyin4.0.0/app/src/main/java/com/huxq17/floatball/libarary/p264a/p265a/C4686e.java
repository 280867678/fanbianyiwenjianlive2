package com.huxq17.floatball.libarary.p264a.p265a;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: RomUtils.java */
/* renamed from: com.huxq17.floatball.libarary.a.a.e */
/* loaded from: classes2.dex */
public class C4686e {

    /* renamed from: a */
    private static final String f26563a = "RomUtils";

    /* renamed from: a */
    public static double m14828a() {
        try {
            String a = m14827a("ro.build.version.emui");
            return Double.parseDouble(a.substring(a.indexOf("_") + 1));
        } catch (Exception e) {
            e.printStackTrace();
            return 4.0d;
        }
    }

    /* renamed from: b */
    public static int m14826b() {
        String a = m14827a("ro.miui.ui.version.name");
        if (a == null) {
            return -1;
        }
        try {
            return Integer.parseInt(a.substring(1));
        } catch (Exception unused) {
            Log.e(f26563a, "get miui version code error, version : " + a);
            return -1;
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x006a: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:20:0x006a */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m14827a(java.lang.String r6) {
        /*
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: all -> 0x0040, IOException -> 0x0042
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: all -> 0x0040, IOException -> 0x0042
            r2.<init>()     // Catch: all -> 0x0040, IOException -> 0x0042
            java.lang.String r3 = "getprop "
            r2.append(r3)     // Catch: all -> 0x0040, IOException -> 0x0042
            r2.append(r6)     // Catch: all -> 0x0040, IOException -> 0x0042
            java.lang.String r2 = r2.toString()     // Catch: all -> 0x0040, IOException -> 0x0042
            java.lang.Process r1 = r1.exec(r2)     // Catch: all -> 0x0040, IOException -> 0x0042
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: all -> 0x0040, IOException -> 0x0042
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: all -> 0x0040, IOException -> 0x0042
            java.io.InputStream r1 = r1.getInputStream()     // Catch: all -> 0x0040, IOException -> 0x0042
            r3.<init>(r1)     // Catch: all -> 0x0040, IOException -> 0x0042
            r1 = 1024(0x400, float:1.435E-42)
            r2.<init>(r3, r1)     // Catch: all -> 0x0040, IOException -> 0x0042
            java.lang.String r1 = r2.readLine()     // Catch: IOException -> 0x003e, all -> 0x0069
            r2.close()     // Catch: IOException -> 0x003e, all -> 0x0069
            r2.close()     // Catch: IOException -> 0x0035
            goto L_0x003d
        L_0x0035:
            r6 = move-exception
            java.lang.String r0 = "RomUtils"
            java.lang.String r2 = "Exception while closing InputStream"
            android.util.Log.e(r0, r2, r6)
        L_0x003d:
            return r1
        L_0x003e:
            r1 = move-exception
            goto L_0x0044
        L_0x0040:
            r6 = move-exception
            goto L_0x006b
        L_0x0042:
            r1 = move-exception
            r2 = r0
        L_0x0044:
            java.lang.String r3 = "RomUtils"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x0069
            r4.<init>()     // Catch: all -> 0x0069
            java.lang.String r5 = "Unable to read sysprop "
            r4.append(r5)     // Catch: all -> 0x0069
            r4.append(r6)     // Catch: all -> 0x0069
            java.lang.String r6 = r4.toString()     // Catch: all -> 0x0069
            android.util.Log.e(r3, r6, r1)     // Catch: all -> 0x0069
            if (r2 == 0) goto L_0x0068
            r2.close()     // Catch: IOException -> 0x0060
            goto L_0x0068
        L_0x0060:
            r6 = move-exception
            java.lang.String r1 = "RomUtils"
            java.lang.String r2 = "Exception while closing InputStream"
            android.util.Log.e(r1, r2, r6)
        L_0x0068:
            return r0
        L_0x0069:
            r6 = move-exception
            r0 = r2
        L_0x006b:
            if (r0 == 0) goto L_0x0079
            r0.close()     // Catch: IOException -> 0x0071
            goto L_0x0079
        L_0x0071:
            r0 = move-exception
            java.lang.String r1 = "RomUtils"
            java.lang.String r2 = "Exception while closing InputStream"
            android.util.Log.e(r1, r2, r0)
        L_0x0079:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huxq17.floatball.libarary.p264a.p265a.C4686e.m14827a(java.lang.String):java.lang.String");
    }

    /* renamed from: c */
    public static boolean m14825c() {
        return Build.MANUFACTURER.contains("HUAWEI");
    }

    /* renamed from: d */
    public static boolean m14824d() {
        return !TextUtils.isEmpty(m14827a("ro.miui.ui.version.name"));
    }

    /* renamed from: e */
    public static boolean m14823e() {
        String a = m14827a("ro.build.display.id");
        if (TextUtils.isEmpty(a)) {
            return false;
        }
        return a.contains("flyme") || a.toLowerCase().contains("flyme");
    }

    /* renamed from: f */
    public static boolean m14822f() {
        return Build.MANUFACTURER.contains("QiKU") || Build.MANUFACTURER.contains("360");
    }
}
