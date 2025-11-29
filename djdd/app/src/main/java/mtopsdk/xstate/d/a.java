package mtopsdk.xstate.d;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: IXState.java */
/* loaded from: classes.dex */
public interface a extends IInterface {

    /* compiled from: IXState.java */
    /* renamed from: mtopsdk.xstate.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC0349a extends Binder implements a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f12989a = "mtopsdk.xstate.aidl.IXState";

        /* renamed from: b  reason: collision with root package name */
        static final int f12990b = 1;

        /* renamed from: c  reason: collision with root package name */
        static final int f12991c = 2;

        /* renamed from: d  reason: collision with root package name */
        static final int f12992d = 3;

        /* renamed from: e  reason: collision with root package name */
        static final int f12993e = 4;

        /* renamed from: f  reason: collision with root package name */
        static final int f12994f = 5;

        /* compiled from: IXState.java */
        /* renamed from: mtopsdk.xstate.d.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static class C0350a implements a {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f12995a;

            C0350a(IBinder iBinder) {
                this.f12995a = iBinder;
            }

            @Override // mtopsdk.xstate.d.a
            public final void E() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC0349a.f12989a);
                    this.f12995a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f12995a;
            }

            @Override // mtopsdk.xstate.d.a
            public final void c(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC0349a.f12989a);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    this.f12995a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // mtopsdk.xstate.d.a
            public final String e(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC0349a.f12989a);
                    obtain.writeString(str);
                    this.f12995a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // mtopsdk.xstate.d.a
            public final String f(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC0349a.f12989a);
                    obtain.writeString(str);
                    this.f12995a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // mtopsdk.xstate.d.a
            public final void init() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC0349a.f12989a);
                    this.f12995a.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public AbstractBinderC0349a() {
            attachInterface(this, f12989a);
        }

        public static a a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f12989a);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof a)) {
                return new C0350a(iBinder);
            }
            return (a) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            if (i2 == 1) {
                parcel.enforceInterface(f12989a);
                String e2 = e(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(e2);
                return true;
            } else if (i2 == 2) {
                parcel.enforceInterface(f12989a);
                String f2 = f(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(f2);
                return true;
            } else if (i2 == 3) {
                parcel.enforceInterface(f12989a);
                c(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            } else if (i2 == 4) {
                parcel.enforceInterface(f12989a);
                init();
                parcel2.writeNoException();
                return true;
            } else if (i2 == 5) {
                parcel.enforceInterface(f12989a);
                E();
                parcel2.writeNoException();
                return true;
            } else if (i2 != 1598968902) {
                return super.onTransact(i2, parcel, parcel2, i3);
            } else {
                parcel2.writeString(f12989a);
                return true;
            }
        }
    }

    void E() throws RemoteException;

    void c(String str, String str2) throws RemoteException;

    String e(String str) throws RemoteException;

    String f(String str) throws RemoteException;

    void init() throws RemoteException;
}
