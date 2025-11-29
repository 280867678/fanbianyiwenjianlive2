package com.gen.mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

public class EaseInOutElasticInterpolator implements Interpolator {
    public float getInterpolation(float f) {
        if (f == 0.0f) {
            return 0.0f;
        }
        float f2 = f * 2.0f;
        if (f2 >= 2.0f) {
            return 1.0f;
        }
        if (f2 < 1.0f) {
            float f3 = f2 - 1.0f;
            double d = (double) (f3 - 0.112500004f);
            Double.isNaN(d);
            double d2 = (double) 0.45000002f;
            Double.isNaN(d2);
            return (float) (Math.pow(2.0d, (double) (10.0f * f3)) * -0.5d * Math.sin((d * 6.283185307179586d) / d2));
        }
        float f4 = f2 - 1.0f;
        double d3 = (double) (f4 - 0.112500004f);
        Double.isNaN(d3);
        double d4 = (double) 0.45000002f;
        Double.isNaN(d4);
        return ((float) (Math.pow(2.0d, (double) (-10.0f * f4)) * 0.5d * Math.sin((d3 * 6.283185307179586d) / d4))) + 1.0f;
    }
}
