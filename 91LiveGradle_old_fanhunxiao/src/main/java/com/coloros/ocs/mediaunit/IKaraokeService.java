package com.coloros.ocs.mediaunit;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IKaraokeService extends IInterface {
    int abandonAudioLoopback(String str) throws RemoteException;

    int requestAudioLoopback(IBinder iBinder, String str) throws RemoteException;

    public static abstract class Stub extends Binder implements IKaraokeService {
        public static IKaraokeService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.coloros.ocs.mediaunit.IKaraokeService");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IKaraokeService)) {
                return new Proxy(iBinder);
            }
            return (IKaraokeService) queryLocalInterface;
        }

        /* access modifiers changed from: private */
        public static class Proxy implements IKaraokeService {
            public static IKaraokeService sDefaultImpl;
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.coloros.ocs.mediaunit.IKaraokeService
            public int requestAudioLoopback(IBinder iBinder, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.coloros.ocs.mediaunit.IKaraokeService");
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeString(str);
                    if (!this.mRemote.transact(1, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().requestAudioLoopback(iBinder, str);
                    }
                    obtain2.readException();
                    int readInt = obtain2.readInt();
                    obtain2.recycle();
                    obtain.recycle();
                    return readInt;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.ocs.mediaunit.IKaraokeService
            public int abandonAudioLoopback(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.coloros.ocs.mediaunit.IKaraokeService");
                    obtain.writeString(str);
                    if (!this.mRemote.transact(2, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().abandonAudioLoopback(str);
                    }
                    obtain2.readException();
                    int readInt = obtain2.readInt();
                    obtain2.recycle();
                    obtain.recycle();
                    return readInt;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static IKaraokeService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
