package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes6.dex */
public final class zzfij implements zzgpr<zzbwh> {
    public final zzfii zza;
    public final zzgqe<Context> zzb;
    public final zzgqe<zzcjf> zzc;

    public zzfij(zzfii zzfiiVar, zzgqe<Context> zzgqeVar, zzgqe<zzcjf> zzgqeVar2) {
        this.zza = zzfiiVar;
        this.zzb = zzgqeVar;
        this.zzc = zzgqeVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzbwh zza = new zzbvy().zza(((zzcqr) this.zzb).zza(), ((zzcrb) this.zzc).zza());
        zzgpz.zzb(zza);
        return zza;
    }
}
