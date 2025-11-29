package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.ULog;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStreamReader;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.internal.utils.j */
/* loaded from: classes.dex */
public class C6675j {

    /* renamed from: a */
    public static final String f25064a = "UM_PROBE_DATA";

    /* renamed from: b */
    public static final String f25065b = "_dsk_s";

    /* renamed from: c */
    public static final String f25066c = "_thm_z";

    /* renamed from: d */
    public static final String f25067d = "_gdf_r";

    /* renamed from: e */
    private static Object f25068e = new Object();

    /* renamed from: a */
    public static int m29020a(String str, String str2) {
        int i;
        if (Build.VERSION.SDK_INT > 28) {
            return -1;
        }
        Process exec = Runtime.getRuntime().exec(str);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(exec.getInputStream()));
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                i = -1;
                break;
            } else if (readLine.contains(str2)) {
                i = 1;
                break;
            }
        }
        try {
            if (exec.waitFor() == 0) {
                return i;
            }
            return -1;
        } catch (InterruptedException unused) {
            return -1;
        }
    }

    /* renamed from: a */
    public static String m29021a() {
        int i;
        try {
            i = m29020a("ls /sys/class/thermal", "thermal_zone");
        } catch (Throwable unused) {
            i = -1;
        }
        return i > 0 ? "thermal_zone" : i < 0 ? "noper" : "unknown";
    }

    /* renamed from: a */
    public static String m29022a(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f25064a, 0);
            if (sharedPreferences == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            synchronized (f25068e) {
                jSONObject.put(f25065b, sharedPreferences.getString(f25065b, ""));
                jSONObject.put(f25066c, sharedPreferences.getString(f25066c, ""));
                jSONObject.put(f25067d, sharedPreferences.getString(f25067d, ""));
            }
            return jSONObject.toString();
        } catch (Exception e) {
            UMCrashManager.reportCrash(context, e);
            return null;
        }
    }

    /* renamed from: b */
    public static String m29024b() {
        int i;
        try {
            i = m29020a("ls /", "goldfish");
        } catch (Throwable unused) {
            i = -1;
        }
        return i > 0 ? "goldfish" : i < 0 ? "noper" : "unknown";
    }

    /* renamed from: b */
    public static void m29025b(final Context context) {
        if (!m29028c(context)) {
            final String[] strArr = {"unknown", "unknown", "unknown"};
            new Thread() { // from class: com.umeng.commonsdk.internal.utils.j.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    super.run();
                    try {
                        strArr[0] = C6675j.m29027c();
                        strArr[1] = C6675j.m29021a();
                        strArr[2] = C6675j.m29024b();
                        ULog.m29138i("diskType = " + strArr[0] + "; ThremalZone = " + strArr[1] + "; GoldFishRc = " + strArr[2]);
                        C6675j.m29026b(context, strArr);
                    } catch (Throwable th) {
                        UMCrashManager.reportCrash(context, th);
                    }
                }
            }.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m29026b(Context context, String[] strArr) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(f25064a, 0)) == null) {
            return;
        }
        synchronized (f25068e) {
            sharedPreferences.edit().putString(f25065b, strArr[0]).putString(f25066c, strArr[1]).putString(f25067d, strArr[2]).commit();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m29027c() {
        String str;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/diskstats"));
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    str = "mtd";
                    if (readLine == null) {
                        str = "unknown";
                        break;
                    } else if (!readLine.contains("mmcblk")) {
                        if (!readLine.contains("sda")) {
                            if (readLine.contains(str)) {
                                break;
                            }
                        } else {
                            str = "sda";
                            break;
                        }
                    } else {
                        str = "mmcblk";
                        break;
                    }
                } catch (Throwable unused) {
                    bufferedReader2 = bufferedReader;
                    str = "noper";
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                    }
                    return str;
                }
            }
        } catch (Throwable unused2) {
        }
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (Throwable unused3) {
            }
        }
        return str;
    }

    /* renamed from: c */
    public static boolean m29028c(Context context) {
        SharedPreferences sharedPreferences;
        return (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(f25064a, 0)) == null || TextUtils.isEmpty(sharedPreferences.getString(f25065b, ""))) ? false : true;
    }
}
