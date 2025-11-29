package com.gen.p031mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

/* renamed from: com.gen.mh.webapps.utils.interpolator.EaseInBounceInterpolator */
/* loaded from: classes7.dex */
public class EaseInBounceInterpolator implements Interpolator {

    /* renamed from: s */
    private static final float f1116s = 1.70158f;
    EaseOutBounceInterpolator out = new EaseOutBounceInterpolator();

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return 1.0f - this.out.getInterpolation(1.0f - f);
    }
}
