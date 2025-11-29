package com.google.android.exoplayer2.util;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.didi.drouter.remote.RemoteCommand;
import com.didi.drouter.remote.RemoteResult;

/* renamed from: com.google.android.exoplayer2.util.u6 */
/* loaded from: classes6.dex */
public interface AbstractC1918u6 extends IInterface {

    /* renamed from: com.google.android.exoplayer2.util.u6$OooO00o */
    /* loaded from: classes6.dex */
    public static abstract class OooO00o extends Binder implements AbstractC1918u6 {

        /* renamed from: com.google.android.exoplayer2.util.u6$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static class C3036OooO00o implements AbstractC1918u6 {
            public IBinder OooO0Oo;

            public C3036OooO00o(IBinder iBinder) {
                this.OooO0Oo = iBinder;
            }

            @Override // com.google.android.exoplayer2.util.AbstractC1918u6
            public String OooOO0o() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.didi.drouter.remote.IHostService");
                    this.OooO0Oo.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC1918u6
            public RemoteResult OooOOO(RemoteCommand remoteCommand) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.didi.drouter.remote.IHostService");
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
            attachInterface(this, "com.didi.drouter.remote.IHostService");
        }

        public static AbstractC1918u6 OooOOoo(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.didi.drouter.remote.IHostService");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC1918u6)) {
                return new C3036OooO00o(iBinder);
            }
            return (AbstractC1918u6) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.didi.drouter.remote.IHostService");
                RemoteResult OooOOO = OooOOO(parcel.readInt() != 0 ? RemoteCommand.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                if (OooOOO != null) {
                    parcel2.writeInt(1);
                    OooOOO.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            } else if (i == 2) {
                parcel.enforceInterface("com.didi.drouter.remote.IHostService");
                String OooOO0o = OooOO0o();
                parcel2.writeNoException();
                parcel2.writeString(OooOO0o);
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString("com.didi.drouter.remote.IHostService");
                return true;
            }
        }
    }

    String OooOO0o() throws RemoteException;

    RemoteResult OooOOO(RemoteCommand remoteCommand) throws RemoteException;
}
