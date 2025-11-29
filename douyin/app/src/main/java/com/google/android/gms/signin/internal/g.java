package com.google.android.gms.signin.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.internal.base.a;
import com.google.android.gms.internal.base.c;

/* loaded from: classes.dex */
public final class g extends a implements f {
    /* JADX INFO: Access modifiers changed from: package-private */
    public g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    @Override // com.google.android.gms.signin.internal.f
    public final void a(p pVar, int i, boolean z) throws RemoteException {
        Parcel v = v();
        c.a(v, pVar);
        v.writeInt(i);
        c.a(v, z);
        b(9, v);
    }

    @Override // com.google.android.gms.signin.internal.f
    public final void h(int i) throws RemoteException {
        Parcel v = v();
        v.writeInt(i);
        b(7, v);
    }

    @Override // com.google.android.gms.signin.internal.f
    public final void a(zah zahVar, d dVar) throws RemoteException {
        Parcel v = v();
        c.a(v, zahVar);
        c.a(v, dVar);
        b(12, v);
    }
}
