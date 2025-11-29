package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.proguard.C16030ag;
import com.umeng.commonsdk.statistics.p407a.C16138j;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.internal.utils.p */
/* loaded from: classes5.dex */
public class C16018p {

    /* renamed from: a */
    public static final String f49735a = "UM_PROBE_DATA";

    /* renamed from: b */
    public static final String f49736b = "_dsk_s";

    /* renamed from: c */
    public static final String f49737c = "_thm_z";

    /* renamed from: d */
    public static final String f49738d = "_gdf_r";

    /* renamed from: e */
    private static Object f49739e = new Object();

    /* renamed from: a */
    public static String m24459a(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f49735a, 0);
            if (sharedPreferences == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            synchronized (f49739e) {
                jSONObject.put(f49736b, sharedPreferences.getString(f49736b, ""));
                jSONObject.put(f49737c, sharedPreferences.getString(f49737c, ""));
                jSONObject.put(f49738d, sharedPreferences.getString(f49738d, ""));
            }
            return jSONObject.toString();
        } catch (Exception e) {
            C16030ag.m24421a(context, e);
            return null;
        }
    }

    /* renamed from: b */
    public static void m24455b(final Context context) {
        if (!m24452c(context)) {
            final String[] strArr = {"unknown", "unknown", "unknown"};
            new Thread() { // from class: com.umeng.commonsdk.internal.utils.p.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    super.run();
                    strArr[0] = C16018p.m24453c();
                    strArr[1] = C16018p.m24460a();
                    strArr[2] = C16018p.m24456b();
                    C16138j.m23891c("diskType = " + strArr[0] + "; ThremalZone = " + strArr[1] + "; GoldFishRc = " + strArr[2]);
                    C16018p.m24454b(context, strArr);
                }
            }.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m24454b(Context context, String[] strArr) {
        SharedPreferences sharedPreferences;
        if (context != null && (sharedPreferences = context.getApplicationContext().getSharedPreferences(f49735a, 0)) != null) {
            synchronized (f49739e) {
                sharedPreferences.edit().putString(f49736b, strArr[0]).putString(f49737c, strArr[1]).putString(f49738d, strArr[2]).commit();
            }
        }
    }

    /* renamed from: c */
    public static boolean m24452c(Context context) {
        SharedPreferences sharedPreferences;
        return (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(f49735a, 0)) == null || TextUtils.isEmpty(sharedPreferences.getString(f49736b, ""))) ? false : true;
    }

    /* renamed from: a */
    public static int m24457a(String str, String str2) throws IOException {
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
    public static String m24460a() {
        int i;
        try {
            i = m24457a("ls /sys/class/thermal", "thermal_zone");
        } catch (IOException unused) {
            i = -1;
        }
        if (i > 0) {
            return "thermal_zone";
        }
        return i < 0 ? "noper" : "unknown";
    }

    /* renamed from: b */
    public static String m24456b() {
        int i;
        try {
            i = m24457a("ls /", "goldfish");
        } catch (IOException unused) {
            i = -1;
        }
        if (i > 0) {
            return "goldfish";
        }
        return i < 0 ? "noper" : "unknown";
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0038 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m24453c() {
        /*
            r0 = 0
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L33
            java.io.FileReader r2 = new java.io.FileReader     // Catch: java.lang.Exception -> L33
            java.lang.String r3 = "/proc/diskstats"
            r2.<init>(r3)     // Catch: java.lang.Exception -> L33
            r1.<init>(r2)     // Catch: java.lang.Exception -> L33
        Ld:
            java.lang.String r0 = r1.readLine()     // Catch: java.lang.Exception -> L34
            java.lang.String r2 = "mtd"
            java.lang.String r3 = "sda"
            java.lang.String r4 = "mmcblk"
            if (r0 == 0) goto L30
            boolean r5 = r0.contains(r4)     // Catch: java.lang.Exception -> L34
            if (r5 == 0) goto L21
            r2 = r4
            goto L36
        L21:
            boolean r4 = r0.contains(r3)     // Catch: java.lang.Exception -> L34
            if (r4 == 0) goto L29
            r2 = r3
            goto L36
        L29:
            boolean r0 = r0.contains(r2)     // Catch: java.lang.Exception -> L34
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
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.internal.utils.C16018p.m24453c():java.lang.String");
    }
}
