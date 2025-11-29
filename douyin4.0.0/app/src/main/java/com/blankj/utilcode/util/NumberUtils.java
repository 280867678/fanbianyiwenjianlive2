package com.blankj.utilcode.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;

/* renamed from: com.blankj.utilcode.util.ai */
/* loaded from: classes.dex */
public final class NumberUtils {

    /* renamed from: a */
    private static final ThreadLocal<DecimalFormat> f12593a = new ThreadLocal<DecimalFormat>() { // from class: com.blankj.utilcode.util.ai.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public DecimalFormat initialValue() {
            return (DecimalFormat) NumberFormat.getInstance();
        }
    };

    /* renamed from: a */
    public static DecimalFormat m30736a() {
        return f12593a.get();
    }

    private NumberUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static String m30728a(float f, int i) {
        return m30724a(f, false, 1, i, true);
    }

    /* renamed from: a */
    public static String m30726a(float f, int i, boolean z) {
        return m30724a(f, false, 1, i, z);
    }

    /* renamed from: a */
    public static String m30727a(float f, int i, int i2, boolean z) {
        return m30724a(f, false, i, i2, z);
    }

    /* renamed from: a */
    public static String m30725a(float f, boolean z, int i) {
        return m30724a(f, z, 1, i, true);
    }

    /* renamed from: a */
    public static String m30723a(float f, boolean z, int i, boolean z2) {
        return m30724a(f, z, 1, i, z2);
    }

    /* renamed from: a */
    public static String m30724a(float f, boolean z, int i, int i2, boolean z2) {
        return m30731a(m30729a(f), z, i, i2, z2);
    }

    /* renamed from: a */
    public static String m30735a(double d, int i) {
        return m30731a(d, false, 1, i, true);
    }

    /* renamed from: a */
    public static String m30733a(double d, int i, boolean z) {
        return m30731a(d, false, 1, i, z);
    }

    /* renamed from: a */
    public static String m30734a(double d, int i, int i2, boolean z) {
        return m30731a(d, false, i, i2, z);
    }

    /* renamed from: a */
    public static String m30732a(double d, boolean z, int i) {
        return m30731a(d, z, 1, i, true);
    }

    /* renamed from: a */
    public static String m30730a(double d, boolean z, int i, boolean z2) {
        return m30731a(d, z, 1, i, z2);
    }

    /* renamed from: a */
    public static String m30731a(double d, boolean z, int i, int i2, boolean z2) {
        DecimalFormat a = m30736a();
        a.setGroupingUsed(z);
        a.setRoundingMode(z2 ? RoundingMode.HALF_UP : RoundingMode.DOWN);
        a.setMinimumIntegerDigits(i);
        a.setMinimumFractionDigits(i2);
        a.setMaximumFractionDigits(i2);
        return a.format(d);
    }

    /* renamed from: a */
    public static double m30729a(float f) {
        return new BigDecimal(String.valueOf(f)).doubleValue();
    }
}
