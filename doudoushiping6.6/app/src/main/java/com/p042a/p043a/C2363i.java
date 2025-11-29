package com.p042a.p043a;

import java.util.Comparator;

/* renamed from: com.a.a.i */
/* loaded from: classes2.dex */
public final class C2363i {
    /* renamed from: a */
    public static int m68001a(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    /* renamed from: a */
    public static int m68000a(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    private C2363i() {
    }

    /* renamed from: a */
    public static boolean m67998a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: a */
    public static int m67999a(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    /* renamed from: a */
    public static int m67995a(Object... objArr) {
        if (objArr == null) {
            return 0;
        }
        int i = 1;
        for (Object obj : objArr) {
            i = (i * 31) + m67999a(obj);
        }
        return i;
    }

    /* renamed from: a */
    public static String m67996a(Object obj, String str) {
        return obj != null ? obj.toString() : str;
    }

    /* renamed from: a */
    public static <T> int m67997a(T t, T t2, Comparator<? super T> comparator) {
        if (t == t2) {
            return 0;
        }
        return comparator.compare(t, t2);
    }

    /* renamed from: b */
    public static <T> T m67994b(T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException();
    }

    /* renamed from: b */
    public static <T> T m67993b(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }
}
