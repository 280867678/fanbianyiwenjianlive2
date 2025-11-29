package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes6.dex */
public final class zzejo implements zzgpr<zzejn> {
    public final zzgqe<zzczt> zza;
    public final zzgqe<zzeiu> zzb;
    public final zzgqe<zzdet> zzc;
    public final zzgqe<ScheduledExecutorService> zzd;
    public final zzgqe<zzfxb> zze;

    public zzejo(zzgqe<zzczt> zzgqeVar, zzgqe<zzeiu> zzgqeVar2, zzgqe<zzdet> zzgqeVar3, zzgqe<ScheduledExecutorService> zzgqeVar4, zzgqe<zzfxb> zzgqeVar5) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
        this.zze = zzgqeVar5;
    }

    /* renamed from: zza */
    public final zzejn zzb() {
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzejn(this.zza.zzb(), ((zzeiv) this.zzb).zzb(), this.zzc.zzb(), this.zzd.zzb(), zzfxbVar);
    }
}
