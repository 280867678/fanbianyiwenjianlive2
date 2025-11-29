package org.xutils.common.util;

import android.text.TextUtils;
import android.util.Log;
import org.xutils.C5236x;

public class LogUtil {
    public static String customTagPrefix = "x_log";

    private LogUtil() {
    }

    private static String generateTag() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[2];
        String className = stackTraceElement.getClassName();
        String format = String.format("%s.%s(L:%d)", className.substring(className.lastIndexOf(".") + 1), stackTraceElement.getMethodName(), Integer.valueOf(stackTraceElement.getLineNumber()));
        if (TextUtils.isEmpty(customTagPrefix)) {
            return format;
        }
        return customTagPrefix + ":" + format;
    }

    /* renamed from: d */
    public static void m3350d(String str) {
        if (C5236x.isDebug()) {
            Log.d(generateTag(), str);
        }
    }

    /* renamed from: d */
    public static void m3351d(String str, Throwable th) {
        if (C5236x.isDebug()) {
            Log.d(generateTag(), str, th);
        }
    }

    /* renamed from: e */
    public static void m3352e(String str) {
        if (C5236x.isDebug()) {
            Log.e(generateTag(), str);
        }
    }

    /* renamed from: e */
    public static void m3353e(String str, Throwable th) {
        if (C5236x.isDebug()) {
            Log.e(generateTag(), str, th);
        }
    }

    /* renamed from: i */
    public static void m3354i(String str) {
        if (C5236x.isDebug()) {
            Log.i(generateTag(), str);
        }
    }

    /* renamed from: i */
    public static void m3355i(String str, Throwable th) {
        if (C5236x.isDebug()) {
            Log.i(generateTag(), str, th);
        }
    }

    /* renamed from: v */
    public static void m3356v(String str) {
        if (C5236x.isDebug()) {
            Log.v(generateTag(), str);
        }
    }

    /* renamed from: v */
    public static void m3357v(String str, Throwable th) {
        if (C5236x.isDebug()) {
            Log.v(generateTag(), str, th);
        }
    }

    /* renamed from: w */
    public static void m3358w(String str) {
        if (C5236x.isDebug()) {
            Log.w(generateTag(), str);
        }
    }

    /* renamed from: w */
    public static void m3359w(String str, Throwable th) {
        if (C5236x.isDebug()) {
            Log.w(generateTag(), str, th);
        }
    }

    /* renamed from: w */
    public static void m3360w(Throwable th) {
        if (C5236x.isDebug()) {
            Log.w(generateTag(), th);
        }
    }

    public static void wtf(String str) {
        if (C5236x.isDebug()) {
            Log.wtf(generateTag(), str);
        }
    }

    public static void wtf(String str, Throwable th) {
        if (C5236x.isDebug()) {
            Log.wtf(generateTag(), str, th);
        }
    }

    public static void wtf(Throwable th) {
        if (C5236x.isDebug()) {
            Log.wtf(generateTag(), th);
        }
    }
}
