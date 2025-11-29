package com.gen.p172mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

/* renamed from: com.gen.mh.webapps.utils.interpolator.EaseOutSineInterpolator */
/* loaded from: classes4.dex */
public class EaseOutSineInterpolator implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        double d = f;
        Double.isNaN(d);
        return (float) Math.sin(d * 1.5707963267948966d);
    }
}
