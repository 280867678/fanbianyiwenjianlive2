package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.C3068l;
import com.google.android.gms.common.data.DataHolder;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.e */
/* loaded from: classes.dex */
public abstract class AbstractC3056e<L> implements C3068l.AbstractC3070b<L> {

    /* renamed from: a */
    private final DataHolder f21201a;

    @KeepForSdk
    protected AbstractC3056e(DataHolder dataHolder) {
        this.f21201a = dataHolder;
    }

    @KeepForSdk
    /* renamed from: a */
    protected abstract void m22085a(L l, DataHolder dataHolder);

    @Override // com.google.android.gms.common.api.internal.C3068l.AbstractC3070b
    @KeepForSdk
    /* renamed from: a */
    public final void mo21983a(L l) {
        m22085a(l, this.f21201a);
    }

    @Override // com.google.android.gms.common.api.internal.C3068l.AbstractC3070b
    @KeepForSdk
    /* renamed from: a */
    public void mo21984a() {
        DataHolder dataHolder = this.f21201a;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }
}
