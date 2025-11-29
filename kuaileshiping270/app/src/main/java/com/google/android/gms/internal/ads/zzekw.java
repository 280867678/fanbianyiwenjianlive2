package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* loaded from: classes6.dex */
public final class zzekw extends zzeky<zzdbc> {
    public final zzcqm zza;
    public final zzdok zzb;
    public final zzdeb zzc;
    public final zzdke zzd;

    public zzekw(zzcqm zzcqmVar, zzdok zzdokVar, zzdeb zzdebVar, zzdke zzdkeVar) {
        this.zza = zzcqmVar;
        this.zzb = zzdokVar;
        this.zzc = zzdebVar;
        this.zzd = zzdkeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeky
    public final zzfxa<zzdbc> zzc(zzfef zzfefVar, Bundle bundle) {
        zzdoo zzj = this.zza.zzj();
        zzdeb zzdebVar = this.zzc;
        zzdebVar.zzf(zzfefVar);
        zzdebVar.zzd(bundle);
        zzj.zzf(zzdebVar.zzg());
        zzj.zze(this.zzd);
        zzj.zzd(this.zzb);
        zzj.zzc(new zzcyt(null));
        zzdby<zzdbc> zza = zzj.zzg().zza();
        return zza.zzh(zza.zzi());
    }
}
