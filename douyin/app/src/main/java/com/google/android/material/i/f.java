package com.google.android.material.i;

import com.google.android.material.internal.Experimental;

/* compiled from: RoundedCornerTreatment.java */
@Experimental("The shapes API is currently experimental and subject to change")
/* loaded from: classes.dex */
public class f extends a {

    /* renamed from: a  reason: collision with root package name */
    private final float f6878a;

    public f(float f) {
        this.f6878a = f;
    }

    @Override // com.google.android.material.i.a
    public void a(float f, float f2, g gVar) {
        gVar.b(0.0f, this.f6878a * f2);
        float f3 = this.f6878a;
        gVar.a(0.0f, 0.0f, f3 * 2.0f * f2, f3 * 2.0f * f2, f + 180.0f, 90.0f);
    }
}
