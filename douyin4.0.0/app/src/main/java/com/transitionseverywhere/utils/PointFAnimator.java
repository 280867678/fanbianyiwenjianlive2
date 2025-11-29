package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.PointF;

@TargetApi(14)
/* renamed from: com.transitionseverywhere.utils.g */
/* loaded from: classes2.dex */
public class PointFAnimator extends BasePointFAnimator {

    /* renamed from: a */
    private float f34761a;

    /* renamed from: b */
    private float f34762b;

    /* renamed from: c */
    private float f34763c;

    /* renamed from: d */
    private float f34764d;

    /* renamed from: a */
    protected static float m4452a(float f, float f2, float f3) {
        return f2 + ((f3 - f2) * f);
    }

    protected PointFAnimator(Object obj, PointFProperty hVar) {
        super(obj, hVar);
    }

    /* renamed from: a */
    public static <T> PointFAnimator m4450a(T t, PointFProperty<T> hVar, float f, float f2, float f3, float f4) {
        if (t == null || hVar == null) {
            return null;
        }
        PointFAnimator gVar = new PointFAnimator(t, hVar);
        gVar.f34762b = f;
        gVar.f34761a = f2;
        gVar.f34764d = f3;
        gVar.f34763c = f4;
        return gVar;
    }

    @Override // com.transitionseverywhere.utils.BasePointFAnimator
    /* renamed from: a */
    protected void mo4451a(PointF pointF, float f) {
        pointF.x = m4452a(f, this.f34762b, this.f34764d);
        pointF.y = m4452a(f, this.f34761a, this.f34763c);
    }
}
