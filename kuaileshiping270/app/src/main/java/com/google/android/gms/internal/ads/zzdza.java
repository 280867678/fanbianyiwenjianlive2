package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzdza implements zzgpr<zzdyz> {
    public final zzgqe<zzdze> zza;
    public final zzgqe<Executor> zzb;

    public zzdza(zzgqe<zzdze> zzgqeVar, zzgqe<Executor> zzgqeVar2) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzdyz(this.zza.zzb(), zzfxbVar);
    }
}
