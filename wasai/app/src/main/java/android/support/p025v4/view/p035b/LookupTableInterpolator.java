package android.support.p025v4.view.p035b;

import android.view.animation.Interpolator;

/* renamed from: android.support.v4.view.b.d */
/* loaded from: classes.dex */
abstract class LookupTableInterpolator implements Interpolator {

    /* renamed from: a */
    private final float[] f2428a;

    /* renamed from: b */
    private final float f2429b;

    /* JADX INFO: Access modifiers changed from: protected */
    public LookupTableInterpolator(float[] fArr) {
        this.f2428a = fArr;
        this.f2429b = 1.0f / (this.f2428a.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f2428a;
        int min = Math.min((int) ((fArr.length - 1) * f), fArr.length - 2);
        float f2 = this.f2429b;
        float f3 = (f - (min * f2)) / f2;
        float[] fArr2 = this.f2428a;
        return fArr2[min] + (f3 * (fArr2[min + 1] - fArr2[min]));
    }
}
