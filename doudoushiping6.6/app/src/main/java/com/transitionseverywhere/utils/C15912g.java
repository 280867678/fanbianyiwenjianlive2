package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.PointF;

@TargetApi(14)
/* renamed from: com.transitionseverywhere.utils.g */
/* loaded from: classes5.dex */
public class C15912g extends AbstractC15903b {

    /* renamed from: a */
    private float f49432a;

    /* renamed from: b */
    private float f49433b;

    /* renamed from: c */
    private float f49434c;

    /* renamed from: d */
    private float f49435d;

    /* renamed from: a */
    protected static float m24854a(float f, float f2, float f3) {
        return f2 + ((f3 - f2) * f);
    }

    protected C15912g(Object obj, AbstractC15913h hVar) {
        super(obj, hVar);
    }

    /* renamed from: a */
    public static <T> C15912g m24852a(T t, AbstractC15913h<T> hVar, float f, float f2, float f3, float f4) {
        if (t == null || hVar == null) {
            return null;
        }
        C15912g gVar = new C15912g(t, hVar);
        gVar.f49433b = f;
        gVar.f49432a = f2;
        gVar.f49435d = f3;
        gVar.f49434c = f4;
        return gVar;
    }

    @Override // com.transitionseverywhere.utils.AbstractC15903b
    /* renamed from: a */
    protected void mo24853a(PointF pointF, float f) {
        pointF.x = m24854a(f, this.f49433b, this.f49435d);
        pointF.y = m24854a(f, this.f49432a, this.f49434c);
    }
}
