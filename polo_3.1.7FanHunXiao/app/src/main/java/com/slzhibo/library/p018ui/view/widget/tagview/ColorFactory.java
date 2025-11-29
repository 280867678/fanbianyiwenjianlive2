package com.slzhibo.library.p018ui.view.widget.tagview;

import android.graphics.Color;

/* renamed from: com.slzhibo.library.ui.view.widget.tagview.ColorFactory */
/* loaded from: classes2.dex */
public class ColorFactory {

    /* renamed from: a */
    public static final int f9479a = Color.parseColor("#FF666666");

    /* renamed from: b */
    public static final int f9480b = Color.parseColor("#FF727272");

    /* renamed from: c */
    public static final String[] f9481c = {"F44336", "03A9F4", "FFC107", "FF9800", "FFEB3B", "CDDC39", "2196F3", "3F51B5", "8BC34A", "9E9E9E", "673AB7", "009688", "00BCD4"};

    /* renamed from: com.slzhibo.library.ui.view.widget.tagview.ColorFactory$PURE_COLOR */
    /* loaded from: classes2.dex */
    public enum PURE_COLOR {
        CYAN,
        TEAL
    }

    /* renamed from: a */
    public static int[] m13265a() {
        double random = Math.random();
        double length = f9481c.length;
        Double.isNaN(length);
        int i = (int) (random * length);
        return new int[]{Color.parseColor("#33" + f9481c[i]), Color.parseColor("#88" + f9481c[i]), f9479a, f9480b};
    }

    /* renamed from: a */
    public static int[] m13264a(PURE_COLOR pure_color) {
        String str = pure_color == PURE_COLOR.CYAN ? "00BCD4" : "009688";
        int parseColor = Color.parseColor("#33" + str);
        return new int[]{parseColor, Color.parseColor("#88" + str), f9480b, f9479a};
    }
}
