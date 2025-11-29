package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.umeng.analytics.pro.a */
/* loaded from: classes.dex */
public interface AbstractC6454a extends IInterface {

    /* renamed from: com.umeng.analytics.pro.a$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC6455a extends Binder implements AbstractC6454a {

        /* renamed from: a */
        static final int f26068a = 1;

        /* renamed from: b */
        static final int f26069b = 2;

        /* renamed from: c */
        static final int f26070c = 3;

        /* renamed from: d */
        static final int f26071d = 4;

        /* renamed from: e */
        static final int f26072e = 5;

        /* renamed from: f */
        static final int f26073f = 6;

        /* renamed from: g */
        static final int f26074g = 7;

        /* renamed from: h */
        private static final String f26075h = "com.coolpad.deviceidsupport.IDeviceIdManager";

        /* renamed from: com.umeng.analytics.pro.a$a$a */
        /* loaded from: classes.dex */
        private static class C6456a implements AbstractC6454a {

            /* renamed from: a */
            private IBinder f26076a;

            C6456a(IBinder iBinder) {
                this.f26076a = iBinder;
            }

            @Override // com.umeng.analytics.pro.AbstractC6454a
            /* renamed from: a */
            public String mo4022a(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6455a.f26075h);
                    obtain.writeString(str);
                    this.f26076a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.AbstractC6454a
            /* renamed from: a */
            public boolean mo4023a() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6455a.f26075h);
                    boolean z = false;
                    this.f26076a.transact(6, obtain, obtain2, 0);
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
                return this.f26076a;
            }

            @Override // com.umeng.analytics.pro.AbstractC6454a
            /* renamed from: b */
            public String mo4021b() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6455a.f26075h);
                    this.f26076a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.AbstractC6454a
            /* renamed from: b */
            public String mo4020b(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6455a.f26075h);
                    obtain.writeString(str);
                    this.f26076a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            /* renamed from: c */
            public String m4019c() {
                return AbstractBinderC6455a.f26075h;
            }

            @Override // com.umeng.analytics.pro.AbstractC6454a
            /* renamed from: c */
            public String mo4018c(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6455a.f26075h);
                    obtain.writeString(str);
                    this.f26076a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.AbstractC6454a
            /* renamed from: d */
            public String mo4017d(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6455a.f26075h);
                    obtain.writeString(str);
                    this.f26076a.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.AbstractC6454a
            /* renamed from: e */
            public String mo4016e(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6455a.f26075h);
                    obtain.writeString(str);
                    this.f26076a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public AbstractBinderC6455a() {
            attachInterface(this, f26075h);
        }

        /* renamed from: a */
        public static AbstractC6454a m4024a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f26075h);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC6454a)) ? new C6456a(iBinder) : (AbstractC6454a) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String mo4022a;
            if (i == 1598968902) {
                parcel2.writeString(f26075h);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(f26075h);
                    mo4022a = mo4022a(parcel.readString());
                    break;
                case 2:
                    parcel.enforceInterface(f26075h);
                    mo4022a = mo4020b(parcel.readString());
                    break;
                case 3:
                    parcel.enforceInterface(f26075h);
                    mo4022a = mo4018c(parcel.readString());
                    break;
                case 4:
                    parcel.enforceInterface(f26075h);
                    mo4022a = mo4017d(parcel.readString());
                    break;
                case 5:
                    parcel.enforceInterface(f26075h);
                    mo4022a = mo4016e(parcel.readString());
                    break;
                case 6:
                    parcel.enforceInterface(f26075h);
                    boolean mo4023a = mo4023a();
                    parcel2.writeNoException();
                    parcel2.writeInt(mo4023a ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface(f26075h);
                    mo4022a = mo4021b();
                    break;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeNoException();
            parcel2.writeString(mo4022a);
            return true;
        }
    }

    /* renamed from: a */
    String mo4022a(String str);

    /* renamed from: a */
    boolean mo4023a();

    /* renamed from: b */
    String mo4021b();

    /* renamed from: b */
    String mo4020b(String str);

    /* renamed from: c */
    String mo4018c(String str);

    /* renamed from: d */
    String mo4017d(String str);

    /* renamed from: e */
    String mo4016e(String str);
}
