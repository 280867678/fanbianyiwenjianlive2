package com.gen.p031mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

/* renamed from: com.gen.mh.webapps.utils.interpolator.EaseInSineInterpolator */
/* loaded from: classes6.dex */
public class EaseInSineInterpolator implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        double d = f;
        Double.isNaN(d);
        return (float) (1.0d - Math.cos(d * 1.5707963267948966d));
    }
}
