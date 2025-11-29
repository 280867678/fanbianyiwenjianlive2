package com.coloros.ocs.base.p128a;

import android.content.Context;
import android.provider.Settings;
import android.util.Log;

/* renamed from: com.coloros.ocs.base.a.b */
/* loaded from: classes2.dex */
public final class C4014b {

    /* renamed from: a */
    private static boolean f11726a;

    /* renamed from: b */
    private static boolean f11727b;

    /* renamed from: c */
    private static boolean f11728c;

    static {
        boolean isLoggable = Log.isLoggable("OcsBase", 3);
        f11727b = isLoggable;
        f11728c = isLoggable;
    }

    /* renamed from: a */
    public static void m57137a(Context context) {
        if (context != null) {
            boolean z = false;
            boolean z2 = Settings.System.getInt(context.getContentResolver(), "log_switch_type", 0) != 0;
            f11726a = z2;
            if (z2 || f11727b) {
                z = true;
            }
            f11728c = z;
            Log.i("OcsBase", "AFLog, sIsLogOn = " + f11726a + ", sIsDebugTagOn = " + f11727b);
        }
    }

    /* renamed from: a */
    public static void m57133a(String str, String str2) {
        if (f11728c) {
            Log.v("OcsBase.".concat(String.valueOf(str)), str2);
        }
    }

    /* renamed from: b */
    public static void m57132b(String str, String str2) {
        if (f11728c) {
            Log.d("OcsBase.".concat(String.valueOf(str)), str2);
        }
    }

    /* renamed from: a */
    public static void m57134a(String str) {
        if (f11728c) {
            Log.d("OcsBase", str);
        }
    }

    /* renamed from: c */
    public static void m57131c(String str, String str2) {
        Log.i("OcsBase.".concat(String.valueOf(str)), str2);
    }

    /* renamed from: d */
    public static void m57130d(String str, String str2) {
        Log.e("OcsBase.".concat(String.valueOf(str)), str2);
    }
}
