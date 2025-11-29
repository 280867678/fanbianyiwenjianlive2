package com.google.android.material.resources;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleableRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.TintTypedArray;

/* loaded from: classes.dex */
public class MaterialResources {
    @Nullable
    /* renamed from: a */
    public static ColorStateList m20256a(@NonNull Context context, @NonNull TypedArray typedArray, @StyleableRes int i) {
        int color;
        int resourceId;
        ColorStateList b;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0 && (b = AppCompatResources.m42476b(context, resourceId)) != null) {
            return b;
        }
        if (Build.VERSION.SDK_INT > 15 || (color = typedArray.getColor(i, -1)) == -1) {
            return typedArray.getColorStateList(i);
        }
        return ColorStateList.valueOf(color);
    }

    @Nullable
    /* renamed from: b */
    public static Drawable m20251b(@NonNull Context context, @NonNull TypedArray typedArray, @StyleableRes int i) {
        int resourceId;
        Drawable c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (c = AppCompatResources.m42475c(context, resourceId)) == null) ? typedArray.getDrawable(i) : c;
    }

    @Nullable
    /* renamed from: c */
    public static TextAppearance m20250c(@NonNull Context context, @NonNull TypedArray typedArray, @StyleableRes int i) {
        int resourceId;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        return new TextAppearance(context, resourceId);
    }

    /* renamed from: b */
    public static boolean m20252b(@NonNull Context context) {
        return context.getResources().getConfiguration().fontScale >= 2.0f;
    }

    @Nullable
    /* renamed from: a */
    public static ColorStateList m20254a(@NonNull Context context, @NonNull TintTypedArray tintTypedArray, @StyleableRes int i) {
        int a;
        int g;
        ColorStateList b;
        if (tintTypedArray.m41666g(i) && (g = tintTypedArray.m41665g(i, 0)) != 0 && (b = AppCompatResources.m42476b(context, g)) != null) {
            return b;
        }
        if (Build.VERSION.SDK_INT > 15 || (a = tintTypedArray.m41684a(i, -1)) == -1) {
            return tintTypedArray.m41686a(i);
        }
        return ColorStateList.valueOf(a);
    }

    /* renamed from: a */
    public static int m20255a(@NonNull Context context, @NonNull TypedArray typedArray, @StyleableRes int i, int i2) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i, i2);
        }
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, i2);
        obtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    /* renamed from: a */
    public static boolean m20257a(@NonNull Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    @StyleableRes
    /* renamed from: a */
    public static int m20253a(@NonNull TypedArray typedArray, @StyleableRes int i, @StyleableRes int i2) {
        return typedArray.hasValue(i) ? i : i2;
    }
}
