package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.l;
import com.google.android.gms.common.data.DataHolder;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class e<L> implements l.b<L> {

    /* renamed from: a  reason: collision with root package name */
    private final DataHolder f5802a;

    @KeepForSdk
    protected e(DataHolder dataHolder) {
        this.f5802a = dataHolder;
    }

    @Override // com.google.android.gms.common.api.internal.l.b
    @KeepForSdk
    public final void a(L l) {
        a(l, this.f5802a);
    }

    @KeepForSdk
    protected abstract void a(L l, DataHolder dataHolder);

    @Override // com.google.android.gms.common.api.internal.l.b
    @KeepForSdk
    public void a() {
        DataHolder dataHolder = this.f5802a;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }
}
