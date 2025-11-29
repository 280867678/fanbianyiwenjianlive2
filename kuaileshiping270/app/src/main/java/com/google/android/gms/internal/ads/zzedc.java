package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes6.dex */
public final class zzedc implements zzgpr<zzedb> {
    public final zzgqe<ScheduledExecutorService> zza;
    public final zzgqe<zzfxb> zzb;
    public final zzgqe<zzedt> zzc;
    public final zzgqe<zzefh> zzd;

    public zzedc(zzgqe<ScheduledExecutorService> zzgqeVar, zzgqe<zzfxb> zzgqeVar2, zzgqe<zzedt> zzgqeVar3, zzgqe<zzefh> zzgqeVar4) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
    }

    /* renamed from: zza */
    public final zzedb zzb() {
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzedb(this.zza.zzb(), zzfxbVar, ((zzedu) this.zzc).zzb(), zzgpq.zza(this.zzd));
    }
}
