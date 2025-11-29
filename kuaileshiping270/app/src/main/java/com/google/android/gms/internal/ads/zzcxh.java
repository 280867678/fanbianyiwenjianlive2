package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzcxh implements zzgpr<zzcxa> {
    public final zzgqe<zzaxw> zza;
    public final zzgqe<zzbwq> zzb;
    public final zzgqe<Executor> zzc;

    public zzcxh(zzgqe<zzaxw> zzgqeVar, zzgqe<zzbwq> zzgqeVar2, zzgqe<Executor> zzgqeVar3) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfxb zza = zzfgr.zza();
        zzgpz.zzb(zza);
        return new zzcxa(this.zza.zzb().zzc(), this.zzb.zzb(), zza);
    }
}
