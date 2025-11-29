package me.jessyan.autosize.utils;

import android.util.Log;

/* loaded from: classes12.dex */
public class AutoSizeLog {
    private static final String TAG = "AndroidAutoSize";
    private static boolean debug;

    private AutoSizeLog() {
        throw new IllegalStateException("you can't instantiate me!");
    }

    public static boolean isDebug() {
        return debug;
    }

    public static void setDebug(boolean z) {
        debug = z;
    }

    /* renamed from: d */
    public static void m81d(String str) {
        if (debug) {
            Log.d(TAG, str);
        }
    }

    /* renamed from: w */
    public static void m79w(String str) {
        if (debug) {
            Log.w(TAG, str);
        }
    }

    /* renamed from: e */
    public static void m80e(String str) {
        if (debug) {
            Log.e(TAG, str);
        }
    }
}
