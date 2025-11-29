package com.airbnb.lottie.p048a.p050b;

import android.graphics.PointF;
import com.airbnb.lottie.p054e.C2523a;
import java.util.List;

/* renamed from: com.airbnb.lottie.a.b.j */
/* loaded from: classes2.dex */
public class C2462j extends AbstractC2458f<PointF> {

    /* renamed from: c */
    private final PointF f4736c = new PointF();

    public C2462j(List<C2523a<PointF>> list) {
        super(list);
    }

    /* renamed from: b */
    public PointF mo67665a(C2523a<PointF> aVar, float f) {
        if (aVar.f4805a == null || aVar.f4806b == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF = aVar.f4805a;
        PointF pointF2 = aVar.f4806b;
        if (this.f4722b != null) {
            return (PointF) this.f4722b.m67499a(aVar.f4808d, aVar.f4809e.floatValue(), pointF, pointF2, f, m67695c(), m67694f());
        }
        this.f4736c.set(pointF.x + ((pointF2.x - pointF.x) * f), pointF.y + (f * (pointF2.y - pointF.y)));
        return this.f4736c;
    }
}
