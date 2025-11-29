package com.gen.p060mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

/* renamed from: com.gen.mh.webapps.utils.interpolator.EaseInSineInterpolator */
public class EaseInSineInterpolator implements Interpolator {
    public float getInterpolation(float f) {
        return (float) (1.0d - Math.cos(((double) f) * 1.5707963267948966d));
    }
}
