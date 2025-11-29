package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.VideoController;
import java.util.Set;

/* loaded from: classes6.dex */
public final class zzdmu implements zzgpr<zzdmt> {
    public final zzgqe<Set<zzdlw<VideoController.VideoLifecycleCallbacks>>> zza;

    public zzdmu(zzgqe<Set<zzdlw<VideoController.VideoLifecycleCallbacks>>> zzgqeVar) {
        this.zza = zzgqeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdmt(((zzgqc) this.zza).zzb());
    }
}
