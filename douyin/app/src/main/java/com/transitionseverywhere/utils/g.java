package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.PointF;

/* compiled from: PointFAnimator.java */
@TargetApi(14)
/* loaded from: classes2.dex */
public class g extends b {
    private float r0;
    private float s0;
    private float t0;
    private float u0;

    protected g(Object obj, h hVar) {
        super(obj, hVar);
    }

    protected static float a(float f, float f2, float f3) {
        return f2 + ((f3 - f2) * f);
    }

    public static <T> g a(T t, h<T> hVar, float f, float f2, float f3, float f4) {
        if (t == null || hVar == null) {
            return null;
        }
        g gVar = new g(t, hVar);
        gVar.s0 = f;
        gVar.r0 = f2;
        gVar.u0 = f3;
        gVar.t0 = f4;
        return gVar;
    }

    @Override // com.transitionseverywhere.utils.b
    protected void a(PointF pointF, float f) {
        pointF.x = a(f, this.s0, this.u0);
        pointF.y = a(f, this.r0, this.t0);
    }
}
