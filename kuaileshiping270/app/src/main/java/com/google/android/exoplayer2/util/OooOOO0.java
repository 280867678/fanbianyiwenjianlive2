package com.google.android.exoplayer2.util;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes3.dex */
public interface OooOOO0 extends IInterface {

    /* loaded from: classes3.dex */
    public static abstract class OooO00o extends Binder implements OooOOO0 {
        public static final String DESCRIPTOR = "android.support.v4.app.INotificationSideChannel";
        public static final int TRANSACTION_cancel = 2;
        public static final int TRANSACTION_cancelAll = 3;
        public static final int TRANSACTION_notify = 1;

        /* renamed from: com.google.android.exoplayer2.util.OooOOO0$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static class C3008OooO00o implements OooOOO0 {
            public static OooOOO0 OooO0o0;
            public IBinder OooO0Oo;

            public C3008OooO00o(IBinder iBinder) {
                this.OooO0Oo = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.OooO0Oo;
            }

            @Override // com.google.android.exoplayer2.util.OooOOO0
            public void cancel(String str, int i, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(OooO00o.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeString(str2);
                    if (!this.OooO0Oo.transact(2, obtain, null, 1) && OooO00o.getDefaultImpl() != null) {
                        OooO00o.getDefaultImpl().cancel(str, i, str2);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.exoplayer2.util.OooOOO0
            public void cancelAll(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(OooO00o.DESCRIPTOR);
                    obtain.writeString(str);
                    if (!this.OooO0Oo.transact(3, obtain, null, 1) && OooO00o.getDefaultImpl() != null) {
                        OooO00o.getDefaultImpl().cancelAll(str);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.exoplayer2.util.OooOOO0
            public void notify(String str, int i, String str2, Notification notification) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(OooO00o.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeString(str2);
                    if (notification != null) {
                        obtain.writeInt(1);
                        notification.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.OooO0Oo.transact(1, obtain, null, 1) && OooO00o.getDefaultImpl() != null) {
                        OooO00o.getDefaultImpl().notify(str, i, str2, notification);
                    }
                } finally {
                    obtain.recycle();
                }
            }
        }

        public OooO00o() {
            attachInterface(this, DESCRIPTOR);
        }

        public static OooOOO0 asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof OooOOO0)) {
                return new C3008OooO00o(iBinder);
            }
            return (OooOOO0) queryLocalInterface;
        }

        public static OooOOO0 getDefaultImpl() {
            return C3008OooO00o.OooO0o0;
        }

        public static boolean setDefaultImpl(OooOOO0 oooOOO0) {
            if (C3008OooO00o.OooO0o0 != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            } else if (oooOOO0 == null) {
                return false;
            } else {
                C3008OooO00o.OooO0o0 = oooOOO0;
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                notify(parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt() != 0 ? (Notification) Notification.CREATOR.createFromParcel(parcel) : null);
                return true;
            } else if (i == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                cancel(parcel.readString(), parcel.readInt(), parcel.readString());
                return true;
            } else if (i == 3) {
                parcel.enforceInterface(DESCRIPTOR);
                cancelAll(parcel.readString());
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
        }
    }

    void cancel(String str, int i, String str2) throws RemoteException;

    void cancelAll(String str) throws RemoteException;

    void notify(String str, int i, String str2, Notification notification) throws RemoteException;
}
