package com.p259c.p260a;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.c.a.a */
/* loaded from: classes.dex */
public interface AbstractC2909a extends IInterface {

    /* renamed from: com.c.a.a$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC2910a extends Binder implements AbstractC2909a {

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.c.a.a$a$a */
        /* loaded from: classes.dex */
        public static class C2911a implements AbstractC2909a {

            /* renamed from: a */
            public static AbstractC2909a f14385a;

            /* renamed from: b */
            private IBinder f14386b;

            C2911a(IBinder iBinder) {
                this.f14386b = iBinder;
            }

            @Override // com.p259c.p260a.AbstractC2909a
            /* renamed from: a */
            public void mo10404a(Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.mcs.aidl.IMcsSdkService");
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.f14386b.transact(1, obtain, obtain2, 0) || AbstractBinderC2910a.m10406a() == null) {
                        obtain2.readException();
                    } else {
                        AbstractBinderC2910a.m10406a().mo10404a(bundle);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f14386b;
            }
        }

        /* renamed from: a */
        public static AbstractC2909a m10406a() {
            return C2911a.f14385a;
        }

        /* renamed from: a */
        public static AbstractC2909a m10405a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.mcs.aidl.IMcsSdkService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC2909a)) ? new C2911a(iBinder) : (AbstractC2909a) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface("com.mcs.aidl.IMcsSdkService");
                mo10404a(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString("com.mcs.aidl.IMcsSdkService");
                return true;
            }
        }
    }

    /* renamed from: a */
    void mo10404a(Bundle bundle);
}
