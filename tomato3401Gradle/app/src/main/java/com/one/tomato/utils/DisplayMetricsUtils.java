package com.one.tomato.utils;

import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.one.tomato.mvp.base.BaseApplication;
import org.slf4j.Marker;

/* loaded from: classes3.dex */
public class DisplayMetricsUtils {
    private static DisplayMetrics dm;
    private static String resolution;

    private static void initDis() {
        dm = BaseApplication.getApplication().getResources().getDisplayMetrics();
    }

    public static float getHeight() {
        initDis();
        return dm.heightPixels;
    }

    public static float getWidth() {
        initDis();
        return dm.widthPixels;
    }

    public static float getDensity() {
        initDis();
        return dm.density;
    }

    public static int getDensityDpi() {
        initDis();
        return dm.densityDpi;
    }

    public static float dp2px(float f) {
        initDis();
        return (f * dm.density) + 0.5f;
    }

    public static float sp2px(float f) {
        initDis();
        return (f * dm.scaledDensity) + 0.5f;
    }

    public static String getResolution() {
        if (TextUtils.isEmpty(resolution)) {
            resolution = ((int) getWidth()) + Marker.ANY_MARKER + ((int) getHeight());
        }
        return resolution;
    }

    public static float get16To9Height() {
        return (getWidth() / 16.0f) * 9.0f;
    }
}
