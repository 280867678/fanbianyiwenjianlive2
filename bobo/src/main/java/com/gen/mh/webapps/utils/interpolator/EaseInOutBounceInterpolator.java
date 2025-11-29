package com.gen.mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

public class EaseInOutBounceInterpolator implements Interpolator {
    private static final float s = 1.70158f;
    EaseOutBounceInterpolator out = new EaseOutBounceInterpolator();

    public float getInterpolation(float f) {
        if (f < 0.5f) {
            return (1.0f - this.out.getInterpolation(1.0f - (f * 2.0f))) * 0.5f;
        }
        return (this.out.getInterpolation((f * 2.0f) - 1.0f) + 1.0f) * 0.5f;
    }
}
