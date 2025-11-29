package com.gen.mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

/* loaded from: classes6.dex */
public class EaseOutQuadInterpolator implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return f * (2.0f - f);
    }
}
