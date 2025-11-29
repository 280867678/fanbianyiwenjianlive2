package com.bumptech.glide.p300t;

import android.text.TextUtils;
import java.util.Collection;
import java.util.Objects;

/* renamed from: com.bumptech.glide.t.j */
/* loaded from: classes.dex */
public final class C4029j {
    /* renamed from: a */
    public static void m13875a(boolean z, String str) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(str);
    }

    /* renamed from: b */
    public static String m13874b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }

    /* renamed from: c */
    public static <T extends Collection<Y>, Y> T m13873c(T t) {
        if (!t.isEmpty()) {
            return t;
        }
        throw new IllegalArgumentException("Must not be empty.");
    }

    /* renamed from: d */
    public static <T> T m13872d(T t) {
        return (T) m13871e(t, "Argument must not be null");
    }

    /* renamed from: e */
    public static <T> T m13871e(T t, String str) {
        Objects.requireNonNull(t, str);
        return t;
    }
}
