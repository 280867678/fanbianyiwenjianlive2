package com.google.android.gms.common.internal.p212b;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C3032d;

/* renamed from: com.google.android.gms.common.internal.b.g */
/* loaded from: classes.dex */
final class BinderC3192g extends BinderC3187b {

    /* renamed from: a */
    private final C3032d.AbstractC3034b<Status> f21493a;

    public BinderC3192g(C3032d.AbstractC3034b<Status> bVar) {
        this.f21493a = bVar;
    }

    @Override // com.google.android.gms.common.internal.p212b.BinderC3187b, com.google.android.gms.common.internal.p212b.AbstractC3196k
    /* renamed from: a */
    public final void mo21608a(int i) throws RemoteException {
        this.f21493a.mo22176a((C3032d.AbstractC3034b<Status>) new Status(i));
    }
}
