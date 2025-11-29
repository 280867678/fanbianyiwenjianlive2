package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes6.dex */
public final class zzfip implements zzgpr<zzfjg> {
    public final zzgqe<Context> zza;
    public final zzgqe<zzcjf> zzb;
    public final zzgqe<zzefm> zzc;
    public final zzgqe<zzcec> zzd;

    public zzfip(zzgqe<Context> zzgqeVar, zzgqe<zzcjf> zzgqeVar2, zzgqe<zzefm> zzgqeVar3, zzgqe<zzcec> zzgqeVar4) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* synthetic */ Object zzb() {
        return new zzfjg(((zzcqr) this.zza).zza(), ((zzcrb) this.zzb).zza(), new zzefm(), new zzcec(), null);
    }
}
