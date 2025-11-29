package com.scwang.smartrefresh.layout.p290c;

import android.view.animation.Interpolator;

/* renamed from: com.scwang.smartrefresh.layout.c.f */
/* loaded from: classes2.dex */
public class ViscousFluidInterpolator implements Interpolator {

    /* renamed from: a */
    private static final float f29819a = 8.0f;

    /* renamed from: b */
    private static final float f29820b = 1.0f / m5867a(1.0f);

    /* renamed from: c */
    private static final float f29821c = 1.0f - (f29820b * m5867a(1.0f));

    /* renamed from: a */
    private static float m5867a(float f) {
        float f2 = f * 8.0f;
        if (f2 < 1.0f) {
            return f2 - (1.0f - ((float) Math.exp(-f2)));
        }
        return ((1.0f - ((float) Math.exp(1.0f - f2))) * 0.63212055f) + 0.36787945f;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        float a = f29820b * m5867a(f);
        return a > 0.0f ? a + f29821c : a;
    }
}
