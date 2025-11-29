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
    private PathMeasure f34758a;

    /* renamed from: b */
    private float f34759b;

    /* renamed from: c */
    private float[] f34760c = new float[2];

    private PathAnimatorCompat(Object obj, PointFProperty hVar) {
        super(obj, hVar);
    }

    /* renamed from: a */
    public static <T> PathAnimatorCompat m4453a(T t, PointFProperty<T> hVar, Path path) {
        if (t == null || hVar == null || path == null) {
            return null;
        }
        PathAnimatorCompat fVar = new PathAnimatorCompat(t, hVar);
        fVar.f34758a = new PathMeasure(path, false);
        fVar.f34759b = fVar.f34758a.getLength();
        return fVar;
    }

    @Override // com.transitionseverywhere.utils.BasePointFAnimator
    /* renamed from: a */
    protected void mo4451a(PointF pointF, float f) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        this.f34758a.getPosTan(f * this.f34759b, this.f34760c, null);
        float[] fArr = this.f34760c;
        pointF.set(fArr[0], fArr[1]);
    }
}
