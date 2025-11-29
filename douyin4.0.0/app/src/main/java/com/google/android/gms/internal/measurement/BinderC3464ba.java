package com.google.android.gms.internal.measurement;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ba */
/* loaded from: classes.dex */
public class BinderC3464ba extends Binder implements IInterface {

    /* renamed from: a */
    private static AbstractC3519da f22005a;

    /* JADX INFO: Access modifiers changed from: protected */
    public BinderC3464ba(String str) {
        attachInterface(this, str);
    }

    /* renamed from: a */
    protected boolean mo19066a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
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
        return mo19066a(i, parcel, parcel2, i2);
    }
}
