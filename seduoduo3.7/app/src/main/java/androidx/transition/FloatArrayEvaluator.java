package androidx.transition;

import android.animation.TypeEvaluator;

/* loaded from: classes.dex */
public class FloatArrayEvaluator implements TypeEvaluator<float[]> {

    /* renamed from: a */
    public float[] f6005a;

    public FloatArrayEvaluator(float[] fArr) {
        this.f6005a = fArr;
    }

    /* renamed from: a */
    public float[] evaluate(float f, float[] fArr, float[] fArr2) {
        float[] fArr3 = this.f6005a;
        if (fArr3 == null) {
            fArr3 = new float[fArr.length];
        }
        for (int i = 0; i < fArr3.length; i++) {
            float f2 = fArr[i];
            fArr3[i] = f2 + ((fArr2[i] - f2) * f);
        }
        return fArr3;
    }
}
