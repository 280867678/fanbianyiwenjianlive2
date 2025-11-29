package com.gen.mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

public class EaseOutExpoInterpolator implements Interpolator {
    public float getInterpolation(float f) {
        if (f == 1.0f) {
            return 1.0f;
        }
        return (float) (1.0d - Math.pow(2.0d, (double) (f * -10.0f)));
    }
}
