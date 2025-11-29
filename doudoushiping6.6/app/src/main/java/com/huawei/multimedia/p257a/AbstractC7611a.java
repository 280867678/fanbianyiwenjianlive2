package com.huawei.multimedia.p257a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* renamed from: com.huawei.multimedia.a.a */
/* loaded from: classes4.dex */
public interface AbstractC7611a extends IInterface {
    /* renamed from: a */
    List mo44335a() throws RemoteException;

    /* renamed from: a */
    void mo44333a(String str, String str2) throws RemoteException;

    /* renamed from: a */
    boolean mo44334a(int i) throws RemoteException;

    /* renamed from: com.huawei.multimedia.a.a$a */
    /* loaded from: classes4.dex */
    public static abstract class AbstractBinderC7612a extends Binder implements AbstractC7611a {

        /* renamed from: a */
        static final int f25371a = 1;

        /* renamed from: b */
        static final int f25372b = 2;

        /* renamed from: c */
        static final int f25373c = 3;

        /* renamed from: d */
        private static final String f25374d = "com.huawei.multimedia.audioengine.IHwAudioEngine";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public AbstractBinderC7612a() {
            attachInterface(this, f25374d);
        }

        /* renamed from: a */
        public static AbstractC7611a m44336a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f25374d);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC7611a)) {
                return new C7613a(iBinder);
            }
            return (AbstractC7611a) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(f25374d);
                List a = mo44335a();
                parcel2.writeNoException();
                parcel2.writeList(a);
                return true;
            } else if (i == 2) {
                parcel.enforceInterface(f25374d);
                boolean a2 = mo44334a(parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(a2 ? 1 : 0);
                return true;
            } else if (i == 3) {
                parcel.enforceInterface(f25374d);
                mo44333a(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString(f25374d);
                return true;
            }
        }

        /* renamed from: com.huawei.multimedia.a.a$a$a */
        /* loaded from: classes4.dex */
        private static class C7613a implements AbstractC7611a {

            /* renamed from: a */
            private IBinder f25375a;

            /* renamed from: b */
            public String m44332b() {
                return AbstractBinderC7612a.f25374d;
            }

            C7613a(IBinder iBinder) {
                this.f25375a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f25375a;
            }

            @Override // com.huawei.multimedia.p257a.AbstractC7611a
            /* renamed from: a */
            public List mo44335a() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC7612a.f25374d);
                    this.f25375a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readArrayList(getClass().getClassLoader());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.huawei.multimedia.p257a.AbstractC7611a
            /* renamed from: a */
            public boolean mo44334a(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC7612a.f25374d);
                    obtain.writeInt(i);
                    boolean z = false;
                    this.f25375a.transact(2, obtain, obtain2, 0);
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

            @Override // com.huawei.multimedia.p257a.AbstractC7611a
            /* renamed from: a */
            public void mo44333a(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC7612a.f25374d);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    this.f25375a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }
}
