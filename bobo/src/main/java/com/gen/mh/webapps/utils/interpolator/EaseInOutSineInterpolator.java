package com.gen.mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

public class EaseInOutSineInterpolator implements Interpolator {
    public float getInterpolation(float f) {
        double d = (double) f;
        Double.isNaN(d);
        return (float) ((1.0d - Math.cos(d * 3.141592653589793d)) * 0.5d);
    }
}
