package com.gen.mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

public class EaseInBackInterpolator implements Interpolator {
    private static final float s = 1.70158f;

    public float getInterpolation(float f) {
        return f * f * ((f * 2.70158f) - s);
    }
}
