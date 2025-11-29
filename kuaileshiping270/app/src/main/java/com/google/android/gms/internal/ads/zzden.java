package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzden implements zzgpr<zzcgf> {
    public final zzdem zza;
    public final zzgqe<Context> zzb;
    public final zzgqe<zzcjf> zzc;
    public final zzgqe<zzfdn> zzd;
    public final zzgqe<zzcgb> zze;

    public zzden(zzdem zzdemVar, zzgqe<Context> zzgqeVar, zzgqe<zzcjf> zzgqeVar2, zzgqe<zzfdn> zzgqeVar3, zzgqe<zzcgb> zzgqeVar4) {
        this.zza = zzdemVar;
        this.zzb = zzgqeVar;
        this.zzc = zzgqeVar2;
        this.zzd = zzgqeVar3;
        this.zze = zzgqeVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    @Nullable
    public final /* synthetic */ Object zzb() {
        Context zzb = this.zzb.zzb();
        zzcjf zza = ((zzcrb) this.zzc).zza();
        zzfdn zza2 = ((zzdbl) this.zzd).zza();
        zzcgb zzcgbVar = new zzcgb();
        zzcgc zzcgcVar = zza2.zzB;
        if (zzcgcVar != null) {
            return new zzcfz(zzb, zza, zzcgcVar, zza2.zzt.zzb, zzcgbVar, null);
        }
        return null;
    }
}
