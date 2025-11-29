package com.gen.p060mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

/* renamed from: com.gen.mh.webapps.utils.interpolator.EaseOutQuadInterpolator */
public class EaseOutQuadInterpolator implements Interpolator {
    public float getInterpolation(float f) {
        return f * (2.0f - f);
    }
}
