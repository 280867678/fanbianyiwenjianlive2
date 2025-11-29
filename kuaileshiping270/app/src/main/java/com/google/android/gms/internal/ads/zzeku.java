package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes6.dex */
public final class zzeku implements zzgpr<zzekt> {
    public final zzgqe<Context> zza;
    public final zzgqe<zzdop> zzb;
    public final zzgqe<zzcjf> zzc;

    public zzeku(zzgqe<Context> zzgqeVar, zzgqe<zzdop> zzgqeVar2, zzgqe<zzcjf> zzgqeVar3) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzekt(this.zza.zzb(), this.zzb.zzb(), ((zzcrb) this.zzc).zza());
    }
}
