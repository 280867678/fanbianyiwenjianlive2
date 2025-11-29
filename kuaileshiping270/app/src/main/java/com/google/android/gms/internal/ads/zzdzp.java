package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzdzp implements zzgpr<Set<zzdlw<zzdfm>>> {
    public final zzdzm zza;
    public final zzgqe<zzdzw> zzb;
    public final zzgqe<Executor> zzc;

    public zzdzp(zzdzm zzdzmVar, zzgqe<zzdzw> zzgqeVar, zzgqe<Executor> zzgqeVar2) {
        this.zza = zzdzmVar;
        this.zzb = zzgqeVar;
        this.zzc = zzgqeVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        Set<zzdlw<zzdfm>> zzc = zzdzm.zzc(this.zzb.zzb(), zzfxbVar);
        zzgpz.zzb(zzc);
        return zzc;
    }
}
