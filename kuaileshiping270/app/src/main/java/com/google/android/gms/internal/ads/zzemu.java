package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzdgb;

/* loaded from: classes6.dex */
public final class zzemu<AdT, AdapterT, ListenerT extends zzdgb> implements zzgpr<zzemt<AdT, AdapterT, ListenerT>> {
    public final zzgqe<zzfie> zza;
    public final zzgqe<zzfxb> zzb;
    public final zzgqe<zzehv<AdapterT, ListenerT>> zzc;
    public final zzgqe<zzeib<AdT, AdapterT, ListenerT>> zzd;

    public zzemu(zzgqe<zzfie> zzgqeVar, zzgqe<zzfxb> zzgqeVar2, zzgqe<zzehv<AdapterT, ListenerT>> zzgqeVar3, zzgqe<zzeib<AdT, AdapterT, ListenerT>> zzgqeVar4) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
    }

    /* renamed from: zza */
    public final zzemt<AdT, AdapterT, ListenerT> zzb() {
        return new zzemt<>(this.zza.zzb(), this.zzb.zzb(), this.zzc.zzb(), this.zzd.zzb());
    }
}
