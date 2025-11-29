package com.gen.mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

public class EaseInCircInterpolator implements Interpolator {
    public float getInterpolation(float f) {
        return (float) (1.0d - Math.sqrt((double) (1.0f - (f * f))));
    }
}
