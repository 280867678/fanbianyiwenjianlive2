package com.coloros.ocs.base;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.coloros.ocs.base.AbstractC4009a;

/* renamed from: com.coloros.ocs.base.b */
/* loaded from: classes2.dex */
public interface AbstractC4019b extends IInterface {

    /* renamed from: com.coloros.ocs.base.b$a */
    /* loaded from: classes2.dex */
    public static class C4020a implements AbstractC4019b {
        @Override // com.coloros.ocs.base.AbstractC4019b
        /* renamed from: a */
        public IBinder mo57114a(String str, String str2) throws RemoteException {
            return null;
        }

        @Override // com.coloros.ocs.base.AbstractC4019b
        /* renamed from: a */
        public void mo57113a(String str, String str2, AbstractC4009a aVar) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* renamed from: a */
    IBinder mo57114a(String str, String str2) throws RemoteException;

    /* renamed from: a */
    void mo57113a(String str, String str2, AbstractC4009a aVar) throws RemoteException;

    /* renamed from: com.coloros.ocs.base.b$b */
    /* loaded from: classes2.dex */
    public static abstract class AbstractBinderC4021b extends Binder implements AbstractC4019b {

        /* renamed from: a */
        static final int f11732a = 1;

        /* renamed from: b */
        static final int f11733b = 2;

        /* renamed from: c */
        private static final String f11734c = "com.coloros.ocs.base.IServiceBroker";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public AbstractBinderC4021b() {
            attachInterface(this, f11734c);
        }

        /* renamed from: a */
        public static AbstractC4019b m57117a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f11734c);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC4019b)) {
                return new C4022a(iBinder);
            }
            return (AbstractC4019b) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(f11734c);
                mo57113a(parcel.readString(), parcel.readString(), AbstractC4009a.AbstractBinderC4011b.m57136a(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            } else if (i == 2) {
                parcel.enforceInterface(f11734c);
                IBinder a = mo57114a(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeStrongBinder(a);
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString(f11734c);
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.coloros.ocs.base.b$b$a */
        /* loaded from: classes2.dex */
        public static class C4022a implements AbstractC4019b {

            /* renamed from: a */
            public static AbstractC4019b f11735a;

            /* renamed from: b */
            private IBinder f11736b;

            /* renamed from: a */
            public String m57115a() {
                return AbstractBinderC4021b.f11734c;
            }

            C4022a(IBinder iBinder) {
                this.f11736b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f11736b;
            }

            @Override // com.coloros.ocs.base.AbstractC4019b
            /* renamed from: a */
            public void mo57113a(String str, String str2, AbstractC4009a aVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4021b.f11734c);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeStrongBinder(aVar != null ? aVar.asBinder() : null);
                    if (this.f11736b.transact(1, obtain, obtain2, 0) || AbstractBinderC4021b.m57118a() == null) {
                        obtain2.readException();
                    } else {
                        AbstractBinderC4021b.m57118a().mo57113a(str, str2, aVar);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.ocs.base.AbstractC4019b
            /* renamed from: a */
            public IBinder mo57114a(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4021b.f11734c);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (!this.f11736b.transact(2, obtain, obtain2, 0) && AbstractBinderC4021b.m57118a() != null) {
                        return AbstractBinderC4021b.m57118a().mo57114a(str, str2);
                    }
                    obtain2.readException();
                    return obtain2.readStrongBinder();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        /* renamed from: a */
        public static boolean m57116a(AbstractC4019b bVar) {
            if (C4022a.f11735a != null || bVar == null) {
                return false;
            }
            C4022a.f11735a = bVar;
            return true;
        }

        /* renamed from: a */
        public static AbstractC4019b m57118a() {
            return C4022a.f11735a;
        }
    }
}
