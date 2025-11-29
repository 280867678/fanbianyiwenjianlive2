package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes6.dex */
public final class zzfiq implements zzgpr<zzfio> {
    public final zzgqe<zzfiv> zza;
    public final zzgqe<zzfjc> zzb;
    public final zzgqe<ScheduledExecutorService> zzc;

    public zzfiq(zzgqe<zzfiv> zzgqeVar, zzgqe<zzfjc> zzgqeVar2, zzgqe<ScheduledExecutorService> zzgqeVar3) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        Object obj;
        zzgpl zza = zzgpq.zza(this.zza);
        zzgpl zza2 = zzgpq.zza(this.zzb);
        ScheduledExecutorService zzb = this.zzc.zzb();
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzgr)).booleanValue()) {
            obj = new zzfis((zzfio) zza.zzb(), zzb);
        } else {
            obj = (zzfio) zza2.zzb();
        }
        zzgpz.zzb(obj);
        return obj;
    }
}
