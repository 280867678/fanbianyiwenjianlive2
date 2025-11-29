package android.support.design.p015a;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* renamed from: android.support.design.a.g */
/* loaded from: classes.dex */
public class MatrixEvaluator implements TypeEvaluator<Matrix> {

    /* renamed from: a */
    private final float[] f832a = new float[9];

    /* renamed from: b */
    private final float[] f833b = new float[9];

    /* renamed from: c */
    private final Matrix f834c = new Matrix();

    /* renamed from: a */
    public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f832a);
        matrix2.getValues(this.f833b);
        for (int i = 0; i < 9; i++) {
            float[] fArr = this.f833b;
            float f2 = fArr[i];
            float[] fArr2 = this.f832a;
            fArr[i] = fArr2[i] + ((f2 - fArr2[i]) * f);
        }
        this.f834c.setValues(this.f833b);
        return this.f834c;
    }
}
