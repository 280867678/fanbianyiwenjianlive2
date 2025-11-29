package com.gen.p060mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

/* renamed from: com.gen.mh.webapps.utils.interpolator.EaseOutQuartInterpolator */
public class EaseOutQuartInterpolator implements Interpolator {
    public float getInterpolation(float f) {
        float f2 = f - 1.0f;
        return 1.0f - (((f2 * f2) * f2) * f2);
    }
}
