package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes6.dex */
public final class zzelm<AdT> implements zzgpr<zzell<AdT>> {
    public final zzgqe<zzfie> zza;
    public final zzgqe<zzelg> zzb;
    public final zzgqe<zzdet> zzc;
    public final zzgqe<zzfjp> zzd;
    public final zzgqe<zzfjs> zze;
    public final zzgqe<zzday<AdT>> zzf;
    public final zzgqe<Executor> zzg;
    public final zzgqe<ScheduledExecutorService> zzh;
    public final zzgqe<zzehy> zzi;

    public zzelm(zzgqe<zzfie> zzgqeVar, zzgqe<zzelg> zzgqeVar2, zzgqe<zzdet> zzgqeVar3, zzgqe<zzfjp> zzgqeVar4, zzgqe<zzfjs> zzgqeVar5, zzgqe<zzday<AdT>> zzgqeVar6, zzgqe<Executor> zzgqeVar7, zzgqe<ScheduledExecutorService> zzgqeVar8, zzgqe<zzehy> zzgqeVar9) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
        this.zze = zzgqeVar5;
        this.zzf = zzgqeVar6;
        this.zzg = zzgqeVar7;
        this.zzh = zzgqeVar8;
        this.zzi = zzgqeVar9;
    }

    /* renamed from: zza */
    public final zzell<AdT> zzb() {
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzell<>(this.zza.zzb(), this.zzb.zzb(), this.zzc.zzb(), this.zzd.zzb(), this.zze.zzb(), this.zzf.zzb(), zzfxbVar, this.zzh.zzb(), this.zzi.zzb());
    }
}
