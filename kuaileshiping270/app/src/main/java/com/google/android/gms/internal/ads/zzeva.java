package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes6.dex */
public final class zzeva implements zzgpr<zzeuy> {
    public final zzgqe<zzchh> zza;
    public final zzgqe<zzfxb> zzb;
    public final zzgqe<Context> zzc;

    public zzeva(zzgqe<zzchh> zzgqeVar, zzgqe<zzfxb> zzgqeVar2, zzgqe<Context> zzgqeVar3) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzeuy(this.zza.zzb(), zzfxbVar, ((zzffh) this.zzc).zza());
    }
}
