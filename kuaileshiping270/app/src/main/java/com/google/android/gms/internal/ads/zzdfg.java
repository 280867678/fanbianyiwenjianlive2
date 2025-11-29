package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes6.dex */
public final class zzdfg implements zzgpr<zzdfe> {
    public final zzgqe<zzdfd> zza;
    public final zzgqe<Set<zzdlw<zzdev>>> zzb;
    public final zzgqe<Executor> zzc;
    public final zzgqe<ScheduledExecutorService> zzd;

    public zzdfg(zzgqe<zzdfd> zzgqeVar, zzgqe<Set<zzdlw<zzdev>>> zzgqeVar2, zzgqe<Executor> zzgqeVar3, zzgqe<ScheduledExecutorService> zzgqeVar4) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzdfd zza = ((zzdff) this.zza).zzb();
        Set zzc = ((zzgqc) this.zzb).zzb();
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzdfe(zza, zzc, zzfxbVar, this.zzd.zzb());
    }
}
