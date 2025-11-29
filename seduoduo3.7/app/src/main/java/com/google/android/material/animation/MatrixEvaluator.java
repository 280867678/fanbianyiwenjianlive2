package com.google.android.material.animation;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class MatrixEvaluator implements TypeEvaluator<Matrix> {

    /* renamed from: a */
    public final float[] f22142a = new float[9];

    /* renamed from: b */
    public final float[] f22143b = new float[9];

    /* renamed from: c */
    public final Matrix f22144c = new Matrix();

    @NonNull
    /* renamed from: a */
    public Matrix evaluate(float f, @NonNull Matrix matrix, @NonNull Matrix matrix2) {
        matrix.getValues(this.f22142a);
        matrix2.getValues(this.f22143b);
        for (int i = 0; i < 9; i++) {
            float[] fArr = this.f22143b;
            float f2 = fArr[i];
            float[] fArr2 = this.f22142a;
            fArr[i] = fArr2[i] + ((f2 - fArr2[i]) * f);
        }
        this.f22144c.setValues(this.f22143b);
        return this.f22144c;
    }
}
