package com.scwang.smartrefresh.layout.d;

import android.view.animation.Interpolator;

/* compiled from: ViscousFluidInterpolator.java */
/* loaded from: classes2.dex */
public class f implements Interpolator {

    /* renamed from: a  reason: collision with root package name */
    private static final float f9428a = 8.0f;

    /* renamed from: b  reason: collision with root package name */
    private static final float f9429b = 1.0f / a(1.0f);

    /* renamed from: c  reason: collision with root package name */
    private static final float f9430c = 1.0f - (f9429b * a(1.0f));

    private static float a(float f) {
        float f2 = f * 8.0f;
        if (f2 < 1.0f) {
            return f2 - (1.0f - ((float) Math.exp(-f2)));
        }
        return ((1.0f - ((float) Math.exp(1.0f - f2))) * 0.63212055f) + 0.36787945f;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        float a2 = f9429b * a(f);
        return a2 > 0.0f ? a2 + f9430c : a2;
    }
}
