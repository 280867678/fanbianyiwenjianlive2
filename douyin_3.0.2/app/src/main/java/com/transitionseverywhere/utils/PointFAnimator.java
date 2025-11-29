package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.PointF;

@TargetApi(14)
/* renamed from: com.transitionseverywhere.utils.g */
/* loaded from: classes2.dex */
public class PointFAnimator extends BasePointFAnimator {

    /* renamed from: a */
    private float f31128a;

    /* renamed from: b */
    private float f31129b;

    /* renamed from: c */
    private float f31130c;

    /* renamed from: d */
    private float f31131d;

    /* renamed from: a */
    protected static float m4536a(float f, float f2, float f3) {
        return f2 + ((f3 - f2) * f);
    }

    protected PointFAnimator(Object obj, PointFProperty hVar) {
        super(obj, hVar);
    }

    /* renamed from: a */
    public static <T> PointFAnimator m4534a(T t, PointFProperty<T> hVar, float f, float f2, float f3, float f4) {
        if (t == null || hVar == null) {
            return null;
        }
        PointFAnimator gVar = new PointFAnimator(t, hVar);
        gVar.f31129b = f;
        gVar.f31128a = f2;
        gVar.f31131d = f3;
        gVar.f31130c = f4;
        return gVar;
    }

    @Override // com.transitionseverywhere.utils.BasePointFAnimator
    /* renamed from: a */
    protected void mo4535a(PointF pointF, float f) {
        pointF.x = m4536a(f, this.f31129b, this.f31131d);
        pointF.y = m4536a(f, this.f31128a, this.f31130c);
    }
}
