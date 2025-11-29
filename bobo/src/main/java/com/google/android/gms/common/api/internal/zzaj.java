package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;

public class zzaj implements Releasable, Result {
    private Status mStatus;
    protected final DataHolder zzfqt;

    protected zzaj(DataHolder dataHolder, Status status) {
        this.mStatus = status;
        this.zzfqt = dataHolder;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.mStatus;
    }

    @Override // com.google.android.gms.common.api.Releasable
    public void release() {
        DataHolder dataHolder = this.zzfqt;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }
}
