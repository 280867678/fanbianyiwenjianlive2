package com.google.android.exoplayer2.util;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.didi.drouter.remote.RemoteCommand;
import com.didi.drouter.remote.RemoteResult;

/* renamed from: com.google.android.exoplayer2.util.t6 */
/* loaded from: classes6.dex */
public interface AbstractC1883t6 extends IInterface {

    /* renamed from: com.google.android.exoplayer2.util.t6$OooO00o */
    /* loaded from: classes6.dex */
    public static abstract class OooO00o extends Binder implements AbstractC1883t6 {

        /* renamed from: com.google.android.exoplayer2.util.t6$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static class C3035OooO00o implements AbstractC1883t6 {
            public IBinder OooO0Oo;

            public C3035OooO00o(IBinder iBinder) {
                this.OooO0Oo = iBinder;
            }

            @Override // com.google.android.exoplayer2.util.AbstractC1883t6
            public RemoteResult OooO0oO(RemoteCommand remoteCommand) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.didi.drouter.remote.IClientService");
                    if (remoteCommand != null) {
                        obtain.writeInt(1);
                        remoteCommand.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.OooO0Oo.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0 ? RemoteResult.CREATOR.createFromParcel(obtain2) : null;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.OooO0Oo;
            }
        }

        public OooO00o() {
            attachInterface(this, "com.didi.drouter.remote.IClientService");
        }

        public static AbstractC1883t6 OooOOoo(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.didi.drouter.remote.IClientService");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC1883t6)) {
                return new C3035OooO00o(iBinder);
            }
            return (AbstractC1883t6) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.didi.drouter.remote.IClientService");
                RemoteResult OooO0oO = OooO0oO(parcel.readInt() != 0 ? RemoteCommand.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                if (OooO0oO != null) {
                    parcel2.writeInt(1);
                    OooO0oO.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString("com.didi.drouter.remote.IClientService");
                return true;
            }
        }
    }

    RemoteResult OooO0oO(RemoteCommand remoteCommand) throws RemoteException;
}
