package org.repackage.com.zui.deviceidservice;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes2.dex */
public interface IDeviceidInterface extends IInterface {

    /* loaded from: classes2.dex */
    public static abstract class Stub extends Binder implements IDeviceidInterface {

        /* renamed from: a */
        static final int f30919a = 1;

        /* renamed from: b */
        static final int f30920b = 2;

        /* renamed from: c */
        static final int f30921c = 3;

        /* renamed from: d */
        static final int f30922d = 4;

        /* renamed from: e */
        static final int f30923e = 5;

        /* renamed from: f */
        static final int f30924f = 6;

        /* renamed from: g */
        private static final String f30925g = "org.repackage.com.zui.deviceidservice.IDeviceidInterface";

        /* loaded from: classes2.dex */
        private static class Proxy implements IDeviceidInterface {

            /* renamed from: a */
            private IBinder f30926a;

            Proxy(IBinder iBinder) {
                this.f30926a = iBinder;
            }

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* renamed from: a */
            public String mo39a() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.f30925g);
                    this.f30926a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* renamed from: a */
            public String mo38a(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.f30925g);
                    obtain.writeString(str);
                    this.f30926a.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f30926a;
            }

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* renamed from: b */
            public String mo37b() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.f30925g);
                    this.f30926a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* renamed from: b */
            public String mo36b(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.f30925g);
                    obtain.writeString(str);
                    this.f30926a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* renamed from: c */
            public boolean mo35c() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.f30925g);
                    boolean z = false;
                    this.f30926a.transact(3, obtain, obtain2, 0);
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

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* renamed from: c */
            public boolean mo34c(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.f30925g);
                    obtain.writeString(str);
                    boolean z = false;
                    this.f30926a.transact(6, obtain, obtain2, 0);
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

            /* renamed from: d */
            public String m33d() {
                return Stub.f30925g;
            }
        }

        public Stub() {
            attachInterface(this, f30925g);
        }

        /* renamed from: a */
        public static IDeviceidInterface m40a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f30925g);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IDeviceidInterface)) ? new Proxy(iBinder) : (IDeviceidInterface) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String mo39a;
            if (i == 1598968902) {
                parcel2.writeString(f30925g);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(f30925g);
                    mo39a = mo39a();
                    break;
                case 2:
                    parcel.enforceInterface(f30925g);
                    mo39a = mo37b();
                    break;
                case 3:
                    parcel.enforceInterface(f30925g);
                    boolean mo35c = mo35c();
                    parcel2.writeNoException();
                    parcel2.writeInt(mo35c ? 1 : 0);
                    return true;
                case 4:
                    parcel.enforceInterface(f30925g);
                    mo39a = mo38a(parcel.readString());
                    break;
                case 5:
                    parcel.enforceInterface(f30925g);
                    mo39a = mo36b(parcel.readString());
                    break;
                case 6:
                    parcel.enforceInterface(f30925g);
                    boolean mo34c = mo34c(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(mo34c ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeNoException();
            parcel2.writeString(mo39a);
            return true;
        }
    }

    /* renamed from: a */
    String mo39a();

    /* renamed from: a */
    String mo38a(String str);

    /* renamed from: b */
    String mo37b();

    /* renamed from: b */
    String mo36b(String str);

    /* renamed from: c */
    boolean mo35c();

    /* renamed from: c */
    boolean mo34c(String str);
}
