package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzczp implements zzgpr<zzdlw<zzaya>> {
    public final zzczd zza;
    public final zzgqe<zzdar> zzb;
    public final zzgqe<Executor> zzc;

    public zzczp(zzczd zzczdVar, zzgqe<zzdar> zzgqeVar, zzgqe<Executor> zzgqeVar2) {
        this.zza = zzczdVar;
        this.zzb = zzgqeVar;
        this.zzc = zzgqeVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzdlw(this.zzb.zzb(), zzfxbVar);
    }
}
