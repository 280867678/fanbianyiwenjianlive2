package com.google.android.gms.common.internal.p192b;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2669d;

/* renamed from: com.google.android.gms.common.internal.b.g */
/* loaded from: classes.dex */
final class BinderC2829g extends BinderC2824b {

    /* renamed from: a */
    private final C2669d.AbstractC2671b<Status> f19467a;

    public BinderC2829g(C2669d.AbstractC2671b<Status> bVar) {
        this.f19467a = bVar;
    }

    @Override // com.google.android.gms.common.internal.p192b.BinderC2824b, com.google.android.gms.common.internal.p192b.AbstractC2833k
    /* renamed from: a */
    public final void mo19023a(int i) throws RemoteException {
        this.f19467a.mo19591a((C2669d.AbstractC2671b<Status>) new Status(i));
    }
}
