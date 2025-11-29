package com.google.android.material.p210i;

import com.google.android.material.internal.Experimental;

@Experimental("The shapes API is currently experimental and subject to change")
/* renamed from: com.google.android.material.i.f */
/* loaded from: classes.dex */
public class RoundedCornerTreatment extends CornerTreatment {

    /* renamed from: a */
    private final float f22332a;

    public RoundedCornerTreatment(float f) {
        this.f22332a = f;
    }

    @Override // com.google.android.material.p210i.CornerTreatment
    /* renamed from: a */
    public void mo14802a(float f, float f2, ShapePath gVar) {
        gVar.m14801a(0.0f, this.f22332a * f2);
        float f3 = this.f22332a;
        gVar.m14799a(0.0f, 0.0f, f3 * 2.0f * f2, f3 * 2.0f * f2, f + 180.0f, 90.0f);
    }
}
