package d.k.a.d.a.d;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import d.k.a.d.a.d.y;

/* compiled from: IDownloadForbiddenAidlHandler.java */
/* loaded from: classes.dex */
public interface z extends IInterface {

    /* compiled from: IDownloadForbiddenAidlHandler.java */
    /* loaded from: classes.dex */
    public static abstract class a extends Binder implements z {

        /* compiled from: IDownloadForbiddenAidlHandler.java */
        /* renamed from: d.k.a.d.a.d.z$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0303a implements z {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f9855a;

            C0303a(IBinder iBinder) {
                this.f9855a = iBinder;
            }

            @Override // d.k.a.d.a.d.z
            public boolean a(y yVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IDownloadForbiddenAidlHandler");
                    obtain.writeStrongBinder(yVar != null ? yVar.asBinder() : null);
                    boolean z = false;
                    this.f9855a.transact(1, obtain, obtain2, 0);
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
                return this.f9855a;
            }
        }

        public a() {
            attachInterface(this, "com.ss.android.socialbase.downloader.depend.IDownloadForbiddenAidlHandler");
        }

        public static z a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.depend.IDownloadForbiddenAidlHandler");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof z)) {
                return new C0303a(iBinder);
            }
            return (z) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            if (i2 == 1) {
                parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IDownloadForbiddenAidlHandler");
                boolean a2 = a(y.a.a(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeInt(a2 ? 1 : 0);
                return true;
            } else if (i2 != 1598968902) {
                return super.onTransact(i2, parcel, parcel2, i3);
            } else {
                parcel2.writeString("com.ss.android.socialbase.downloader.depend.IDownloadForbiddenAidlHandler");
                return true;
            }
        }
    }

    boolean a(y yVar) throws RemoteException;
}
