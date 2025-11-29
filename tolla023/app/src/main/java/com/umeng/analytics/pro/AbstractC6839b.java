package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.umeng.analytics.pro.b */
/* loaded from: classes2.dex */
public interface AbstractC6839b extends IInterface {

    /* renamed from: com.umeng.analytics.pro.b$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractBinderC6840a extends Binder implements AbstractC6839b {

        /* renamed from: a */
        static final int f27070a = 1;

        /* renamed from: b */
        static final int f27071b = 2;

        /* renamed from: c */
        static final int f27072c = 3;

        /* renamed from: d */
        private static final String f27073d = "com.samsung.android.deviceidservice.IDeviceIdService";

        /* renamed from: com.umeng.analytics.pro.b$a$a */
        /* loaded from: classes2.dex */
        private static class C6841a implements AbstractC6839b {

            /* renamed from: a */
            private IBinder f27074a;

            C6841a(IBinder iBinder) {
                this.f27074a = iBinder;
            }

            @Override // com.umeng.analytics.pro.AbstractC6839b
            /* renamed from: a */
            public String mo3967a() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6840a.f27073d);
                    this.f27074a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.AbstractC6839b
            /* renamed from: a */
            public String mo3966a(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6840a.f27073d);
                    obtain.writeString(str);
                    this.f27074a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f27074a;
            }

            /* renamed from: b */
            public String m3965b() {
                return AbstractBinderC6840a.f27073d;
            }

            @Override // com.umeng.analytics.pro.AbstractC6839b
            /* renamed from: b */
            public String mo3964b(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6840a.f27073d);
                    obtain.writeString(str);
                    this.f27074a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public AbstractBinderC6840a() {
            attachInterface(this, f27073d);
        }

        /* renamed from: a */
        public static AbstractC6839b m3968a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f27073d);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC6839b)) ? new C6841a(iBinder) : (AbstractC6839b) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String mo3967a;
            if (i == 1) {
                parcel.enforceInterface(f27073d);
                mo3967a = mo3967a();
            } else if (i == 2) {
                parcel.enforceInterface(f27073d);
                mo3967a = mo3966a(parcel.readString());
            } else if (i != 3) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString(f27073d);
                return true;
            } else {
                parcel.enforceInterface(f27073d);
                mo3967a = mo3964b(parcel.readString());
            }
            parcel2.writeNoException();
            parcel2.writeString(mo3967a);
            return true;
        }
    }

    /* renamed from: a */
    String mo3967a();

    /* renamed from: a */
    String mo3966a(String str);

    /* renamed from: b */
    String mo3964b(String str);
}
