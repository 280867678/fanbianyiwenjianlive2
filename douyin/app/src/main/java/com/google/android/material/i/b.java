package com.google.android.material.i;

import com.google.android.material.internal.Experimental;

/* compiled from: CutCornerTreatment.java */
@Experimental("The shapes API is currently experimental and subject to change")
/* loaded from: classes.dex */
public class b extends a {

    /* renamed from: a  reason: collision with root package name */
    private final float f6872a;

    public b(float f) {
        this.f6872a = f;
    }

    @Override // com.google.android.material.i.a
    public void a(float f, float f2, g gVar) {
        gVar.b(0.0f, this.f6872a * f2);
        double d2 = f;
        double d3 = f2;
        gVar.a((float) (Math.sin(d2) * this.f6872a * d3), (float) (Math.cos(d2) * this.f6872a * d3));
    }
}
