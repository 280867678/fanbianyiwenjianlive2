package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import javax.annotation.Nonnull;

/* loaded from: classes6.dex */
public final class zzen<T> {
    @Nonnull
    public final T zza;
    public zzu zzb = new zzu();
    public boolean zzc;
    public boolean zzd;

    public zzen(@Nonnull T t) {
        this.zza = t;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzen.class != obj.getClass()) {
            return false;
        }
        return this.zza.equals(((zzen) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zza(int i, zzel<T> zzelVar) {
        if (!this.zzd) {
            if (i != -1) {
                this.zzb.zza(i);
            }
            this.zzc = true;
            zzelVar.zza(this.zza);
        }
    }

    public final void zzb(zzem<T> zzemVar) {
        if (!this.zzd && this.zzc) {
            zzw zzb = this.zzb.zzb();
            this.zzb = new zzu();
            this.zzc = false;
            zzemVar.zza(this.zza, zzb);
        }
    }

    public final void zzc(zzem<T> zzemVar) {
        this.zzd = true;
        if (this.zzc) {
            zzemVar.zza(this.zza, this.zzb.zzb());
        }
    }
}
