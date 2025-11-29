package com.huawei.hms.p318e.p319a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.huawei.hms.p318e.p319a.IAIDLCallback;

/* renamed from: com.huawei.hms.e.a.h */
/* loaded from: classes.dex */
public interface IAIDLInvoke extends IInterface {
    /* renamed from: a */
    void mo9022a(DataBuffer fVar) throws RemoteException;

    /* renamed from: a */
    void mo9021a(DataBuffer fVar, IAIDLCallback gVar) throws RemoteException;

    /* compiled from: IAIDLInvoke.java */
    /* renamed from: com.huawei.hms.e.a.h$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC3270a extends Binder implements IAIDLInvoke {
        /* renamed from: a */
        public static IAIDLInvoke m9023a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.huawei.hms.core.aidl.IAIDLInvoke");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IAIDLInvoke)) {
                return new C3271a(iBinder);
            }
            return (IAIDLInvoke) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1598968902) {
                DataBuffer fVar = null;
                switch (i) {
                    case 1:
                        parcel.enforceInterface("com.huawei.hms.core.aidl.IAIDLInvoke");
                        if (parcel.readInt() != 0) {
                            fVar = DataBuffer.CREATOR.createFromParcel(parcel);
                        }
                        mo9022a(fVar);
                        parcel2.writeNoException();
                        return true;
                    case 2:
                        parcel.enforceInterface("com.huawei.hms.core.aidl.IAIDLInvoke");
                        if (parcel.readInt() != 0) {
                            fVar = DataBuffer.CREATOR.createFromParcel(parcel);
                        }
                        mo9021a(fVar, IAIDLCallback.AbstractBinderC3268a.m9025a(parcel.readStrongBinder()));
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
            } else {
                parcel2.writeString("com.huawei.hms.core.aidl.IAIDLInvoke");
                return true;
            }
        }

        /* compiled from: IAIDLInvoke.java */
        /* renamed from: com.huawei.hms.e.a.h$a$a */
        /* loaded from: classes.dex */
        private static class C3271a implements IAIDLInvoke {

            /* renamed from: a */
            private IBinder f15577a;

            C3271a(IBinder iBinder) {
                this.f15577a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f15577a;
            }

            @Override // com.huawei.hms.p318e.p319a.IAIDLInvoke
            /* renamed from: a */
            public void mo9022a(DataBuffer fVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.huawei.hms.core.aidl.IAIDLInvoke");
                    if (fVar != null) {
                        obtain.writeInt(1);
                        fVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.f15577a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.huawei.hms.p318e.p319a.IAIDLInvoke
            /* renamed from: a */
            public void mo9021a(DataBuffer fVar, IAIDLCallback gVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.huawei.hms.core.aidl.IAIDLInvoke");
                    if (fVar != null) {
                        obtain.writeInt(1);
                        fVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(gVar != null ? gVar.asBinder() : null);
                    this.f15577a.transact(2, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }
    }
}
