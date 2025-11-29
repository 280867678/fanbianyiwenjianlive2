package com.facebook.common.logging;

/* loaded from: classes7.dex */
public class FLog {
    public static final int ASSERT = 7;
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final int VERBOSE = 2;
    public static final int WARN = 5;
    private static LoggingDelegate sHandler = FLogDefaultLoggingDelegate.getInstance();

    public static void setLoggingDelegate(LoggingDelegate loggingDelegate) {
        if (loggingDelegate != null) {
            sHandler = loggingDelegate;
            return;
        }
        throw new IllegalArgumentException();
    }

    public static boolean isLoggable(int i) {
        return sHandler.isLoggable(i);
    }

    public static void setMinimumLoggingLevel(int i) {
        sHandler.setMinimumLoggingLevel(i);
    }

    public static int getMinimumLoggingLevel() {
        return sHandler.getMinimumLoggingLevel();
    }

    /* renamed from: v */
    public static void m1604v(String str, String str2) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo1582v(str, str2);
        }
    }

    /* renamed from: v */
    public static void m1603v(String str, String str2, Object obj) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo1582v(str, formatString(str2, obj));
        }
    }

    /* renamed from: v */
    public static void m1602v(String str, String str2, Object obj, Object obj2) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo1582v(str, formatString(str2, obj, obj2));
        }
    }

    /* renamed from: v */
    public static void m1601v(String str, String str2, Object obj, Object obj2, Object obj3) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo1582v(str, formatString(str2, obj, obj2, obj3));
        }
    }

    /* renamed from: v */
    public static void m1600v(String str, String str2, Object obj, Object obj2, Object obj3, Object obj4) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo1582v(str, formatString(str2, obj, obj2, obj3, obj4));
        }
    }

    /* renamed from: v */
    public static void m1612v(Class<?> cls, String str) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo1582v(getTag(cls), str);
        }
    }

    /* renamed from: v */
    public static void m1611v(Class<?> cls, String str, Object obj) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo1582v(getTag(cls), formatString(str, obj));
        }
    }

    /* renamed from: v */
    public static void m1610v(Class<?> cls, String str, Object obj, Object obj2) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo1582v(getTag(cls), formatString(str, obj, obj2));
        }
    }

    /* renamed from: v */
    public static void m1609v(Class<?> cls, String str, Object obj, Object obj2, Object obj3) {
        if (isLoggable(2)) {
            m1612v(cls, formatString(str, obj, obj2, obj3));
        }
    }

    /* renamed from: v */
    public static void m1608v(Class<?> cls, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo1582v(getTag(cls), formatString(str, obj, obj2, obj3, obj4));
        }
    }

    /* renamed from: v */
    public static void m1598v(String str, String str2, Object... objArr) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo1582v(str, formatString(str2, objArr));
        }
    }

    /* renamed from: v */
    public static void m1597v(String str, Throwable th, String str2, Object... objArr) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo1581v(str, formatString(str2, objArr), th);
        }
    }

    /* renamed from: v */
    public static void m1606v(Class<?> cls, String str, Object... objArr) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo1582v(getTag(cls), formatString(str, objArr));
        }
    }

    /* renamed from: v */
    public static void m1605v(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo1581v(getTag(cls), formatString(str, objArr), th);
        }
    }

    /* renamed from: v */
    public static void m1599v(String str, String str2, Throwable th) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo1581v(str, str2, th);
        }
    }

    /* renamed from: v */
    public static void m1607v(Class<?> cls, String str, Throwable th) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo1581v(getTag(cls), str, th);
        }
    }

    /* renamed from: d */
    public static void m1644d(String str, String str2) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo1588d(str, str2);
        }
    }

    /* renamed from: d */
    public static void m1643d(String str, String str2, Object obj) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo1588d(str, formatString(str2, obj));
        }
    }

    /* renamed from: d */
    public static void m1642d(String str, String str2, Object obj, Object obj2) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo1588d(str, formatString(str2, obj, obj2));
        }
    }

    /* renamed from: d */
    public static void m1641d(String str, String str2, Object obj, Object obj2, Object obj3) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo1588d(str, formatString(str2, obj, obj2, obj3));
        }
    }

    /* renamed from: d */
    public static void m1640d(String str, String str2, Object obj, Object obj2, Object obj3, Object obj4) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo1588d(str, formatString(str2, obj, obj2, obj3, obj4));
        }
    }

    /* renamed from: d */
    public static void m1652d(Class<?> cls, String str) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo1588d(getTag(cls), str);
        }
    }

    /* renamed from: d */
    public static void m1651d(Class<?> cls, String str, Object obj) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo1588d(getTag(cls), formatString(str, obj));
        }
    }

    /* renamed from: d */
    public static void m1650d(Class<?> cls, String str, Object obj, Object obj2) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo1588d(getTag(cls), formatString(str, obj, obj2));
        }
    }

    /* renamed from: d */
    public static void m1649d(Class<?> cls, String str, Object obj, Object obj2, Object obj3) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo1588d(getTag(cls), formatString(str, obj, obj2, obj3));
        }
    }

    /* renamed from: d */
    public static void m1648d(Class<?> cls, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo1588d(getTag(cls), formatString(str, obj, obj2, obj3, obj4));
        }
    }

    /* renamed from: d */
    public static void m1638d(String str, String str2, Object... objArr) {
        if (sHandler.isLoggable(3)) {
            m1644d(str, formatString(str2, objArr));
        }
    }

    /* renamed from: d */
    public static void m1637d(String str, Throwable th, String str2, Object... objArr) {
        if (sHandler.isLoggable(3)) {
            m1639d(str, formatString(str2, objArr), th);
        }
    }

    /* renamed from: d */
    public static void m1646d(Class<?> cls, String str, Object... objArr) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo1588d(getTag(cls), formatString(str, objArr));
        }
    }

    /* renamed from: d */
    public static void m1645d(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo1587d(getTag(cls), formatString(str, objArr), th);
        }
    }

    /* renamed from: d */
    public static void m1639d(String str, String str2, Throwable th) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo1587d(str, str2, th);
        }
    }

    /* renamed from: d */
    public static void m1647d(Class<?> cls, String str, Throwable th) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo1587d(getTag(cls), str, th);
        }
    }

    /* renamed from: i */
    public static void m1620i(String str, String str2) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo1584i(str, str2);
        }
    }

    /* renamed from: i */
    public static void m1619i(String str, String str2, Object obj) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo1584i(str, formatString(str2, obj));
        }
    }

    /* renamed from: i */
    public static void m1618i(String str, String str2, Object obj, Object obj2) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo1584i(str, formatString(str2, obj, obj2));
        }
    }

    /* renamed from: i */
    public static void m1617i(String str, String str2, Object obj, Object obj2, Object obj3) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo1584i(str, formatString(str2, obj, obj2, obj3));
        }
    }

    /* renamed from: i */
    public static void m1616i(String str, String str2, Object obj, Object obj2, Object obj3, Object obj4) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo1584i(str, formatString(str2, obj, obj2, obj3, obj4));
        }
    }

    /* renamed from: i */
    public static void m1628i(Class<?> cls, String str) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo1584i(getTag(cls), str);
        }
    }

    /* renamed from: i */
    public static void m1627i(Class<?> cls, String str, Object obj) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo1584i(getTag(cls), formatString(str, obj));
        }
    }

    /* renamed from: i */
    public static void m1626i(Class<?> cls, String str, Object obj, Object obj2) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo1584i(getTag(cls), formatString(str, obj, obj2));
        }
    }

    /* renamed from: i */
    public static void m1625i(Class<?> cls, String str, Object obj, Object obj2, Object obj3) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo1584i(getTag(cls), formatString(str, obj, obj2, obj3));
        }
    }

    /* renamed from: i */
    public static void m1624i(Class<?> cls, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo1584i(getTag(cls), formatString(str, obj, obj2, obj3, obj4));
        }
    }

    /* renamed from: i */
    public static void m1614i(String str, String str2, Object... objArr) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo1584i(str, formatString(str2, objArr));
        }
    }

    /* renamed from: i */
    public static void m1613i(String str, Throwable th, String str2, Object... objArr) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo1583i(str, formatString(str2, objArr), th);
        }
    }

    /* renamed from: i */
    public static void m1622i(Class<?> cls, String str, Object... objArr) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo1584i(getTag(cls), formatString(str, objArr));
        }
    }

    /* renamed from: i */
    public static void m1621i(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (isLoggable(4)) {
            sHandler.mo1583i(getTag(cls), formatString(str, objArr), th);
        }
    }

    /* renamed from: i */
    public static void m1615i(String str, String str2, Throwable th) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo1583i(str, str2, th);
        }
    }

    /* renamed from: i */
    public static void m1623i(Class<?> cls, String str, Throwable th) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo1583i(getTag(cls), str, th);
        }
    }

    /* renamed from: w */
    public static void m1592w(String str, String str2) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo1580w(str, str2);
        }
    }

    /* renamed from: w */
    public static void m1596w(Class<?> cls, String str) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo1580w(getTag(cls), str);
        }
    }

    /* renamed from: w */
    public static void m1590w(String str, String str2, Object... objArr) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo1580w(str, formatString(str2, objArr));
        }
    }

    /* renamed from: w */
    public static void m1589w(String str, Throwable th, String str2, Object... objArr) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo1579w(str, formatString(str2, objArr), th);
        }
    }

    /* renamed from: w */
    public static void m1594w(Class<?> cls, String str, Object... objArr) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo1580w(getTag(cls), formatString(str, objArr));
        }
    }

    /* renamed from: w */
    public static void m1593w(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (isLoggable(5)) {
            m1595w(cls, formatString(str, objArr), th);
        }
    }

    /* renamed from: w */
    public static void m1591w(String str, String str2, Throwable th) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo1579w(str, str2, th);
        }
    }

    /* renamed from: w */
    public static void m1595w(Class<?> cls, String str, Throwable th) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo1579w(getTag(cls), str, th);
        }
    }

    /* renamed from: e */
    public static void m1632e(String str, String str2) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo1586e(str, str2);
        }
    }

    /* renamed from: e */
    public static void m1636e(Class<?> cls, String str) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo1586e(getTag(cls), str);
        }
    }

    /* renamed from: e */
    public static void m1630e(String str, String str2, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo1586e(str, formatString(str2, objArr));
        }
    }

    /* renamed from: e */
    public static void m1629e(String str, Throwable th, String str2, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo1585e(str, formatString(str2, objArr), th);
        }
    }

    /* renamed from: e */
    public static void m1634e(Class<?> cls, String str, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo1586e(getTag(cls), formatString(str, objArr));
        }
    }

    /* renamed from: e */
    public static void m1633e(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo1585e(getTag(cls), formatString(str, objArr), th);
        }
    }

    /* renamed from: e */
    public static void m1631e(String str, String str2, Throwable th) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo1585e(str, str2, th);
        }
    }

    /* renamed from: e */
    public static void m1635e(Class<?> cls, String str, Throwable th) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo1585e(getTag(cls), str, th);
        }
    }

    public static void wtf(String str, String str2) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(str, str2);
        }
    }

    public static void wtf(Class<?> cls, String str) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(getTag(cls), str);
        }
    }

    public static void wtf(String str, String str2, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(str, formatString(str2, objArr));
        }
    }

    public static void wtf(String str, Throwable th, String str2, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(str, formatString(str2, objArr), th);
        }
    }

    public static void wtf(Class<?> cls, String str, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(getTag(cls), formatString(str, objArr));
        }
    }

    public static void wtf(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(getTag(cls), formatString(str, objArr), th);
        }
    }

    public static void wtf(String str, String str2, Throwable th) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(str, str2, th);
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
