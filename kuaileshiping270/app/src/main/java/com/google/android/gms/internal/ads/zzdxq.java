package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzdxq implements zzgpr<Set<zzdlw<zzfif>>> {
    public final zzgqe<Executor> zza;
    public final zzgqe<zzdyi> zzb;

    public zzdxq(zzgqe<Executor> zzgqeVar, zzgqe<zzdyi> zzgqeVar2) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set set;
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        zzdyi zza = ((zzdyj) this.zzb).zzb();
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzdv)).booleanValue()) {
            set = Collections.singleton(new zzdlw(zza, zzfxbVar));
        } else {
            set = Collections.emptySet();
        }
        zzgpz.zzb(set);
        return set;
    }
}
