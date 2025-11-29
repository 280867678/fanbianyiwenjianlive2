package com.google.android.material.shape;

import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public final class MarkerEdgeTreatment extends EdgeTreatment {

    /* renamed from: a */
    public final float f23368a;

    public MarkerEdgeTreatment(float f) {
        this.f23368a = f - 0.001f;
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    /* renamed from: a */
    public void mo20006a(float f, float f2, float f3, @NonNull ShapePath shapePath) {
        float sqrt = (float) ((this.f23368a * Math.sqrt(2.0d)) / 2.0d);
        float sqrt2 = (float) Math.sqrt(Math.pow(this.f23368a, 2.0d) - Math.pow(sqrt, 2.0d));
        shapePath.m20049b(f2 - sqrt, ((float) (-((this.f23368a * Math.sqrt(2.0d)) - this.f23368a))) + sqrt2);
        shapePath.m20057a(f2, (float) (-((this.f23368a * Math.sqrt(2.0d)) - this.f23368a)));
        shapePath.m20057a(f2 + sqrt, ((float) (-((this.f23368a * Math.sqrt(2.0d)) - this.f23368a))) + sqrt2);
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    /* renamed from: a */
    public boolean mo20139a() {
        return true;
    }
}
