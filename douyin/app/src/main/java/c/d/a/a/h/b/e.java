package c.d.a.a.h.b;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: RomUtils.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static final String f2770a = "RomUtils";

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0064: MOVE  (r2 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:20:0x0064 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(java.lang.String r7) {
        /*
            java.lang.String r0 = "Exception while closing InputStream"
            java.lang.String r1 = "RomUtils"
            r2 = 0
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()     // Catch: all -> 0x0040, IOException -> 0x0042
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x0040, IOException -> 0x0042
            r4.<init>()     // Catch: all -> 0x0040, IOException -> 0x0042
            java.lang.String r5 = "getprop "
            r4.append(r5)     // Catch: all -> 0x0040, IOException -> 0x0042
            r4.append(r7)     // Catch: all -> 0x0040, IOException -> 0x0042
            java.lang.String r4 = r4.toString()     // Catch: all -> 0x0040, IOException -> 0x0042
            java.lang.Process r3 = r3.exec(r4)     // Catch: all -> 0x0040, IOException -> 0x0042
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: all -> 0x0040, IOException -> 0x0042
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch: all -> 0x0040, IOException -> 0x0042
            java.io.InputStream r3 = r3.getInputStream()     // Catch: all -> 0x0040, IOException -> 0x0042
            r5.<init>(r3)     // Catch: all -> 0x0040, IOException -> 0x0042
            r3 = 1024(0x400, float:1.435E-42)
            r4.<init>(r5, r3)     // Catch: all -> 0x0040, IOException -> 0x0042
            java.lang.String r3 = r4.readLine()     // Catch: IOException -> 0x003e, all -> 0x0063
            r4.close()     // Catch: IOException -> 0x003e, all -> 0x0063
            r4.close()     // Catch: IOException -> 0x0039
            goto L_0x003d
        L_0x0039:
            r7 = move-exception
            android.util.Log.e(r1, r0, r7)
        L_0x003d:
            return r3
        L_0x003e:
            r3 = move-exception
            goto L_0x0044
        L_0x0040:
            r7 = move-exception
            goto L_0x0065
        L_0x0042:
            r3 = move-exception
            r4 = r2
        L_0x0044:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: all -> 0x0063
            r5.<init>()     // Catch: all -> 0x0063
            java.lang.String r6 = "Unable to read sysprop "
            r5.append(r6)     // Catch: all -> 0x0063
            r5.append(r7)     // Catch: all -> 0x0063
            java.lang.String r7 = r5.toString()     // Catch: all -> 0x0063
            android.util.Log.e(r1, r7, r3)     // Catch: all -> 0x0063
            if (r4 == 0) goto L_0x0062
            r4.close()     // Catch: IOException -> 0x005e
            goto L_0x0062
        L_0x005e:
            r7 = move-exception
            android.util.Log.e(r1, r0, r7)
        L_0x0062:
            return r2
        L_0x0063:
            r7 = move-exception
            r2 = r4
        L_0x0065:
            if (r2 == 0) goto L_0x006f
            r2.close()     // Catch: IOException -> 0x006b
            goto L_0x006f
        L_0x006b:
            r2 = move-exception
            android.util.Log.e(r1, r0, r2)
        L_0x006f:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.a.a.h.b.e.a(java.lang.String):java.lang.String");
    }

    public static boolean b() {
        return Build.MANUFACTURER.contains("HUAWEI");
    }

    public static boolean c() {
        String a2 = a("ro.build.display.id");
        if (TextUtils.isEmpty(a2)) {
            return false;
        }
        return a2.contains("flyme") || a2.toLowerCase().contains("flyme");
    }

    public static boolean d() {
        return !TextUtils.isEmpty(a("ro.miui.ui.version.name"));
    }

    public static double e() {
        try {
            String a2 = a("ro.build.version.emui");
            return Double.parseDouble(a2.substring(a2.indexOf("_") + 1));
        } catch (Exception e) {
            e.printStackTrace();
            return 4.0d;
        }
    }

    public static int f() {
        String a2 = a("ro.miui.ui.version.name");
        if (a2 == null) {
            return -1;
        }
        try {
            return Integer.parseInt(a2.substring(1));
        } catch (Exception unused) {
            Log.e(f2770a, "get miui version code error, version : " + a2);
            return -1;
        }
    }

    public static boolean a() {
        return Build.MANUFACTURER.contains("QiKU") || Build.MANUFACTURER.contains("360");
    }
}
