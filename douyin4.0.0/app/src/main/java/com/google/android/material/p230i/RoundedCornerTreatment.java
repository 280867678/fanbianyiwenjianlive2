package com.google.android.material.p230i;

import com.google.android.material.internal.Experimental;

@Experimental("The shapes API is currently experimental and subject to change")
/* renamed from: com.google.android.material.i.f */
/* loaded from: classes.dex */
public class RoundedCornerTreatment extends CornerTreatment {

    /* renamed from: a */
    private final float f24358a;

    public RoundedCornerTreatment(float f) {
        this.f24358a = f;
    }

    @Override // com.google.android.material.p230i.CornerTreatment
    /* renamed from: a */
    public void mo17387a(float f, float f2, ShapePath gVar) {
        gVar.m17386a(0.0f, this.f24358a * f2);
        float f3 = this.f24358a;
        gVar.m17384a(0.0f, 0.0f, f3 * 2.0f * f2, f3 * 2.0f * f2, f + 180.0f, 90.0f);
    }
}
