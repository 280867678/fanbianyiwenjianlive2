package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes6.dex */
public final class zzczo implements zzgpr<zzcgq> {
    public final zzczd zza;
    public final zzgqe<Context> zzb;
    public final zzgqe<zzfef> zzc;

    public zzczo(zzczd zzczdVar, zzgqe<Context> zzgqeVar, zzgqe<zzfef> zzgqeVar2) {
        this.zza = zzczdVar;
        this.zzb = zzgqeVar;
        this.zzc = zzgqeVar2;
    }

    /* renamed from: zza */
    public final zzcgq zzb() {
        return new zzcgq(((zzffh) this.zzb).zza(), ((zzdei) this.zzc).zza().zzf);
    }
}
