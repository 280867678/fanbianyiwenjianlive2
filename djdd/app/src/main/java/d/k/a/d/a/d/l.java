package d.k.a.d.a.d;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: IChunkCntAidlCalculator.java */
/* loaded from: classes.dex */
public interface l extends IInterface {

    /* compiled from: IChunkCntAidlCalculator.java */
    /* loaded from: classes.dex */
    public static abstract class a extends Binder implements l {

        /* compiled from: IChunkCntAidlCalculator.java */
        /* renamed from: d.k.a.d.a.d.l$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0294a implements l {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f9846a;

            C0294a(IBinder iBinder) {
                this.f9846a = iBinder;
            }

            @Override // d.k.a.d.a.d.l
            public int a(long j2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IChunkCntAidlCalculator");
                    obtain.writeLong(j2);
                    this.f9846a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f9846a;
            }
        }

        public a() {
            attachInterface(this, "com.ss.android.socialbase.downloader.depend.IChunkCntAidlCalculator");
        }

        public static l a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.depend.IChunkCntAidlCalculator");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof l)) {
                return new C0294a(iBinder);
            }
            return (l) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            if (i2 == 1) {
                parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IChunkCntAidlCalculator");
                int a2 = a(parcel.readLong());
                parcel2.writeNoException();
                parcel2.writeInt(a2);
                return true;
            } else if (i2 != 1598968902) {
                return super.onTransact(i2, parcel, parcel2, i3);
            } else {
                parcel2.writeString("com.ss.android.socialbase.downloader.depend.IChunkCntAidlCalculator");
                return true;
            }
        }
    }

    int a(long j2) throws RemoteException;
}
