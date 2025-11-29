package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzfdb implements zzgpr<zzfda> {
    public final zzgqe<Context> zza;
    public final zzgqe<Executor> zzb;
    public final zzgqe<zzcqm> zzc;
    public final zzgqe<zzfbc<zzdvs, zzdvn>> zzd;
    public final zzgqe<zzfcq> zze;
    public final zzgqe<zzfed> zzf;
    public final zzgqe<zzfea> zzg;

    public zzfdb(zzgqe<Context> zzgqeVar, zzgqe<Executor> zzgqeVar2, zzgqe<zzcqm> zzgqeVar3, zzgqe<zzfbc<zzdvs, zzdvn>> zzgqeVar4, zzgqe<zzfcq> zzgqeVar5, zzgqe<zzfed> zzgqeVar6, zzgqe<zzfea> zzgqeVar7) {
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
        return new zzfda(this.zza.zzb(), this.zzb.zzb(), this.zzc.zzb(), ((zzfbh) this.zzd).zzb(), this.zze.zzb(), new zzfed(), this.zzg.zzb());
    }
}
