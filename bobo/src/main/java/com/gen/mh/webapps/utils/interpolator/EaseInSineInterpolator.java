package com.gen.mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

public class EaseInSineInterpolator implements Interpolator {
    public float getInterpolation(float f) {
        double d = (double) f;
        Double.isNaN(d);
        return (float) (1.0d - Math.cos(d * 1.5707963267948966d));
    }
}
