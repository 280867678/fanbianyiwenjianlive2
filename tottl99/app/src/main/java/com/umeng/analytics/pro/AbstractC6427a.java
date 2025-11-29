package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.umeng.analytics.pro.a */
/* loaded from: classes.dex */
public interface AbstractC6427a extends IInterface {

    /* renamed from: com.umeng.analytics.pro.a$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC6428a extends Binder implements AbstractC6427a {

        /* renamed from: a */
        static final int f23907a = 1;

        /* renamed from: b */
        static final int f23908b = 2;

        /* renamed from: c */
        static final int f23909c = 3;

        /* renamed from: d */
        static final int f23910d = 4;

        /* renamed from: e */
        static final int f23911e = 5;

        /* renamed from: f */
        static final int f23912f = 6;

        /* renamed from: g */
        static final int f23913g = 7;

        /* renamed from: h */
        private static final String f23914h = "com.coolpad.deviceidsupport.IDeviceIdManager";

        /* renamed from: com.umeng.analytics.pro.a$a$a */
        /* loaded from: classes.dex */
        private static class C6429a implements AbstractC6427a {

            /* renamed from: a */
            private IBinder f23915a;

            C6429a(IBinder iBinder) {
                this.f23915a = iBinder;
            }

            @Override // com.umeng.analytics.pro.AbstractC6427a
            /* renamed from: a */
            public String mo23501a(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6428a.f23914h);
                    obtain.writeString(str);
                    this.f23915a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.AbstractC6427a
            /* renamed from: a */
            public boolean mo23502a() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6428a.f23914h);
                    boolean z = false;
                    this.f23915a.transact(6, obtain, obtain2, 0);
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
                return this.f23915a;
            }

            @Override // com.umeng.analytics.pro.AbstractC6427a
            /* renamed from: b */
            public String mo23503b() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6428a.f23914h);
                    this.f23915a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.AbstractC6427a
            /* renamed from: b */
            public String mo23504b(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6428a.f23914h);
                    obtain.writeString(str);
                    this.f23915a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            /* renamed from: c */
            public String mo23511c() {
                return AbstractBinderC6428a.f23914h;
            }

            @Override // com.umeng.analytics.pro.AbstractC6427a
            /* renamed from: c */
            public String mo23505c(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6428a.f23914h);
                    obtain.writeString(str);
                    this.f23915a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.AbstractC6427a
            /* renamed from: d */
            public String mo23506d(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6428a.f23914h);
                    obtain.writeString(str);
                    this.f23915a.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.AbstractC6427a
            /* renamed from: e */
            public String mo23507e(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC6428a.f23914h);
                    obtain.writeString(str);
                    this.f23915a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public AbstractBinderC6428a() {
            attachInterface(this, f23914h);
        }

        /* renamed from: a */
        public static AbstractC6427a m28089a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f23914h);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC6427a)) ? new C6429a(iBinder) : (AbstractC6427a) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String mo23501a;
            if (i == 1598968902) {
                parcel2.writeString(f23914h);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(f23914h);
                    mo23501a = mo23501a(parcel.readString());
                    break;
                case 2:
                    parcel.enforceInterface(f23914h);
                    mo23501a = mo23504b(parcel.readString());
                    break;
                case 3:
                    parcel.enforceInterface(f23914h);
                    mo23501a = mo23505c(parcel.readString());
                    break;
                case 4:
                    parcel.enforceInterface(f23914h);
                    mo23501a = mo23506d(parcel.readString());
                    break;
                case 5:
                    parcel.enforceInterface(f23914h);
                    mo23501a = mo23507e(parcel.readString());
                    break;
                case 6:
                    parcel.enforceInterface(f23914h);
                    boolean mo23502a = mo23502a();
                    parcel2.writeNoException();
                    parcel2.writeInt(mo23502a ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface(f23914h);
                    mo23501a = mo23503b();
                    break;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeNoException();
            parcel2.writeString(mo23501a);
            return true;
        }
    }

    /* renamed from: a */
    String mo23501a(String str);

    /* renamed from: a */
    boolean mo23502a();

    /* renamed from: b */
    String mo23503b();

    /* renamed from: b */
    String mo23504b(String str);

    /* renamed from: c */
    String mo23505c(String str);

    /* renamed from: d */
    String mo23506d(String str);

    /* renamed from: e */
    String mo23507e(String str);
}
