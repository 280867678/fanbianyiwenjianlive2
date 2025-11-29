package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zzg;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzdrc implements zzgpr<zzdrb> {
    public final zzgqe<zzg> zza;
    public final zzgqe<zzfef> zzb;
    public final zzgqe<zzdqh> zzc;
    public final zzgqe<zzdqc> zzd;
    public final zzgqe<zzdrm> zze;
    public final zzgqe<zzdru> zzf;
    public final zzgqe<Executor> zzg;
    public final zzgqe<Executor> zzh;
    public final zzgqe<zzdpz> zzi;

    public zzdrc(zzgqe<zzg> zzgqeVar, zzgqe<zzfef> zzgqeVar2, zzgqe<zzdqh> zzgqeVar3, zzgqe<zzdqc> zzgqeVar4, zzgqe<zzdrm> zzgqeVar5, zzgqe<zzdru> zzgqeVar6, zzgqe<Executor> zzgqeVar7, zzgqe<Executor> zzgqeVar8, zzgqe<zzdpz> zzgqeVar9) {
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
    public final zzdrb zzb() {
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzdrb(((zzffg) this.zza).zzb(), ((zzdei) this.zzb).zza(), this.zzc.zzb(), ((zzdqu) this.zzd).zza(), this.zze.zzb(), this.zzf.zzb(), this.zzg.zzb(), zzfxbVar, this.zzi.zzb());
    }
}
