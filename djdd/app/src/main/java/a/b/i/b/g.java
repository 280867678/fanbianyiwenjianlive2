package a.b.i.b;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* compiled from: MatrixEvaluator.java */
/* loaded from: classes.dex */
public class g implements TypeEvaluator<Matrix> {

    /* renamed from: a  reason: collision with root package name */
    private final float[] f114a = new float[9];

    /* renamed from: b  reason: collision with root package name */
    private final float[] f115b = new float[9];

    /* renamed from: c  reason: collision with root package name */
    private final Matrix f116c = new Matrix();

    /* renamed from: a */
    public Matrix evaluate(float f2, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f114a);
        matrix2.getValues(this.f115b);
        for (int i2 = 0; i2 < 9; i2++) {
            float[] fArr = this.f115b;
            float f3 = fArr[i2];
            float[] fArr2 = this.f114a;
            fArr[i2] = fArr2[i2] + ((f3 - fArr2[i2]) * f2);
        }
        this.f116c.setValues(this.f115b);
        return this.f116c;
    }
}
