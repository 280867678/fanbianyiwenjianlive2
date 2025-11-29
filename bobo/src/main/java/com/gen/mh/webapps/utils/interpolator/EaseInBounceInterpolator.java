package com.gen.mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

public class EaseInBounceInterpolator implements Interpolator {
    private static final float s = 1.70158f;
    EaseOutBounceInterpolator out = new EaseOutBounceInterpolator();

    public float getInterpolation(float f) {
        return 1.0f - this.out.getInterpolation(1.0f - f);
    }
}
