package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zza;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes6.dex */
public final class zzdtc implements zzgpr<zzdtb> {
    public final zzgqe<Context> zza;
    public final zzgqe<zzdsk> zzb;
    public final zzgqe<zzalt> zzc;
    public final zzgqe<zzcjf> zzd;
    public final zzgqe<zza> zze;
    public final zzgqe<zzbay> zzf;
    public final zzgqe<Executor> zzg;
    public final zzgqe<zzfef> zzh;
    public final zzgqe<zzdtt> zzi;
    public final zzgqe<zzdwj> zzj;
    public final zzgqe<ScheduledExecutorService> zzk;
    public final zzgqe<zzdyz> zzl;
    public final zzgqe<zzfio> zzm;
    public final zzgqe<zzfjs> zzn;
    public final zzgqe<zzehh> zzo;
    public final zzgqe<zzdve> zzp;

    public zzdtc(zzgqe<Context> zzgqeVar, zzgqe<zzdsk> zzgqeVar2, zzgqe<zzalt> zzgqeVar3, zzgqe<zzcjf> zzgqeVar4, zzgqe<zza> zzgqeVar5, zzgqe<zzbay> zzgqeVar6, zzgqe<Executor> zzgqeVar7, zzgqe<zzfef> zzgqeVar8, zzgqe<zzdtt> zzgqeVar9, zzgqe<zzdwj> zzgqeVar10, zzgqe<ScheduledExecutorService> zzgqeVar11, zzgqe<zzdyz> zzgqeVar12, zzgqe<zzfio> zzgqeVar13, zzgqe<zzfjs> zzgqeVar14, zzgqe<zzehh> zzgqeVar15, zzgqe<zzdve> zzgqeVar16) {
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
        this.zzm = zzgqeVar13;
        this.zzn = zzgqeVar14;
        this.zzo = zzgqeVar15;
        this.zzp = zzgqeVar16;
    }

    /* renamed from: zza */
    public final zzdtb zzb() {
        Context zzb = this.zza.zzb();
        zzdsk zzb2 = this.zzb.zzb();
        zzalt zzb3 = this.zzc.zzb();
        zzcjf zza = ((zzcrb) this.zzd).zza();
        zza zza2 = zzcuk.zza();
        zzbay zzb4 = this.zzf.zzb();
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzdtb(zzb, zzb2, zzb3, zza, zza2, zzb4, zzfxbVar, ((zzdei) this.zzh).zza(), this.zzi.zzb(), this.zzj.zzb(), this.zzk.zzb(), this.zzl.zzb(), this.zzm.zzb(), this.zzn.zzb(), this.zzo.zzb(), this.zzp.zzb());
    }
}
