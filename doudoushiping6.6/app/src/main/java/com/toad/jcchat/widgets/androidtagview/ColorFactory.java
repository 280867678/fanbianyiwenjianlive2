package com.toad.jcchat.widgets.androidtagview;

import android.graphics.Color;

/* loaded from: classes5.dex */
public class ColorFactory {

    /* renamed from: a */
    public static final String f48352a = "33";

    /* renamed from: b */
    public static final String f48353b = "88";

    /* renamed from: c */
    public static final String f48354c = "F44336";

    /* renamed from: d */
    public static final String f48355d = "03A9F4";

    /* renamed from: e */
    public static final String f48356e = "FFC107";

    /* renamed from: f */
    public static final String f48357f = "FF9800";

    /* renamed from: g */
    public static final String f48358g = "FFEB3B";

    /* renamed from: h */
    public static final String f48359h = "CDDC39";

    /* renamed from: i */
    public static final String f48360i = "2196F3";

    /* renamed from: j */
    public static final String f48361j = "3F51B5";

    /* renamed from: k */
    public static final String f48362k = "8BC34A";

    /* renamed from: l */
    public static final String f48363l = "9E9E9E";

    /* renamed from: m */
    public static final String f48364m = "673AB7";

    /* renamed from: n */
    public static final String f48365n = "009688";

    /* renamed from: o */
    public static final String f48366o = "00BCD4";

    /* renamed from: p */
    public static final int f48367p = -1;

    /* renamed from: q */
    public static final int f48368q = 0;

    /* renamed from: r */
    public static final int f48369r = 1;

    /* renamed from: s */
    public static final int f48370s = 2;

    /* renamed from: t */
    public static final int f48371t = Color.parseColor("#FF666666");

    /* renamed from: u */
    public static final int f48372u = Color.parseColor("#FF727272");

    /* renamed from: v */
    private static final String[] f48373v = {"F44336", "03A9F4", "FFC107", "FF9800", "FFEB3B", "CDDC39", "2196F3", "3F51B5", "8BC34A", "9E9E9E", "673AB7", "009688", "00BCD4"};

    /* loaded from: classes5.dex */
    public enum PURE_COLOR {
        CYAN,
        TEAL
    }

    /* renamed from: a */
    public static int[] m25527a() {
        double random = Math.random();
        double length = f48373v.length;
        Double.isNaN(length);
        int i = (int) (random * length);
        return new int[]{Color.parseColor("#33" + f48373v[i]), Color.parseColor("#88" + f48373v[i]), f48371t, f48372u};
    }

    /* renamed from: a */
    public static int[] m25526a(PURE_COLOR pure_color) {
        String str = pure_color == PURE_COLOR.CYAN ? "00BCD4" : "009688";
        int parseColor = Color.parseColor("#33" + str);
        return new int[]{parseColor, Color.parseColor("#88" + str), f48372u, f48371t};
    }
}
