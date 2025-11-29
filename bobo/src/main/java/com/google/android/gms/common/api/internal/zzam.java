package com.google.android.gms.common.api.internal;

final class zzam extends zzbj {
    private /* synthetic */ zzal zzfqx;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzam(zzal zzal, zzbh zzbh) {
        super(zzbh);
        this.zzfqx = zzal;
    }

    @Override // com.google.android.gms.common.api.internal.zzbj
    public final void zzaib() {
        this.zzfqx.onConnectionSuspended(1);
    }
}
