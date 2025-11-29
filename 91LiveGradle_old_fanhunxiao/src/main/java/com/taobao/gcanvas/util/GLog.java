package com.taobao.gcanvas.util;

import android.util.Log;

public class GLog {
    public static int logLevel = 4;

    public static void force(String str, String str2) {
        Log.e(str, str2);
    }

    /* renamed from: d */
    public static void m2296d(String str) {
        m2297d("CANVAS", str);
    }

    /* renamed from: d */
    public static void m2297d(String str, String str2) {
        int i = logLevel;
        if (i == 0) {
            force(str, str2);
        } else if (i <= 3) {
            Log.i(str, str2);
        }
    }

    /* renamed from: e */
    public static void m2298e(String str, String str2) {
        if (logLevel <= 6) {
            Log.e(str, str2);
        }
    }

    /* renamed from: e */
    public static void m2299e(String str, String str2, Throwable th) {
        if (logLevel <= 6) {
            Log.e(str, str2, th);
        }
    }

    /* renamed from: w */
    public static void m2300w(String str, String str2) {
        int i = logLevel;
        if (i == 0) {
            force(str, str2);
        } else if (i <= 5) {
            Log.w(str, str2);
        }
    }
}
