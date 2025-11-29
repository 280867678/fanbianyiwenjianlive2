package com.gen.p060mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

/* renamed from: com.gen.mh.webapps.utils.interpolator.EaseInCircInterpolator */
public class EaseInCircInterpolator implements Interpolator {
    public float getInterpolation(float f) {
        return (float) (1.0d - Math.sqrt((double) (1.0f - (f * f))));
    }
}
