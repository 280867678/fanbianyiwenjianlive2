package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.utils.UMConstant;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.umeng.commonsdk.internal.utils.l */
/* loaded from: classes.dex */
public class UMProbe {

    /* renamed from: a */
    public static final String f4185a = "UM_PROBE_DATA";

    /* renamed from: b */
    public static final String f4186b = "_dsk_s";

    /* renamed from: c */
    public static final String f4187c = "_thm_z";

    /* renamed from: d */
    public static final String f4188d = "_gdf_r";

    /* renamed from: e */
    private static Object f4189e = new Object();

    /* renamed from: b */
    public static void m10782b(final Context context) {
        if (!m10779c(context)) {
            final String[] strArr = {IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN, IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN, IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN};
            new Thread() { // from class: com.umeng.commonsdk.internal.utils.l.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    super.run();
                    try {
                        if (FieldManager.allow(UMConstant.f4822L)) {
                            strArr[0] = UMProbe.m10780c();
                        }
                        if (FieldManager.allow(UMConstant.f4823M)) {
                            strArr[1] = UMProbe.m10787a();
                        }
                        if (FieldManager.allow(UMConstant.f4824N)) {
                            strArr[2] = UMProbe.m10783b();
                        }
                        ULog.m10328i("diskType = " + strArr[0] + "; ThremalZone = " + strArr[1] + "; GoldFishRc = " + strArr[2]);
                        UMProbe.m10781b(context, strArr);
                    } catch (Throwable th) {
                        UMCrashManager.reportCrash(context, th);
                    }
                }
            }.start();
        }
    }

    /* renamed from: c */
    public static boolean m10779c(Context context) {
        SharedPreferences sharedPreferences;
        return (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(f4185a, 0)) == null || TextUtils.isEmpty(sharedPreferences.getString(f4186b, ""))) ? false : true;
    }

    /* renamed from: a */
    public static String m10786a(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f4185a, 0);
            if (sharedPreferences == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            synchronized (f4189e) {
                jSONObject.put(f4186b, sharedPreferences.getString(f4186b, ""));
                jSONObject.put(f4187c, sharedPreferences.getString(f4187c, ""));
                jSONObject.put(f4188d, sharedPreferences.getString(f4188d, ""));
            }
            return jSONObject.toString();
        } catch (Exception e) {
            UMCrashManager.reportCrash(context, e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m10781b(Context context, String[] strArr) {
        SharedPreferences sharedPreferences;
        if (context != null && (sharedPreferences = context.getApplicationContext().getSharedPreferences(f4185a, 0)) != null) {
            synchronized (f4189e) {
                sharedPreferences.edit().putString(f4186b, strArr[0]).putString(f4187c, strArr[1]).putString(f4188d, strArr[2]).commit();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m10780c() {
        /*
            r0 = 0
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L34
            java.io.FileReader r2 = new java.io.FileReader     // Catch: java.lang.Throwable -> L34
            java.lang.String r3 = "/proc/diskstats"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L34
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L34
        Ld:
            java.lang.String r0 = r1.readLine()     // Catch: java.lang.Throwable -> L33
            java.lang.String r2 = "mtd"
            java.lang.String r3 = "sda"
            java.lang.String r4 = "mmcblk"
            if (r0 == 0) goto L30
            boolean r5 = r0.contains(r4)     // Catch: java.lang.Throwable -> L33
            if (r5 == 0) goto L21
            r2 = r4
            goto L37
        L21:
            boolean r4 = r0.contains(r3)     // Catch: java.lang.Throwable -> L33
            if (r4 == 0) goto L29
            r2 = r3
            goto L37
        L29:
            boolean r0 = r0.contains(r2)     // Catch: java.lang.Throwable -> L33
            if (r0 == 0) goto Ld
            goto L37
        L30:
            java.lang.String r2 = "unknown"
            goto L37
        L33:
            r0 = r1
        L34:
            java.lang.String r2 = "noper"
            r1 = r0
        L37:
            if (r1 == 0) goto L3c
            r1.close()     // Catch: java.lang.Throwable -> L3c
        L3c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.internal.utils.UMProbe.m10780c():java.lang.String");
    }

    /* renamed from: b */
    public static String m10783b() {
        int i;
        try {
            i = m10784a("ls /", "goldfish");
        } catch (Throwable unused) {
            i = -1;
        }
        if (i > 0) {
            return "goldfish";
        }
        return i < 0 ? "noper" : IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN;
    }

    /* renamed from: a */
    public static int m10784a(String str, String str2) {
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

    /* renamed from: a */
    public static String m10787a() {
        int i;
        try {
            i = m10784a("ls /sys/class/thermal", "thermal_zone");
        } catch (Throwable unused) {
            i = -1;
        }
        if (i > 0) {
            return "thermal_zone";
        }
        return i < 0 ? "noper" : IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN;
    }
}
