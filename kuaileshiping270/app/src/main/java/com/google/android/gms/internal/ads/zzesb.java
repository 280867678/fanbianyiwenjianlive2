package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* loaded from: classes6.dex */
public final class zzesb implements zzgpr<zzerw<zzerq>> {
    public final zzgqe<zzerp> zza;
    public final zzgqe<Clock> zzb;

    public zzesb(zzgqe<zzerp> zzgqeVar, zzgqe<Clock> zzgqeVar2) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzerw(((zzerr) this.zza).zzb(), 10000L, this.zzb.zzb());
    }
}
