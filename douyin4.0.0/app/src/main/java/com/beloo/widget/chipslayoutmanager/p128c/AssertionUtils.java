package com.beloo.widget.chipslayoutmanager.p128c;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: com.beloo.widget.chipslayoutmanager.c.a */
/* loaded from: classes.dex */
public class AssertionUtils {
    private AssertionUtils() {
    }

    /* renamed from: a */
    public static <T> void m32055a(@Nullable T t, @NonNull String str) throws AssertionError {
        if (t == null) {
            throw new AssertionError(str + " can't be null.");
        }
    }

    /* renamed from: a */
    public static <T> void m32057a(@NonNull T t, @NonNull Class<?> cls, @NonNull String str) throws AssertionError {
        m32053a(!cls.isInstance(t), str + " is not instance of " + cls.getName() + ".");
    }

    /* renamed from: a */
    public static <T> void m32056a(@NonNull T t, @NonNull T t2, @NonNull String str) throws AssertionError {
        boolean z = t == t2 || t.equals(t2);
        m32053a(z, str + " can't be equal to " + String.valueOf(t2) + ".");
    }

    /* renamed from: a */
    public static void m32054a(String str, String str2) throws AssertionError {
        boolean z = TextUtils.isEmpty(str) || TextUtils.isEmpty(str.trim());
        m32053a(z, str2 + " can't be empty.");
    }

    /* renamed from: a */
    public static void m32053a(boolean z, @NonNull String str) {
        if (z) {
            throw new AssertionError(str);
        }
    }
}
