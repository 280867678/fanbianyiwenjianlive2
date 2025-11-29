package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zzj;

final class zzat extends zzbj {
    private /* synthetic */ zzj zzfrq;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzat(zzar zzar, zzbh zzbh, zzj zzj) {
        super(zzbh);
        this.zzfrq = zzj;
    }

    @Override // com.google.android.gms.common.api.internal.zzbj
    public final void zzaib() {
        this.zzfrq.zzf(new ConnectionResult(16, null));
    }
}
