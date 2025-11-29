package com.coloros.ocs.base.p026a;

import android.content.Context;
import android.provider.Settings;
import android.util.Log;

/* renamed from: com.coloros.ocs.base.a.b */
/* loaded from: classes7.dex */
public final class C1603b {

    /* renamed from: a */
    private static boolean f928a = false;

    /* renamed from: b */
    private static boolean f929b;

    /* renamed from: c */
    private static boolean f930c;

    static {
        boolean isLoggable = Log.isLoggable("OcsBase", 3);
        f929b = isLoggable;
        f930c = isLoggable;
    }

    /* renamed from: a */
    public static void m1746a(Context context) {
        if (context != null) {
            boolean z = false;
            boolean z2 = Settings.System.getInt(context.getContentResolver(), "log_switch_type", 0) != 0;
            f928a = z2;
            if (z2 || f929b) {
                z = true;
            }
            f930c = z;
            Log.i("OcsBase", "AFLog, sIsLogOn = " + f928a + ", sIsDebugTagOn = " + f929b);
        }
    }

    /* renamed from: a */
    public static void m1744a(String str, String str2) {
        if (f930c) {
            Log.v("OcsBase.".concat(String.valueOf(str)), str2);
        }
    }

    /* renamed from: b */
    public static void m1743b(String str, String str2) {
        if (f930c) {
            Log.d("OcsBase.".concat(String.valueOf(str)), str2);
        }
    }

    /* renamed from: a */
    public static void m1745a(String str) {
        if (f930c) {
            Log.d("OcsBase", str);
        }
    }

    /* renamed from: c */
    public static void m1742c(String str, String str2) {
        Log.i("OcsBase.".concat(String.valueOf(str)), str2);
    }

    /* renamed from: d */
    public static void m1741d(String str, String str2) {
        Log.e("OcsBase.".concat(String.valueOf(str)), str2);
    }
}
