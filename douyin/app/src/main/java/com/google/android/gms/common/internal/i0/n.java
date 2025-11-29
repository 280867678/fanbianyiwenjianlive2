package com.google.android.gms.common.internal.i0;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.base.a;
import com.google.android.gms.internal.base.c;

/* loaded from: classes.dex */
public final class n extends a implements m {
    /* JADX INFO: Access modifiers changed from: package-private */
    public n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.ICommonService");
    }

    @Override // com.google.android.gms.common.internal.i0.m
    public final void a(k kVar) throws RemoteException {
        Parcel v = v();
        c.a(v, kVar);
        c(1, v);
    }
}
