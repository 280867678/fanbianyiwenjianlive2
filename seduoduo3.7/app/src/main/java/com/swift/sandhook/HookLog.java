package com.swift.sandhook;

import android.util.Log;

/* loaded from: classes2.dex */
public class HookLog {
    public static boolean DEBUG = SandHookConfig.DEBUG;
    public static final String TAG = "SandHook";

    /* renamed from: d */
    public static int m8335d(String str) {
        return Log.d(TAG, str);
    }

    /* renamed from: e */
    public static int m8334e(String str) {
        return Log.e(TAG, str);
    }

    /* renamed from: i */
    public static int m8332i(String str) {
        return Log.i(TAG, str);
    }

    /* renamed from: v */
    public static int m8331v(String str) {
        return Log.v(TAG, str);
    }

    /* renamed from: w */
    public static int m8330w(String str) {
        return Log.w(TAG, str);
    }

    /* renamed from: e */
    public static int m8333e(String str, Throwable th) {
        return Log.e(TAG, str, th);
    }
}
