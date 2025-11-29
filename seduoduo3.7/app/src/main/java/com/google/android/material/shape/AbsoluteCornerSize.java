package com.google.android.material.shape;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class AbsoluteCornerSize implements CornerSize {

    /* renamed from: a */
    public final float f23359a;

    public AbsoluteCornerSize(float f) {
        this.f23359a = f;
    }

    @Override // com.google.android.material.shape.CornerSize
    /* renamed from: a */
    public float mo20138a(@NonNull RectF rectF) {
        return this.f23359a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AbsoluteCornerSize) && this.f23359a == ((AbsoluteCornerSize) obj).f23359a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f23359a)});
    }
}
