package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: androidx.room.d */
/* loaded from: classes.dex */
public interface IMultiInstanceInvalidationCallback extends IInterface {
    /* renamed from: a */
    void mo35898a(String[] strArr) throws RemoteException;

    /* compiled from: IMultiInstanceInvalidationCallback.java */
    /* renamed from: androidx.room.d$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC1066a extends Binder implements IMultiInstanceInvalidationCallback {

        /* renamed from: a */
        static final int f8190a = 1;

        /* renamed from: b */
        private static final String f8191b = "androidx.room.IMultiInstanceInvalidationCallback";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public AbstractBinderC1066a() {
            attachInterface(this, f8191b);
        }

        /* renamed from: a */
        public static IMultiInstanceInvalidationCallback m35935a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f8191b);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IMultiInstanceInvalidationCallback)) {
                return new C1067a(iBinder);
            }
            return (IMultiInstanceInvalidationCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(f8191b);
                mo35898a(parcel.createStringArray());
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString(f8191b);
                return true;
            }
        }

        /* compiled from: IMultiInstanceInvalidationCallback.java */
        /* renamed from: androidx.room.d$a$a */
        /* loaded from: classes.dex */
        private static class C1067a implements IMultiInstanceInvalidationCallback {

            /* renamed from: a */
            private IBinder f8192a;

            /* renamed from: a */
            public String m35934a() {
                return AbstractBinderC1066a.f8191b;
            }

            C1067a(IBinder iBinder) {
                this.f8192a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f8192a;
            }

            @Override // androidx.room.IMultiInstanceInvalidationCallback
            /* renamed from: a */
            public void mo35898a(String[] strArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC1066a.f8191b);
                    obtain.writeStringArray(strArr);
                    this.f8192a.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }
    }
}
