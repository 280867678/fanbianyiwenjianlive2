package com.gen.p060mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

/* renamed from: com.gen.mh.webapps.utils.interpolator.EaseInBounceInterpolator */
public class EaseInBounceInterpolator implements Interpolator {

    /* renamed from: s */
    private static final float f1370s = 1.70158f;
    EaseOutBounceInterpolator out = new EaseOutBounceInterpolator();

    public float getInterpolation(float f) {
        return 1.0f - this.out.getInterpolation(1.0f - f);
    }
}
