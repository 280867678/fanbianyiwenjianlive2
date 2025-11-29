package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.C2705l;
import com.google.android.gms.common.data.DataHolder;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.e */
/* loaded from: classes.dex */
public abstract class AbstractC2693e<L> implements C2705l.AbstractC2707b<L> {

    /* renamed from: a */
    private final DataHolder f19175a;

    @KeepForSdk
    protected AbstractC2693e(DataHolder dataHolder) {
        this.f19175a = dataHolder;
    }

    @KeepForSdk
    /* renamed from: a */
    protected abstract void m19500a(L l, DataHolder dataHolder);

    @Override // com.google.android.gms.common.api.internal.C2705l.AbstractC2707b
    @KeepForSdk
    /* renamed from: a */
    public final void mo19398a(L l) {
        m19500a(l, this.f19175a);
    }

    @Override // com.google.android.gms.common.api.internal.C2705l.AbstractC2707b
    @KeepForSdk
    /* renamed from: a */
    public void mo19399a() {
        DataHolder dataHolder = this.f19175a;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }
}
