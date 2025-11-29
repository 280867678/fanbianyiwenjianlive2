package com.gen.p172mh.webapps.utils.interpolator;

import android.view.animation.Interpolator;

/* renamed from: com.gen.mh.webapps.utils.interpolator.EaseInOutElasticInterpolator */
/* loaded from: classes4.dex */
public class EaseInOutElasticInterpolator implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        float f2;
        float f3;
        if (f == 0.0f) {
            return 0.0f;
        }
        float f4 = f * 2.0f;
        if (f4 >= 2.0f) {
            return 1.0f;
        }
        if (f4 < 1.0f) {
            double d = (f4 - 1.0f) - 0.112500004f;
            Double.isNaN(d);
            double d2 = 0.45000002f;
            Double.isNaN(d2);
            return (float) (Math.pow(2.0d, 10.0f * f3) * (-0.5d) * Math.sin((d * 6.283185307179586d) / d2));
        }
        double d3 = (f4 - 1.0f) - 0.112500004f;
        Double.isNaN(d3);
        double d4 = 0.45000002f;
        Double.isNaN(d4);
        return ((float) (Math.pow(2.0d, (-10.0f) * f2) * 0.5d * Math.sin((d3 * 6.283185307179586d) / d4))) + 1.0f;
    }
}
