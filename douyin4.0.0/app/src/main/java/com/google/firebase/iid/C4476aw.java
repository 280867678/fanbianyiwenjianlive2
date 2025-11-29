package com.google.firebase.iid;

import android.os.IBinder;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.google.firebase.iid.aw */
/* loaded from: classes2.dex */
public final class C4476aw implements AbstractC4477ax {

    /* renamed from: a */
    private final IBinder f25214a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4476aw(IBinder iBinder) {
        this.f25214a = iBinder;
    }

    @Override // com.google.firebase.iid.AbstractC4477ax
    /* renamed from: a */
    public final void mo16575a(Message message) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.iid.IMessengerCompat");
        obtain.writeInt(1);
        message.writeToParcel(obtain, 0);
        try {
            this.f25214a.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f25214a;
    }
}
