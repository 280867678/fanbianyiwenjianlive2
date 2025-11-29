package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzdck implements zzgpr<zzdlw<zzdmh>> {
    public final zzgqe<zzdmh> zza;
    public final zzgqe<Executor> zzb;

    public zzdck(zzgqe<zzdmh> zzgqeVar, zzgqe<Executor> zzgqeVar2) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzdlw(this.zza.zzb(), zzfxbVar);
    }
}
