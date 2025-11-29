package com.google.android.material.shape;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class AdjustedCornerSize implements CornerSize {

    /* renamed from: a */
    public final CornerSize f23360a;

    /* renamed from: b */
    public final float f23361b;

    public AdjustedCornerSize(float f, @NonNull CornerSize cornerSize) {
        while (cornerSize instanceof AdjustedCornerSize) {
            cornerSize = ((AdjustedCornerSize) cornerSize).f23360a;
            f += ((AdjustedCornerSize) cornerSize).f23361b;
        }
        this.f23360a = cornerSize;
        this.f23361b = f;
    }

    @Override // com.google.android.material.shape.CornerSize
    /* renamed from: a */
    public float mo20138a(@NonNull RectF rectF) {
        return Math.max(0.0f, this.f23360a.mo20138a(rectF) + this.f23361b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdjustedCornerSize)) {
            return false;
        }
        AdjustedCornerSize adjustedCornerSize = (AdjustedCornerSize) obj;
        return this.f23360a.equals(adjustedCornerSize.f23360a) && this.f23361b == adjustedCornerSize.f23361b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f23360a, Float.valueOf(this.f23361b)});
    }
}
