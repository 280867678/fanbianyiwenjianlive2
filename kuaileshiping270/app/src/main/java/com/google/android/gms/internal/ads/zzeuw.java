package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes6.dex */
public final class zzeuw implements zzgpr<zzeuu> {
    public final zzgqe<zzfxb> zza;
    public final zzgqe<ScheduledExecutorService> zzb;
    public final zzgqe<String> zzc;
    public final zzgqe<Context> zzd;
    public final zzgqe<zzfef> zze;
    public final zzgqe<zzcqm> zzf;

    public zzeuw(zzgqe<zzfxb> zzgqeVar, zzgqe<ScheduledExecutorService> zzgqeVar2, zzgqe<String> zzgqeVar3, zzgqe<Context> zzgqeVar4, zzgqe<zzfef> zzgqeVar5, zzgqe<zzcqm> zzgqeVar6) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
        this.zze = zzgqeVar5;
        this.zzf = zzgqeVar6;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzeuu(zzfxbVar, this.zzb.zzb(), this.zzc.zzb(), this.zzd.zzb(), ((zzdei) this.zze).zza(), this.zzf.zzb());
    }
}
