package d.k.a.d.a.d;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.ss.android.socialbase.downloader.f.c;

/* compiled from: IDownloadAidlDepend.java */
/* loaded from: classes.dex */
public interface m extends IInterface {

    /* compiled from: IDownloadAidlDepend.java */
    /* loaded from: classes.dex */
    public static abstract class a extends Binder implements m {

        /* compiled from: IDownloadAidlDepend.java */
        /* renamed from: d.k.a.d.a.d.m$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0295a implements m {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f9847a;

            C0295a(IBinder iBinder) {
                this.f9847a = iBinder;
            }

            @Override // d.k.a.d.a.d.m
            public void a(c cVar, com.ss.android.socialbase.downloader.d.a aVar, int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IDownloadAidlDepend");
                    if (cVar != null) {
                        obtain.writeInt(1);
                        cVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (aVar != null) {
                        obtain.writeInt(1);
                        aVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeInt(i2);
                    this.f9847a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f9847a;
            }
        }

        public a() {
            attachInterface(this, "com.ss.android.socialbase.downloader.depend.IDownloadAidlDepend");
        }

        public static m a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.depend.IDownloadAidlDepend");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof m)) {
                return new C0295a(iBinder);
            }
            return (m) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            if (i2 == 1) {
                parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IDownloadAidlDepend");
                com.ss.android.socialbase.downloader.d.a aVar = null;
                c createFromParcel = parcel.readInt() != 0 ? c.CREATOR.createFromParcel(parcel) : null;
                if (parcel.readInt() != 0) {
                    aVar = com.ss.android.socialbase.downloader.d.a.CREATOR.createFromParcel(parcel);
                }
                a(createFromParcel, aVar, parcel.readInt());
                parcel2.writeNoException();
                return true;
            } else if (i2 != 1598968902) {
                return super.onTransact(i2, parcel, parcel2, i3);
            } else {
                parcel2.writeString("com.ss.android.socialbase.downloader.depend.IDownloadAidlDepend");
                return true;
            }
        }
    }

    void a(c cVar, com.ss.android.socialbase.downloader.d.a aVar, int i2) throws RemoteException;
}
