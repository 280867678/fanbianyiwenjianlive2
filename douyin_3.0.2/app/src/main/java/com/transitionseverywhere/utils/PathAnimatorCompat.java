package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;

@TargetApi(14)
/* renamed from: com.transitionseverywhere.utils.f */
/* loaded from: classes2.dex */
public class PathAnimatorCompat extends BasePointFAnimator {

    /* renamed from: a */
    private PathMeasure f31125a;

    /* renamed from: b */
    private float f31126b;

    /* renamed from: c */
    private float[] f31127c = new float[2];

    private PathAnimatorCompat(Object obj, PointFProperty hVar) {
        super(obj, hVar);
    }

    /* renamed from: a */
    public static <T> PathAnimatorCompat m4537a(T t, PointFProperty<T> hVar, Path path) {
        if (t == null || hVar == null || path == null) {
            return null;
        }
        PathAnimatorCompat fVar = new PathAnimatorCompat(t, hVar);
        fVar.f31125a = new PathMeasure(path, false);
        fVar.f31126b = fVar.f31125a.getLength();
        return fVar;
    }

    @Override // com.transitionseverywhere.utils.BasePointFAnimator
    /* renamed from: a */
    protected void mo4535a(PointF pointF, float f) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        this.f31125a.getPosTan(f * this.f31126b, this.f31127c, null);
        float[] fArr = this.f31127c;
        pointF.set(fArr[0], fArr[1]);
    }
}
