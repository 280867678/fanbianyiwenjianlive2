package androidx.interpolator.view.animation;

import android.view.animation.Interpolator;

/* loaded from: classes.dex */
public abstract class LookupTableInterpolator implements Interpolator {

    /* renamed from: a */
    public final float[] f4569a;

    /* renamed from: b */
    public final float f4570b;

    public LookupTableInterpolator(float[] fArr) {
        this.f4569a = fArr;
        this.f4570b = 1.0f / (this.f4569a.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f4569a;
        int min = Math.min((int) ((fArr.length - 1) * f), fArr.length - 2);
        float f2 = this.f4570b;
        float f3 = (f - (min * f2)) / f2;
        float[] fArr2 = this.f4569a;
        return fArr2[min] + (f3 * (fArr2[min + 1] - fArr2[min]));
    }
}
