package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.zzg;

/* loaded from: classes6.dex */
public final class zzcgh implements zzgpr<zzcgg> {
    public final zzgqe<Context> zza;
    public final zzgqe<zzg> zzb;
    public final zzgqe<zzchh> zzc;

    public zzcgh(zzgqe<Context> zzgqeVar, zzgqe<zzg> zzgqeVar2, zzgqe<zzchh> zzgqeVar3) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzcgg(this.zza.zzb(), this.zzb.zzb(), this.zzc.zzb());
    }
}
