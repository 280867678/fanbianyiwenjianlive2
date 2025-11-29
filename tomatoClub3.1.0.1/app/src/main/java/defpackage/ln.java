package defpackage;

import android.view.animation.Interpolator;

/* compiled from: ViscousFluidInterpolator.java */
/* renamed from: ln  reason: default package */
/* loaded from: classes2.dex */
public class ln implements Interpolator {
    private static final float a = 1.0f / a(1.0f);
    private static final float b = 1.0f - (a * a(1.0f));

    private static float a(float f) {
        float f2 = f * 8.0f;
        if (f2 < 1.0f) {
            return f2 - (1.0f - ((float) Math.exp(-f2)));
        }
        return ((1.0f - ((float) Math.exp(1.0f - f2))) * 0.63212055f) + 0.36787945f;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        float a2 = a * a(f);
        return a2 > 0.0f ? a2 + b : a2;
    }
}
