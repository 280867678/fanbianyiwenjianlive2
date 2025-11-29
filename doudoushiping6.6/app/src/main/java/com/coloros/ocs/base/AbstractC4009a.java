package com.coloros.ocs.base;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.coloros.ocs.base.common.CapabilityInfo;

/* renamed from: com.coloros.ocs.base.a */
/* loaded from: classes2.dex */
public interface AbstractC4009a extends IInterface {

    /* renamed from: com.coloros.ocs.base.a$a */
    /* loaded from: classes2.dex */
    public static class C4010a implements AbstractC4009a {
        @Override // com.coloros.ocs.base.AbstractC4009a
        /* renamed from: a */
        public void mo56982a(int i) throws RemoteException {
        }

        @Override // com.coloros.ocs.base.AbstractC4009a
        /* renamed from: a */
        public void mo56981a(CapabilityInfo capabilityInfo) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* renamed from: a */
    void mo56982a(int i) throws RemoteException;

    /* renamed from: a */
    void mo56981a(CapabilityInfo capabilityInfo) throws RemoteException;

    /* renamed from: com.coloros.ocs.base.a$b */
    /* loaded from: classes2.dex */
    public static abstract class AbstractBinderC4011b extends Binder implements AbstractC4009a {

        /* renamed from: a */
        static final int f11721a = 1;

        /* renamed from: b */
        static final int f11722b = 2;

        /* renamed from: c */
        private static final String f11723c = "com.coloros.ocs.base.IAuthenticationListener";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public AbstractBinderC4011b() {
            attachInterface(this, f11723c);
        }

        /* renamed from: a */
        public static AbstractC4009a m57136a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f11723c);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC4009a)) {
                return new C4012a(iBinder);
            }
            return (AbstractC4009a) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(f11723c);
                mo56981a(parcel.readInt() != 0 ? CapabilityInfo.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            } else if (i == 2) {
                parcel.enforceInterface(f11723c);
                mo56982a(parcel.readInt());
                parcel2.writeNoException();
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString(f11723c);
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.coloros.ocs.base.a$b$a */
        /* loaded from: classes2.dex */
        public static class C4012a implements AbstractC4009a {

            /* renamed from: a */
            public static AbstractC4009a f11724a;

            /* renamed from: b */
            private IBinder f11725b;

            /* renamed from: a */
            public String m57129a() {
                return AbstractBinderC4011b.f11723c;
            }

            C4012a(IBinder iBinder) {
                this.f11725b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f11725b;
            }

            @Override // com.coloros.ocs.base.AbstractC4009a
            /* renamed from: a */
            public void mo56981a(CapabilityInfo capabilityInfo) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4011b.f11723c);
                    if (capabilityInfo != null) {
                        obtain.writeInt(1);
                        capabilityInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.f11725b.transact(1, obtain, obtain2, 0) || AbstractBinderC4011b.m57138a() == null) {
                        obtain2.readException();
                    } else {
                        AbstractBinderC4011b.m57138a().mo56981a(capabilityInfo);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.ocs.base.AbstractC4009a
            /* renamed from: a */
            public void mo56982a(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4011b.f11723c);
                    obtain.writeInt(i);
                    if (this.f11725b.transact(2, obtain, obtain2, 0) || AbstractBinderC4011b.m57138a() == null) {
                        obtain2.readException();
                    } else {
                        AbstractBinderC4011b.m57138a().mo56982a(i);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        /* renamed from: a */
        public static boolean m57135a(AbstractC4009a aVar) {
            if (C4012a.f11724a != null || aVar == null) {
                return false;
            }
            C4012a.f11724a = aVar;
            return true;
        }

        /* renamed from: a */
        public static AbstractC4009a m57138a() {
            return C4012a.f11724a;
        }
    }
}
