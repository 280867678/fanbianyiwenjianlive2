package com.gen.p031mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

/* renamed from: com.gen.mh.webapps.utils.interpolator.EaseOutElasticInterpolator */
/* loaded from: classes6.dex */
public class EaseOutElasticInterpolator implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f == 0.0f) {
            return 0.0f;
        }
        if (f == 1.0f) {
            return 1.0f;
        }
        double pow = Math.pow(2.0d, (-10.0f) * f);
        double d = f - 0.075f;
        double d2 = 0.3f;
        Double.isNaN(d2);
        Double.isNaN(d);
        return (float) ((pow * Math.sin(d * (6.283185307179586d / d2))) + 1.0d);
    }
}
