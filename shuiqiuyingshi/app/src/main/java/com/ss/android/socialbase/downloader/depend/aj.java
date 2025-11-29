package com.ss.android.socialbase.downloader.depend;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: ProcessAidlCallback.java */
/* loaded from: classes6.dex */
public interface aj extends IInterface {
    void a(int i, int i2) throws RemoteException;

    /* compiled from: ProcessAidlCallback.java */
    /* loaded from: classes6.dex */
    public static abstract class a extends Binder implements aj {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public a() {
            attachInterface(this, "com.ss.android.socialbase.downloader.depend.ProcessAidlCallback");
        }

        public static aj a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.depend.ProcessAidlCallback");
            if (queryLocalInterface != null && (queryLocalInterface instanceof aj)) {
                return (aj) queryLocalInterface;
            }
            return new C0374a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString("com.ss.android.socialbase.downloader.depend.ProcessAidlCallback");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.ProcessAidlCallback");
            a(parcel.readInt(), parcel.readInt());
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: ProcessAidlCallback.java */
        /* renamed from: com.ss.android.socialbase.downloader.depend.aj$a$a  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static class C0374a implements aj {

            /* renamed from: a  reason: collision with root package name */
            public static aj f4598a;

            /* renamed from: b  reason: collision with root package name */
            private IBinder f4599b;

            C0374a(IBinder iBinder) {
                this.f4599b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f4599b;
            }

            @Override // com.ss.android.socialbase.downloader.depend.aj
            public void a(int i, int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.ProcessAidlCallback");
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (!this.f4599b.transact(1, obtain, obtain2, 0) && a.a() != null) {
                        a.a().a(i, i2);
                    } else {
                        obtain2.readException();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static aj a() {
            return C0374a.f4598a;
        }
    }
}
