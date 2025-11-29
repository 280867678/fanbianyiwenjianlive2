package com.liulishuo.filedownloader.p247d;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.liulishuo.filedownloader.message.MessageSnapshot;

/* renamed from: com.liulishuo.filedownloader.d.a */
/* loaded from: classes2.dex */
public interface IFileDownloadIPCCallback extends IInterface {
    /* renamed from: a */
    void mo10995a(MessageSnapshot messageSnapshot) throws RemoteException;

    /* compiled from: IFileDownloadIPCCallback.java */
    /* renamed from: com.liulishuo.filedownloader.d.a$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractBinderC4415a extends Binder implements IFileDownloadIPCCallback {

        /* renamed from: a */
        static final int f25171a = 1;

        /* renamed from: b */
        private static final String f25172b = "com.liulishuo.filedownloader.i.IFileDownloadIPCCallback";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public AbstractBinderC4415a() {
            attachInterface(this, f25172b);
        }

        /* renamed from: a */
        public static IFileDownloadIPCCallback m11461a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f25172b);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IFileDownloadIPCCallback)) {
                return new C4416a(iBinder);
            }
            return (IFileDownloadIPCCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(f25172b);
                mo10995a(parcel.readInt() != 0 ? MessageSnapshot.CREATOR.createFromParcel(parcel) : null);
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString(f25172b);
                return true;
            }
        }

        /* compiled from: IFileDownloadIPCCallback.java */
        /* renamed from: com.liulishuo.filedownloader.d.a$a$a */
        /* loaded from: classes2.dex */
        private static class C4416a implements IFileDownloadIPCCallback {

            /* renamed from: a */
            private IBinder f25173a;

            /* renamed from: a */
            public String m11460a() {
                return AbstractBinderC4415a.f25172b;
            }

            C4416a(IBinder iBinder) {
                this.f25173a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f25173a;
            }

            @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCCallback
            /* renamed from: a */
            public void mo10995a(MessageSnapshot messageSnapshot) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4415a.f25172b);
                    if (messageSnapshot != null) {
                        obtain.writeInt(1);
                        messageSnapshot.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.f25173a.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }
    }
}
