package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* loaded from: classes6.dex */
public final class zzdcj implements zzgpr<zzdci> {
    public final zzgqe<Clock> zza;
    public final zzgqe<zzcie> zzb;

    public zzdcj(zzgqe<Clock> zzgqeVar, zzgqe<zzcie> zzgqeVar2) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdci(this.zza.zzb(), this.zzb.zzb());
    }
}
