package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: IMultiInstanceInvalidationCallback.java */
/* loaded from: classes.dex */
public interface f1 extends IInterface {

    /* compiled from: IMultiInstanceInvalidationCallback.java */
    /* loaded from: classes.dex */
    public static class a implements f1 {
        @Override // androidx.room.f1
        public void a(String[] strArr) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    void a(String[] strArr) throws RemoteException;

    /* compiled from: IMultiInstanceInvalidationCallback.java */
    /* loaded from: classes.dex */
    public static abstract class b extends Binder implements f1 {

        /* renamed from: c  reason: collision with root package name */
        private static final String f1843c = "androidx.room.IMultiInstanceInvalidationCallback";

        /* renamed from: d  reason: collision with root package name */
        static final int f1844d = 1;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: IMultiInstanceInvalidationCallback.java */
        /* loaded from: classes.dex */
        public static class a implements f1 {

            /* renamed from: d  reason: collision with root package name */
            public static f1 f1845d;

            /* renamed from: c  reason: collision with root package name */
            private IBinder f1846c;

            a(IBinder iBinder) {
                this.f1846c = iBinder;
            }

            public String a() {
                return b.f1843c;
            }

            @Override // androidx.room.f1
            public void a(String[] strArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f1843c);
                    obtain.writeStringArray(strArr);
                    if (!this.f1846c.transact(1, obtain, null, 1) && b.a() != null) {
                        b.a().a(strArr);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1846c;
            }
        }

        public b() {
            attachInterface(this, f1843c);
        }

        public static f1 a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f1843c);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof f1)) {
                return new a(iBinder);
            }
            return (f1) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(f1843c);
                a(parcel.createStringArray());
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString(f1843c);
                return true;
            }
        }

        public static boolean a(f1 f1Var) {
            if (a.f1845d != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            } else if (f1Var == null) {
                return false;
            } else {
                a.f1845d = f1Var;
                return true;
            }
        }

        public static f1 a() {
            return a.f1845d;
        }
    }
}
