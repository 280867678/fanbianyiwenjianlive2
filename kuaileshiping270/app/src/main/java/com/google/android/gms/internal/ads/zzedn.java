package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzedn implements zzgpr<zzedm> {
    public final zzgqe<zzcqm> zza;
    public final zzgqe<Context> zzb;
    public final zzgqe<zzcjf> zzc;
    public final zzgqe<zzfef> zzd;
    public final zzgqe<Executor> zze;
    public final zzgqe<String> zzf;
    public final zzgqe<zzdhk> zzg;
    public final zzgqe<zzdho> zzh;

    public zzedn(zzgqe<zzcqm> zzgqeVar, zzgqe<Context> zzgqeVar2, zzgqe<zzcjf> zzgqeVar3, zzgqe<zzfef> zzgqeVar4, zzgqe<Executor> zzgqeVar5, zzgqe<String> zzgqeVar6, zzgqe<zzdhk> zzgqeVar7, zzgqe<zzdho> zzgqeVar8) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
        this.zze = zzgqeVar5;
        this.zzf = zzgqeVar6;
        this.zzg = zzgqeVar7;
        this.zzh = zzgqeVar8;
    }

    /* renamed from: zza */
    public final zzedm zzb() {
        zzcqm zzb = this.zza.zzb();
        Context zza = ((zzffh) this.zzb).zza();
        zzcjf zza2 = ((zzcrb) this.zzc).zza();
        zzfef zza3 = ((zzdei) this.zzd).zza();
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzedm(zzb, zza, zza2, zza3, zzfxbVar, this.zzf.zzb(), ((zzdhl) this.zzg).zzb(), ((zzdhp) this.zzh).zzb());
    }
}
