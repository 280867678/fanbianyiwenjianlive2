package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;

@TargetApi(14)
/* renamed from: com.transitionseverywhere.utils.f */
/* loaded from: classes5.dex */
public class C15911f extends AbstractC15903b {

    /* renamed from: a */
    private PathMeasure f49429a;

    /* renamed from: b */
    private float f49430b;

    /* renamed from: c */
    private float[] f49431c = new float[2];

    private C15911f(Object obj, AbstractC15913h hVar) {
        super(obj, hVar);
    }

    /* renamed from: a */
    public static <T> C15911f m24855a(T t, AbstractC15913h<T> hVar, Path path) {
        if (t == null || hVar == null || path == null) {
            return null;
        }
        C15911f fVar = new C15911f(t, hVar);
        fVar.f49429a = new PathMeasure(path, false);
        fVar.f49430b = fVar.f49429a.getLength();
        return fVar;
    }

    @Override // com.transitionseverywhere.utils.AbstractC15903b
    /* renamed from: a */
    protected void mo24853a(PointF pointF, float f) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        this.f49429a.getPosTan(f * this.f49430b, this.f49431c, null);
        float[] fArr = this.f49431c;
        pointF.set(fArr[0], fArr[1]);
    }
}
