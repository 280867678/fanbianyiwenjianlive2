package com;

import android.view.animation.Interpolator;

/* compiled from: ۖۢۖۢۢۖۖۢۢۢۖۢۢۢۖۢۢۖۖۖۢۢۢۖۖۢۢۖۖۢ */
/* renamed from: com.qX  reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class AbstractanimationInterpolatorC11391qX implements Interpolator {

    /* renamed from: a */
    public final float[] f38993a;

    /* renamed from: b */
    public final float f38994b;

    public AbstractanimationInterpolatorC11391qX(float[] fArr) {
        this.f38993a = fArr;
        this.f38994b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f38993a;
        int min = Math.min((int) ((fArr.length - 1) * f), fArr.length - 2);
        float f2 = this.f38994b;
        float f3 = (f - (min * f2)) / f2;
        float[] fArr2 = this.f38993a;
        return ((fArr2[min + 1] - fArr2[min]) * f3) + fArr2[min];
    }
}
