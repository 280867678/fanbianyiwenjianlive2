package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzfim implements zzgpr<zzfil> {
    public final zzgqe<Executor> zza;
    public final zzgqe<zzcje> zzb;

    public zzfim(zzgqe<Executor> zzgqeVar, zzgqe<zzcje> zzgqeVar2) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzfil(zzfxbVar, this.zzb.zzb());
    }
}
