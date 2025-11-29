package com.google.android.gms.common.api.internal;

/* access modifiers changed from: package-private */
public final class zzdk implements zzdm {
    private /* synthetic */ zzdj zzfvk;

    zzdk(zzdj zzdj) {
        this.zzfvk = zzdj;
    }

    @Override // com.google.android.gms.common.api.internal.zzdm
    public final void zzc(BasePendingResult<?> basePendingResult) {
        this.zzfvk.zzfvi.remove(basePendingResult);
    }
}
