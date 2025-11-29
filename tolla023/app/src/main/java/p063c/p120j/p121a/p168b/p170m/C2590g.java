package p063c.p120j.p121a.p168b.p170m;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* renamed from: c.j.a.b.m.g */
/* loaded from: classes.dex */
public class C2590g implements TypeEvaluator<Matrix> {

    /* renamed from: a */
    private final float[] f11768a = new float[9];

    /* renamed from: b */
    private final float[] f11769b = new float[9];

    /* renamed from: c */
    private final Matrix f11770c = new Matrix();

    /* renamed from: a */
    public Matrix mo10434a(float f, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f11768a);
        matrix2.getValues(this.f11769b);
        for (int i = 0; i < 9; i++) {
            float[] fArr = this.f11769b;
            float f2 = fArr[i];
            float[] fArr2 = this.f11768a;
            fArr[i] = fArr2[i] + ((f2 - fArr2[i]) * f);
        }
        this.f11770c.setValues(this.f11769b);
        return this.f11770c;
    }
}
