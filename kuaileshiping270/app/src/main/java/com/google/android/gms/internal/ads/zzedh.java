package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes6.dex */
public final class zzedh implements zzgpr<zzedg> {
    public final zzgqe<zzfef> zza;
    public final zzgqe<zzech> zzb;
    public final zzgqe<zzfxb> zzc;
    public final zzgqe<ScheduledExecutorService> zzd;
    public final zzgqe<zzegl> zze;

    public zzedh(zzgqe<zzfef> zzgqeVar, zzgqe<zzech> zzgqeVar2, zzgqe<zzfxb> zzgqeVar3, zzgqe<ScheduledExecutorService> zzgqeVar4, zzgqe<zzegl> zzgqeVar5) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
        this.zze = zzgqeVar5;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfef zza = ((zzdei) this.zza).zza();
        zzech zza2 = ((zzeci) this.zzb).zzb();
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzedg(zza, zza2, zzfxbVar, this.zzd.zzb(), this.zze.zzb());
    }
}
