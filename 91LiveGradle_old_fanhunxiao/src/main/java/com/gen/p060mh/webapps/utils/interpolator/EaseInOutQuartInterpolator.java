package com.gen.p060mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

/* renamed from: com.gen.mh.webapps.utils.interpolator.EaseInOutQuartInterpolator */
public class EaseInOutQuartInterpolator implements Interpolator {
    public float getInterpolation(float f) {
        float f2 = f * 2.0f;
        if (f2 < 1.0f) {
            return 0.5f * f2 * f2 * f2 * f2;
        }
        float f3 = f2 - 2.0f;
        return (2.0f - (((f3 * f3) * f3) * f3)) * 0.5f;
    }
}
