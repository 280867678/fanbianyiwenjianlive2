package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.ads.zzevm;

/* loaded from: classes6.dex */
public final class zzerv<S extends zzevm<?>> {
    public final zzfxa<S> zza;
    public final long zzb;
    public final Clock zzc;

    public zzerv(zzfxa<S> zzfxaVar, long j, Clock clock) {
        this.zza = zzfxaVar;
        this.zzc = clock;
        this.zzb = clock.elapsedRealtime() + j;
    }

    public final boolean zza() {
        return this.zzb < this.zzc.elapsedRealtime();
    }
}
