package d.k.a.d.a.d;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import d.k.a.d.a.d.t;

/* compiled from: IDownloadDiskSpaceAidlHandler.java */
/* loaded from: classes.dex */
public interface u extends IInterface {

    /* compiled from: IDownloadDiskSpaceAidlHandler.java */
    /* loaded from: classes.dex */
    public static abstract class a extends Binder implements u {

        /* compiled from: IDownloadDiskSpaceAidlHandler.java */
        /* renamed from: d.k.a.d.a.d.u$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0301a implements u {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f9853a;

            C0301a(IBinder iBinder) {
                this.f9853a = iBinder;
            }

            @Override // d.k.a.d.a.d.u
            public boolean a(long j2, long j3, t tVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlHandler");
                    obtain.writeLong(j2);
                    obtain.writeLong(j3);
                    obtain.writeStrongBinder(tVar != null ? tVar.asBinder() : null);
                    boolean z = false;
                    this.f9853a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f9853a;
            }
        }

        public a() {
            attachInterface(this, "com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlHandler");
        }

        public static u a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlHandler");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof u)) {
                return new C0301a(iBinder);
            }
            return (u) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            if (i2 == 1) {
                parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlHandler");
                boolean a2 = a(parcel.readLong(), parcel.readLong(), t.a.a(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeInt(a2 ? 1 : 0);
                return true;
            } else if (i2 != 1598968902) {
                return super.onTransact(i2, parcel, parcel2, i3);
            } else {
                parcel2.writeString("com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlHandler");
                return true;
            }
        }
    }

    boolean a(long j2, long j3, t tVar) throws RemoteException;
}
