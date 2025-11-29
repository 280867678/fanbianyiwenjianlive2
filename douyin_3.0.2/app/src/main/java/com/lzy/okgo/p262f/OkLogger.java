package com.lzy.okgo.p262f;

import android.util.Log;

/* renamed from: com.lzy.okgo.f.d */
/* loaded from: classes2.dex */
public class OkLogger {

    /* renamed from: a */
    private static boolean f26170a = true;

    /* renamed from: b */
    private static String f26171b = "OkGo";

    /* renamed from: a */
    public static void m10134a(boolean z) {
        m10136a(f26171b, z);
    }

    /* renamed from: a */
    public static void m10136a(String str, boolean z) {
        f26171b = str;
        f26170a = z;
    }

    /* renamed from: a */
    public static void m10138a(String str) {
        m10137a(f26171b, str);
    }

    /* renamed from: a */
    public static void m10137a(String str, String str2) {
        if (f26170a) {
            Log.v(str, str2);
        }
    }

    /* renamed from: b */
    public static void m10133b(String str) {
        m10132b(f26171b, str);
    }

    /* renamed from: b */
    public static void m10132b(String str, String str2) {
        if (f26170a) {
            Log.d(str, str2);
        }
    }

    /* renamed from: c */
    public static void m10131c(String str) {
        m10130c(f26171b, str);
    }

    /* renamed from: c */
    public static void m10130c(String str, String str2) {
        if (f26170a) {
            Log.i(str, str2);
        }
    }

    /* renamed from: d */
    public static void m10129d(String str) {
        m10128d(f26171b, str);
    }

    /* renamed from: d */
    public static void m10128d(String str, String str2) {
        if (f26170a) {
            Log.w(str, str2);
        }
    }

    /* renamed from: e */
    public static void m10127e(String str) {
        m10126e(f26171b, str);
    }

    /* renamed from: e */
    public static void m10126e(String str, String str2) {
        if (f26170a) {
            Log.e(str, str2);
        }
    }

    /* renamed from: a */
    public static void m10135a(Throwable th) {
        if (f26170a && th != null) {
            th.printStackTrace();
        }
    }
}
