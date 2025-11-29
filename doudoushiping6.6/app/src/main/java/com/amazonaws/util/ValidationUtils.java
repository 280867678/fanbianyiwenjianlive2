package com.amazonaws.util;

import java.util.Collection;

/* loaded from: classes2.dex */
public class ValidationUtils {
    /* renamed from: a */
    public static <T> T m61850a(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new IllegalArgumentException(String.format("%s cannot be null", str));
    }

    /* renamed from: b */
    public static void m61845b(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: a */
    public static void m61848a(String str, Object... objArr) {
        for (Object obj : objArr) {
            if (obj != null) {
                throw new IllegalArgumentException(str);
            }
        }
    }

    /* renamed from: a */
    public static int m61851a(int i, String str) {
        if (i > 0) {
            return i;
        }
        throw new IllegalArgumentException(String.format("%s must be positive", str));
    }

    /* renamed from: a */
    public static <T extends Collection<?>> T m61847a(T t, String str) {
        m61850a(t, str);
        if (!t.isEmpty()) {
            return t;
        }
        throw new IllegalArgumentException(String.format("%s cannot be empty", str));
    }

    /* renamed from: a */
    public static <T> T[] m61846a(T[] tArr, String str) {
        m61850a(tArr, str);
        if (tArr.length != 0) {
            return tArr;
        }
        throw new IllegalArgumentException(String.format("%s cannot be empty", str));
    }

    /* renamed from: a */
    public static String m61849a(String str, String str2) {
        m61850a(str, str2);
        if (!str.isEmpty()) {
            return str;
        }
        throw new IllegalArgumentException(String.format("%s cannot be empty", str2));
    }
}
