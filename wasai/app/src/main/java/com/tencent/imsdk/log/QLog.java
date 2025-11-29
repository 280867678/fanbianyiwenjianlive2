package com.tencent.imsdk.log;

import android.text.TextUtils;
import android.util.Log;

/* loaded from: classes.dex */
public class QLog {
    private static final String TAG = "QLog";

    public static native void nativeWriteLog(int i, String str, String str2, int i2, String str3);

    static {
        try {
            System.loadLibrary("ImSDK");
            Log.i(TAG, "system load so library succ, libImSDK.so");
        } catch (UnsatisfiedLinkError e) {
            Log.e(TAG, "system load so library failed, libImSDK.so \n ", e);
        }
    }

    /* renamed from: v */
    public static void m5691v(String str, String str2) {
        log(2, str, str2);
    }

    /* renamed from: d */
    public static void m5694d(String str, String str2) {
        log(3, str, str2);
    }

    /* renamed from: i */
    public static void m5692i(String str, String str2) {
        log(4, str, str2);
    }

    /* renamed from: w */
    public static void m5690w(String str, String str2) {
        log(5, str, str2);
    }

    /* renamed from: e */
    public static void m5693e(String str, String str2) {
        log(6, str, str2);
    }

    private static void log(int i, String str, String str2) {
        if (i < 0 || i > 6) {
            String str3 = TAG;
            m5693e(str3, "logLevel is illegal ： " + i);
        } else if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            String str4 = TAG;
            m5693e(str4, "logLevel is illegal ： " + i);
        } else {
            nativeWriteLog(i, str, "", 0, str2);
        }
    }

    public static void writeException(String str, String str2, Throwable th) {
        Log.e(str, str2 + " exception : " + Log.getStackTraceString(th));
        m5693e(str, str2 + " exception : " + Log.getStackTraceString(th));
    }
}
