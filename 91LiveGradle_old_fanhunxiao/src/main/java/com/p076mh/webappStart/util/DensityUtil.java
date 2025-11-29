package com.p076mh.webappStart.util;

import com.gen.p060mh.webapp_extensions.WebApplication;

/* renamed from: com.mh.webappStart.util.DensityUtil */
public final class DensityUtil {
    private static float density = -1.0f;

    public static float getDensity() {
        if (density <= 0.0f) {
            density = WebApplication.getInstance().getApplication().getResources().getDisplayMetrics().density;
        }
        return density;
    }

    public static int dip2px(float f) {
        return (int) ((f * getDensity()) + 0.5f);
    }
}
