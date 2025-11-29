package com.slzhibo.library.utils;

import android.util.Log;

public class LogManager {
    static boolean isDebug;

    /* renamed from: s */
    public static void m2174s(String str) {
        if (isDebug) {
            Log.i("debug_s", str);
        }
    }

    /* renamed from: t */
    public static void m2175t(String str) {
        if (isDebug) {
            Log.i("debug_t", str);
        }
    }
}
