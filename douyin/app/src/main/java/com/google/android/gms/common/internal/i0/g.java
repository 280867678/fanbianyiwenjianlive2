package com.google.android.gms.common.internal.i0;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.d;

/* loaded from: classes.dex */
final class g extends b {

    /* renamed from: d  reason: collision with root package name */
    private final d.b<Status> f6017d;

    public g(d.b<Status> bVar) {
        this.f6017d = bVar;
    }

    @Override // com.google.android.gms.common.internal.i0.b, com.google.android.gms.common.internal.i0.k
    public final void i(int i) throws RemoteException {
        this.f6017d.a((d.b<Status>) new Status(i));
    }
}
