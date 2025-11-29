package com.sina.sso;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes5.dex */
public interface RemoteSSO extends IInterface {

    /* loaded from: classes5.dex */
    public static abstract class Stub extends Binder implements RemoteSSO {

        /* renamed from: a */
        static final int f39955a = 1;

        /* renamed from: b */
        static final int f39956b = 2;

        /* renamed from: c */
        static final int f39957c = 3;

        /* renamed from: d */
        private static final String f39958d = "com.sina.sso.RemoteSSO";

        /* loaded from: classes5.dex */
        private static class Proxy implements RemoteSSO {

            /* renamed from: a */
            private IBinder f39959a;

            Proxy(IBinder iBinder) {
                this.f39959a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f39959a;
            }

            @Override // com.sina.sso.RemoteSSO
            public String getActivityName() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.f39958d);
                    this.f39959a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return Stub.f39958d;
            }

            @Override // com.sina.sso.RemoteSSO
            public String getLoginUserName() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.f39958d);
                    this.f39959a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sina.sso.RemoteSSO
            public String getPackageName() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.f39958d);
                    this.f39959a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, f39958d);
        }

        public static RemoteSSO asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f39958d);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof RemoteSSO)) ? new Proxy(iBinder) : (RemoteSSO) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String packageName;
            if (i == 1) {
                parcel.enforceInterface(f39958d);
                packageName = getPackageName();
            } else if (i == 2) {
                parcel.enforceInterface(f39958d);
                packageName = getActivityName();
            } else if (i == 3) {
                parcel.enforceInterface(f39958d);
                packageName = getLoginUserName();
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString(f39958d);
                return true;
            }
            parcel2.writeNoException();
            parcel2.writeString(packageName);
            return true;
        }
    }

    String getActivityName();

    String getLoginUserName();

    String getPackageName();
}
