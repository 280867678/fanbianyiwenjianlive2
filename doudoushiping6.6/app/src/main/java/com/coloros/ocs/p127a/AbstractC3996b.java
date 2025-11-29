package com.coloros.ocs.p127a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.coloros.ocs.a.b */
/* loaded from: classes2.dex */
public interface AbstractC3996b extends IInterface {

    /* renamed from: com.coloros.ocs.a.b$a */
    /* loaded from: classes2.dex */
    public static class C3997a implements AbstractC3996b {
        @Override // com.coloros.ocs.p127a.AbstractC3996b
        /* renamed from: a */
        public int mo57154a(IBinder iBinder, String str) throws RemoteException {
            return 0;
        }

        @Override // com.coloros.ocs.p127a.AbstractC3996b
        /* renamed from: a */
        public int mo57153a(String str) throws RemoteException {
            return 0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* renamed from: a */
    int mo57154a(IBinder iBinder, String str) throws RemoteException;

    /* renamed from: a */
    int mo57153a(String str) throws RemoteException;

    /* renamed from: com.coloros.ocs.a.b$b */
    /* loaded from: classes2.dex */
    public static abstract class AbstractBinderC3998b extends Binder implements AbstractC3996b {

        /* renamed from: a */
        static final int f11699a = 1;

        /* renamed from: b */
        static final int f11700b = 2;

        /* renamed from: c */
        private static final String f11701c = "com.coloros.ocs.mediaunit.IKaraokeService";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public AbstractBinderC3998b() {
            attachInterface(this, f11701c);
        }

        /* renamed from: a */
        public static AbstractC3996b m57157a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f11701c);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC3996b)) {
                return new C3999a(iBinder);
            }
            return (AbstractC3996b) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(f11701c);
                int a = mo57154a(parcel.readStrongBinder(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(a);
                return true;
            } else if (i == 2) {
                parcel.enforceInterface(f11701c);
                int a2 = mo57153a(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(a2);
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString(f11701c);
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.coloros.ocs.a.b$b$a */
        /* loaded from: classes2.dex */
        public static class C3999a implements AbstractC3996b {

            /* renamed from: a */
            public static AbstractC3996b f11702a;

            /* renamed from: b */
            private IBinder f11703b;

            /* renamed from: a */
            public String m57155a() {
                return AbstractBinderC3998b.f11701c;
            }

            C3999a(IBinder iBinder) {
                this.f11703b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f11703b;
            }

            @Override // com.coloros.ocs.p127a.AbstractC3996b
            /* renamed from: a */
            public int mo57154a(IBinder iBinder, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC3998b.f11701c);
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeString(str);
                    if (!this.f11703b.transact(1, obtain, obtain2, 0) && AbstractBinderC3998b.m57158a() != null) {
                        return AbstractBinderC3998b.m57158a().mo57154a(iBinder, str);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.ocs.p127a.AbstractC3996b
            /* renamed from: a */
            public int mo57153a(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC3998b.f11701c);
                    obtain.writeString(str);
                    if (!this.f11703b.transact(2, obtain, obtain2, 0) && AbstractBinderC3998b.m57158a() != null) {
                        return AbstractBinderC3998b.m57158a().mo57153a(str);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        /* renamed from: a */
        public static boolean m57156a(AbstractC3996b bVar) {
            if (C3999a.f11702a != null || bVar == null) {
                return false;
            }
            C3999a.f11702a = bVar;
            return true;
        }

        /* renamed from: a */
        public static AbstractC3996b m57158a() {
            return C3999a.f11702a;
        }
    }
}
