package com.gen.p172mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

/* renamed from: com.gen.mh.webapps.utils.interpolator.EaseInOutSineInterpolator */
/* loaded from: classes4.dex */
public class EaseInOutSineInterpolator implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        double d = f;
        Double.isNaN(d);
        return (float) ((1.0d - Math.cos(d * 3.141592653589793d)) * 0.5d);
    }
}
