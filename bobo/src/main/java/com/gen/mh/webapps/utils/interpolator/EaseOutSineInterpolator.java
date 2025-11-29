package com.gen.mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

public class EaseOutSineInterpolator implements Interpolator {
    public float getInterpolation(float f) {
        double d = (double) f;
        Double.isNaN(d);
        return (float) Math.sin(d * 1.5707963267948966d);
    }
}
