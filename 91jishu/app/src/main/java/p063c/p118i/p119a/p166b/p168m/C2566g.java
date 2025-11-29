package p063c.p118i.p119a.p166b.p168m;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* renamed from: c.i.a.b.m.g */
/* loaded from: classes.dex */
public class C2566g implements TypeEvaluator<Matrix> {

    /* renamed from: a */
    private final float[] f11740a = new float[9];

    /* renamed from: b */
    private final float[] f11741b = new float[9];

    /* renamed from: c */
    private final Matrix f11742c = new Matrix();

    /* renamed from: a */
    public Matrix mo9524a(float f, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f11740a);
        matrix2.getValues(this.f11741b);
        for (int i = 0; i < 9; i++) {
            float[] fArr = this.f11741b;
            float f2 = fArr[i];
            float[] fArr2 = this.f11740a;
            fArr[i] = fArr2[i] + ((f2 - fArr2[i]) * f);
        }
        this.f11742c.setValues(this.f11741b);
        return this.f11742c;
    }
}
