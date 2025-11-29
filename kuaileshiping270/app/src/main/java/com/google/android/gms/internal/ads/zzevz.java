package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes6.dex */
public final class zzevz implements zzgpr<zzevy> {
    public final zzgqe<zzfxb> zza;
    public final zzgqe<Context> zzb;

    public zzevz(zzgqe<zzfxb> zzgqeVar, zzgqe<Context> zzgqeVar2) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzevy(zzfxbVar, ((zzffh) this.zzb).zza());
    }
}
