package com.google.android.material.shape;

import android.graphics.RectF;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class CornerTreatment {
    @Deprecated
    /* renamed from: a */
    public void m20215a(float f, float f2, @NonNull ShapePath shapePath) {
    }

    /* renamed from: a */
    public void mo20137a(@NonNull ShapePath shapePath, float f, float f2, float f3) {
        m20215a(f, f2, shapePath);
    }

    /* renamed from: a */
    public void m20214a(@NonNull ShapePath shapePath, float f, float f2, @NonNull RectF rectF, @NonNull CornerSize cornerSize) {
        mo20137a(shapePath, f, f2, cornerSize.mo20138a(rectF));
    }
}
