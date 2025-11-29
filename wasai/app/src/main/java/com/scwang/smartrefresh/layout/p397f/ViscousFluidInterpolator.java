package com.scwang.smartrefresh.layout.p397f;

import android.view.animation.Interpolator;

/* renamed from: com.scwang.smartrefresh.layout.f.f */
/* loaded from: classes.dex */
public class ViscousFluidInterpolator implements Interpolator {

    /* renamed from: a */
    private static final float f17768a = 1.0f / m6474a(1.0f);

    /* renamed from: b */
    private static final float f17769b = 1.0f - (f17768a * m6474a(1.0f));

    /* renamed from: a */
    private static float m6474a(float f) {
        float f2 = f * 8.0f;
        if (f2 < 1.0f) {
            return f2 - (1.0f - ((float) Math.exp(-f2)));
        }
        return ((1.0f - ((float) Math.exp(1.0f - f2))) * 0.63212055f) + 0.36787945f;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        float a = f17768a * m6474a(f);
        return a > 0.0f ? a + f17769b : a;
    }
}
