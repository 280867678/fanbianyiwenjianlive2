package com.airbnb.lottie.model;

import android.graphics.PointF;
import android.support.annotation.RestrictTo;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: com.airbnb.lottie.model.a */
/* loaded from: classes2.dex */
public class C2559a {

    /* renamed from: a */
    private final PointF f4925a;

    /* renamed from: b */
    private final PointF f4926b;

    /* renamed from: c */
    private final PointF f4927c;

    public C2559a() {
        this.f4925a = new PointF();
        this.f4926b = new PointF();
        this.f4927c = new PointF();
    }

    public C2559a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f4925a = pointF;
        this.f4926b = pointF2;
        this.f4927c = pointF3;
    }

    /* renamed from: a */
    public void m67372a(float f, float f2) {
        this.f4925a.set(f, f2);
    }

    /* renamed from: a */
    public PointF m67373a() {
        return this.f4925a;
    }

    /* renamed from: b */
    public void m67370b(float f, float f2) {
        this.f4926b.set(f, f2);
    }

    /* renamed from: b */
    public PointF m67371b() {
        return this.f4926b;
    }

    /* renamed from: c */
    public void m67368c(float f, float f2) {
        this.f4927c.set(f, f2);
    }

    /* renamed from: c */
    public PointF m67369c() {
        return this.f4927c;
    }
}
