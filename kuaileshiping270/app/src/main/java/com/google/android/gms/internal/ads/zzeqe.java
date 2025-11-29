package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzeqe implements zzevn {
    public final zzfxa<String> zza;
    public final Executor zzb;

    public zzeqe(zzfxa<String> zzfxaVar, Executor executor) {
        this.zza = zzfxaVar;
        this.zzb = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzevn
    public final zzfxa zzb() {
        return zzfwq.zzn(this.zza, zzeqd.zza, this.zzb);
    }
}
