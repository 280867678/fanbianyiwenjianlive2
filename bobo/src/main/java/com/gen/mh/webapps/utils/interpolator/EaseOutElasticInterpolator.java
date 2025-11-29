package com.gen.mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

public class EaseOutElasticInterpolator implements Interpolator {
    public float getInterpolation(float f) {
        if (f == 0.0f) {
            return 0.0f;
        }
        if (f == 1.0f) {
            return 1.0f;
        }
        double pow = Math.pow(2.0d, (double) (-10.0f * f));
        double d = (double) (f - 0.075f);
        double d2 = (double) 0.3f;
        Double.isNaN(d2);
        Double.isNaN(d);
        return (float) ((pow * Math.sin(d * (6.283185307179586d / d2))) + 1.0d);
    }
}
