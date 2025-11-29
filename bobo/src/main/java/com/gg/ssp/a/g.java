package com.gg.ssp.a;

import com.gg.ssp.net.x.a;

/* compiled from: SspScreenUtils */
public class g {
    public static int a() {
        return a.b().getResources().getDisplayMetrics().widthPixels;
    }

    public static int b() {
        return a.b().getResources().getDisplayMetrics().heightPixels;
    }

    public static int a(float f) {
        return (int) (b(f) + 0.5f);
    }

    public static float b(float f) {
        return f * a.b().getResources().getDisplayMetrics().density;
    }
}
