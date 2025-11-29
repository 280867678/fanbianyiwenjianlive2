package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes6.dex */
public final class zzdds implements zzgpr<zzddr> {
    public final zzgqe<zzdfj> zza;
    public final zzgqe<zzfdn> zzb;
    public final zzgqe<ScheduledExecutorService> zzc;
    public final zzgqe<Executor> zzd;

    public zzdds(zzgqe<zzdfj> zzgqeVar, zzgqe<zzfdn> zzgqeVar2, zzgqe<ScheduledExecutorService> zzgqeVar3, zzgqe<Executor> zzgqeVar4) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzddr(this.zza.zzb(), ((zzdbl) this.zzb).zza(), this.zzc.zzb(), zzfxbVar);
    }
}
