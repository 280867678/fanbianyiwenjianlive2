package com.google.android.material.p210i;

import com.google.android.material.internal.Experimental;

@Experimental("The shapes API is currently experimental and subject to change")
/* renamed from: com.google.android.material.i.i */
/* loaded from: classes.dex */
public class TriangleEdgeTreatment extends EdgeTreatment {

    /* renamed from: a */
    private final float f22362a;

    /* renamed from: b */
    private final boolean f22363b;

    public TriangleEdgeTreatment(float f, boolean z) {
        this.f22362a = f;
        this.f22363b = z;
    }

    @Override // com.google.android.material.p210i.EdgeTreatment
    /* renamed from: a */
    public void mo14773a(float f, float f2, ShapePath gVar) {
        float f3 = f / 2.0f;
        gVar.m14797b(f3 - (this.f22362a * f2), 0.0f);
        gVar.m14797b(f3, (this.f22363b ? this.f22362a : -this.f22362a) * f2);
        gVar.m14797b(f3 + (this.f22362a * f2), 0.0f);
        gVar.m14797b(f, 0.0f);
    }
}
