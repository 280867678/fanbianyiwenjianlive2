package com.google.firebase.iid;

import android.os.IBinder;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class x0 implements y0 {

    /* renamed from: c  reason: collision with root package name */
    private final IBinder f7156c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x0(IBinder iBinder) {
        this.f7156c = iBinder;
    }

    @Override // com.google.firebase.iid.y0
    public final void a(Message message) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.iid.IMessengerCompat");
        obtain.writeInt(1);
        message.writeToParcel(obtain, 0);
        try {
            this.f7156c.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f7156c;
    }
}
