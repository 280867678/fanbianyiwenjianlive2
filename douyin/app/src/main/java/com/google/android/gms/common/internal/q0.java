package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.d;
import com.google.android.gms.internal.base.a;
import com.google.android.gms.internal.base.c;

/* loaded from: classes.dex */
public final class q0 extends a implements u {
    /* JADX INFO: Access modifiers changed from: package-private */
    public q0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ISignInButtonCreator");
    }

    @Override // com.google.android.gms.common.internal.u
    public final d a(d dVar, int i, int i2) throws RemoteException {
        Parcel v = v();
        c.a(v, dVar);
        v.writeInt(i);
        v.writeInt(i2);
        Parcel a2 = a(1, v);
        d a3 = d.a.a(a2.readStrongBinder());
        a2.recycle();
        return a3;
    }

    @Override // com.google.android.gms.common.internal.u
    public final d a(d dVar, SignInButtonConfig signInButtonConfig) throws RemoteException {
        Parcel v = v();
        c.a(v, dVar);
        c.a(v, signInButtonConfig);
        Parcel a2 = a(2, v);
        d a3 = d.a.a(a2.readStrongBinder());
        a2.recycle();
        return a3;
    }
}
