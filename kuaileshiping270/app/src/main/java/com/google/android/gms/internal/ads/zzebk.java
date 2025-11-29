package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzebk implements zzgpr<zzdlw<zzdeu>> {
    public final zzgqe<zzebh> zza;
    public final zzgqe<Executor> zzb;

    public zzebk(zzgqe<zzebh> zzgqeVar, zzgqe<Executor> zzgqeVar2) {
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
