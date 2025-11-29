package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes6.dex */
public final class zzddv implements zzgpr<zzddu> {
    public final zzgqe<Context> zza;
    public final zzgqe<zzfdn> zzb;
    public final zzgqe<zzcbx> zzc;

    public zzddv(zzgqe<Context> zzgqeVar, zzgqe<zzfdn> zzgqeVar2, zzgqe<zzcbx> zzgqeVar3) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* synthetic */ Object zzb() {
        return new zzddu(this.zza.zzb(), ((zzdbl) this.zzb).zza(), new zzcbx(), null);
    }
}
