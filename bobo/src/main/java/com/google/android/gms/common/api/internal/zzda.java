package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;

public final class zzda extends BasePendingResult<Status> {
    @Deprecated
    public zzda(Looper looper) {
        super(looper);
    }

    public zzda(GoogleApiClient googleApiClient) {
        super(googleApiClient);
    }

    /* Return type fixed from 'com.google.android.gms.common.api.Result' to match base method */
    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ Status zzb(Status status) {
        return status;
    }
}
