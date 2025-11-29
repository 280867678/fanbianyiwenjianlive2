package com.gen.mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

public class EaseOutQuadInterpolator implements Interpolator {
    public float getInterpolation(float f) {
        return f * (2.0f - f);
    }
}
