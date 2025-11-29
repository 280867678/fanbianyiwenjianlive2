package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes6.dex */
public final class zzeve implements zzgpr<zzevc> {
    public final zzgqe<zzfxb> zza;
    public final zzgqe<Context> zzb;
    public final zzgqe<zzcjf> zzc;

    public zzeve(zzgqe<zzfxb> zzgqeVar, zzgqe<Context> zzgqeVar2, zzgqe<zzcjf> zzgqeVar3) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzevc(zzfxbVar, ((zzffh) this.zzb).zza(), ((zzcrb) this.zzc).zza());
    }
}
