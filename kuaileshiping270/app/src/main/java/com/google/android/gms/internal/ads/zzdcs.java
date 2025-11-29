package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzb;

/* loaded from: classes6.dex */
public final class zzdcs implements zzgpr<zzb> {
    public final zzdcr zza;
    public final zzgqe<Context> zzb;
    public final zzgqe<zzcgf> zzc;

    public zzdcs(zzdcr zzdcrVar, zzgqe<Context> zzgqeVar, zzgqe<zzcgf> zzgqeVar2) {
        this.zza = zzdcrVar;
        this.zzb = zzgqeVar;
        this.zzc = zzgqeVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzb(this.zzb.zzb(), this.zzc.zzb(), null);
    }
}
