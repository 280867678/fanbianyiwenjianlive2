package com.google.android.gms.common.api;

import com.google.android.gms.common.api.PendingResult;

final class zza implements PendingResult.zza {
    private /* synthetic */ Batch zzfmb;

    zza(Batch batch) {
        this.zzfmb = batch;
    }

    @Override // com.google.android.gms.common.api.PendingResult.zza
    public final void zzr(Status status) {
        synchronized (Batch.zza(this.zzfmb)) {
            if (!this.zzfmb.isCanceled()) {
                if (status.isCanceled()) {
                    Batch.zza(this.zzfmb, true);
                } else if (!status.isSuccess()) {
                    Batch.zzb(this.zzfmb, true);
                }
                Batch.zzb(this.zzfmb);
                if (Batch.zzc(this.zzfmb) == 0) {
                    if (Batch.zzd(this.zzfmb)) {
                        Batch.zze(this.zzfmb);
                    } else {
                        this.zzfmb.setResult(new BatchResult(Batch.zzf(this.zzfmb) ? new Status(13) : Status.zzfni, Batch.zzg(this.zzfmb)));
                    }
                }
            }
        }
    }
}
