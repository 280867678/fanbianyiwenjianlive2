package com.airbnb.lottie.p054e;

import android.graphics.PointF;
import android.support.annotation.AbstractC0208af;
import com.airbnb.lottie.p053d.C2519e;

/* renamed from: com.airbnb.lottie.e.i */
/* loaded from: classes2.dex */
public class C2531i extends C2532j<PointF> {

    /* renamed from: a */
    private final PointF f4826a = new PointF();

    public C2531i() {
    }

    public C2531i(@AbstractC0208af PointF pointF) {
        super(pointF);
    }

    /* renamed from: b */
    public final PointF mo67397a(C2524b<PointF> bVar) {
        this.f4826a.set(C2519e.m67543a(bVar.m67514c().x, bVar.m67513d().x, bVar.m67511f()), C2519e.m67543a(bVar.m67514c().y, bVar.m67513d().y, bVar.m67511f()));
        PointF c = m67500c(bVar);
        this.f4826a.offset(c.x, c.y);
        return this.f4826a;
    }

    /* renamed from: c */
    public PointF m67500c(C2524b<PointF> bVar) {
        if (this.f4829d != 0) {
            return (PointF) this.f4829d;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }
}
