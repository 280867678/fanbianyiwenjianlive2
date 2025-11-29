package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.umeng.analytics.pro.b */
/* loaded from: classes.dex */
public interface AbstractC6470b extends IInterface {

    /* renamed from: com.umeng.analytics.pro.b$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC6471a extends Binder implements AbstractC6470b {

        /* renamed from: a */
        static final int f24151a = 1;

        /* renamed from: b */
        static final int f24152b = 2;

        /* renamed from: c */
        static final int f24153c = 3;

        /* renamed from: d */
        private static final String f24154d = "com.samsung.android.deviceidservice.IDeviceIdService";

        /* renamed from: com.umeng.analytics.pro.b$a$a */
        /* loaded from: classes.dex */
        private static class C6472a implements AbstractC6470b {

            /* renamed from: a */
            private IBinder f24155a;

            C6472a(IBinder iBinder) {
                this.f24155a = iBinder;
            }

            @Override // com.umeng.analytics.pro.AbstractC6470b
            /* renamed from: a */
            public String mo23640a() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6471a.f24154d);
                    this.f24155a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.AbstractC6470b
            /* renamed from: a */
            public String mo23641a(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6471a.f24154d);
                    obtain.writeString(str);
                    this.f24155a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f24155a;
            }

            /* renamed from: b */
            public String mo23646b() {
                return AbstractBinderC6471a.f24154d;
            }

            @Override // com.umeng.analytics.pro.AbstractC6470b
            /* renamed from: b */
            public String mo23642b(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6471a.f24154d);
                    obtain.writeString(str);
                    this.f24155a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public AbstractBinderC6471a() {
            attachInterface(this, f24154d);
        }

        /* renamed from: a */
        public static AbstractC6470b m28304a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f24154d);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC6470b)) ? new C6472a(iBinder) : (AbstractC6470b) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String mo23640a;
            if (i == 1) {
                parcel.enforceInterface(f24154d);
                mo23640a = mo23640a();
            } else if (i == 2) {
                parcel.enforceInterface(f24154d);
                mo23640a = mo23641a(parcel.readString());
            } else if (i != 3) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString(f24154d);
                return true;
            } else {
                parcel.enforceInterface(f24154d);
                mo23640a = mo23642b(parcel.readString());
            }
            parcel2.writeNoException();
            parcel2.writeString(mo23640a);
            return true;
        }
    }

    /* renamed from: a */
    String mo23640a();

    /* renamed from: a */
    String mo23641a(String str);

    /* renamed from: b */
    String mo23642b(String str);
}
