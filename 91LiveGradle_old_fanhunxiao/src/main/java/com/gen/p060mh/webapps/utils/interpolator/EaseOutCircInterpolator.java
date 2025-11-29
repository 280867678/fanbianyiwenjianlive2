package com.gen.p060mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

/* renamed from: com.gen.mh.webapps.utils.interpolator.EaseOutCircInterpolator */
public class EaseOutCircInterpolator implements Interpolator {
    public float getInterpolation(float f) {
        float f2 = f - 1.0f;
        return (float) Math.sqrt((double) (1.0f - (f2 * f2)));
    }
}
