package p067e.p119e.p120a.p129b;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: e.e.a.b.a */
/* loaded from: classes.dex */
public interface IKaraokeService extends IInterface {
    /* renamed from: a */
    int mo9266a(IBinder iBinder, String str) throws RemoteException;

    /* renamed from: d */
    int mo9265d(String str) throws RemoteException;

    /* compiled from: IKaraokeService.java */
    /* renamed from: e.e.a.b.a$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC4303a extends Binder implements IKaraokeService {

        /* compiled from: IKaraokeService.java */
        /* renamed from: e.e.a.b.a$a$a */
        /* loaded from: classes.dex */
        public static class C4304a implements IKaraokeService {

            /* renamed from: b */
            public static IKaraokeService f13140b;

            /* renamed from: a */
            public IBinder f13141a;

            public C4304a(IBinder iBinder) {
                this.f13141a = iBinder;
            }

            @Override // p067e.p119e.p120a.p129b.IKaraokeService
            /* renamed from: a */
            public int mo9266a(IBinder iBinder, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.coloros.ocs.mediaunit.IKaraokeService");
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeString(str);
                    if (!this.f13141a.transact(1, obtain, obtain2, 0) && AbstractBinderC4303a.m9268a() != null) {
                        return AbstractBinderC4303a.m9268a().mo9266a(iBinder, str);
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
                return this.f13141a;
            }

            @Override // p067e.p119e.p120a.p129b.IKaraokeService
            /* renamed from: d */
            public int mo9265d(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.coloros.ocs.mediaunit.IKaraokeService");
                    obtain.writeString(str);
                    if (!this.f13141a.transact(2, obtain, obtain2, 0) && AbstractBinderC4303a.m9268a() != null) {
                        return AbstractBinderC4303a.m9268a().mo9265d(str);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        /* renamed from: a */
        public static IKaraokeService m9267a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.coloros.ocs.mediaunit.IKaraokeService");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IKaraokeService)) {
                return new C4304a(iBinder);
            }
            return (IKaraokeService) queryLocalInterface;
        }

        /* renamed from: a */
        public static IKaraokeService m9268a() {
            return C4304a.f13140b;
        }
    }
}
