package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zzg;
import com.google.android.gms.common.util.Clock;

/* loaded from: classes6.dex */
public final class zzcgj implements zzgpr<zzcgi> {
    public final zzgqe<Clock> zza;
    public final zzgqe<zzg> zzb;
    public final zzgqe<zzchh> zzc;

    public zzcgj(zzgqe<Clock> zzgqeVar, zzgqe<zzg> zzgqeVar2, zzgqe<zzchh> zzgqeVar3) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzcgi(this.zza.zzb(), this.zzb.zzb(), this.zzc.zzb());
    }
}
