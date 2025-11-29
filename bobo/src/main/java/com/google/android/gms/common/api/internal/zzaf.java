package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;

/* access modifiers changed from: package-private */
public final class zzaf implements PendingResult.zza {
    private /* synthetic */ BasePendingResult zzfqq;
    private /* synthetic */ zzae zzfqr;

    zzaf(zzae zzae, BasePendingResult basePendingResult) {
        this.zzfqr = zzae;
        this.zzfqq = basePendingResult;
    }

    @Override // com.google.android.gms.common.api.PendingResult.zza
    public final void zzr(Status status) {
        this.zzfqr.zzfqo.remove(this.zzfqq);
    }
}
