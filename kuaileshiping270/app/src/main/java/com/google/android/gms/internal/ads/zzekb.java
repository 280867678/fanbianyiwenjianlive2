package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzekb implements zzgpr<zzeka> {
    public final zzgqe<Context> zza;
    public final zzgqe<zzcjf> zzb;
    public final zzgqe<zzdnt> zzc;
    public final zzgqe<Executor> zzd;

    public zzekb(zzgqe<Context> zzgqeVar, zzgqe<zzcjf> zzgqeVar2, zzgqe<zzdnt> zzgqeVar3, zzgqe<Executor> zzgqeVar4) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzeka(this.zza.zzb(), ((zzcrb) this.zzb).zza(), this.zzc.zzb(), zzfxbVar);
    }
}
