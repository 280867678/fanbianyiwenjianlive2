package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;

final class zzas extends zzbj {
    private /* synthetic */ ConnectionResult zzfro;
    private /* synthetic */ zzar zzfrp;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzas(zzar zzar, zzbh zzbh, ConnectionResult connectionResult) {
        super(zzbh);
        this.zzfrp = zzar;
        this.zzfro = connectionResult;
    }

    @Override // com.google.android.gms.common.api.internal.zzbj
    public final void zzaib() {
        this.zzfrp.zzfrl.zze((zzao) this.zzfro);
    }
}
