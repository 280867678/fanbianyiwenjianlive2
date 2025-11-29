package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.Clock;

/* loaded from: classes6.dex */
public final class zzfjq implements zzgpr<zzfjp> {
    public final zzgqe<zzelg> zza;
    public final zzgqe<zzcjf> zzb;
    public final zzgqe<String> zzc;
    public final zzgqe<String> zzd;
    public final zzgqe<Context> zze;
    public final zzgqe<zzfea> zzf;
    public final zzgqe<Clock> zzg;
    public final zzgqe<zzalt> zzh;

    public zzfjq(zzgqe<zzelg> zzgqeVar, zzgqe<zzcjf> zzgqeVar2, zzgqe<String> zzgqeVar3, zzgqe<String> zzgqeVar4, zzgqe<Context> zzgqeVar5, zzgqe<zzfea> zzgqeVar6, zzgqe<Clock> zzgqeVar7, zzgqe<zzalt> zzgqeVar8) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
        this.zze = zzgqeVar5;
        this.zzf = zzgqeVar6;
        this.zzg = zzgqeVar7;
        this.zzh = zzgqeVar8;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzfjp(this.zza.zzb(), ((zzcrb) this.zzb).zza(), ((zzdeg) this.zzc).zzb(), this.zzd.zzb(), this.zze.zzb(), ((zzdeh) this.zzf).zza(), this.zzg.zzb(), this.zzh.zzb());
    }
}
