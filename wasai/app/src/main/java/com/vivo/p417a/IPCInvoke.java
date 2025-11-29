package com.vivo.p417a;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.vivo.p417a.AbstractC4575a;

/* renamed from: com.vivo.a.b */
/* loaded from: classes2.dex */
public interface IPCInvoke extends IInterface {
    /* renamed from: a */
    Bundle mo5401a(Bundle bundle, AbstractC4575a aVar) throws RemoteException;

    /* compiled from: IPCInvoke.java */
    /* renamed from: com.vivo.a.b$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractBinderC4578a extends Binder implements IPCInvoke {
        /* renamed from: a */
        public static IPCInvoke m5402a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.vivo.vms.IPCInvoke");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IPCInvoke)) {
                return new C4579a(iBinder);
            }
            return (IPCInvoke) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.vivo.vms.IPCInvoke");
                Bundle a = mo5401a(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, AbstractC4575a.AbstractBinderC4576a.m5405a(parcel.readStrongBinder()));
                parcel2.writeNoException();
                if (a != null) {
                    parcel2.writeInt(1);
                    a.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString("com.vivo.vms.IPCInvoke");
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: IPCInvoke.java */
        /* renamed from: com.vivo.a.b$a$a */
        /* loaded from: classes2.dex */
        public static class C4579a implements IPCInvoke {

            /* renamed from: a */
            public static IPCInvoke f19051a;

            /* renamed from: b */
            private IBinder f19052b;

            C4579a(IBinder iBinder) {
                this.f19052b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f19052b;
            }

            @Override // com.vivo.p417a.IPCInvoke
            /* renamed from: a */
            public Bundle mo5401a(Bundle bundle, AbstractC4575a aVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.vivo.vms.IPCInvoke");
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    Bundle bundle2 = null;
                    obtain.writeStrongBinder(aVar != null ? aVar.asBinder() : null);
                    if (!this.f19052b.transact(1, obtain, obtain2, 0) && AbstractBinderC4578a.m5403a() != null) {
                        return AbstractBinderC4578a.m5403a().mo5401a(bundle, aVar);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        bundle2 = (Bundle) Bundle.CREATOR.createFromParcel(obtain2);
                    }
                    return bundle2;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        /* renamed from: a */
        public static IPCInvoke m5403a() {
            return C4579a.f19051a;
        }
    }
}
