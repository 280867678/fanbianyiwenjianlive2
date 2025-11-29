package org.apache.http.util;

import java.util.Collection;

/* loaded from: classes3.dex */
public class Args {
    /* renamed from: a */
    public static void m473a(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: b */
    public static <T extends CharSequence> T m470b(T t, String str) {
        if (t == null) {
            throw new IllegalArgumentException(str + " may not be null");
        } else if (!TextUtils.m426b(t)) {
            return t;
        } else {
            throw new IllegalArgumentException(str + " may not be blank");
        }
    }

    /* renamed from: c */
    public static <T extends CharSequence> T m469c(T t, String str) {
        if (t == null) {
            throw new IllegalArgumentException(str + " may not be null");
        } else if (!TextUtils.m425c(t)) {
            return t;
        } else {
            throw new IllegalArgumentException(str + " may not be empty");
        }
    }

    /* renamed from: a */
    public static void m472a(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    /* renamed from: a */
    public static <T> T m475a(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new IllegalArgumentException(str + " may not be null");
    }

    /* renamed from: a */
    public static <T extends CharSequence> T m476a(T t, String str) {
        if (t == null) {
            throw new IllegalArgumentException(str + " may not be null");
        } else if (t.length() == 0) {
            throw new IllegalArgumentException(str + " may not be empty");
        } else if (!TextUtils.m427a(t)) {
            return t;
        } else {
            throw new IllegalArgumentException(str + " may not contain blanks");
        }
    }

    /* renamed from: b */
    public static int m471b(int i, String str) {
        if (i > 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " may not be negative or zero");
    }

    /* renamed from: a */
    public static <E, T extends Collection<E>> T m474a(T t, String str) {
        if (t == null) {
            throw new IllegalArgumentException(str + " may not be null");
        } else if (!t.isEmpty()) {
            return t;
        } else {
            throw new IllegalArgumentException(str + " may not be empty");
        }
    }

    /* renamed from: a */
    public static int m478a(int i, String str) {
        if (i >= 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " may not be negative");
    }

    /* renamed from: a */
    public static long m477a(long j, String str) {
        if (j >= 0) {
            return j;
        }
        throw new IllegalArgumentException(str + " may not be negative");
    }
}
