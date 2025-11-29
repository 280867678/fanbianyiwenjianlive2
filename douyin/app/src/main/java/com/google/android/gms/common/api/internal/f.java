package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.data.DataHolder;

@KeepForSdk
/* loaded from: classes.dex */
public class f implements m, p {
    @KeepForSdk
    protected final Status o0;
    @KeepForSdk
    protected final DataHolder p0;

    @KeepForSdk
    protected f(DataHolder dataHolder) {
        this(dataHolder, new Status(dataHolder.X()));
    }

    @Override // com.google.android.gms.common.api.p
    @KeepForSdk
    public Status U() {
        return this.o0;
    }

    @Override // com.google.android.gms.common.api.m
    @KeepForSdk
    public void release() {
        DataHolder dataHolder = this.p0;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }

    @KeepForSdk
    protected f(DataHolder dataHolder, Status status) {
        this.o0 = status;
        this.p0 = dataHolder;
    }
}
