package com.google.android.material.i;

import com.google.android.material.internal.Experimental;

/* compiled from: TriangleEdgeTreatment.java */
@Experimental("The shapes API is currently experimental and subject to change")
/* loaded from: classes.dex */
public class i extends c {

    /* renamed from: a  reason: collision with root package name */
    private final float f6896a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f6897b;

    public i(float f, boolean z) {
        this.f6896a = f;
        this.f6897b = z;
    }

    @Override // com.google.android.material.i.c
    public void a(float f, float f2, g gVar) {
        float f3 = f / 2.0f;
        gVar.a(f3 - (this.f6896a * f2), 0.0f);
        gVar.a(f3, (this.f6897b ? this.f6896a : -this.f6896a) * f2);
        gVar.a(f3 + (this.f6896a * f2), 0.0f);
        gVar.a(f, 0.0f);
    }
}
