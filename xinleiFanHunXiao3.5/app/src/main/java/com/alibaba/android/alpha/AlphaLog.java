package com.alibaba.android.alpha;

import android.util.Log;

/* loaded from: classes.dex */
public class AlphaLog {
    public static final String GLOBAL_TAG = "==ALPHA==";

    /* renamed from: d */
    public static void m2512d(String str, Object obj) {
        if (AlphaConfig.isLoggable()) {
            Log.d(str, obj.toString());
        }
    }

    /* renamed from: d */
    public static void m2511d(String str, String str2, Object... objArr) {
        if (AlphaConfig.isLoggable()) {
            Log.d(str, String.format(str2, objArr));
        }
    }

    /* renamed from: d */
    public static void m2510d(String str, Object... objArr) {
        m2511d(GLOBAL_TAG, str, objArr);
    }

    /* renamed from: e */
    public static void m2509e(String str, Object obj) {
        if (AlphaConfig.isLoggable()) {
            Log.e(str, obj.toString());
        }
    }

    /* renamed from: e */
    public static void m2508e(String str, String str2, Object... objArr) {
        if (AlphaConfig.isLoggable()) {
            Log.e(str, String.format(str2, objArr));
        }
    }

    /* renamed from: i */
    public static void m2507i(String str, Object obj) {
        if (AlphaConfig.isLoggable()) {
            Log.i(str, obj.toString());
        }
    }

    /* renamed from: w */
    public static void m2506w(Exception exc) {
        if (AlphaConfig.isLoggable()) {
            exc.printStackTrace();
        }
    }

    public static void print(Object obj) {
        m2512d(GLOBAL_TAG, obj);
    }

    public static void print(String str, Object... objArr) {
        m2511d(GLOBAL_TAG, str, objArr);
    }
}
