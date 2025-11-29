package com.github.ybq.android.spinkit.p184a.p185a;

import android.animation.TimeInterpolator;
import android.view.animation.Interpolator;

/* renamed from: com.github.ybq.android.spinkit.a.a.b  reason: invalid class name */
/* loaded from: classes4.dex */
public class animationInterpolatorC5846b implements Interpolator {

    /* renamed from: a */
    private TimeInterpolator f16894a;

    /* renamed from: b */
    private float[] f16895b;

    /* renamed from: a */
    public static animationInterpolatorC5846b m51415a(float... fArr) {
        animationInterpolatorC5846b bVar = new animationInterpolatorC5846b(C5845a.m51417a(), new float[0]);
        bVar.m51414b(fArr);
        return bVar;
    }

    /* renamed from: a */
    public static animationInterpolatorC5846b m51416a(float f, float f2, float f3, float f4, float... fArr) {
        animationInterpolatorC5846b bVar = new animationInterpolatorC5846b(C5847c.m51412a(f, f2, f3, f4), new float[0]);
        bVar.m51414b(fArr);
        return bVar;
    }

    public animationInterpolatorC5846b(TimeInterpolator timeInterpolator, float... fArr) {
        this.f16894a = timeInterpolator;
        this.f16895b = fArr;
    }

    /* renamed from: b */
    public void m51414b(float... fArr) {
        this.f16895b = fArr;
    }

    @Override // android.animation.TimeInterpolator
    public synchronized float getInterpolation(float f) {
        if (this.f16895b.length > 1) {
            int i = 0;
            while (i < this.f16895b.length - 1) {
                float f2 = this.f16895b[i];
                i++;
                float f3 = this.f16895b[i];
                float f4 = f3 - f2;
                if (f >= f2 && f <= f3) {
                    return f2 + (this.f16894a.getInterpolation((f - f2) / f4) * f4);
                }
            }
        }
        return this.f16894a.getInterpolation(f);
    }
}
