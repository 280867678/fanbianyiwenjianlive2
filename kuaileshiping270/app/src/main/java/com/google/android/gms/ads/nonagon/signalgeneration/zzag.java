package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzcjm;
import com.google.android.gms.internal.ads.zzedb;
import com.google.android.gms.internal.ads.zzedc;
import com.google.android.gms.internal.ads.zzfxb;
import com.google.android.gms.internal.ads.zzgpr;
import com.google.android.gms.internal.ads.zzgpz;
import com.google.android.gms.internal.ads.zzgqe;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzag implements zzgpr<zzaf> {
    public final zzgqe<Executor> zza;
    public final zzgqe<zzedb> zzb;

    public zzag(zzgqe<Executor> zzgqeVar, zzgqe<zzedb> zzgqeVar2) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
    }

    /* renamed from: zza */
    public final zzaf zzb() {
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzaf(zzfxbVar, ((zzedc) this.zzb).zzb());
    }
}
