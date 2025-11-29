package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzegc implements zzgpr<zzdlw<zzfif>> {
    public final zzgqe<zzego> zza;
    public final zzgqe<Executor> zzb;

    public zzegc(zzgqe<zzego> zzgqeVar, zzgqe<Executor> zzgqeVar2) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzego zza = ((zzegp) this.zza).zzb();
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzdlw(zza, zzfxbVar);
    }
}
