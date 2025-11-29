package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.data.DataHolder;

public abstract class zzai<L> implements zzcl<L> {
    private final DataHolder zzfqt;

    protected zzai(DataHolder dataHolder) {
        this.zzfqt = dataHolder;
    }

    /* access modifiers changed from: protected */
    public abstract void zza(L l, DataHolder dataHolder);

    @Override // com.google.android.gms.common.api.internal.zzcl
    public final void zzahz() {
        DataHolder dataHolder = this.zzfqt;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcl
    public final void zzu(L l) {
        zza(l, this.zzfqt);
    }
}
