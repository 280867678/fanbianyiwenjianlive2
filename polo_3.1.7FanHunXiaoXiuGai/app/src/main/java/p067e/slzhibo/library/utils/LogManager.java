package p067e.slzhibo.library.utils;

import android.util.Log;

/* renamed from: e.t.a.i.p */
/* loaded from: classes2.dex */
public class LogManager {

    /* renamed from: a */
    public static boolean f20316a = false;

    /* renamed from: a */
    public static void m1149a(String str) {
        if (f20316a) {
            Log.i("debug_s", str);
        }
    }

    /* renamed from: b */
    public static void m1148b(String str) {
        if (f20316a) {
            Log.i("debug_t", str);
        }
    }
}
