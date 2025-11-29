package com.gen.p060mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

/* renamed from: com.gen.mh.webapps.utils.interpolator.EaseInBackInterpolator */
public class EaseInBackInterpolator implements Interpolator {

    /* renamed from: s */
    private static final float f1369s = 1.70158f;

    public float getInterpolation(float f) {
        return f * f * ((f * 2.70158f) - f1369s);
    }
}
