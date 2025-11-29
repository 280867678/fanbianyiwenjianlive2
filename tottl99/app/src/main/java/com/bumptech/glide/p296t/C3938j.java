package com.bumptech.glide.p296t;

import android.text.TextUtils;
import java.util.Collection;
import java.util.Objects;

/* renamed from: com.bumptech.glide.t.j */
/* loaded from: classes.dex */
public final class C3938j {
    /* renamed from: a */
    public static void m17436a(boolean z, String str) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(str);
    }

    /* renamed from: b */
    public static String m17437b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }

    /* renamed from: c */
    public static <T extends Collection<Y>, Y> T m17438c(T t) {
        if (!t.isEmpty()) {
            return t;
        }
        throw new IllegalArgumentException("Must not be empty.");
    }

    /* renamed from: d */
    public static <T> T m17439d(T t) {
        return (T) m17440e(t, "Argument must not be null");
    }

    /* renamed from: e */
    public static <T> T m17440e(T t, String str) {
        Objects.requireNonNull(t, str);
        return t;
    }
}
