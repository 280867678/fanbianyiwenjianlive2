package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzdnk implements zzgpr<zzdlw<zzder>> {
    public final zzdna zza;
    public final zzgqe<zzdog> zzb;
    public final zzgqe<Executor> zzc;

    public zzdnk(zzdna zzdnaVar, zzgqe<zzdog> zzgqeVar, zzgqe<Executor> zzgqeVar2) {
        this.zza = zzdnaVar;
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
