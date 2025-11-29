package com.google.android.material.p230i;

import com.google.android.material.internal.Experimental;

@Experimental("The shapes API is currently experimental and subject to change")
/* renamed from: com.google.android.material.i.i */
/* loaded from: classes.dex */
public class TriangleEdgeTreatment extends EdgeTreatment {

    /* renamed from: a */
    private final float f24388a;

    /* renamed from: b */
    private final boolean f24389b;

    public TriangleEdgeTreatment(float f, boolean z) {
        this.f24388a = f;
        this.f24389b = z;
    }

    @Override // com.google.android.material.p230i.EdgeTreatment
    /* renamed from: a */
    public void mo17358a(float f, float f2, ShapePath gVar) {
        float f3 = f / 2.0f;
        gVar.m17382b(f3 - (this.f24388a * f2), 0.0f);
        gVar.m17382b(f3, (this.f24389b ? this.f24388a : -this.f24388a) * f2);
        gVar.m17382b(f3 + (this.f24388a * f2), 0.0f);
        gVar.m17382b(f, 0.0f);
    }
}
