package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* loaded from: classes6.dex */
public final class zzcxw implements zzgpr<Set<zzdlw<zzaya>>> {
    public final zzcxt zza;
    public final zzgqe<zzdan> zzb;

    public zzcxw(zzcxt zzcxtVar, zzgqe<zzdan> zzgqeVar) {
        this.zza = zzcxtVar;
        this.zzb = zzgqeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set singleton = Collections.singleton(new zzdlw(this.zzb.zzb(), zzcjm.zzf));
        zzgpz.zzb(singleton);
        return singleton;
    }
}
