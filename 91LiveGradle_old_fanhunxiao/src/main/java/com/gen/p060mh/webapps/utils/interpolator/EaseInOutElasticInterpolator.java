package com.gen.p060mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

/* renamed from: com.gen.mh.webapps.utils.interpolator.EaseInOutElasticInterpolator */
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
            return (float) (Math.pow(2.0d, (double) (10.0f * f3)) * -0.5d * Math.sin((((double) (f3 - 0.112500004f)) * 6.283185307179586d) / ((double) 0.45000002f)));
        }
        float f4 = f2 - 1.0f;
        return ((float) (Math.pow(2.0d, (double) (-10.0f * f4)) * 0.5d * Math.sin((((double) (f4 - 0.112500004f)) * 6.283185307179586d) / ((double) 0.45000002f)))) + 1.0f;
    }
}
