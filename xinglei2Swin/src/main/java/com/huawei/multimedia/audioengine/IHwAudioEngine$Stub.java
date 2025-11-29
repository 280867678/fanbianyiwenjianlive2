package com.huawei.multimedia.audioengine;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

public abstract class IHwAudioEngine$Stub extends Binder implements IHwAudioEngine {
    private static final String DESCRIPTOR = "com.huawei.multimedia.audioengine.IHwAudioEngine";
    static final int TRANSACTION_getSupportedFeatures = 1;
    static final int TRANSACTION_init = 3;
    static final int TRANSACTION_isFeatureSupported = 2;

    private static class Proxy implements IHwAudioEngine {
        private IBinder mRemote;

        public String getInterfaceDescriptor() {
            return IHwAudioEngine$Stub.DESCRIPTOR;
        }

        Proxy(IBinder iBinder) {
            this.mRemote = iBinder;
        }

        public IBinder asBinder() {
            return this.mRemote;
        }

        public List getSupportedFeatures() throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(IHwAudioEngine$Stub.DESCRIPTOR);
                this.mRemote.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                List readArrayList = obtain2.readArrayList(getClass().getClassLoader());
                return readArrayList;
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        public boolean isFeatureSupported(int i) throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(IHwAudioEngine$Stub.DESCRIPTOR);
                obtain.writeInt(i);
                boolean z = false;
                this.mRemote.transact(2, obtain, obtain2, 0);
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

        public void init(String str, String str2) throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(IHwAudioEngine$Stub.DESCRIPTOR);
                obtain.writeString(str);
                obtain.writeString(str2);
                this.mRemote.transact(3, obtain, obtain2, 0);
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

    public IHwAudioEngine$Stub() {
        attachInterface(this, DESCRIPTOR);
    }

    public static IHwAudioEngine asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
        if (queryLocalInterface == null || !(queryLocalInterface instanceof IHwAudioEngine)) {
            return new Proxy(iBinder);
        }
        return (IHwAudioEngine) queryLocalInterface;
    }

    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        String str = DESCRIPTOR;
        if (i == 1) {
            parcel.enforceInterface(str);
            i = getSupportedFeatures();
            parcel2.writeNoException();
            parcel2.writeList(i);
            return true;
        } else if (i == 2) {
            parcel.enforceInterface(str);
            i = isFeatureSupported(parcel.readInt());
            parcel2.writeNoException();
            parcel2.writeInt(i);
            return true;
        } else if (i == 3) {
            parcel.enforceInterface(str);
            init(parcel.readString(), parcel.readString());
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
