package com.youth.banner.p312b;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.view.View;

/* renamed from: com.youth.banner.b.o */
/* loaded from: classes2.dex */
public class TabletTransformer extends ABaseTransformer {

    /* renamed from: a */
    private static final Matrix f31636a = new Matrix();

    /* renamed from: b */
    private static final Camera f31637b = new Camera();

    /* renamed from: c */
    private static final float[] f31638c = new float[2];

    @Override // com.youth.banner.p312b.ABaseTransformer
    /* renamed from: b */
    protected void mo4040b(View view, float f) {
        float abs = (f < 0.0f ? 30.0f : -30.0f) * Math.abs(f);
        view.setTranslationX(m4041a(abs, view.getWidth(), view.getHeight()));
        view.setPivotX(view.getWidth() * 0.5f);
        view.setPivotY(0.0f);
        view.setRotationY(abs);
    }

    /* renamed from: a */
    protected static final float m4041a(float f, int i, int i2) {
        f31636a.reset();
        f31637b.save();
        f31637b.rotateY(Math.abs(f));
        f31637b.getMatrix(f31636a);
        f31637b.restore();
        f31636a.preTranslate((-i) * 0.5f, (-i2) * 0.5f);
        float f2 = i;
        float f3 = i2;
        f31636a.postTranslate(f2 * 0.5f, 0.5f * f3);
        float[] fArr = f31638c;
        fArr[0] = f2;
        fArr[1] = f3;
        f31636a.mapPoints(fArr);
        return (f2 - f31638c[0]) * (f > 0.0f ? 1.0f : -1.0f);
    }
}
