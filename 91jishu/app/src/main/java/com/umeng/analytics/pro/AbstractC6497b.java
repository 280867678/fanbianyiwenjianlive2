package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.umeng.analytics.pro.b */
/* loaded from: classes.dex */
public interface AbstractC6497b extends IInterface {

    /* renamed from: com.umeng.analytics.pro.b$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC6498a extends Binder implements AbstractC6497b {

        /* renamed from: a */
        static final int f26312a = 1;

        /* renamed from: b */
        static final int f26313b = 2;

        /* renamed from: c */
        static final int f26314c = 3;

        /* renamed from: d */
        private static final String f26315d = "com.samsung.android.deviceidservice.IDeviceIdService";

        /* renamed from: com.umeng.analytics.pro.b$a$a */
        /* loaded from: classes.dex */
        private static class C6499a implements AbstractC6497b {

            /* renamed from: a */
            private IBinder f26316a;

            C6499a(IBinder iBinder) {
                this.f26316a = iBinder;
            }

            @Override // com.umeng.analytics.pro.AbstractC6497b
            /* renamed from: a */
            public String mo3838a() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6498a.f26315d);
                    this.f26316a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.AbstractC6497b
            /* renamed from: a */
            public String mo3837a(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6498a.f26315d);
                    obtain.writeString(str);
                    this.f26316a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f26316a;
            }

            /* renamed from: b */
            public String m3836b() {
                return AbstractBinderC6498a.f26315d;
            }

            @Override // com.umeng.analytics.pro.AbstractC6497b
            /* renamed from: b */
            public String mo3835b(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6498a.f26315d);
                    obtain.writeString(str);
                    this.f26316a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public AbstractBinderC6498a() {
            attachInterface(this, f26315d);
        }

        /* renamed from: a */
        public static AbstractC6497b m3839a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f26315d);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC6497b)) ? new C6499a(iBinder) : (AbstractC6497b) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String mo3838a;
            if (i == 1) {
                parcel.enforceInterface(f26315d);
                mo3838a = mo3838a();
            } else if (i == 2) {
                parcel.enforceInterface(f26315d);
                mo3838a = mo3837a(parcel.readString());
            } else if (i != 3) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString(f26315d);
                return true;
            } else {
                parcel.enforceInterface(f26315d);
                mo3838a = mo3835b(parcel.readString());
            }
            parcel2.writeNoException();
            parcel2.writeString(mo3838a);
            return true;
        }
    }

    /* renamed from: a */
    String mo3838a();

    /* renamed from: a */
    String mo3837a(String str);

    /* renamed from: b */
    String mo3835b(String str);
}
