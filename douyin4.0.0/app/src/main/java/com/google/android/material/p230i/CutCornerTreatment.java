package com.google.android.material.p230i;

import com.google.android.material.internal.Experimental;

@Experimental("The shapes API is currently experimental and subject to change")
/* renamed from: com.google.android.material.i.b */
/* loaded from: classes.dex */
public class CutCornerTreatment extends CornerTreatment {

    /* renamed from: a */
    private final float f24324a;

    public CutCornerTreatment(float f) {
        this.f24324a = f;
    }

    @Override // com.google.android.material.p230i.CornerTreatment
    /* renamed from: a */
    public void mo17387a(float f, float f2, ShapePath gVar) {
        gVar.m17386a(0.0f, this.f24324a * f2);
        double d = f;
        double d2 = f2;
        gVar.m17382b((float) (Math.sin(d) * this.f24324a * d2), (float) (Math.cos(d) * this.f24324a * d2));
    }
}
