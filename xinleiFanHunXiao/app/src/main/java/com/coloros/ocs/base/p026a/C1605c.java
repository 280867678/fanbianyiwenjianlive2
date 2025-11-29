package com.coloros.ocs.base.p026a;

import android.text.TextUtils;
import androidx.annotation.NonNull;

/* renamed from: com.coloros.ocs.base.a.c */
/* loaded from: classes6.dex */
public final class C1605c {
    /* renamed from: a */
    public static String m1866a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException("Given String is empty or null");
    }

    @NonNull
    /* renamed from: a */
    public static <T> T m1867a(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    /* renamed from: a */
    public static void m1865a(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* renamed from: b */
    public static void m1864b(String str) {
        if (C1603a.m1874a()) {
            throw new IllegalStateException(str);
        }
    }
}
