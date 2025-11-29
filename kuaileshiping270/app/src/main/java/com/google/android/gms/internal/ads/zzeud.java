package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* loaded from: classes6.dex */
public final class zzeud implements zzgpr<zzeub> {
    public final zzgqe<zzfxb> zza;
    public final zzgqe<Bundle> zzb;

    public zzeud(zzgqe<zzfxb> zzgqeVar, zzgqe<Bundle> zzgqeVar2) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzeub(zzfxbVar, ((zzdef) this.zzb).zza());
    }
}
