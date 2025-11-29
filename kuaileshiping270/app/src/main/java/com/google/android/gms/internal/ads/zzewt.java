package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes6.dex */
public final class zzewt implements zzgpr<zzewr> {
    public final zzgqe<zzcic> zza;
    public final zzgqe<Integer> zzb;
    public final zzgqe<Context> zzc;
    public final zzgqe<zzcik> zzd;
    public final zzgqe<ScheduledExecutorService> zze;
    public final zzgqe<Executor> zzf;
    public final zzgqe<String> zzg;

    public zzewt(zzgqe<zzcic> zzgqeVar, zzgqe<Integer> zzgqeVar2, zzgqe<Context> zzgqeVar3, zzgqe<zzcik> zzgqeVar4, zzgqe<ScheduledExecutorService> zzgqeVar5, zzgqe<Executor> zzgqeVar6, zzgqe<String> zzgqeVar7) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
        this.zze = zzgqeVar5;
        this.zzf = zzgqeVar6;
        this.zzg = zzgqeVar7;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzewr(new zzcic(), ((zzexo) this.zzb).zzb().intValue(), ((zzcqr) this.zzc).zza(), this.zzd.zzb(), this.zze.zzb(), zzfxbVar, ((zzexn) this.zzg).zza(), null);
    }
}
