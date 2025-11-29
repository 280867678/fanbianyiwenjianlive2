package com.bumptech.glide.util;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;

/* compiled from: Preconditions.java */
/* renamed from: com.bumptech.glide.util.k */
/* loaded from: classes.dex */
public final class C2280k {
    private C2280k() {
    }

    /* renamed from: a */
    public static void m27318a(boolean z, @NonNull String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    @NonNull
    /* renamed from: a */
    public static <T> T m27322a(@Nullable T t) {
        return (T) m27321a(t, "Argument must not be null");
    }

    @NonNull
    /* renamed from: a */
    public static <T> T m27321a(@Nullable T t, @NonNull String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    @NonNull
    /* renamed from: a */
    public static String m27320a(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }

    @NonNull
    /* renamed from: a */
    public static <T extends Collection<Y>, Y> T m27319a(@NonNull T t) {
        if (!t.isEmpty()) {
            return t;
        }
        throw new IllegalArgumentException("Must not be empty.");
    }
}
