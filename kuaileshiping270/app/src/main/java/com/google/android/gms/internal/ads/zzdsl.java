package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zzbs;
import com.google.android.gms.common.util.Clock;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzdsl implements zzgpr<zzdsk> {
    public final zzgqe<zzbs> zza;
    public final zzgqe<Clock> zzb;
    public final zzgqe<Executor> zzc;

    public zzdsl(zzgqe<zzbs> zzgqeVar, zzgqe<Clock> zzgqeVar2, zzgqe<Executor> zzgqeVar3) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzdsk(this.zza.zzb(), this.zzb.zzb(), zzfxbVar);
    }
}
