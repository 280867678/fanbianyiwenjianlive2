package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* loaded from: classes6.dex */
public final class zzdnb implements zzgpr<Set<zzdlw<zzdfh>>> {
    public final zzdna zza;
    public final zzgqe<zzddr> zzb;

    public zzdnb(zzdna zzdnaVar, zzgqe<zzddr> zzgqeVar) {
        this.zza = zzdnaVar;
        this.zzb = zzgqeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set singleton = Collections.singleton(new zzdlw(this.zzb.zzb(), zzcjm.zzf));
        zzgpz.zzb(singleton);
        return singleton;
    }
}
