package com.tomatolive.library.utils;

import android.util.Log;

/* loaded from: classes3.dex */
public class LogManager {
    private static final String TAG_G = "debug_gift";
    public static final String TAG_I = "debug_i";
    public static final String TAG_P = "debug_p";
    public static final String TAG_S = "debug_s";
    private static final String TAG_T = "debug_t";
    static boolean isDebug;

    /* renamed from: i */
    public static void m25258i(String str) {
        if (isDebug) {
            Log.i(TAG_I, str);
        }
    }

    /* renamed from: s */
    public static void m25256s(String str) {
        if (isDebug) {
            Log.i(TAG_S, str);
        }
    }

    /* renamed from: p */
    public static void m25257p(String str) {
        if (isDebug) {
            Log.i(TAG_P, str);
        }
    }

    /* renamed from: t */
    public static void m25255t(String str) {
        if (isDebug) {
            Log.i(TAG_T, str);
        }
    }

    /* renamed from: g */
    public static void m25259g(String str) {
        if (isDebug) {
            Log.i(TAG_G, str);
        }
    }
}
