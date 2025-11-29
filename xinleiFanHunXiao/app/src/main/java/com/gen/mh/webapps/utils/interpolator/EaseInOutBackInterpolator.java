package com.gen.mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

/* loaded from: classes6.dex */
public class EaseInOutBackInterpolator implements Interpolator {
    private static final float s = 2.5949094f;

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        float f2 = f * 2.0f;
        if (f2 < 1.0f) {
            return f2 * f2 * ((f2 * 3.5949094f) - s) * 0.5f;
        }
        float f3 = f2 - 2.0f;
        return ((f3 * f3 * ((f3 * 3.5949094f) + s)) + 2.0f) * 0.5f;
    }
}
