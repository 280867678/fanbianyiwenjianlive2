package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes6.dex */
public final class zzcyv implements zzgpr<zzdhg> {
    public final zzgqe<ScheduledExecutorService> zza;
    public final zzgqe<Clock> zzb;

    public zzcyv(zzgqe<ScheduledExecutorService> zzgqeVar, zzgqe<Clock> zzgqeVar2) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
    }

    /* renamed from: zza */
    public final zzdhg zzb() {
        return new zzdhg(this.zza.zzb(), this.zzb.zzb());
    }
}
