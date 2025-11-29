package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: classes6.dex */
public final class zzdoj implements zzgpr<zzdoi> {
    public final zzgqe<Map<String, zzeht<zzdbc>>> zza;
    public final zzgqe<Map<String, zzeht<zzdpx>>> zzb;
    public final zzgqe<Map<String, zzekh<zzdpx>>> zzc;
    public final zzgqe<zzday<zzcyw>> zzd;
    public final zzgqe<zzdqn> zze;

    public zzdoj(zzgqe<Map<String, zzeht<zzdbc>>> zzgqeVar, zzgqe<Map<String, zzeht<zzdpx>>> zzgqeVar2, zzgqe<Map<String, zzekh<zzdpx>>> zzgqeVar3, zzgqe<zzday<zzcyw>> zzgqeVar4, zzgqe<zzdqn> zzgqeVar5) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
        this.zze = zzgqeVar5;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdoi(((zzgpv) this.zza).zzb(), ((zzgpv) this.zzb).zzb(), ((zzgpv) this.zzc).zzb(), this.zzd, ((zzdon) this.zze).zza());
    }
}
