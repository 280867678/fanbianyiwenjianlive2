package com.huawei.hms.p318e.p319a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.huawei.hms.e.a.g */
/* loaded from: classes.dex */
public interface IAIDLCallback extends IInterface {
    /* renamed from: a */
    void mo9024a(DataBuffer fVar) throws RemoteException;

    /* compiled from: IAIDLCallback.java */
    /* renamed from: com.huawei.hms.e.a.g$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC3268a extends Binder implements IAIDLCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public AbstractBinderC3268a() {
            attachInterface(this, "com.huawei.hms.core.aidl.IAIDLCallback");
        }

        /* renamed from: a */
        public static IAIDLCallback m9025a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.huawei.hms.core.aidl.IAIDLCallback");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IAIDLCallback)) {
                return new C3269a(iBinder);
            }
            return (IAIDLCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.huawei.hms.core.aidl.IAIDLCallback");
                mo9024a(parcel.readInt() != 0 ? DataBuffer.CREATOR.createFromParcel(parcel) : null);
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString("com.huawei.hms.core.aidl.IAIDLCallback");
                return true;
            }
        }

        /* compiled from: IAIDLCallback.java */
        /* renamed from: com.huawei.hms.e.a.g$a$a */
        /* loaded from: classes.dex */
        private static class C3269a implements IAIDLCallback {

            /* renamed from: a */
            private IBinder f15576a;

            C3269a(IBinder iBinder) {
                this.f15576a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f15576a;
            }

            @Override // com.huawei.hms.p318e.p319a.IAIDLCallback
            /* renamed from: a */
            public void mo9024a(DataBuffer fVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.huawei.hms.core.aidl.IAIDLCallback");
                    if (fVar != null) {
                        obtain.writeInt(1);
                        fVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.f15576a.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }
    }
}
