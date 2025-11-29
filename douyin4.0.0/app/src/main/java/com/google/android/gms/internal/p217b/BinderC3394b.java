package com.google.android.gms.internal.p217b;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.b.b */
/* loaded from: classes.dex */
public class BinderC3394b extends Binder implements IInterface {

    /* renamed from: a */
    private static AbstractC3396d f21892a;

    /* JADX INFO: Access modifiers changed from: protected */
    public BinderC3394b(String str) {
        attachInterface(this, str);
    }

    /* renamed from: a */
    protected boolean mo20847a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        return false;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        boolean z;
        if (i > 16777215) {
            z = super.onTransact(i, parcel, parcel2, i2);
        } else {
            parcel.enforceInterface(getInterfaceDescriptor());
            z = false;
        }
        if (z) {
            return true;
        }
        return mo20847a(i, parcel, parcel2, i2);
    }
}
