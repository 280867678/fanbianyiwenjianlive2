package e.e.a.a.c;

import android.content.Context;
import android.provider.Settings;
import android.util.Log;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f8619a = false;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f8620b;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f8621c;

    static {
        boolean isLoggable = Log.isLoggable("OcsBase", 3);
        f8620b = isLoggable;
        f8621c = isLoggable;
    }

    public static void a(Context context) {
        if (context != null) {
            boolean z = false;
            boolean z2 = Settings.System.getInt(context.getContentResolver(), "log_switch_type", 0) != 0;
            f8619a = z2;
            if (z2 || f8620b) {
                z = true;
            }
            f8621c = z;
            Log.i("OcsBase", "AFLog, sIsLogOn = " + f8619a + ", sIsDebugTagOn = " + f8620b);
        }
    }

    public static void b(String str, String str2) {
        if (f8621c) {
            Log.d("OcsBase.".concat(String.valueOf(str)), str2);
        }
    }

    public static void c(String str, String str2) {
        Log.i("OcsBase.".concat(String.valueOf(str)), str2);
    }

    public static void d(String str, String str2) {
        Log.e("OcsBase.".concat(String.valueOf(str)), str2);
    }

    public static void a(String str, String str2) {
        if (f8621c) {
            Log.v("OcsBase.".concat(String.valueOf(str)), str2);
        }
    }

    public static void a(String str) {
        if (f8621c) {
            Log.d("OcsBase", str);
        }
    }
}
