package com.google.android.exoplayer2.util;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes7.dex */
public interface o00Oo0 extends IInterface {

    /* loaded from: classes7.dex */
    public static abstract class OooO00o extends Binder implements o00Oo0 {

        /* renamed from: com.google.android.exoplayer2.util.o00Oo0$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static class C3028OooO00o implements o00Oo0 {
            public static o00Oo0 OooO0o0;
            public IBinder OooO0Oo;

            public C3028OooO00o(IBinder iBinder) {
                this.OooO0Oo = iBinder;
            }

            @Override // com.google.android.exoplayer2.util.o00Oo0
            public void OooOOo0(int i, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("android.support.v4.os.IResultReceiver");
                    obtain.writeInt(i);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.OooO0Oo.transact(1, obtain, null, 1) && OooO00o.OooOo00() != null) {
                        OooO00o.OooOo00().OooOOo0(i, bundle);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.OooO0Oo;
            }
        }

        public OooO00o() {
            attachInterface(this, "android.support.v4.os.IResultReceiver");
        }

        public static o00Oo0 OooOOoo(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.v4.os.IResultReceiver");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof o00Oo0)) {
                return new C3028OooO00o(iBinder);
            }
            return (o00Oo0) queryLocalInterface;
        }

        public static o00Oo0 OooOo00() {
            return C3028OooO00o.OooO0o0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("android.support.v4.os.IResultReceiver");
                OooOOo0(parcel.readInt(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString("android.support.v4.os.IResultReceiver");
                return true;
            }
        }
    }

    void OooOOo0(int i, Bundle bundle) throws RemoteException;
}
