package com.google.android.material.a;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* compiled from: MatrixEvaluator.java */
/* loaded from: classes.dex */
public class g implements TypeEvaluator<Matrix> {

    /* renamed from: a  reason: collision with root package name */
    private final float[] f6765a = new float[9];

    /* renamed from: b  reason: collision with root package name */
    private final float[] f6766b = new float[9];

    /* renamed from: c  reason: collision with root package name */
    private final Matrix f6767c = new Matrix();

    /* renamed from: a */
    public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f6765a);
        matrix2.getValues(this.f6766b);
        for (int i = 0; i < 9; i++) {
            float[] fArr = this.f6766b;
            float f2 = fArr[i];
            float[] fArr2 = this.f6765a;
            fArr[i] = fArr2[i] + ((f2 - fArr2[i]) * f);
        }
        this.f6767c.setValues(this.f6766b);
        return this.f6767c;
    }
}
