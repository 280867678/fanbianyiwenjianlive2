package com.google.android.material.p202a;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* renamed from: com.google.android.material.a.g */
/* loaded from: classes.dex */
public class MatrixEvaluator implements TypeEvaluator<Matrix> {

    /* renamed from: a */
    private final float[] f21687a = new float[9];

    /* renamed from: b */
    private final float[] f21688b = new float[9];

    /* renamed from: c */
    private final Matrix f21689c = new Matrix();

    /* renamed from: a */
    public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f21687a);
        matrix2.getValues(this.f21688b);
        for (int i = 0; i < 9; i++) {
            float[] fArr = this.f21688b;
            float f2 = fArr[i];
            float[] fArr2 = this.f21687a;
            fArr[i] = fArr2[i] + ((f2 - fArr2[i]) * f);
        }
        this.f21689c.setValues(this.f21688b);
        return this.f21689c;
    }
}
