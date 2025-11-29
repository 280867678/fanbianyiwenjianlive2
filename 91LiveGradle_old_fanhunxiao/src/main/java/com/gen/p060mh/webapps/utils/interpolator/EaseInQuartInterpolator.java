package com.gen.p060mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

/* renamed from: com.gen.mh.webapps.utils.interpolator.EaseInQuartInterpolator */
public class EaseInQuartInterpolator implements Interpolator {
    public float getInterpolation(float f) {
        return f * f * f * f;
    }
}
