package p063c.p118i.p119a.p166b.p168m;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* renamed from: c.i.a.b.m.g */
/* loaded from: classes.dex */
public class C2548g implements TypeEvaluator<Matrix> {

    /* renamed from: a */
    private final float[] f11734a = new float[9];

    /* renamed from: b */
    private final float[] f11735b = new float[9];

    /* renamed from: c */
    private final Matrix f11736c = new Matrix();

    /* renamed from: a */
    public Matrix mo9180a(float f, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f11734a);
        matrix2.getValues(this.f11735b);
        for (int i = 0; i < 9; i++) {
            float[] fArr = this.f11735b;
            float f2 = fArr[i];
            float[] fArr2 = this.f11734a;
            fArr[i] = fArr2[i] + ((f2 - fArr2[i]) * f);
        }
        this.f11736c.setValues(this.f11735b);
        return this.f11736c;
    }
}
