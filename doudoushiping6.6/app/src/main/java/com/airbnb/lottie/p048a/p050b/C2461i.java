package com.airbnb.lottie.p048a.p050b;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.airbnb.lottie.p054e.C2523a;
import java.util.List;

/* renamed from: com.airbnb.lottie.a.b.i */
/* loaded from: classes2.dex */
public class C2461i extends AbstractC2458f<PointF> {

    /* renamed from: c */
    private final PointF f4732c = new PointF();

    /* renamed from: d */
    private final float[] f4733d = new float[2];

    /* renamed from: e */
    private C2460h f4734e;

    /* renamed from: f */
    private PathMeasure f4735f;

    public C2461i(List<? extends C2523a<PointF>> list) {
        super(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public PointF mo67665a(C2523a<PointF> aVar, float f) {
        C2460h hVar = (C2460h) aVar;
        Path a = hVar.m67683a();
        if (a == null) {
            return aVar.f4805a;
        }
        if (this.f4722b != null) {
            return (PointF) this.f4722b.m67499a(hVar.f4808d, hVar.f4809e.floatValue(), hVar.f4805a, hVar.f4806b, m67695c(), f, m67694f());
        }
        if (this.f4734e != hVar) {
            this.f4735f = new PathMeasure(a, false);
            this.f4734e = hVar;
        }
        PathMeasure pathMeasure = this.f4735f;
        pathMeasure.getPosTan(f * pathMeasure.getLength(), this.f4733d, null);
        PointF pointF = this.f4732c;
        float[] fArr = this.f4733d;
        pointF.set(fArr[0], fArr[1]);
        return this.f4732c;
    }
}
