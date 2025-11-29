package com.beloo.widget.chipslayoutmanager.p121c;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: com.beloo.widget.chipslayoutmanager.c.a */
/* loaded from: classes.dex */
public class AssertionUtils {
    private AssertionUtils() {
    }

    /* renamed from: a */
    public static <T> void m28206a(@Nullable T t, @NonNull String str) throws AssertionError {
        if (t == null) {
            throw new AssertionError(str + " can't be null.");
        }
    }

    /* renamed from: a */
    public static <T> void m28208a(@NonNull T t, @NonNull Class<?> cls, @NonNull String str) throws AssertionError {
        m28204a(!cls.isInstance(t), str + " is not instance of " + cls.getName() + ".");
    }

    /* renamed from: a */
    public static <T> void m28207a(@NonNull T t, @NonNull T t2, @NonNull String str) throws AssertionError {
        boolean z = t == t2 || t.equals(t2);
        m28204a(z, str + " can't be equal to " + String.valueOf(t2) + ".");
    }

    /* renamed from: a */
    public static void m28205a(String str, String str2) throws AssertionError {
        boolean z = TextUtils.isEmpty(str) || TextUtils.isEmpty(str.trim());
        m28204a(z, str2 + " can't be empty.");
    }

    /* renamed from: a */
    public static void m28204a(boolean z, @NonNull String str) {
        if (z) {
            throw new AssertionError(str);
        }
    }
}
