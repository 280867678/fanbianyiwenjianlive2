package tencent.p799z0;

import android.view.animation.Interpolator;
import tencent.p583s1.outline;

/* renamed from: tencent.z0.d */
/* loaded from: classes.dex */
public abstract class LookupTableInterpolator implements Interpolator {

    /* renamed from: a */
    public final float[] f26835a;

    /* renamed from: b */
    public final float f26836b;

    public LookupTableInterpolator(float[] fArr) {
        this.f26835a = fArr;
        this.f26836b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f26835a;
        int min = Math.min((int) ((fArr.length - 1) * f), fArr.length - 2);
        float f2 = this.f26836b;
        float f3 = (f - (min * f2)) / f2;
        float[] fArr2 = this.f26835a;
        return outline.m3639a(fArr2[min + 1], fArr2[min], f3, fArr2[min]);
    }
}
