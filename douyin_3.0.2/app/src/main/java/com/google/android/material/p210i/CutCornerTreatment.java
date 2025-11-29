package com.google.android.material.p210i;

import com.google.android.material.internal.Experimental;

@Experimental("The shapes API is currently experimental and subject to change")
/* renamed from: com.google.android.material.i.b */
/* loaded from: classes.dex */
public class CutCornerTreatment extends CornerTreatment {

    /* renamed from: a */
    private final float f22298a;

    public CutCornerTreatment(float f) {
        this.f22298a = f;
    }

    @Override // com.google.android.material.p210i.CornerTreatment
    /* renamed from: a */
    public void mo14802a(float f, float f2, ShapePath gVar) {
        gVar.m14801a(0.0f, this.f22298a * f2);
        double d = f;
        double d2 = f2;
        gVar.m14797b((float) (Math.sin(d) * this.f22298a * d2), (float) (Math.cos(d) * this.f22298a * d2));
    }
}
