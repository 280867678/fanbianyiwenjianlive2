package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.ULog;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.umeng.commonsdk.internal.utils.l */
/* loaded from: classes2.dex */
public class UMProbe {

    /* renamed from: a */
    public static Object f34496a = new Object();

    /* renamed from: b */
    public static void m6963b(Context context, String[] strArr) {
        SharedPreferences sharedPreferences;
        if (context != null && (sharedPreferences = context.getApplicationContext().getSharedPreferences("UM_PROBE_DATA", 0)) != null) {
            synchronized (f34496a) {
                sharedPreferences.edit().putString("_dsk_s", strArr[0]).putString("_thm_z", strArr[1]).putString("_gdf_r", strArr[2]).commit();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0038 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m6962c() {
        /*
            r0 = 0
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L33
            java.io.FileReader r2 = new java.io.FileReader     // Catch: java.lang.Throwable -> L33
            java.lang.String r3 = "/proc/diskstats"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L33
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L33
        Ld:
            java.lang.String r0 = r1.readLine()     // Catch: java.lang.Throwable -> L34
            java.lang.String r2 = "mtd"
            java.lang.String r3 = "sda"
            java.lang.String r4 = "mmcblk"
            if (r0 == 0) goto L30
            boolean r5 = r0.contains(r4)     // Catch: java.lang.Throwable -> L34
            if (r5 == 0) goto L21
            r2 = r4
            goto L36
        L21:
            boolean r4 = r0.contains(r3)     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L29
            r2 = r3
            goto L36
        L29:
            boolean r0 = r0.contains(r2)     // Catch: java.lang.Throwable -> L34
            if (r0 == 0) goto Ld
            goto L36
        L30:
            java.lang.String r2 = "unknown"
            goto L36
        L33:
            r1 = r0
        L34:
            java.lang.String r2 = "noper"
        L36:
            if (r1 == 0) goto L3b
            r1.close()     // Catch: java.lang.Throwable -> L3b
        L3b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.internal.utils.UMProbe.m6962c():java.lang.String");
    }

    /* renamed from: a */
    public static void m6968a(final Context context) {
        if (!m6964b(context)) {
            final String[] strArr = {IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN, IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN, IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN};
            new Thread() { // from class: com.umeng.commonsdk.internal.utils.l.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    super.run();
                    try {
                        if (FieldManager.m7128b("inner_gdf_r")) {
                            strArr[0] = UMProbe.m6962c();
                        }
                        if (FieldManager.m7128b("inner_thm_z")) {
                            strArr[1] = UMProbe.m6969a();
                        }
                        if (FieldManager.m7128b("inner_dsk_s")) {
                            strArr[2] = UMProbe.m6965b();
                        }
                        ULog.m6599c("diskType = " + strArr[0] + "; ThremalZone = " + strArr[1] + "; GoldFishRc = " + strArr[2]);
                        UMProbe.m6963b(context, strArr);
                    } catch (Throwable th) {
                        UMCrashManager.m7016a(context, th);
                    }
                }
            }.start();
        }
    }

    /* renamed from: a */
    public static int m6966a(String str, String str2) throws IOException {
        int i;
        Process exec = Runtime.getRuntime().exec(str);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(exec.getInputStream()));
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                if (readLine.contains(str2)) {
                    i = 1;
                    break;
                }
            } else {
                i = -1;
                break;
            }
        }
        try {
            if (exec.waitFor() != 0) {
                return -1;
            }
            return i;
        } catch (InterruptedException unused) {
            return -1;
        }
    }

    /* renamed from: b */
    public static boolean m6964b(Context context) {
        SharedPreferences sharedPreferences;
        return (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences("UM_PROBE_DATA", 0)) == null || TextUtils.isEmpty(sharedPreferences.getString("_dsk_s", ""))) ? false : true;
    }

    /* renamed from: b */
    public static String m6965b() {
        int i;
        try {
            i = m6966a("ls /", "goldfish");
        } catch (Throwable unused) {
            i = -1;
        }
        if (i > 0) {
            return "goldfish";
        }
        return i < 0 ? "noper" : IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN;
    }

    /* renamed from: a */
    public static String m6969a() {
        int i;
        try {
            i = m6966a("ls /sys/class/thermal", "thermal_zone");
        } catch (Throwable unused) {
            i = -1;
        }
        if (i > 0) {
            return "thermal_zone";
        }
        return i < 0 ? "noper" : IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN;
    }
}
