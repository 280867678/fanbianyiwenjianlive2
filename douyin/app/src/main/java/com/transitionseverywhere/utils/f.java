package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;

/* compiled from: PathAnimatorCompat.java */
@TargetApi(14)
/* loaded from: classes2.dex */
public class f extends b {
    private PathMeasure r0;
    private float s0;
    private float[] t0 = new float[2];

    private f(Object obj, h hVar) {
        super(obj, hVar);
    }

    public static <T> f a(T t, h<T> hVar, Path path) {
        if (t == null || hVar == null || path == null) {
            return null;
        }
        f fVar = new f(t, hVar);
        fVar.r0 = new PathMeasure(path, false);
        fVar.s0 = fVar.r0.getLength();
        return fVar;
    }

    @Override // com.transitionseverywhere.utils.b
    protected void a(PointF pointF, float f) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        this.r0.getPosTan(f * this.s0, this.t0, null);
        float[] fArr = this.t0;
        pointF.set(fArr[0], fArr[1]);
    }
}
