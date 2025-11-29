package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes6.dex */
public final class zzfdf implements zzgpr<zzfde> {
    public final zzgqe<String> zza;
    public final zzgqe<zzfda> zzb;
    public final zzgqe<Context> zzc;
    public final zzgqe<zzfcq> zzd;
    public final zzgqe<zzfea> zze;

    public zzfdf(zzgqe<String> zzgqeVar, zzgqe<zzfda> zzgqeVar2, zzgqe<Context> zzgqeVar3, zzgqe<zzfcq> zzgqeVar4, zzgqe<zzfea> zzgqeVar5) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
        this.zze = zzgqeVar5;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzfde(this.zza.zzb(), this.zzb.zzb(), this.zzc.zzb(), this.zzd.zzb(), this.zze.zzb());
    }
}
