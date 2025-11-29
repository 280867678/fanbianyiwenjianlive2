package com.coloros.ocs.base.p055a;

import android.content.Context;
import android.provider.Settings;
import android.util.Log;

/* renamed from: com.coloros.ocs.base.a.b */
public final class C1203b {

    /* renamed from: a */
    private static boolean f1244a;

    /* renamed from: b */
    private static boolean f1245b;

    /* renamed from: c */
    private static boolean f1246c;

    static {
        boolean isLoggable = Log.isLoggable("OcsBase", 3);
        f1245b = isLoggable;
        f1246c = isLoggable;
    }

    /* renamed from: a */
    public static void m1591a(Context context) {
        if (context != null) {
            boolean z = false;
            boolean z2 = Settings.System.getInt(context.getContentResolver(), "log_switch_type", 0) != 0;
            f1244a = z2;
            if (z2 || f1245b) {
                z = true;
            }
            f1246c = z;
            Log.i("OcsBase", "AFLog, sIsLogOn = " + f1244a + ", sIsDebugTagOn = " + f1245b);
        }
    }

    /* renamed from: a */
    public static void m1593a(String str, String str2) {
        if (f1246c) {
            Log.v("OcsBase.".concat(String.valueOf(str)), str2);
        }
    }

    /* renamed from: b */
    public static void m1594b(String str, String str2) {
        if (f1246c) {
            Log.d("OcsBase.".concat(String.valueOf(str)), str2);
        }
    }

    /* renamed from: a */
    public static void m1592a(String str) {
        if (f1246c) {
            Log.d("OcsBase", str);
        }
    }

    /* renamed from: c */
    public static void m1595c(String str, String str2) {
        Log.i("OcsBase.".concat(String.valueOf(str)), str2);
    }

    /* renamed from: d */
    public static void m1596d(String str, String str2) {
        Log.e("OcsBase.".concat(String.valueOf(str)), str2);
    }
}
