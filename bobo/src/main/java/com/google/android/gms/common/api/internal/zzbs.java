package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.internal.zzp;

/* access modifiers changed from: package-private */
public final class zzbs implements zzp {
    final /* synthetic */ zzbo zzftr;

    zzbs(zzbo zzbo) {
        this.zzftr = zzbo;
    }

    @Override // com.google.android.gms.common.internal.zzp
    public final void zzajf() {
        this.zzftr.zzfti.mHandler.post(new zzbt(this));
    }
}
