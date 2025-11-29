package com.liulishuo.filedownloader.p271d;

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
    void mo13397a(MessageSnapshot messageSnapshot) throws RemoteException;

    /* compiled from: IFileDownloadIPCCallback.java */
    /* renamed from: com.liulishuo.filedownloader.d.a$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractBinderC4804a extends Binder implements IFileDownloadIPCCallback {

        /* renamed from: a */
        static final int f27355a = 1;

        /* renamed from: b */
        private static final String f27356b = "com.liulishuo.filedownloader.i.IFileDownloadIPCCallback";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public AbstractBinderC4804a() {
            attachInterface(this, f27356b);
        }

        /* renamed from: a */
        public static IFileDownloadIPCCallback m13863a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f27356b);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IFileDownloadIPCCallback)) {
                return new C4805a(iBinder);
            }
            return (IFileDownloadIPCCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(f27356b);
                mo13397a(parcel.readInt() != 0 ? MessageSnapshot.CREATOR.createFromParcel(parcel) : null);
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString(f27356b);
                return true;
            }
        }

        /* compiled from: IFileDownloadIPCCallback.java */
        /* renamed from: com.liulishuo.filedownloader.d.a$a$a */
        /* loaded from: classes2.dex */
        private static class C4805a implements IFileDownloadIPCCallback {

            /* renamed from: a */
            private IBinder f27357a;

            /* renamed from: a */
            public String m13862a() {
                return AbstractBinderC4804a.f27356b;
            }

            C4805a(IBinder iBinder) {
                this.f27357a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f27357a;
            }

            @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCCallback
            /* renamed from: a */
            public void mo13397a(MessageSnapshot messageSnapshot) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4804a.f27356b);
                    if (messageSnapshot != null) {
                        obtain.writeInt(1);
                        messageSnapshot.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.f27357a.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }
    }
}
