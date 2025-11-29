package com.gen.mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

public class EaseOutBackInterpolator implements Interpolator {
    private static final float s = 1.70158f;

    public float getInterpolation(float f) {
        float f2 = f - 1.0f;
        return (f2 * f2 * ((f2 * 2.70158f) + s)) + 1.0f;
    }
}
