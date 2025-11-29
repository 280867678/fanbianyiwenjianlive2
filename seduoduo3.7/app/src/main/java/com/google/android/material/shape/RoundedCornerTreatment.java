package com.google.android.material.shape;

import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class RoundedCornerTreatment extends CornerTreatment {

    /* renamed from: a */
    public float f23419a = -1.0f;

    @Override // com.google.android.material.shape.CornerTreatment
    /* renamed from: a */
    public void mo20137a(@NonNull ShapePath shapePath, float f, float f2, float f3) {
        shapePath.m20056a(0.0f, f3 * f2, 180.0f, 180.0f - f);
        float f4 = f3 * 2.0f * f2;
        shapePath.m20055a(0.0f, 0.0f, f4, f4, 180.0f, f);
    }
}
