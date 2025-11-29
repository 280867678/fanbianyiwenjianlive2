package com.taobao.gcanvas.util;

import android.util.Log;

/* loaded from: classes3.dex */
public class GLog {
    public static int logLevel = 4;

    public static void force(String str, String str2) {
        Log.e(str, str2);
    }

    public static void d(String str) {
        d("CANVAS", str);
    }

    public static void d(String str, String str2) {
        int i = logLevel;
        if (i == 0) {
            force(str, str2);
        } else if (i <= 3) {
            Log.i(str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (logLevel <= 6) {
            Log.e(str, str2);
        }
    }

    public static void e(String str, String str2, Throwable th) {
        if (logLevel <= 6) {
            Log.e(str, str2, th);
        }
    }

    public static void w(String str, String str2) {
        int i = logLevel;
        if (i == 0) {
            force(str, str2);
        } else if (i <= 5) {
            Log.w(str, str2);
        }
    }
}
