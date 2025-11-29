package com.gen.mh.webapps.utils.interpolator;

import android.animation.TimeInterpolator;

public class EaseOutQuintInterpolator implements TimeInterpolator {
    public float getInterpolation(float f) {
        float f2 = f - 1.0f;
        return (f2 * f2 * f2 * f2 * f2) + 1.0f;
    }
}
