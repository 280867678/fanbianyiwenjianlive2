package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzeng<AdT> implements zzgpr<zzenf<AdT>> {
    public final zzgqe<zzfie> zza;
    public final zzgqe<zzfxb> zzb;
    public final zzgqe<zzbme> zzc;
    public final zzgqe<zzeno> zzd;

    public zzeng(zzgqe<zzfie> zzgqeVar, zzgqe<zzfxb> zzgqeVar2, zzgqe<zzbme> zzgqeVar3, zzgqe<zzeno> zzgqeVar4) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzenf(this.zza.zzb(), this.zzb.zzb(), ((zzeni) this.zzc).zza(), ((zzenp) this.zzd).zzb(), null);
    }
}
