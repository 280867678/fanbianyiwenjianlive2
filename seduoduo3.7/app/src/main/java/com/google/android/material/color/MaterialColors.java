package com.google.android.material.color;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.resources.MaterialAttributes;

/* loaded from: classes.dex */
public class MaterialColors {
    @ColorInt
    /* renamed from: a */
    public static int m21056a(@NonNull View view, @AttrRes int i) {
        return MaterialAttributes.m20258a(view, i);
    }

    @ColorInt
    /* renamed from: b */
    public static int m21053b(@ColorInt int i, @ColorInt int i2) {
        return ColorUtils.m40047b(i2, i);
    }

    @ColorInt
    /* renamed from: a */
    public static int m21057a(Context context, @AttrRes int i, String str) {
        return MaterialAttributes.m20260a(context, i, str);
    }

    @ColorInt
    /* renamed from: a */
    public static int m21055a(@NonNull View view, @AttrRes int i, @ColorInt int i2) {
        return m21058a(view.getContext(), i, i2);
    }

    @ColorInt
    /* renamed from: a */
    public static int m21058a(@NonNull Context context, @AttrRes int i, @ColorInt int i2) {
        TypedValue a = MaterialAttributes.m20262a(context, i);
        return a != null ? a.data : i2;
    }

    @ColorInt
    /* renamed from: a */
    public static int m21054a(@NonNull View view, @AttrRes int i, @AttrRes int i2, @FloatRange(from = 0.0d, to = 1.0d) float f) {
        return m21059a(m21056a(view, i), m21056a(view, i2), f);
    }

    @ColorInt
    /* renamed from: a */
    public static int m21059a(@ColorInt int i, @ColorInt int i2, @FloatRange(from = 0.0d, to = 1.0d) float f) {
        return m21053b(i, ColorUtils.m40046c(i2, Math.round(Color.alpha(i2) * f)));
    }

    @ColorInt
    /* renamed from: a */
    public static int m21060a(@ColorInt int i, @IntRange(from = 0, to = 255) int i2) {
        return ColorUtils.m40046c(i, (Color.alpha(i) * i2) / 255);
    }

    /* renamed from: a */
    public static boolean m21061a(@ColorInt int i) {
        return i != 0 && ColorUtils.m40052a(i) > 0.5d;
    }
}
