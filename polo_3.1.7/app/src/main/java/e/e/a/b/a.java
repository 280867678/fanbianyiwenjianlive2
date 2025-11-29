package e.e.a.b;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: IKaraokeService.java */
/* loaded from: classes.dex */
public interface a extends IInterface {
    int a(IBinder iBinder, String str) throws RemoteException;

    int d(String str) throws RemoteException;

    /* compiled from: IKaraokeService.java */
    /* renamed from: e.e.a.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC0084a extends Binder implements a {

        /* compiled from: IKaraokeService.java */
        /* renamed from: e.e.a.b.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0085a implements a {

            /* renamed from: b  reason: collision with root package name */
            public static a f8671b;

            /* renamed from: a  reason: collision with root package name */
            public IBinder f8672a;

            public C0085a(IBinder iBinder) {
                this.f8672a = iBinder;
            }

            @Override // e.e.a.b.a
            public int a(IBinder iBinder, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.coloros.ocs.mediaunit.IKaraokeService");
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeString(str);
                    if (!this.f8672a.transact(1, obtain, obtain2, 0) && AbstractBinderC0084a.a() != null) {
                        return AbstractBinderC0084a.a().a(iBinder, str);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f8672a;
            }

            @Override // e.e.a.b.a
            public int d(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.coloros.ocs.mediaunit.IKaraokeService");
                    obtain.writeString(str);
                    if (!this.f8672a.transact(2, obtain, obtain2, 0) && AbstractBinderC0084a.a() != null) {
                        return AbstractBinderC0084a.a().d(str);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static a a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.coloros.ocs.mediaunit.IKaraokeService");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof a)) {
                return new C0085a(iBinder);
            }
            return (a) queryLocalInterface;
        }

        public static a a() {
            return C0085a.f8671b;
        }
    }
}
