package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.umeng.analytics.pro.a */
/* loaded from: classes2.dex */
public interface AbstractC6796a extends IInterface {

    /* renamed from: com.umeng.analytics.pro.a$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractBinderC6797a extends Binder implements AbstractC6796a {

        /* renamed from: a */
        static final int f26826a = 1;

        /* renamed from: b */
        static final int f26827b = 2;

        /* renamed from: c */
        static final int f26828c = 3;

        /* renamed from: d */
        static final int f26829d = 4;

        /* renamed from: e */
        static final int f26830e = 5;

        /* renamed from: f */
        static final int f26831f = 6;

        /* renamed from: g */
        static final int f26832g = 7;

        /* renamed from: h */
        private static final String f26833h = "com.coolpad.deviceidsupport.IDeviceIdManager";

        /* renamed from: com.umeng.analytics.pro.a$a$a */
        /* loaded from: classes2.dex */
        private static class C6798a implements AbstractC6796a {

            /* renamed from: a */
            private IBinder f26834a;

            C6798a(IBinder iBinder) {
                this.f26834a = iBinder;
            }

            @Override // com.umeng.analytics.pro.AbstractC6796a
            /* renamed from: a */
            public String mo4151a(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6797a.f26833h);
                    obtain.writeString(str);
                    this.f26834a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.AbstractC6796a
            /* renamed from: a */
            public boolean mo4152a() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6797a.f26833h);
                    boolean z = false;
                    this.f26834a.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f26834a;
            }

            @Override // com.umeng.analytics.pro.AbstractC6796a
            /* renamed from: b */
            public String mo4150b() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6797a.f26833h);
                    this.f26834a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.AbstractC6796a
            /* renamed from: b */
            public String mo4149b(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6797a.f26833h);
                    obtain.writeString(str);
                    this.f26834a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            /* renamed from: c */
            public String m4148c() {
                return AbstractBinderC6797a.f26833h;
            }

            @Override // com.umeng.analytics.pro.AbstractC6796a
            /* renamed from: c */
            public String mo4147c(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6797a.f26833h);
                    obtain.writeString(str);
                    this.f26834a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.AbstractC6796a
            /* renamed from: d */
            public String mo4146d(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6797a.f26833h);
                    obtain.writeString(str);
                    this.f26834a.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.AbstractC6796a
            /* renamed from: e */
            public String mo4145e(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6797a.f26833h);
                    obtain.writeString(str);
                    this.f26834a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public AbstractBinderC6797a() {
            attachInterface(this, f26833h);
        }

        /* renamed from: a */
        public static AbstractC6796a m4153a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f26833h);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC6796a)) ? new C6798a(iBinder) : (AbstractC6796a) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String mo4151a;
            if (i == 1598968902) {
                parcel2.writeString(f26833h);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(f26833h);
                    mo4151a = mo4151a(parcel.readString());
                    break;
                case 2:
                    parcel.enforceInterface(f26833h);
                    mo4151a = mo4149b(parcel.readString());
                    break;
                case 3:
                    parcel.enforceInterface(f26833h);
                    mo4151a = mo4147c(parcel.readString());
                    break;
                case 4:
                    parcel.enforceInterface(f26833h);
                    mo4151a = mo4146d(parcel.readString());
                    break;
                case 5:
                    parcel.enforceInterface(f26833h);
                    mo4151a = mo4145e(parcel.readString());
                    break;
                case 6:
                    parcel.enforceInterface(f26833h);
                    boolean mo4152a = mo4152a();
                    parcel2.writeNoException();
                    parcel2.writeInt(mo4152a ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface(f26833h);
                    mo4151a = mo4150b();
                    break;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeNoException();
            parcel2.writeString(mo4151a);
            return true;
        }
    }

    /* renamed from: a */
    String mo4151a(String str);

    /* renamed from: a */
    boolean mo4152a();

    /* renamed from: b */
    String mo4150b();

    /* renamed from: b */
    String mo4149b(String str);

    /* renamed from: c */
    String mo4147c(String str);

    /* renamed from: d */
    String mo4146d(String str);

    /* renamed from: e */
    String mo4145e(String str);
}
