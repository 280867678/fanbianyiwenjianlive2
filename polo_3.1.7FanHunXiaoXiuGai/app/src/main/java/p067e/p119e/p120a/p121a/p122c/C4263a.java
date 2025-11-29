package p067e.p119e.p120a.p121a.p122c;

import android.content.Context;
import android.provider.Settings;
import android.util.Log;

/* renamed from: e.e.a.a.c.a */
/* loaded from: classes.dex */
public final class C4263a {

    /* renamed from: a */
    public static boolean f13083a = false;

    /* renamed from: b */
    public static boolean f13084b;

    /* renamed from: c */
    public static boolean f13085c;

    static {
        boolean isLoggable = Log.isLoggable("OcsBase", 3);
        f13084b = isLoggable;
        f13085c = isLoggable;
    }

    /* renamed from: a */
    public static void m9338a(Context context) {
        if (context != null) {
            boolean z = false;
            boolean z2 = Settings.System.getInt(context.getContentResolver(), "log_switch_type", 0) != 0;
            f13083a = z2;
            if (z2 || f13084b) {
                z = true;
            }
            f13085c = z;
            Log.i("OcsBase", "AFLog, sIsLogOn = " + f13083a + ", sIsDebugTagOn = " + f13084b);
        }
    }

    /* renamed from: b */
    public static void m9335b(String str, String str2) {
        if (f13085c) {
            Log.d("OcsBase.".concat(String.valueOf(str)), str2);
        }
    }

    /* renamed from: c */
    public static void m9334c(String str, String str2) {
        Log.i("OcsBase.".concat(String.valueOf(str)), str2);
    }

    /* renamed from: d */
    public static void m9333d(String str, String str2) {
        Log.e("OcsBase.".concat(String.valueOf(str)), str2);
    }

    /* renamed from: a */
    public static void m9336a(String str, String str2) {
        if (f13085c) {
            Log.v("OcsBase.".concat(String.valueOf(str)), str2);
        }
    }

    /* renamed from: a */
    public static void m9337a(String str) {
        if (f13085c) {
            Log.d("OcsBase", str);
        }
    }
}
