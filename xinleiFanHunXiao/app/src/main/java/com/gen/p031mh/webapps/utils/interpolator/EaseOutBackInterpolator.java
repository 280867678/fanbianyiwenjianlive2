package com.gen.p031mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

/* renamed from: com.gen.mh.webapps.utils.interpolator.EaseOutBackInterpolator */
/* loaded from: classes6.dex */
public class EaseOutBackInterpolator implements Interpolator {

    /* renamed from: s */
    private static final float f1119s = 1.70158f;

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        float f2 = f - 1.0f;
        return (f2 * f2 * ((f2 * 2.70158f) + f1119s)) + 1.0f;
    }
}
