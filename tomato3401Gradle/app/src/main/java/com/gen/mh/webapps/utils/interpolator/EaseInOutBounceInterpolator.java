package com.gen.mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

/* loaded from: classes2.dex */
public class EaseInOutBounceInterpolator implements Interpolator {
    private static final float s = 1.70158f;
    EaseOutBounceInterpolator out = new EaseOutBounceInterpolator();

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return f < 0.5f ? (1.0f - this.out.getInterpolation(1.0f - (f * 2.0f))) * 0.5f : (this.out.getInterpolation((f * 2.0f) - 1.0f) + 1.0f) * 0.5f;
    }
}
