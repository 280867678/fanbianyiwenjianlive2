package com.google.firebase.iid;

import android.os.IBinder;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.google.firebase.iid.aw */
/* loaded from: classes.dex */
public final class C4113aw implements AbstractC4114ax {

    /* renamed from: a */
    private final IBinder f23188a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4113aw(IBinder iBinder) {
        this.f23188a = iBinder;
    }

    @Override // com.google.firebase.iid.AbstractC4114ax
    /* renamed from: a */
    public final void mo13990a(Message message) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.iid.IMessengerCompat");
        obtain.writeInt(1);
        message.writeToParcel(obtain, 0);
        try {
            this.f23188a.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f23188a;
    }
}
