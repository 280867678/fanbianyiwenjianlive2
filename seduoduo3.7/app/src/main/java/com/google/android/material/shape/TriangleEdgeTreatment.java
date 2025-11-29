package com.google.android.material.shape;

import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class TriangleEdgeTreatment extends EdgeTreatment {

    /* renamed from: a */
    public final float f23499a;

    /* renamed from: b */
    public final boolean f23500b;

    @Override // com.google.android.material.shape.EdgeTreatment
    /* renamed from: a */
    public void mo20006a(float f, float f2, float f3, @NonNull ShapePath shapePath) {
        shapePath.m20057a(f2 - (this.f23499a * f3), 0.0f);
        shapePath.m20057a(f2, (this.f23500b ? this.f23499a : -this.f23499a) * f3);
        shapePath.m20057a(f2 + (this.f23499a * f3), 0.0f);
        shapePath.m20057a(f, 0.0f);
    }
}
