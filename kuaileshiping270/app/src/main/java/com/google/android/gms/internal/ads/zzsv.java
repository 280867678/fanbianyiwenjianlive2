package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public abstract class zzsv {
    @Nullable
    public zzsu zza;
    @Nullable
    public zzte zzb;

    public abstract zzsw zzi(zzim[] zzimVarArr, zzch zzchVar, zzpz zzpzVar, zzcd zzcdVar) throws zzgg;

    public abstract void zzj(@Nullable Object obj);

    public final zzte zzk() {
        zzte zzteVar = this.zzb;
        if (zzteVar != null) {
            return zzteVar;
        }
        throw null;
    }

    public final void zzl(zzsu zzsuVar, zzte zzteVar) {
        this.zza = zzsuVar;
        this.zzb = zzteVar;
    }

    public final void zzm() {
        zzsu zzsuVar = this.zza;
        if (zzsuVar != null) {
            zzsuVar.zzj();
        }
    }
}
