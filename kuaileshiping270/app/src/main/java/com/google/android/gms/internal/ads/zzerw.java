package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.ads.zzevm;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes6.dex */
public final class zzerw<S extends zzevm> implements zzevn<S> {
    public final AtomicReference<zzerv<S>> zza = new AtomicReference<>();
    public final Clock zzb;
    public final zzevn<S> zzc;
    public final long zzd;

    public zzerw(zzevn<S> zzevnVar, long j, Clock clock) {
        this.zzb = clock;
        this.zzc = zzevnVar;
        this.zzd = j;
    }

    @Override // com.google.android.gms.internal.ads.zzevn
    public final zzfxa<S> zzb() {
        zzerv<S> zzervVar = this.zza.get();
        if (zzervVar == null || zzervVar.zza()) {
            zzervVar = new zzerv<>(this.zzc.zzb(), this.zzd, this.zzb);
            this.zza.set(zzervVar);
        }
        return zzervVar.zza;
    }
}
