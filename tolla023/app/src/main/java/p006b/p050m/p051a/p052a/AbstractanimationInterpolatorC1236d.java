package p006b.p050m.p051a.p052a;

import android.view.animation.Interpolator;

/* renamed from: b.m.a.a.d  reason: invalid class name */
/* loaded from: classes.dex */
abstract class AbstractanimationInterpolatorC1236d implements Interpolator {

    /* renamed from: a */
    private final float[] f6022a;

    /* renamed from: b */
    private final float f6023b;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractanimationInterpolatorC1236d(float[] fArr) {
        this.f6022a = fArr;
        this.f6023b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f6022a;
        int min = Math.min((int) ((fArr.length - 1) * f), fArr.length - 2);
        float f2 = this.f6023b;
        float f3 = (f - (min * f2)) / f2;
        float[] fArr2 = this.f6022a;
        return fArr2[min] + (f3 * (fArr2[min + 1] - fArr2[min]));
    }
}
