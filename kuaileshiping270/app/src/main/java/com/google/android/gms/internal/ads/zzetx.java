package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzevm;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class zzetx<S extends zzevm> implements zzevn<S> {
    public final zzevn<S> zza;
    public final long zzb;
    public final ScheduledExecutorService zzc;

    public zzetx(zzevn<S> zzevnVar, long j, ScheduledExecutorService scheduledExecutorService) {
        this.zza = zzevnVar;
        this.zzb = j;
        this.zzc = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.zzevn
    public final zzfxa<S> zzb() {
        zzfxa<S> zzb = this.zza.zzb();
        long j = this.zzb;
        if (j > 0) {
            zzb = zzfwq.zzo(zzb, j, TimeUnit.MILLISECONDS, this.zzc);
        }
        return zzfwq.zzg(zzb, Throwable.class, zzetw.zza, zzcjm.zzf);
    }
}
