package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzejx implements zzgpr<zzejw> {
    public final zzgqe<Context> zza;
    public final zzgqe<zzcjf> zzb;
    public final zzgqe<zzfef> zzc;
    public final zzgqe<Executor> zzd;
    public final zzgqe<zzdnt> zze;
    public final zzgqe<zzdwj> zzf;
    public final zzgqe<zzbrw> zzg;

    public zzejx(zzgqe<Context> zzgqeVar, zzgqe<zzcjf> zzgqeVar2, zzgqe<zzfef> zzgqeVar3, zzgqe<Executor> zzgqeVar4, zzgqe<zzdnt> zzgqeVar5, zzgqe<zzdwj> zzgqeVar6, zzgqe<zzbrw> zzgqeVar7) {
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
        return new zzejw(this.zza.zzb(), ((zzcrb) this.zzb).zza(), ((zzdei) this.zzc).zza(), this.zzd.zzb(), this.zze.zzb(), this.zzf.zzb(), new zzbrw());
    }
}
