package com.blankj.utilcode.util;

import android.graphics.Color;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0239m;
import android.support.annotation.AbstractC0243q;
import android.support.annotation.AbstractC0250x;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.view.InputDeviceCompat;
import com.one.cucumber.constants.C8899c;

/* renamed from: com.blankj.utilcode.util.p */
/* loaded from: classes2.dex */
public final class C3696p {
    /* renamed from: a */
    public static int m58316a(@AbstractC0237k int i, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return (i & 16777215) | (((int) ((f * 255.0f) + 0.5f)) << 24);
    }

    /* renamed from: a */
    public static int m58315a(@AbstractC0237k int i, @AbstractC0250x(m72204a = 0, m72203b = 255) int i2) {
        return (i & 16777215) | (i2 << 24);
    }

    /* renamed from: b */
    public static int m58311b(@AbstractC0237k int i, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return (i & (-16711681)) | (((int) ((f * 255.0f) + 0.5f)) << 16);
    }

    /* renamed from: b */
    public static int m58310b(@AbstractC0237k int i, @AbstractC0250x(m72204a = 0, m72203b = 255) int i2) {
        return (i & (-16711681)) | (i2 << 16);
    }

    /* renamed from: c */
    public static int m58308c(@AbstractC0237k int i, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return (i & (-65281)) | (((int) ((f * 255.0f) + 0.5f)) << 8);
    }

    /* renamed from: c */
    public static int m58307c(@AbstractC0237k int i, @AbstractC0250x(m72204a = 0, m72203b = 255) int i2) {
        return (i & (-65281)) | (i2 << 8);
    }

    /* renamed from: d */
    public static int m58306d(@AbstractC0237k int i, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return (i & InputDeviceCompat.SOURCE_ANY) | ((int) ((f * 255.0f) + 0.5f));
    }

    /* renamed from: d */
    public static int m58305d(@AbstractC0237k int i, @AbstractC0250x(m72204a = 0, m72203b = 255) int i2) {
        return (i & InputDeviceCompat.SOURCE_ANY) | i2;
    }

    private C3696p() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static int m58317a(@AbstractC0239m int i) {
        return ContextCompat.getColor(Utils.m59791a(), i);
    }

    /* renamed from: a */
    public static int m58314a(@AbstractC0208af String str) {
        if (str != null) {
            return Color.parseColor(str);
        }
        throw new NullPointerException("Argument 'colorString' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static String m58312b(@AbstractC0237k int i) {
        String hexString = Integer.toHexString(i & 16777215);
        while (hexString.length() < 6) {
            hexString = "0" + hexString;
        }
        return "#" + hexString;
    }

    /* renamed from: c */
    public static String m58309c(@AbstractC0237k int i) {
        String hexString = Integer.toHexString(i);
        while (hexString.length() < 6) {
            hexString = "0" + hexString;
        }
        while (hexString.length() < 8) {
            hexString = C8899c.C8901b.f28961f + hexString;
        }
        return "#" + hexString;
    }

    /* renamed from: a */
    public static int m58318a() {
        return m58313a(true);
    }

    /* renamed from: a */
    public static int m58313a(boolean z) {
        return (z ? ((int) (Math.random() * 256.0d)) << 24 : -16777216) | ((int) (Math.random() * 1.6777216E7d));
    }
}
