package com.gen.p060mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

/* renamed from: com.gen.mh.webapps.utils.interpolator.EaseInOutSineInterpolator */
public class EaseInOutSineInterpolator implements Interpolator {
    public float getInterpolation(float f) {
        return (float) ((1.0d - Math.cos(((double) f) * 3.141592653589793d)) * 0.5d);
    }
}
