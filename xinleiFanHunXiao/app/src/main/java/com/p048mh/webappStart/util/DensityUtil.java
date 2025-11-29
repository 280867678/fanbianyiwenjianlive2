package com.p048mh.webappStart.util;

import com.gen.p031mh.webapp_extensions.WebApplication;

/* renamed from: com.mh.webappStart.util.DensityUtil */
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
