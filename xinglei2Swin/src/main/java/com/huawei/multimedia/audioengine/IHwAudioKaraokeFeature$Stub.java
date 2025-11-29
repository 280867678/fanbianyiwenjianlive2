package com.huawei.multimedia.audioengine;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public abstract class IHwAudioKaraokeFeature$Stub extends Binder implements IHwAudioKaraokeFeature {
    private static final String DESCRIPTOR = "com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature";
    static final int TRANSACTION_enableKaraokeFeature = 2;
    static final int TRANSACTION_getKaraokeLatency = 3;
    static final int TRANSACTION_init = 5;
    static final int TRANSACTION_isKaraokeFeatureSupport = 1;
    static final int TRANSACTION_setParameter = 4;

    private static class Proxy implements IHwAudioKaraokeFeature {
        private IBinder mRemote;

        public String getInterfaceDescriptor() {
            return IHwAudioKaraokeFeature$Stub.DESCRIPTOR;
        }

        Proxy(IBinder iBinder) {
            this.mRemote = iBinder;
        }

        public IBinder asBinder() {
            return this.mRemote;
        }

        public boolean isKaraokeFeatureSupport() throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(IHwAudioKaraokeFeature$Stub.DESCRIPTOR);
                boolean z = false;
                this.mRemote.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                if (obtain2.readInt() != 0) {
                    z = true;
                }
                obtain2.recycle();
                obtain.recycle();
                return z;
            } catch (Throwable th) {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        public int enableKaraokeFeature(boolean z) throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(IHwAudioKaraokeFeature$Stub.DESCRIPTOR);
                obtain.writeInt(z);
                this.mRemote.transact(2, obtain, obtain2, 0);
                obtain2.readException();
                z = obtain2.readInt();
                return z;
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        public int getKaraokeLatency() throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(IHwAudioKaraokeFeature$Stub.DESCRIPTOR);
                this.mRemote.transact(3, obtain, obtain2, 0);
                obtain2.readException();
                int readInt = obtain2.readInt();
                return readInt;
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        public int setParameter(String str, int i) throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(IHwAudioKaraokeFeature$Stub.DESCRIPTOR);
                obtain.writeString(str);
                obtain.writeInt(i);
                this.mRemote.transact(4, obtain, obtain2, 0);
                obtain2.readException();
                str = obtain2.readInt();
                return str;
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        public void init(String str) throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(IHwAudioKaraokeFeature$Stub.DESCRIPTOR);
                obtain.writeString(str);
                this.mRemote.transact(5, obtain, obtain2, 0);
                obtain2.readException();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
    }

    public IBinder asBinder() {
        return this;
    }

    public IHwAudioKaraokeFeature$Stub() {
        attachInterface(this, DESCRIPTOR);
    }

    public static IHwAudioKaraokeFeature asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
        if (queryLocalInterface == null || !(queryLocalInterface instanceof IHwAudioKaraokeFeature)) {
            return new Proxy(iBinder);
        }
        return (IHwAudioKaraokeFeature) queryLocalInterface;
    }

    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        String str = DESCRIPTOR;
        if (i == 1) {
            parcel.enforceInterface(str);
            i = isKaraokeFeatureSupport();
            parcel2.writeNoException();
            parcel2.writeInt(i);
            return true;
        } else if (i == 2) {
            parcel.enforceInterface(str);
            i = enableKaraokeFeature(parcel.readInt() != 0 ? 1 : 0);
            parcel2.writeNoException();
            parcel2.writeInt(i);
            return true;
        } else if (i == 3) {
            parcel.enforceInterface(str);
            i = getKaraokeLatency();
            parcel2.writeNoException();
            parcel2.writeInt(i);
            return true;
        } else if (i == 4) {
            parcel.enforceInterface(str);
            i = setParameter(parcel.readString(), parcel.readInt());
            parcel2.writeNoException();
            parcel2.writeInt(i);
            return true;
        } else if (i == 5) {
            parcel.enforceInterface(str);
            init(parcel.readString());
            parcel2.writeNoException();
            return true;
        } else if (i != 1598968902) {
            return super.onTransact(i, parcel, parcel2, i2);
        } else {
            parcel2.writeString(str);
            return true;
        }
    }
}
