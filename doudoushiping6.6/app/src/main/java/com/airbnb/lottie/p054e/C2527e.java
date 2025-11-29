package com.airbnb.lottie.p054e;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.p053d.C2519e;

/* renamed from: com.airbnb.lottie.e.e */
/* loaded from: classes2.dex */
public class C2527e extends AbstractC2528f<PointF> {

    /* renamed from: a */
    private final PointF f4822a = new PointF();

    public C2527e(PointF pointF, PointF pointF2) {
        super(pointF, pointF2);
    }

    public C2527e(PointF pointF, PointF pointF2, Interpolator interpolator) {
        super(pointF, pointF2, interpolator);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public PointF mo67506a(PointF pointF, PointF pointF2, float f) {
        this.f4822a.set(C2519e.m67543a(pointF.x, pointF2.x, f), C2519e.m67543a(pointF.y, pointF2.y, f));
        return this.f4822a;
    }
}
