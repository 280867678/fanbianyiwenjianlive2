package com.facebook.stetho.common;

import java.util.Locale;

/* loaded from: classes7.dex */
public class LogUtil {
    private static final String TAG = "stetho";

    /* renamed from: e */
    public static void m1557e(String str, Object... objArr) {
        m1558e(format(str, objArr));
    }

    /* renamed from: e */
    public static void m1555e(Throwable th, String str, Object... objArr) {
        m1556e(th, format(str, objArr));
    }

    /* renamed from: e */
    public static void m1558e(String str) {
        if (isLoggable(6)) {
            LogRedirector.m1570e(TAG, str);
        }
    }

    /* renamed from: e */
    public static void m1556e(Throwable th, String str) {
        if (isLoggable(6)) {
            LogRedirector.m1569e(TAG, str, th);
        }
    }

    /* renamed from: w */
    public static void m1545w(String str, Object... objArr) {
        m1546w(format(str, objArr));
    }

    /* renamed from: w */
    public static void m1543w(Throwable th, String str, Object... objArr) {
        m1544w(th, format(str, objArr));
    }

    /* renamed from: w */
    public static void m1546w(String str) {
        if (isLoggable(5)) {
            LogRedirector.m1564w(TAG, str);
        }
    }

    /* renamed from: w */
    public static void m1544w(Throwable th, String str) {
        if (isLoggable(5)) {
            LogRedirector.m1563w(TAG, str, th);
        }
    }

    /* renamed from: i */
    public static void m1553i(String str, Object... objArr) {
        m1554i(format(str, objArr));
    }

    /* renamed from: i */
    public static void m1551i(Throwable th, String str, Object... objArr) {
        m1552i(th, format(str, objArr));
    }

    /* renamed from: i */
    public static void m1554i(String str) {
        if (isLoggable(4)) {
            LogRedirector.m1568i(TAG, str);
        }
    }

    /* renamed from: i */
    public static void m1552i(Throwable th, String str) {
        if (isLoggable(4)) {
            LogRedirector.m1567i(TAG, str, th);
        }
    }

    /* renamed from: d */
    public static void m1561d(String str, Object... objArr) {
        m1562d(format(str, objArr));
    }

    /* renamed from: d */
    public static void m1559d(Throwable th, String str, Object... objArr) {
        m1560d(th, format(str, objArr));
    }

    /* renamed from: d */
    public static void m1562d(String str) {
        if (isLoggable(3)) {
            LogRedirector.m1572d(TAG, str);
        }
    }

    /* renamed from: d */
    public static void m1560d(Throwable th, String str) {
        if (isLoggable(3)) {
            LogRedirector.m1571d(TAG, str, th);
        }
    }

    /* renamed from: v */
    public static void m1549v(String str, Object... objArr) {
        m1550v(format(str, objArr));
    }

    /* renamed from: v */
    public static void m1547v(Throwable th, String str, Object... objArr) {
        m1548v(th, format(str, objArr));
    }

    /* renamed from: v */
    public static void m1550v(String str) {
        if (isLoggable(2)) {
            LogRedirector.m1566v(TAG, str);
        }
    }

    /* renamed from: v */
    public static void m1548v(Throwable th, String str) {
        if (isLoggable(2)) {
            LogRedirector.m1565v(TAG, str, th);
        }
    }

    private static String format(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static boolean isLoggable(int i) {
        if (i == 5 || i == 6) {
            return true;
        }
        return LogRedirector.isLoggable(TAG, i);
    }
}
