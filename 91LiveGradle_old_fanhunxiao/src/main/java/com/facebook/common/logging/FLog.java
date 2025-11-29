package com.facebook.common.logging;

public class FLog {
    private static LoggingDelegate sHandler = FLogDefaultLoggingDelegate.getInstance();

    public static boolean isLoggable(int i) {
        return sHandler.isLoggable(i);
    }

    /* renamed from: v */
    public static void m1668v(Class<?> cls, String str) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo23933v(getTag(cls), str);
        }
    }

    /* renamed from: v */
    public static void m1669v(Class<?> cls, String str, Object obj) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo23933v(getTag(cls), formatString(str, obj));
        }
    }

    /* renamed from: v */
    public static void m1670v(Class<?> cls, String str, Object obj, Object obj2) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo23933v(getTag(cls), formatString(str, obj, obj2));
        }
    }

    /* renamed from: v */
    public static void m1671v(Class<?> cls, String str, Object obj, Object obj2, Object obj3) {
        if (isLoggable(2)) {
            m1668v(cls, formatString(str, obj, obj2, obj3));
        }
    }

    /* renamed from: v */
    public static void m1672v(Class<?> cls, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo23933v(getTag(cls), formatString(str, obj, obj2, obj3, obj4));
        }
    }

    /* renamed from: v */
    public static void m1674v(String str, String str2, Object... objArr) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo23933v(str, formatString(str2, objArr));
        }
    }

    /* renamed from: v */
    public static void m1673v(Class<?> cls, String str, Object... objArr) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo23933v(getTag(cls), formatString(str, objArr));
        }
    }

    /* renamed from: d */
    public static void m1659d(String str, String str2) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo23928d(str, str2);
        }
    }

    /* renamed from: d */
    public static void m1658d(Class<?> cls, String str, Object obj) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo23928d(getTag(cls), formatString(str, obj));
        }
    }

    /* renamed from: d */
    public static void m1660d(String str, String str2, Throwable th) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo23929d(str, str2, th);
        }
    }

    /* renamed from: w */
    public static void m1675w(Class<?> cls, String str) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo23934w(getTag(cls), str);
        }
    }

    /* renamed from: w */
    public static void m1679w(String str, String str2, Object... objArr) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo23934w(str, formatString(str2, objArr));
        }
    }

    /* renamed from: w */
    public static void m1677w(Class<?> cls, String str, Object... objArr) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo23934w(getTag(cls), formatString(str, objArr));
        }
    }

    /* renamed from: w */
    public static void m1678w(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (isLoggable(5)) {
            m1676w(cls, formatString(str, objArr), th);
        }
    }

    /* renamed from: w */
    public static void m1676w(Class<?> cls, String str, Throwable th) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo23935w(getTag(cls), str, th);
        }
    }

    /* renamed from: e */
    public static void m1665e(String str, String str2) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo23930e(str, str2);
        }
    }

    /* renamed from: e */
    public static void m1661e(Class<?> cls, String str) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo23930e(getTag(cls), str);
        }
    }

    /* renamed from: e */
    public static void m1667e(String str, String str2, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo23930e(str, formatString(str2, objArr));
        }
    }

    /* renamed from: e */
    public static void m1663e(Class<?> cls, String str, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo23930e(getTag(cls), formatString(str, objArr));
        }
    }

    /* renamed from: e */
    public static void m1664e(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo23931e(getTag(cls), formatString(str, objArr), th);
        }
    }

    /* renamed from: e */
    public static void m1666e(String str, String str2, Throwable th) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo23931e(str, str2, th);
        }
    }

    /* renamed from: e */
    public static void m1662e(Class<?> cls, String str, Throwable th) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo23931e(getTag(cls), str, th);
        }
    }

    public static void wtf(String str, String str2, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(str, formatString(str2, objArr));
        }
    }

    public static void wtf(Class<?> cls, String str, Throwable th) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(getTag(cls), str, th);
        }
    }

    private static String formatString(String str, Object... objArr) {
        return String.format(null, str, objArr);
    }

    private static String getTag(Class<?> cls) {
        return cls.getSimpleName();
    }
}
