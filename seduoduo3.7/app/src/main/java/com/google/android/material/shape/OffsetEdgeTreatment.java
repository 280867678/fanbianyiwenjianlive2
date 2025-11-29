package com.google.android.material.shape;

import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public final class OffsetEdgeTreatment extends EdgeTreatment {

    /* renamed from: a */
    public final EdgeTreatment f23416a;

    /* renamed from: b */
    public final float f23417b;

    public OffsetEdgeTreatment(@NonNull EdgeTreatment edgeTreatment, float f) {
        this.f23416a = edgeTreatment;
        this.f23417b = f;
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    /* renamed from: a */
    public void mo20006a(float f, float f2, float f3, @NonNull ShapePath shapePath) {
        this.f23416a.mo20006a(f, f2 - this.f23417b, f3, shapePath);
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    /* renamed from: a */
    public boolean mo20139a() {
        return this.f23416a.mo20139a();
    }
}
