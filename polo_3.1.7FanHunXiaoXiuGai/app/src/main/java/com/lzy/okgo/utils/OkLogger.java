package com.lzy.okgo.utils;

import android.util.Log;

/* loaded from: classes.dex */
public class OkLogger {
    public static boolean isLogEnable = true;
    public static String tag = "OkGo";

    /* renamed from: d */
    public static void m18561d(String str) {
        m18560d(tag, str);
    }

    public static void debug(boolean z) {
        debug(tag, z);
    }

    /* renamed from: e */
    public static void m18559e(String str) {
        m18558e(tag, str);
    }

    /* renamed from: i */
    public static void m18557i(String str) {
        m18556i(tag, str);
    }

    public static void printStackTrace(Throwable th) {
        if (isLogEnable && th != null) {
            th.printStackTrace();
        }
    }

    /* renamed from: v */
    public static void m18555v(String str) {
        m18554v(tag, str);
    }

    /* renamed from: w */
    public static void m18553w(String str) {
        m18552w(tag, str);
    }

    /* renamed from: d */
    public static void m18560d(String str, String str2) {
        if (isLogEnable) {
            Log.d(str, str2);
        }
    }

    public static void debug(String str, boolean z) {
        tag = str;
        isLogEnable = z;
    }

    /* renamed from: e */
    public static void m18558e(String str, String str2) {
        if (isLogEnable) {
            Log.e(str, str2);
        }
    }

    /* renamed from: i */
    public static void m18556i(String str, String str2) {
        if (isLogEnable) {
            Log.i(str, str2);
        }
    }

    /* renamed from: v */
    public static void m18554v(String str, String str2) {
        if (isLogEnable) {
            Log.v(str, str2);
        }
    }

    /* renamed from: w */
    public static void m18552w(String str, String str2) {
        if (isLogEnable) {
            Log.w(str, str2);
        }
    }
}
