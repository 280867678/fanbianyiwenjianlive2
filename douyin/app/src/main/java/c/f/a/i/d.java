package c.f.a.i;

import android.util.Log;

/* compiled from: OkLogger.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f2826a = true;

    /* renamed from: b  reason: collision with root package name */
    private static String f2827b = "OkGo";

    public static void a(boolean z) {
        a(f2827b, z);
    }

    public static void b(String str) {
        b(f2827b, str);
    }

    public static void c(String str) {
        c(f2827b, str);
    }

    public static void d(String str) {
        d(f2827b, str);
    }

    public static void e(String str) {
        e(f2827b, str);
    }

    public static void a(String str, boolean z) {
        f2827b = str;
        f2826a = z;
    }

    public static void b(String str, String str2) {
        if (f2826a) {
            Log.e(str, str2);
        }
    }

    public static void c(String str, String str2) {
        if (f2826a) {
            Log.i(str, str2);
        }
    }

    public static void d(String str, String str2) {
        if (f2826a) {
            Log.v(str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (f2826a) {
            Log.w(str, str2);
        }
    }

    public static void a(String str) {
        a(f2827b, str);
    }

    public static void a(String str, String str2) {
        if (f2826a) {
            Log.d(str, str2);
        }
    }

    public static void a(Throwable th) {
        if (f2826a && th != null) {
            th.printStackTrace();
        }
    }
}
