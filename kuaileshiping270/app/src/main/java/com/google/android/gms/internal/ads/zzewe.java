package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes6.dex */
public final class zzewe implements zzgpr<zzewc> {
    public final zzgqe<zzcic> zza;
    public final zzgqe<Context> zzb;
    public final zzgqe<ScheduledExecutorService> zzc;
    public final zzgqe<Executor> zzd;
    public final zzgqe<Integer> zze;

    public zzewe(zzgqe<zzcic> zzgqeVar, zzgqe<Context> zzgqeVar2, zzgqe<ScheduledExecutorService> zzgqeVar3, zzgqe<Executor> zzgqeVar4, zzgqe<Integer> zzgqeVar5) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
        this.zze = zzgqeVar5;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzewc(new zzcic(), ((zzcqr) this.zzb).zza(), this.zzc.zzb(), zzfxbVar, ((zzexo) this.zze).zzb().intValue(), null);
    }
}
