package com.king.zxing.util;

import android.util.Log;

public class LogUtils {
    private static boolean isShowLog = true;
    private static int priority = 1;

    public static boolean isShowLog() {
        return isShowLog;
    }

    private static String generateTag(StackTraceElement stackTraceElement) {
        String className = stackTraceElement.getClassName();
        String format = String.format("%s.%s(L:%d)", className.substring(className.lastIndexOf(".") + 1), stackTraceElement.getMethodName(), Integer.valueOf(stackTraceElement.getLineNumber()));
        return "ZXingLite" + "|" + format;
    }

    public static StackTraceElement getStackTraceElement(int i) {
        return Thread.currentThread().getStackTrace()[i];
    }

    private static String getCallerStackLogTag() {
        return generateTag(getStackTraceElement(5));
    }

    private static String getStackTraceString(Throwable th) {
        return Log.getStackTraceString(th);
    }

    /* renamed from: d */
    public static void m1938d(String str) {
        if (isShowLog && priority <= 3) {
            Log.d(getCallerStackLogTag(), String.valueOf(str));
        }
    }

    /* renamed from: i */
    public static void m1939i(String str) {
        if (isShowLog && priority <= 4) {
            Log.i(getCallerStackLogTag(), String.valueOf(str));
        }
    }

    /* renamed from: w */
    public static void m1940w(String str) {
        if (isShowLog && priority <= 5) {
            Log.w(getCallerStackLogTag(), String.valueOf(str));
        }
    }

    /* renamed from: w */
    public static void m1942w(Throwable th) {
        if (isShowLog && priority <= 5) {
            Log.w(getCallerStackLogTag(), getStackTraceString(th));
        }
    }

    /* renamed from: w */
    public static void m1941w(String str, Throwable th) {
        if (isShowLog && priority <= 5) {
            Log.w(getCallerStackLogTag(), String.valueOf(str), th);
        }
    }
}
