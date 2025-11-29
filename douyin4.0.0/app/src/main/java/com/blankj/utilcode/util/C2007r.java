package com.blankj.utilcode.util;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.ViewCompat;

/* compiled from: ColorUtils.java */
/* renamed from: com.blankj.utilcode.util.r */
/* loaded from: classes.dex */
public final class C2007r {
    /* renamed from: a */
    public static int m29104a(@ColorInt int i, @FloatRange(from = 0.0d, m43839to = 1.0d) float f) {
        return (i & ViewCompat.f5178r) | (((int) ((f * 255.0f) + 0.5f)) << 24);
    }

    /* renamed from: a */
    public static int m29103a(@ColorInt int i, @IntRange(from = 0, m43838to = 255) int i2) {
        return (i & ViewCompat.f5178r) | (i2 << 24);
    }

    /* renamed from: b */
    public static int m29099b(@ColorInt int i, @FloatRange(from = 0.0d, m43839to = 1.0d) float f) {
        return (i & (-16711681)) | (((int) ((f * 255.0f) + 0.5f)) << 16);
    }

    /* renamed from: b */
    public static int m29098b(@ColorInt int i, @IntRange(from = 0, m43838to = 255) int i2) {
        return (i & (-16711681)) | (i2 << 16);
    }

    /* renamed from: c */
    public static int m29096c(@ColorInt int i, @FloatRange(from = 0.0d, m43839to = 1.0d) float f) {
        return (i & (-65281)) | (((int) ((f * 255.0f) + 0.5f)) << 8);
    }

    /* renamed from: c */
    public static int m29095c(@ColorInt int i, @IntRange(from = 0, m43838to = 255) int i2) {
        return (i & (-65281)) | (i2 << 8);
    }

    /* renamed from: d */
    public static int m29094d(@ColorInt int i, @FloatRange(from = 0.0d, m43839to = 1.0d) float f) {
        return (i & InputDeviceCompat.f5520u) | ((int) ((f * 255.0f) + 0.5f));
    }

    /* renamed from: d */
    public static int m29093d(@ColorInt int i, @IntRange(from = 0, m43838to = 255) int i2) {
        return (i & InputDeviceCompat.f5520u) | i2;
    }

    private C2007r() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static int m29105a(@ColorRes int i) {
        return ContextCompat.m39724c(C1973bg.m29992a(), i);
    }

    /* renamed from: a */
    public static int m29102a(@NonNull String str) {
        if (str != null) {
            return Color.parseColor(str);
        }
        throw new NullPointerException("Argument 'colorString' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static String m29100b(@ColorInt int i) {
        String hexString = Integer.toHexString(i & ViewCompat.f5178r);
        while (hexString.length() < 6) {
            hexString = "0" + hexString;
        }
        return "#" + hexString;
    }

    /* renamed from: c */
    public static String m29097c(@ColorInt int i) {
        String hexString = Integer.toHexString(i);
        while (hexString.length() < 6) {
            hexString = "0" + hexString;
        }
        while (hexString.length() < 8) {
            hexString = "f" + hexString;
        }
        return "#" + hexString;
    }

    /* renamed from: a */
    public static int m29106a() {
        return m29101a(true);
    }

    /* renamed from: a */
    public static int m29101a(boolean z) {
        return (z ? ((int) (Math.random() * 256.0d)) << 24 : ViewCompat.f5179s) | ((int) (Math.random() * 1.6777216E7d));
    }
}
