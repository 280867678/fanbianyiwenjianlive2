package com.huawei.multimedia.p257a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.huawei.multimedia.a.b */
/* loaded from: classes4.dex */
public interface AbstractC7614b extends IInterface {
    /* renamed from: a */
    int mo44328a(String str, int i) throws RemoteException;

    /* renamed from: a */
    int mo44327a(boolean z) throws RemoteException;

    /* renamed from: a */
    void mo44329a(String str) throws RemoteException;

    /* renamed from: a */
    boolean mo44330a() throws RemoteException;

    /* renamed from: b */
    int mo44326b() throws RemoteException;

    /* renamed from: com.huawei.multimedia.a.b$a */
    /* loaded from: classes4.dex */
    public static abstract class AbstractBinderC7615a extends Binder implements AbstractC7614b {

        /* renamed from: a */
        static final int f25376a = 1;

        /* renamed from: b */
        static final int f25377b = 2;

        /* renamed from: c */
        static final int f25378c = 3;

        /* renamed from: d */
        static final int f25379d = 4;

        /* renamed from: e */
        static final int f25380e = 5;

        /* renamed from: f */
        private static final String f25381f = "com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public AbstractBinderC7615a() {
            attachInterface(this, f25381f);
        }

        /* renamed from: a */
        public static AbstractC7614b m44331a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f25381f);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC7614b)) {
                return new C7616a(iBinder);
            }
            return (AbstractC7614b) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(f25381f);
                boolean a = mo44330a();
                parcel2.writeNoException();
                parcel2.writeInt(a ? 1 : 0);
                return true;
            } else if (i == 2) {
                parcel.enforceInterface(f25381f);
                int a2 = mo44327a(parcel.readInt() != 0);
                parcel2.writeNoException();
                parcel2.writeInt(a2);
                return true;
            } else if (i == 3) {
                parcel.enforceInterface(f25381f);
                int b = mo44326b();
                parcel2.writeNoException();
                parcel2.writeInt(b);
                return true;
            } else if (i == 4) {
                parcel.enforceInterface(f25381f);
                int a3 = mo44328a(parcel.readString(), parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(a3);
                return true;
            } else if (i == 5) {
                parcel.enforceInterface(f25381f);
                mo44329a(parcel.readString());
                parcel2.writeNoException();
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString(f25381f);
                return true;
            }
        }

        /* renamed from: com.huawei.multimedia.a.b$a$a */
        /* loaded from: classes4.dex */
        private static class C7616a implements AbstractC7614b {

            /* renamed from: a */
            private IBinder f25382a;

            /* renamed from: c */
            public String m44325c() {
                return AbstractBinderC7615a.f25381f;
            }

            C7616a(IBinder iBinder) {
                this.f25382a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f25382a;
            }

            @Override // com.huawei.multimedia.p257a.AbstractC7614b
            /* renamed from: a */
            public boolean mo44330a() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC7615a.f25381f);
                    boolean z = false;
                    this.f25382a.transact(1, obtain, obtain2, 0);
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

            @Override // com.huawei.multimedia.p257a.AbstractC7614b
            /* renamed from: a */
            public int mo44327a(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC7615a.f25381f);
                    obtain.writeInt(z ? 1 : 0);
                    this.f25382a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.huawei.multimedia.p257a.AbstractC7614b
            /* renamed from: b */
            public int mo44326b() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC7615a.f25381f);
                    this.f25382a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.huawei.multimedia.p257a.AbstractC7614b
            /* renamed from: a */
            public int mo44328a(String str, int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC7615a.f25381f);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    this.f25382a.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.huawei.multimedia.p257a.AbstractC7614b
            /* renamed from: a */
            public void mo44329a(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC7615a.f25381f);
                    obtain.writeString(str);
                    this.f25382a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }
}
