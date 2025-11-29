package com.liulishuo.filedownloader.k0;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.liulishuo.filedownloader.message.MessageSnapshot;

/* compiled from: IFileDownloadIPCCallback.java */
/* loaded from: classes2.dex */
public interface a extends IInterface {

    /* compiled from: IFileDownloadIPCCallback.java */
    /* renamed from: com.liulishuo.filedownloader.k0.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static abstract class AbstractBinderC0265a extends Binder implements a {

        /* renamed from: c  reason: collision with root package name */
        private static final String f7926c = "com.liulishuo.filedownloader.i.IFileDownloadIPCCallback";

        /* renamed from: d  reason: collision with root package name */
        static final int f7927d = 1;

        /* compiled from: IFileDownloadIPCCallback.java */
        /* renamed from: com.liulishuo.filedownloader.k0.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        private static class C0266a implements a {

            /* renamed from: c  reason: collision with root package name */
            private IBinder f7928c;

            C0266a(IBinder iBinder) {
                this.f7928c = iBinder;
            }

            public String a() {
                return AbstractBinderC0265a.f7926c;
            }

            @Override // com.liulishuo.filedownloader.k0.a
            public void a(MessageSnapshot messageSnapshot) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC0265a.f7926c);
                    if (messageSnapshot != null) {
                        obtain.writeInt(1);
                        messageSnapshot.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.f7928c.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f7928c;
            }
        }

        public AbstractBinderC0265a() {
            attachInterface(this, f7926c);
        }

        public static a a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f7926c);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof a)) {
                return new C0266a(iBinder);
            }
            return (a) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(f7926c);
                a(parcel.readInt() != 0 ? MessageSnapshot.CREATOR.createFromParcel(parcel) : null);
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString(f7926c);
                return true;
            }
        }
    }

    void a(MessageSnapshot messageSnapshot) throws RemoteException;
}
