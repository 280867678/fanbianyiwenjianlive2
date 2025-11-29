package com.coloros.ocs.base.a;

import android.content.Context;
import android.provider.Settings;
import android.util.Log;

/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f439a;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f440b;
    private static boolean c;

    static {
        boolean isLoggable = Log.isLoggable("OcsBase", 3);
        f440b = isLoggable;
        c = isLoggable;
    }

    public static void a(Context context) {
        if (context != null) {
            boolean z = false;
            boolean z2 = Settings.System.getInt(context.getContentResolver(), "log_switch_type", 0) != 0;
            f439a = z2;
            if (z2 || f440b) {
                z = true;
            }
            c = z;
            Log.i("OcsBase", "AFLog, sIsLogOn = " + f439a + ", sIsDebugTagOn = " + f440b);
        }
    }

    public static void a(String str, String str2) {
        if (c) {
            Log.v("OcsBase.".concat(String.valueOf(str)), str2);
        }
    }

    public static void b(String str, String str2) {
        if (c) {
            Log.d("OcsBase.".concat(String.valueOf(str)), str2);
        }
    }

    public static void a(String str) {
        if (c) {
            Log.d("OcsBase", str);
        }
    }

    public static void c(String str, String str2) {
        Log.i("OcsBase.".concat(String.valueOf(str)), str2);
    }

    public static void d(String str, String str2) {
        Log.e("OcsBase.".concat(String.valueOf(str)), str2);
    }
}
