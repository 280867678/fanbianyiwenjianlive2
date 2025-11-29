package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* loaded from: classes6.dex */
public final class zzelb extends zzeky<zzdmw> {
    public final zzcqm zza;
    public final zzdeb zzb;
    public final zzenh zzc;
    public final zzdke zzd;

    public zzelb(zzcqm zzcqmVar, zzdeb zzdebVar, zzenh zzenhVar, zzdke zzdkeVar) {
        this.zza = zzcqmVar;
        this.zzb = zzdebVar;
        this.zzc = zzenhVar;
        this.zzd = zzdkeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeky
    public final zzfxa<zzdmw> zzc(zzfef zzfefVar, Bundle bundle) {
        zzdns zzi = this.zza.zzi();
        zzdeb zzdebVar = this.zzb;
        zzdebVar.zzf(zzfefVar);
        zzdebVar.zzd(bundle);
        zzi.zze(zzdebVar.zzg());
        zzi.zzd(this.zzd);
        zzi.zzc(this.zzc);
        zzdby<zzdmw> zza = zzi.zzf().zza();
        return zza.zzh(zza.zzi());
    }
}
