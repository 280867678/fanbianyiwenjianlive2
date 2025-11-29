package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.C2554a.AbstractC2556b;
import com.google.android.gms.common.api.internal.C2705l;
import com.google.android.gms.tasks.C3827l;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.y */
/* loaded from: classes.dex */
public abstract class AbstractC2723y<A extends C2554a.AbstractC2556b, L> {

    /* renamed from: a */
    private final C2705l.C2706a<L> f19247a;

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public AbstractC2723y(C2705l.C2706a<L> aVar) {
        this.f19247a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    /* renamed from: a */
    public abstract void mo19359a(A a, C3827l<Boolean> lVar) throws RemoteException;

    @KeepForSdk
    /* renamed from: a */
    public C2705l.C2706a<L> m19360a() {
        return this.f19247a;
    }
}
