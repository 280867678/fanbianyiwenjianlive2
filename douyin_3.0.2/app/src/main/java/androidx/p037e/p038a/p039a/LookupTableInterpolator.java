package androidx.p037e.p038a.p039a;

import android.view.animation.Interpolator;

/* renamed from: androidx.e.a.a.d */
/* loaded from: classes.dex */
abstract class LookupTableInterpolator implements Interpolator {

    /* renamed from: a */
    private final float[] f4469a;

    /* renamed from: b */
    private final float f4470b;

    /* JADX INFO: Access modifiers changed from: protected */
    public LookupTableInterpolator(float[] fArr) {
        this.f4469a = fArr;
        this.f4470b = 1.0f / (this.f4469a.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f4469a;
        int min = Math.min((int) ((fArr.length - 1) * f), fArr.length - 2);
        float f2 = this.f4470b;
        float f3 = (f - (min * f2)) / f2;
        float[] fArr2 = this.f4469a;
        return fArr2[min] + (f3 * (fArr2[min + 1] - fArr2[min]));
    }
}
