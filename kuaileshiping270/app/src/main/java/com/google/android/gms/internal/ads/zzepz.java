package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* loaded from: classes6.dex */
public final class zzepz implements zzevn<zzeqa> {
    public final Clock zza;
    public final zzfef zzb;

    public zzepz(Clock clock, zzfef zzfefVar) {
        this.zza = clock;
        this.zzb = zzfefVar;
    }

    @Override // com.google.android.gms.internal.ads.zzevn
    public final zzfxa<zzeqa> zzb() {
        return zzfwq.zzi(new zzeqa(this.zzb, this.zza.currentTimeMillis()));
    }
}
