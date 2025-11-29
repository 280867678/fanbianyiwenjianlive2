package com.google.android.material.p222a;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* renamed from: com.google.android.material.a.g */
/* loaded from: classes.dex */
public class MatrixEvaluator implements TypeEvaluator<Matrix> {

    /* renamed from: a */
    private final float[] f23713a = new float[9];

    /* renamed from: b */
    private final float[] f23714b = new float[9];

    /* renamed from: c */
    private final Matrix f23715c = new Matrix();

    /* renamed from: a */
    public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f23713a);
        matrix2.getValues(this.f23714b);
        for (int i = 0; i < 9; i++) {
            float[] fArr = this.f23714b;
            float f2 = fArr[i];
            float[] fArr2 = this.f23713a;
            fArr[i] = fArr2[i] + ((f2 - fArr2[i]) * f);
        }
        this.f23715c.setValues(this.f23714b);
        return this.f23715c;
    }
}
