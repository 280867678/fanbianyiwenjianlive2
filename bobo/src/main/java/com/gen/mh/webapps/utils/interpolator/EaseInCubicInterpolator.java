package com.gen.mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

public class EaseInCubicInterpolator implements Interpolator {
    public float getInterpolation(float f) {
        return f * f * f;
    }
}
