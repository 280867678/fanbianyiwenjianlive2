package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzbr {
    public static final zzbr zza = new zzbp().zze();
    public static final zzj<zzbr> zzb = zzbo.zza;
    public final zzw zzc;

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbr)) {
            return false;
        }
        return this.zzc.equals(((zzbr) obj).zzc);
    }

    public final int hashCode() {
        return this.zzc.hashCode();
    }
}
