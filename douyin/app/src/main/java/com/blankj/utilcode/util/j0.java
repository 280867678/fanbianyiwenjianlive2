package com.blankj.utilcode.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;

/* compiled from: NumberUtils.java */
/* loaded from: classes.dex */
public final class j0 {

    /* renamed from: a  reason: collision with root package name */
    private static final ThreadLocal<DecimalFormat> f3594a = new a();

    /* compiled from: NumberUtils.java */
    /* loaded from: classes.dex */
    static class a extends ThreadLocal<DecimalFormat> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public DecimalFormat initialValue() {
            return (DecimalFormat) NumberFormat.getInstance();
        }
    }

    private j0() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static DecimalFormat a() {
        return f3594a.get();
    }

    public static String a(float f, int i) {
        return a(f, false, 1, i, true);
    }

    public static String a(float f, int i, boolean z) {
        return a(f, false, 1, i, z);
    }

    public static String a(float f, int i, int i2, boolean z) {
        return a(f, false, i, i2, z);
    }

    public static String a(float f, boolean z, int i) {
        return a(f, z, 1, i, true);
    }

    public static String a(float f, boolean z, int i, boolean z2) {
        return a(f, z, 1, i, z2);
    }

    public static String a(float f, boolean z, int i, int i2, boolean z2) {
        return a(a(f), z, i, i2, z2);
    }

    public static String a(double d2, int i) {
        return a(d2, false, 1, i, true);
    }

    public static String a(double d2, int i, boolean z) {
        return a(d2, false, 1, i, z);
    }

    public static String a(double d2, int i, int i2, boolean z) {
        return a(d2, false, i, i2, z);
    }

    public static String a(double d2, boolean z, int i) {
        return a(d2, z, 1, i, true);
    }

    public static String a(double d2, boolean z, int i, boolean z2) {
        return a(d2, z, 1, i, z2);
    }

    public static String a(double d2, boolean z, int i, int i2, boolean z2) {
        DecimalFormat a2 = a();
        a2.setGroupingUsed(z);
        a2.setRoundingMode(z2 ? RoundingMode.HALF_UP : RoundingMode.DOWN);
        a2.setMinimumIntegerDigits(i);
        a2.setMinimumFractionDigits(i2);
        a2.setMaximumFractionDigits(i2);
        return a2.format(d2);
    }

    public static double a(float f) {
        return new BigDecimal(String.valueOf(f)).doubleValue();
    }
}
