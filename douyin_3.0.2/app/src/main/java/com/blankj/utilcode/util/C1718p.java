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
/* renamed from: com.blankj.utilcode.util.p */
/* loaded from: classes.dex */
public final class C1718p {
    /* renamed from: a */
    public static int m26067a(@ColorInt int i, @FloatRange(from = 0.0d, m38906to = 1.0d) float f) {
        return (i & ViewCompat.f3798r) | (((int) ((f * 255.0f) + 0.5f)) << 24);
    }

    /* renamed from: a */
    public static int m26066a(@ColorInt int i, @IntRange(from = 0, m38905to = 255) int i2) {
        return (i & ViewCompat.f3798r) | (i2 << 24);
    }

    /* renamed from: b */
    public static int m26062b(@ColorInt int i, @FloatRange(from = 0.0d, m38906to = 1.0d) float f) {
        return (i & (-16711681)) | (((int) ((f * 255.0f) + 0.5f)) << 16);
    }

    /* renamed from: b */
    public static int m26061b(@ColorInt int i, @IntRange(from = 0, m38905to = 255) int i2) {
        return (i & (-16711681)) | (i2 << 16);
    }

    /* renamed from: c */
    public static int m26059c(@ColorInt int i, @FloatRange(from = 0.0d, m38906to = 1.0d) float f) {
        return (i & (-65281)) | (((int) ((f * 255.0f) + 0.5f)) << 8);
    }

    /* renamed from: c */
    public static int m26058c(@ColorInt int i, @IntRange(from = 0, m38905to = 255) int i2) {
        return (i & (-65281)) | (i2 << 8);
    }

    /* renamed from: d */
    public static int m26057d(@ColorInt int i, @FloatRange(from = 0.0d, m38906to = 1.0d) float f) {
        return (i & InputDeviceCompat.f4092u) | ((int) ((f * 255.0f) + 0.5f));
    }

    /* renamed from: d */
    public static int m26056d(@ColorInt int i, @IntRange(from = 0, m38905to = 255) int i2) {
        return (i & InputDeviceCompat.f4092u) | i2;
    }

    private C1718p() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static int m26068a(@ColorRes int i) {
        return ContextCompat.m35928c(Utils.m27424a(), i);
    }

    /* renamed from: a */
    public static int m26065a(@NonNull String str) {
        if (str != null) {
            return Color.parseColor(str);
        }
        throw new NullPointerException("Argument 'colorString' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static String m26063b(@ColorInt int i) {
        String hexString = Integer.toHexString(i & ViewCompat.f3798r);
        while (hexString.length() < 6) {
            hexString = "0" + hexString;
        }
        return "#" + hexString;
    }

    /* renamed from: c */
    public static String m26060c(@ColorInt int i) {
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
    public static int m26069a() {
        return m26064a(true);
    }

    /* renamed from: a */
    public static int m26064a(boolean z) {
        return (z ? ((int) (Math.random() * 256.0d)) << 24 : ViewCompat.f3799s) | ((int) (Math.random() * 1.6777216E7d));
    }
}
