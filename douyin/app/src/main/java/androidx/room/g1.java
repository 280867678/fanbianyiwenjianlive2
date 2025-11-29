package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.room.f1;

/* compiled from: IMultiInstanceInvalidationService.java */
/* loaded from: classes.dex */
public interface g1 extends IInterface {

    /* compiled from: IMultiInstanceInvalidationService.java */
    /* loaded from: classes.dex */
    public static class a implements g1 {
        @Override // androidx.room.g1
        public int a(f1 f1Var, String str) throws RemoteException {
            return 0;
        }

        @Override // androidx.room.g1
        public void a(int i, String[] strArr) throws RemoteException {
        }

        @Override // androidx.room.g1
        public void a(f1 f1Var, int i) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    int a(f1 f1Var, String str) throws RemoteException;

    void a(int i, String[] strArr) throws RemoteException;

    void a(f1 f1Var, int i) throws RemoteException;

    /* compiled from: IMultiInstanceInvalidationService.java */
    /* loaded from: classes.dex */
    public static abstract class b extends Binder implements g1 {

        /* renamed from: c  reason: collision with root package name */
        private static final String f1849c = "androidx.room.IMultiInstanceInvalidationService";

        /* renamed from: d  reason: collision with root package name */
        static final int f1850d = 1;
        static final int e = 2;
        static final int f = 3;

        public b() {
            attachInterface(this, f1849c);
        }

        public static g1 a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f1849c);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof g1)) {
                return new a(iBinder);
            }
            return (g1) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(f1849c);
                int a2 = a(f1.b.a(parcel.readStrongBinder()), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(a2);
                return true;
            } else if (i == 2) {
                parcel.enforceInterface(f1849c);
                a(f1.b.a(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
                return true;
            } else if (i == 3) {
                parcel.enforceInterface(f1849c);
                a(parcel.readInt(), parcel.createStringArray());
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString(f1849c);
                return true;
            }
        }

        public static boolean a(g1 g1Var) {
            if (a.f1851d != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            } else if (g1Var == null) {
                return false;
            } else {
                a.f1851d = g1Var;
                return true;
            }
        }

        public static g1 a() {
            return a.f1851d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: IMultiInstanceInvalidationService.java */
        /* loaded from: classes.dex */
        public static class a implements g1 {

            /* renamed from: d  reason: collision with root package name */
            public static g1 f1851d;

            /* renamed from: c  reason: collision with root package name */
            private IBinder f1852c;

            a(IBinder iBinder) {
                this.f1852c = iBinder;
            }

            @Override // androidx.room.g1
            public int a(f1 f1Var, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f1849c);
                    obtain.writeStrongBinder(f1Var != null ? f1Var.asBinder() : null);
                    obtain.writeString(str);
                    if (!this.f1852c.transact(1, obtain, obtain2, 0) && b.a() != null) {
                        return b.a().a(f1Var, str);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String a() {
                return b.f1849c;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1852c;
            }

            @Override // androidx.room.g1
            public void a(f1 f1Var, int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f1849c);
                    obtain.writeStrongBinder(f1Var != null ? f1Var.asBinder() : null);
                    obtain.writeInt(i);
                    if (this.f1852c.transact(2, obtain, obtain2, 0) || b.a() == null) {
                        obtain2.readException();
                    } else {
                        b.a().a(f1Var, i);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // androidx.room.g1
            public void a(int i, String[] strArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f1849c);
                    obtain.writeInt(i);
                    obtain.writeStringArray(strArr);
                    if (!this.f1852c.transact(3, obtain, null, 1) && b.a() != null) {
                        b.a().a(i, strArr);
                    }
                } finally {
                    obtain.recycle();
                }
            }
        }
    }
}
