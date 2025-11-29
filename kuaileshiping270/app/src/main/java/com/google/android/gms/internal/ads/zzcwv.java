package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes6.dex */
public final class zzcwv implements zzgpr<zzcwu> {
    public final zzgqe<Context> zza;
    public final zzgqe<Executor> zzb;
    public final zzgqe<Executor> zzc;
    public final zzgqe<ScheduledExecutorService> zzd;
    public final zzgqe<zzfdz> zze;
    public final zzgqe<zzfdn> zzf;
    public final zzgqe<zzfjp> zzg;
    public final zzgqe<zzfeo> zzh;
    public final zzgqe<View> zzi;
    public final zzgqe<zzalt> zzj;
    public final zzgqe<zzbmi> zzk;
    public final zzgqe<zzbmk> zzl;

    public zzcwv(zzgqe<Context> zzgqeVar, zzgqe<Executor> zzgqeVar2, zzgqe<Executor> zzgqeVar3, zzgqe<ScheduledExecutorService> zzgqeVar4, zzgqe<zzfdz> zzgqeVar5, zzgqe<zzfdn> zzgqeVar6, zzgqe<zzfjp> zzgqeVar7, zzgqe<zzfeo> zzgqeVar8, zzgqe<View> zzgqeVar9, zzgqe<zzalt> zzgqeVar10, zzgqe<zzbmi> zzgqeVar11, zzgqe<zzbmk> zzgqeVar12) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
        this.zze = zzgqeVar5;
        this.zzf = zzgqeVar6;
        this.zzg = zzgqeVar7;
        this.zzh = zzgqeVar8;
        this.zzi = zzgqeVar9;
        this.zzj = zzgqeVar10;
        this.zzk = zzgqeVar11;
        this.zzl = zzgqeVar12;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* synthetic */ Object zzb() {
        Context zza = ((zzffh) this.zza).zza();
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzcwu(zza, zzfxbVar, this.zzc.zzb(), this.zzd.zzb(), ((zzdbo) this.zze).zza(), ((zzdbl) this.zzf).zza(), this.zzg.zzb(), this.zzh.zzb(), this.zzi.zzb(), this.zzj.zzb(), this.zzk.zzb(), new zzbmk(), null);
    }
}
