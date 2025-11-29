package com.google.android.material.resources;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public class MaterialAttributes {
    @Nullable
    /* renamed from: a */
    public static TypedValue m20262a(@NonNull Context context, @AttrRes int i) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    /* renamed from: a */
    public static int m20260a(@NonNull Context context, @AttrRes int i, @NonNull String str) {
        TypedValue a = m20262a(context, i);
        if (a != null) {
            return a.data;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i)));
    }

    /* renamed from: a */
    public static int m20258a(@NonNull View view, @AttrRes int i) {
        return m20260a(view.getContext(), i, view.getClass().getCanonicalName());
    }

    /* renamed from: a */
    public static boolean m20259a(@NonNull Context context, @AttrRes int i, boolean z) {
        TypedValue a = m20262a(context, i);
        return (a == null || a.type != 18) ? z : a.data != 0;
    }

    /* renamed from: a */
    public static int m20261a(@NonNull Context context, @AttrRes int i, int i2) {
        TypedValue a = m20262a(context, i);
        return (a == null || a.type != 16) ? i2 : a.data;
    }
}
