package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;

/* loaded from: classes6.dex */
public final class zzas {
    public static final zzas zza = new zzas(new zzaq());
    public static final zzj<zzas> zzb = zzap.zza;
    public final long zzc;
    public final long zzd;
    public final long zze;
    public final float zzf;
    public final float zzg;

    public zzas(zzaq zzaqVar) {
        this.zzc = C1080C.TIME_UNSET;
        this.zzd = C1080C.TIME_UNSET;
        this.zze = C1080C.TIME_UNSET;
        this.zzf = -3.4028235E38f;
        this.zzg = -3.4028235E38f;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzas)) {
            return false;
        }
        zzas zzasVar = (zzas) obj;
        long j = zzasVar.zzc;
        long j2 = zzasVar.zzd;
        long j3 = zzasVar.zze;
        float f = zzasVar.zzf;
        float f2 = zzasVar.zzg;
        return true;
    }

    public final int hashCode() {
        int i = (int) (-9223372034707292159L);
        return (((((((i * 31) + i) * 31) + i) * 31) + Float.floatToIntBits(-3.4028235E38f)) * 31) + Float.floatToIntBits(-3.4028235E38f);
    }
}
