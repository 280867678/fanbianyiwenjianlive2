package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import c.c.a.a.d.b.b;
import c.c.a.a.d.b.c;
import com.google.android.gms.dynamic.d;

/* loaded from: classes.dex */
public abstract class g1 extends b implements f1 {
    public g1() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    public static f1 a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        if (queryLocalInterface instanceof f1) {
            return (f1) queryLocalInterface;
        }
        return new h1(iBinder);
    }

    @Override // c.c.a.a.d.b.b
    protected final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            d zzb = zzb();
            parcel2.writeNoException();
            c.a(parcel2, zzb);
        } else if (i != 2) {
            return false;
        } else {
            int c2 = c();
            parcel2.writeNoException();
            parcel2.writeInt(c2);
        }
        return true;
    }
}
