package j.a.i;

import android.util.Log;

/* compiled from: Slog.java */
/* loaded from: classes.dex */
public class f {
    public static boolean DEBUG = false;

    /* renamed from: a  reason: collision with root package name */
    private static final String f12869a = "skin-support";

    public static void a(String str) {
        if (DEBUG) {
            Log.i(f12869a, str);
        }
    }

    public static void b(String str) {
        Log.i(f12869a, str);
    }

    public static void b(String str, String str2) {
        Log.i(f12869a, str + ": " + str2);
    }

    public static void a(String str, String str2) {
        if (DEBUG) {
            Log.i(f12869a, str + ": " + str2);
        }
    }
}
