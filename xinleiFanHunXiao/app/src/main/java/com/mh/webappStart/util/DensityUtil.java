package com.mh.webappStart.util;

import com.gen.mh.webapp_extensions.WebApplication;

/* loaded from: classes7.dex */
public final class DensityUtil {
    private static float density = -1.0f;
    private static int heightPixels = -1;
    private static int widthPixels = -1;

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
