package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes6.dex */
public final class zzchn implements zzgpr<zzchm> {
    public final zzgqe<Context> zza;
    public final zzgqe<zzcgk> zzb;

    public zzchn(zzgqe<Context> zzgqeVar, zzgqe<zzcgk> zzgqeVar2) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzchm(this.zza.zzb(), ((zzcgl) this.zzb).zzb());
    }
}
