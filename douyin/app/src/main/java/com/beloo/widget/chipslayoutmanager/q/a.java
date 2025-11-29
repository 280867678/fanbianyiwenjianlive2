package com.beloo.widget.chipslayoutmanager.q;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: AssertionUtils.java */
/* loaded from: classes.dex */
public class a {
    private a() {
    }

    public static <T> void a(@Nullable T t, @NonNull String str) throws AssertionError {
        if (t == null) {
            throw new AssertionError(str + " can't be null.");
        }
    }

    public static <T> void a(@NonNull T t, @NonNull Class<?> cls, @NonNull String str) throws AssertionError {
        a(!cls.isInstance(t), str + " is not instance of " + cls.getName() + ".");
    }

    public static <T> void a(@NonNull T t, @NonNull T t2, @NonNull String str) throws AssertionError {
        boolean z = t == t2 || t.equals(t2);
        a(z, str + " can't be equal to " + String.valueOf(t2) + ".");
    }

    public static void a(String str, String str2) throws AssertionError {
        boolean z = TextUtils.isEmpty(str) || TextUtils.isEmpty(str.trim());
        a(z, str2 + " can't be empty.");
    }

    public static void a(boolean z, @NonNull String str) {
        if (z) {
            throw new AssertionError(str);
        }
    }
}
