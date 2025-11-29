package com.google.android.gms.internal.ads;

import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzct {
    public static final zzct zza = new zzct(0, 0, 0, 1.0f);
    public static final zzj<zzct> zzb = zzcs.zza;
    @IntRange(from = 0)
    public final int zzc;
    @IntRange(from = 0)
    public final int zzd;
    @IntRange(from = 0, m1100to = 359)
    public final int zze;
    @FloatRange(from = 0.0d, fromInclusive = false)
    public final float zzf;

    public zzct(@IntRange(from = 0) int i, @IntRange(from = 0) int i2, @IntRange(from = 0, m1100to = 359) int i3, @FloatRange(from = 0.0d, fromInclusive = false) float f) {
        this.zzc = i;
        this.zzd = i2;
        this.zze = i3;
        this.zzf = f;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzct) {
            zzct zzctVar = (zzct) obj;
            if (this.zzc == zzctVar.zzc && this.zzd == zzctVar.zzd && this.zze == zzctVar.zze && this.zzf == zzctVar.zzf) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.zzc + 217) * 31) + this.zzd) * 31) + this.zze) * 31) + Float.floatToRawIntBits(this.zzf);
    }
}
