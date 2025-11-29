package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public final class AuxEffectInfo {

    /* renamed from: a */
    public final int f14621a;

    /* renamed from: b */
    public final float f14622b;

    public AuxEffectInfo(int i, float f) {
        this.f14621a = i;
        this.f14622b = f;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AuxEffectInfo.class != obj.getClass()) {
            return false;
        }
        AuxEffectInfo auxEffectInfo = (AuxEffectInfo) obj;
        return this.f14621a == auxEffectInfo.f14621a && Float.compare(auxEffectInfo.f14622b, this.f14622b) == 0;
    }

    public int hashCode() {
        return ((527 + this.f14621a) * 31) + Float.floatToIntBits(this.f14622b);
    }
}
