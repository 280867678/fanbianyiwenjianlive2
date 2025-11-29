package com.coloros.ocs.base.p055a;

import android.text.TextUtils;

/* renamed from: com.coloros.ocs.base.a.c */
public final class C1204c {
    /* renamed from: a */
    public static String m1598a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException("Given String is empty or null");
    }

    /* renamed from: a */
    public static <T> T m1597a(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    /* renamed from: a */
    public static void m1599a(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }
}
