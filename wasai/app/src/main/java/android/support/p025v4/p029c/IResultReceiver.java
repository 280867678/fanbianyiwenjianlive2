package android.support.p025v4.p029c;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: android.support.v4.c.c */
/* loaded from: classes.dex */
public interface IResultReceiver extends IInterface {
    /* renamed from: a */
    void mo24473a(int i, Bundle bundle) throws RemoteException;

    /* compiled from: IResultReceiver.java */
    /* renamed from: android.support.v4.c.c$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC0302a extends Binder implements IResultReceiver {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public AbstractBinderC0302a() {
            attachInterface(this, "android.support.v4.os.IResultReceiver");
        }

        /* renamed from: a */
        public static IResultReceiver m24478a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.v4.os.IResultReceiver");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IResultReceiver)) {
                return new C0303a(iBinder);
            }
            return (IResultReceiver) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("android.support.v4.os.IResultReceiver");
                mo24473a(parcel.readInt(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString("android.support.v4.os.IResultReceiver");
                return true;
            }
        }

        /* compiled from: IResultReceiver.java */
        /* renamed from: android.support.v4.c.c$a$a */
        /* loaded from: classes.dex */
        private static class C0303a implements IResultReceiver {

            /* renamed from: a */
            private IBinder f1894a;

            C0303a(IBinder iBinder) {
                this.f1894a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1894a;
            }

            @Override // android.support.p025v4.p029c.IResultReceiver
            /* renamed from: a */
            public void mo24473a(int i, Bundle bundle) throws RemoteException {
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
                    this.f1894a.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }
    }
}
