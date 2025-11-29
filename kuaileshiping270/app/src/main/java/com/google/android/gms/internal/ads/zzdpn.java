package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.Clock;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzdpn implements zzgpr<zzcxp> {
    public final zzgqe<zzaxw> zza;
    public final zzgqe<Executor> zzb;
    public final zzgqe<Context> zzc;
    public final zzgqe<Clock> zzd;

    public zzdpn(zzgqe<zzaxw> zzgqeVar, zzgqe<Executor> zzgqeVar2, zzgqe<Context> zzgqeVar3, zzgqe<Clock> zzgqeVar4) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzcxp(this.zzb.zzb(), new zzcxb(this.zzc.zzb(), this.zza.zzb()), this.zzd.zzb());
    }
}
