package com.vivo.p417a;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: IPCCallback.java */
/* renamed from: com.vivo.a.a */
/* loaded from: classes2.dex */
public interface AbstractC4575a extends IInterface {
    /* renamed from: a */
    void mo5404a(Bundle bundle) throws RemoteException;

    /* compiled from: IPCCallback.java */
    /* renamed from: com.vivo.a.a$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractBinderC4576a extends Binder implements AbstractC4575a {
        /* renamed from: a */
        public static AbstractC4575a m5405a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.vivo.vms.IPCCallback");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC4575a)) {
                return new C4577a(iBinder);
            }
            return (AbstractC4575a) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.vivo.vms.IPCCallback");
                Bundle bundle = new Bundle();
                mo5404a(bundle);
                parcel2.writeNoException();
                parcel2.writeInt(1);
                bundle.writeToParcel(parcel2, 1);
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString("com.vivo.vms.IPCCallback");
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: IPCCallback.java */
        /* renamed from: com.vivo.a.a$a$a */
        /* loaded from: classes2.dex */
        public static class C4577a implements AbstractC4575a {

            /* renamed from: a */
            public static AbstractC4575a f19049a;

            /* renamed from: b */
            private IBinder f19050b;

            C4577a(IBinder iBinder) {
                this.f19050b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f19050b;
            }

            @Override // com.vivo.p417a.AbstractC4575a
            /* renamed from: a */
            public void mo5404a(Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.vivo.vms.IPCCallback");
                    if (this.f19050b.transact(1, obtain, obtain2, 0) || AbstractBinderC4576a.m5406a() == null) {
                        obtain2.readException();
                        if (obtain2.readInt() != 0) {
                            bundle.readFromParcel(obtain2);
                        }
                        return;
                    }
                    AbstractBinderC4576a.m5406a().mo5404a(bundle);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        /* renamed from: a */
        public static AbstractC4575a m5406a() {
            return C4577a.f19049a;
        }
    }
}
