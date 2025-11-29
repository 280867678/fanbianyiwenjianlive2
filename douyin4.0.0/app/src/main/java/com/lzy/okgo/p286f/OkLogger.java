package com.lzy.okgo.p286f;

import android.util.Log;

/* renamed from: com.lzy.okgo.f.d */
/* loaded from: classes2.dex */
public class OkLogger {

    /* renamed from: a */
    private static boolean f28354a = true;

    /* renamed from: b */
    private static String f28355b = "OkGo";

    /* renamed from: a */
    public static void m12546a(boolean z) {
        m12548a(f28355b, z);
    }

    /* renamed from: a */
    public static void m12548a(String str, boolean z) {
        f28355b = str;
        f28354a = z;
    }

    /* renamed from: a */
    public static void m12550a(String str) {
        m12549a(f28355b, str);
    }

    /* renamed from: a */
    public static void m12549a(String str, String str2) {
        if (f28354a) {
            Log.v(str, str2);
        }
    }

    /* renamed from: b */
    public static void m12545b(String str) {
        m12544b(f28355b, str);
    }

    /* renamed from: b */
    public static void m12544b(String str, String str2) {
        if (f28354a) {
            Log.d(str, str2);
        }
    }

    /* renamed from: c */
    public static void m12543c(String str) {
        m12542c(f28355b, str);
    }

    /* renamed from: c */
    public static void m12542c(String str, String str2) {
        if (f28354a) {
            Log.i(str, str2);
        }
    }

    /* renamed from: d */
    public static void m12541d(String str) {
        m12540d(f28355b, str);
    }

    /* renamed from: d */
    public static void m12540d(String str, String str2) {
        if (f28354a) {
            Log.w(str, str2);
        }
    }

    /* renamed from: e */
    public static void m12539e(String str) {
        m12538e(f28355b, str);
    }

    /* renamed from: e */
    public static void m12538e(String str, String str2) {
        if (f28354a) {
            Log.e(str, str2);
        }
    }

    /* renamed from: a */
    public static void m12547a(Throwable th) {
        if (f28354a && th != null) {
            th.printStackTrace();
        }
    }
}
