package com.google.common.base;

import com.google.common.annotations.GwtCompatible;

@GwtCompatible
/* loaded from: classes.dex */
public final class Preconditions {
    /* renamed from: a */
    public static void m19032a(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: b */
    public static void m19019b(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: c */
    public static int m19014c(int i, int i2, String str) {
        if (i >= 0 && i < i2) {
            return i;
        }
        throw new IndexOutOfBoundsException(m19036a(i, i2, str));
    }

    /* renamed from: d */
    public static int m19013d(int i, int i2, String str) {
        if (i >= 0 && i <= i2) {
            return i;
        }
        throw new IndexOutOfBoundsException(m19020b(i, i2, str));
    }

    /* renamed from: a */
    public static void m19031a(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* renamed from: b */
    public static void m19018b(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* renamed from: a */
    public static void m19030a(boolean z, String str, char c) {
        if (!z) {
            throw new IllegalArgumentException(Strings.m18958a(str, Character.valueOf(c)));
        }
    }

    /* renamed from: b */
    public static void m19017b(boolean z, String str, int i) {
        if (!z) {
            throw new IllegalStateException(Strings.m18958a(str, Integer.valueOf(i)));
        }
    }

    /* renamed from: a */
    public static void m19029a(boolean z, String str, int i) {
        if (!z) {
            throw new IllegalArgumentException(Strings.m18958a(str, Integer.valueOf(i)));
        }
    }

    /* renamed from: b */
    public static void m19016b(boolean z, String str, Object obj) {
        if (!z) {
            throw new IllegalStateException(Strings.m18958a(str, obj));
        }
    }

    /* renamed from: a */
    public static void m19027a(boolean z, String str, long j) {
        if (!z) {
            throw new IllegalArgumentException(Strings.m18958a(str, Long.valueOf(j)));
        }
    }

    /* renamed from: b */
    public static void m19015b(boolean z, String str, Object obj, Object obj2) {
        if (!z) {
            throw new IllegalStateException(Strings.m18958a(str, obj, obj2));
        }
    }

    /* renamed from: a */
    public static void m19026a(boolean z, String str, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(Strings.m18958a(str, obj));
        }
    }

    /* renamed from: b */
    public static int m19022b(int i, int i2) {
        m19013d(i, i2, "index");
        return i;
    }

    /* renamed from: a */
    public static void m19028a(boolean z, String str, int i, int i2) {
        if (!z) {
            throw new IllegalArgumentException(Strings.m18958a(str, Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }

    /* renamed from: b */
    public static String m19020b(int i, int i2, String str) {
        if (i < 0) {
            return Strings.m18958a("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return Strings.m18958a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException("negative size: " + i2);
    }

    /* renamed from: a */
    public static void m19025a(boolean z, String str, Object obj, int i) {
        if (!z) {
            throw new IllegalArgumentException(Strings.m18958a(str, obj, Integer.valueOf(i)));
        }
    }

    /* renamed from: a */
    public static void m19024a(boolean z, String str, Object obj, Object obj2) {
        if (!z) {
            throw new IllegalArgumentException(Strings.m18958a(str, obj, obj2));
        }
    }

    /* renamed from: a */
    public static void m19023a(boolean z, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (!z) {
            throw new IllegalArgumentException(Strings.m18958a(str, obj, obj2, obj3, obj4));
        }
    }

    /* renamed from: b */
    public static void m19021b(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException(m19037a(i, i2, i3));
        }
    }

    /* renamed from: a */
    public static <T> T m19035a(T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException();
    }

    /* renamed from: a */
    public static <T> T m19034a(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    /* renamed from: a */
    public static <T> T m19033a(T t, String str, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(Strings.m18958a(str, obj));
    }

    /* renamed from: a */
    public static int m19038a(int i, int i2) {
        m19014c(i, i2, "index");
        return i;
    }

    /* renamed from: a */
    public static String m19036a(int i, int i2, String str) {
        if (i < 0) {
            return Strings.m18958a("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return Strings.m18958a("%s (%s) must be less than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException("negative size: " + i2);
    }

    /* renamed from: a */
    public static String m19037a(int i, int i2, int i3) {
        if (i < 0 || i > i3) {
            return m19020b(i, i3, "start index");
        }
        return (i2 < 0 || i2 > i3) ? m19020b(i2, i3, "end index") : Strings.m18958a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
    }
}
