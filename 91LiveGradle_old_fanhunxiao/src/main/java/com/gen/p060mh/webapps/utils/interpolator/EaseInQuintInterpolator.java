package com.gen.p060mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

/* renamed from: com.gen.mh.webapps.utils.interpolator.EaseInQuintInterpolator */
public class EaseInQuintInterpolator implements Interpolator {
    public float getInterpolation(float f) {
        return f * f * f * f * f;
    }
}
