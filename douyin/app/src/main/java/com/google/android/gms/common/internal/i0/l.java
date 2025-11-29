package com.google.android.gms.common.internal.i0;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.base.b;

/* loaded from: classes.dex */
public abstract class l extends b implements k {
    public l() {
        super("com.google.android.gms.common.internal.service.ICommonCallbacks");
    }

    @Override // com.google.android.gms.internal.base.b
    protected boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        i(parcel.readInt());
        parcel2.writeNoException();
        return true;
    }
}
