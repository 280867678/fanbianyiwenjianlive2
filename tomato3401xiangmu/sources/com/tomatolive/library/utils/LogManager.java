package com.tomatolive.library.utils;

import android.util.Log;

/* loaded from: classes4.dex */
public class LogManager {
    private static final String TAG_G = "debug_gift";
    public static final String TAG_I = "debug_i";
    public static final String TAG_P = "debug_p";
    public static final String TAG_S = "debug_s";
    private static final String TAG_T = "debug_t";
    static boolean isDebug;

    public static void i(String str) {
        if (isDebug) {
            Log.i(TAG_I, str);
        }
    }

    public static void s(String str) {
        if (isDebug) {
            Log.i(TAG_S, str);
        }
    }

    public static void p(String str) {
        if (isDebug) {
            Log.i(TAG_P, str);
        }
    }

    public static void t(String str) {
        if (isDebug) {
            Log.i(TAG_T, str);
        }
    }

    public static void g(String str) {
        if (isDebug) {
            Log.i(TAG_G, str);
        }
    }
}
