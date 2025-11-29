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
        static final int f28070a = 1;

        /* renamed from: b */
        static final int f28071b = 2;

        /* renamed from: c */
        static final int f28072c = 3;

        /* renamed from: d */
        static final int f28073d = 4;

        /* renamed from: e */
        static final int f28074e = 5;

        /* renamed from: f */
        static final int f28075f = 6;

        /* renamed from: g */
        private static final String f28076g = "org.repackage.com.zui.deviceidservice.IDeviceidInterface";

        /* loaded from: classes2.dex */
        private static class Proxy implements IDeviceidInterface {

            /* renamed from: a */
            private IBinder f28077a;

            Proxy(IBinder iBinder) {
                this.f28077a = iBinder;
            }

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* renamed from: a */
            public String mo26515a() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.f28076g);
                    this.f28077a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* renamed from: a */
            public String mo26516a(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.f28076g);
                    obtain.writeString(str);
                    this.f28077a.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f28077a;
            }

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* renamed from: b */
            public String mo26517b() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.f28076g);
                    this.f28077a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* renamed from: b */
            public String mo26518b(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.f28076g);
                    obtain.writeString(str);
                    this.f28077a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* renamed from: c */
            public boolean mo26519c() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.f28076g);
                    boolean z = false;
                    this.f28077a.transact(3, obtain, obtain2, 0);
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
            public boolean mo26520c(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.f28076g);
                    obtain.writeString(str);
                    boolean z = false;
                    this.f28077a.transact(6, obtain, obtain2, 0);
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
            public String mo26524d() {
                return Stub.f28076g;
            }
        }

        public Stub() {
            attachInterface(this, f28076g);
        }

        /* renamed from: a */
        public static IDeviceidInterface m32861a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f28076g);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IDeviceidInterface)) ? new Proxy(iBinder) : (IDeviceidInterface) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String mo26515a;
            if (i == 1598968902) {
                parcel2.writeString(f28076g);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(f28076g);
                    mo26515a = mo26515a();
                    break;
                case 2:
                    parcel.enforceInterface(f28076g);
                    mo26515a = mo26517b();
                    break;
                case 3:
                    parcel.enforceInterface(f28076g);
                    boolean mo26519c = mo26519c();
                    parcel2.writeNoException();
                    parcel2.writeInt(mo26519c ? 1 : 0);
                    return true;
                case 4:
                    parcel.enforceInterface(f28076g);
                    mo26515a = mo26516a(parcel.readString());
                    break;
                case 5:
                    parcel.enforceInterface(f28076g);
                    mo26515a = mo26518b(parcel.readString());
                    break;
                case 6:
                    parcel.enforceInterface(f28076g);
                    boolean mo26520c = mo26520c(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(mo26520c ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeNoException();
            parcel2.writeString(mo26515a);
            return true;
        }
    }

    /* renamed from: a */
    String mo26515a();

    /* renamed from: a */
    String mo26516a(String str);

    /* renamed from: b */
    String mo26517b();

    /* renamed from: b */
    String mo26518b(String str);

    /* renamed from: c */
    boolean mo26519c();

    /* renamed from: c */
    boolean mo26520c(String str);
}
