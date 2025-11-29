package androidx.p040e.p041a.p042a;

import android.view.animation.Interpolator;

/* renamed from: androidx.e.a.a.d */
/* loaded from: classes.dex */
abstract class LookupTableInterpolator implements Interpolator {

    /* renamed from: a */
    private final float[] f5874a;

    /* renamed from: b */
    private final float f5875b;

    /* JADX INFO: Access modifiers changed from: protected */
    public LookupTableInterpolator(float[] fArr) {
        this.f5874a = fArr;
        this.f5875b = 1.0f / (this.f5874a.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f5874a;
        int min = Math.min((int) ((fArr.length - 1) * f), fArr.length - 2);
        float f2 = this.f5875b;
        float f3 = (f - (min * f2)) / f2;
        float[] fArr2 = this.f5874a;
        return fArr2[min] + (f3 * (fArr2[min + 1] - fArr2[min]));
    }
}
