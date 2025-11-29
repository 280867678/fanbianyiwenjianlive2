package com.blankj.utilcode.util;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.core.content.c;
import androidx.core.view.ViewCompat;
import androidx.core.view.i;

/* compiled from: ColorUtils.java */
/* loaded from: classes.dex */
public final class s {
    private s() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static int a(@ColorRes int i) {
        return c.a(g1.a(), i);
    }

    public static int a(@ColorInt int i, @FloatRange(from = 0.0d, to = 1.0d) float f) {
        return (i & ViewCompat.s) | (((int) ((f * 255.0f) + 0.5f)) << 24);
    }

    public static int a(@ColorInt int i, @IntRange(from = 0, to = 255) int i2) {
        return (i & ViewCompat.s) | (i2 << 24);
    }

    public static int b(@ColorInt int i, @FloatRange(from = 0.0d, to = 1.0d) float f) {
        return (i & i.u) | ((int) ((f * 255.0f) + 0.5f));
    }

    public static int b(@ColorInt int i, @IntRange(from = 0, to = 255) int i2) {
        return (i & i.u) | i2;
    }

    public static String b(@ColorInt int i) {
        String hexString = Integer.toHexString(i);
        while (hexString.length() < 6) {
            hexString = "0" + hexString;
        }
        while (hexString.length() < 8) {
            hexString = "f" + hexString;
        }
        return "#" + hexString;
    }

    public static int c(@ColorInt int i, @FloatRange(from = 0.0d, to = 1.0d) float f) {
        return (i & (-65281)) | (((int) ((f * 255.0f) + 0.5f)) << 8);
    }

    public static int c(@ColorInt int i, @IntRange(from = 0, to = 255) int i2) {
        return (i & (-65281)) | (i2 << 8);
    }

    public static String c(@ColorInt int i) {
        String hexString = Integer.toHexString(i & ViewCompat.s);
        while (hexString.length() < 6) {
            hexString = "0" + hexString;
        }
        return "#" + hexString;
    }

    public static int d(@ColorInt int i, @FloatRange(from = 0.0d, to = 1.0d) float f) {
        return (i & (-16711681)) | (((int) ((f * 255.0f) + 0.5f)) << 16);
    }

    public static int d(@ColorInt int i, @IntRange(from = 0, to = 255) int i2) {
        return (i & (-16711681)) | (i2 << 16);
    }

    public static boolean d(@ColorInt int i) {
        return ((((double) Color.red(i)) * 0.299d) + (((double) Color.green(i)) * 0.587d)) + (((double) Color.blue(i)) * 0.114d) >= 127.5d;
    }

    public static int a(@NonNull String str) {
        if (str != null) {
            return Color.parseColor(str);
        }
        throw new NullPointerException("Argument 'colorString' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static int a() {
        return a(true);
    }

    public static int a(boolean z) {
        return (z ? ((int) (Math.random() * 256.0d)) << 24 : ViewCompat.t) | ((int) (Math.random() * 1.6777216E7d));
    }
}
