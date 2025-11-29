package com.coloros.ocs.base.p128a;

import android.text.TextUtils;
import androidx.annotation.NonNull;

/* renamed from: com.coloros.ocs.base.a.c */
/* loaded from: classes2.dex */
public final class C4015c {
    /* renamed from: a */
    public static String m57127a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException("Given String is empty or null");
    }

    @NonNull
    /* renamed from: a */
    public static <T> T m57128a(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    /* renamed from: a */
    public static void m57126a(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* renamed from: b */
    public static void m57125b(String str) {
        if (C4013a.m57139a()) {
            throw new IllegalStateException(str);
        }
    }
}
