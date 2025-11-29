package com.google.android.gms.internal.ads;

import androidx.collection.ArrayMap;

/* loaded from: classes6.dex */
public final class zzdrx implements zzdfl {
    public final zzdqc zza;
    public final zzdqh zzb;

    public zzdrx(zzdqc zzdqcVar, zzdqh zzdqhVar) {
        this.zza = zzdqcVar;
        this.zzb = zzdqhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdfl
    public final void zzl() {
        if (this.zza.zzu() != null) {
            zzcop zzq = this.zza.zzq();
            zzcop zzr = this.zza.zzr();
            if (zzq == null) {
                zzq = zzr != null ? zzr : null;
            }
            if (this.zzb.zzc() && zzq != null) {
                zzq.zzd("onSdkImpression", new ArrayMap());
            }
        }
    }
}
