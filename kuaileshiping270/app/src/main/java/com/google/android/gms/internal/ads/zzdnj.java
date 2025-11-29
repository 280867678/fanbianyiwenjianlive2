package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes6.dex */
public final class zzdnj implements zzgpr<zzcgq> {
    public final zzdna zza;
    public final zzgqe<Context> zzb;
    public final zzgqe<zzfef> zzc;

    public zzdnj(zzdna zzdnaVar, zzgqe<Context> zzgqeVar, zzgqe<zzfef> zzgqeVar2) {
        this.zza = zzdnaVar;
        this.zzb = zzgqeVar;
        this.zzc = zzgqeVar2;
    }

    /* renamed from: zza */
    public final zzcgq zzb() {
        return new zzcgq(((zzffh) this.zzb).zza(), ((zzdei) this.zzc).zza().zzf);
    }
}
