package com.bytedance.sdk.openadsdk.api;

import android.util.Log;

/* compiled from: TTLogger.java */
/* loaded from: classes7.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f1062a = false;

    /* renamed from: b  reason: collision with root package name */
    private static int f1063b = 4;

    public static void a(int i) {
        f1063b = i;
    }

    public static void a() {
        f1062a = true;
        a(3);
    }

    public static void a(String str, String str2) {
        if (f1062a && str2 != null && f1063b <= 2) {
            Log.v(str, str2);
        }
    }

    public static void b(String str, String str2) {
        if (f1062a && str2 != null && f1063b <= 3) {
            Log.d(str, str2);
        }
    }

    public static void c(String str, String str2) {
        if (f1062a && str2 != null && f1063b <= 4) {
            Log.i(str, str2);
        }
    }

    public static void a(String str) {
        if (!f1062a) {
            return;
        }
        d("TTLogger", str);
    }

    public static void d(String str, String str2) {
        if (f1062a && str2 != null && f1063b <= 5) {
            Log.w(str, str2);
        }
    }

    public static void a(String str, String str2, Throwable th) {
        if (!f1062a) {
            return;
        }
        if ((str2 == null && th == null) || f1063b > 5) {
            return;
        }
        Log.w(str, str2, th);
    }

    public static void e(String str, String str2) {
        if (f1062a && str2 != null && f1063b <= 6) {
            Log.e(str, str2);
        }
    }

    public static void b(String str, String str2, Throwable th) {
        if (!f1062a) {
            return;
        }
        if ((str2 == null && th == null) || f1063b > 6) {
            return;
        }
        Log.e(str, str2, th);
    }
}
