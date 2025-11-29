package com.tomatolive.library.utils;

import android.util.Log;

/* loaded from: classes2.dex */
public class LogManager {
    public static final String TAG_D = "debug_dialog";
    public static final String TAG_I = "debug_info";
    public static final String TAG_P = "debug_push";
    public static final String TAG_S = "debug_socket";
    private static final String TAG_T = "debug_test";
    static boolean isDebug = false;

    public static void d(String str) {
        if (isDebug) {
            Log.i(TAG_D, str + "");
        }
    }

    public static void i(String str) {
        if (isDebug) {
            Log.i(TAG_I, str + "");
        }
    }

    public static void p(String str) {
        if (isDebug) {
            Log.i(TAG_P, str + "");
        }
    }

    public static void s(String str) {
        if (isDebug) {
            Log.i(TAG_S, str + "");
        }
    }

    public static void t(String str) {
        if (isDebug) {
            Log.i(TAG_T, str + "");
        }
    }
}
