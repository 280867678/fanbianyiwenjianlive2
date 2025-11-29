package com.liulishuo.filedownloader.k0;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.liulishuo.filedownloader.k0.a;
import com.liulishuo.filedownloader.model.FileDownloadHeader;

/* compiled from: IFileDownloadIPCService.java */
/* loaded from: classes2.dex */
public interface b extends IInterface {
    byte a(int i) throws RemoteException;

    void a(int i, Notification notification) throws RemoteException;

    void a(com.liulishuo.filedownloader.k0.a aVar) throws RemoteException;

    void a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) throws RemoteException;

    void a(boolean z) throws RemoteException;

    boolean a(String str, String str2) throws RemoteException;

    void b() throws RemoteException;

    void b(com.liulishuo.filedownloader.k0.a aVar) throws RemoteException;

    boolean b(int i) throws RemoteException;

    boolean c(int i) throws RemoteException;

    boolean d() throws RemoteException;

    boolean d(int i) throws RemoteException;

    long e(int i) throws RemoteException;

    void e() throws RemoteException;

    long f(int i) throws RemoteException;

    /* compiled from: IFileDownloadIPCService.java */
    /* loaded from: classes2.dex */
    public static abstract class a extends Binder implements b {

        /* renamed from: c  reason: collision with root package name */
        private static final String f7929c = "com.liulishuo.filedownloader.i.IFileDownloadIPCService";

        /* renamed from: d  reason: collision with root package name */
        static final int f7930d = 1;
        static final int e = 2;
        static final int f = 3;
        static final int g = 4;
        static final int h = 5;
        static final int i = 6;
        static final int j = 7;
        static final int k = 8;
        static final int l = 9;
        static final int m = 10;
        static final int n = 11;
        static final int o = 12;
        static final int p = 13;
        static final int q = 14;
        static final int r = 15;

        public a() {
            attachInterface(this, f7929c);
        }

        public static b a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f7929c);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof b)) {
                return new C0267a(iBinder);
            }
            return (b) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            if (i2 != 1598968902) {
                Notification notification = null;
                boolean z = false;
                switch (i2) {
                    case 1:
                        parcel.enforceInterface(f7929c);
                        a(a.AbstractBinderC0265a.a(parcel.readStrongBinder()));
                        return true;
                    case 2:
                        parcel.enforceInterface(f7929c);
                        b(a.AbstractBinderC0265a.a(parcel.readStrongBinder()));
                        return true;
                    case 3:
                        parcel.enforceInterface(f7929c);
                        boolean a2 = a(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(a2 ? 1 : 0);
                        return true;
                    case 4:
                        parcel.enforceInterface(f7929c);
                        a(parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0 ? FileDownloadHeader.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0);
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        parcel.enforceInterface(f7929c);
                        boolean b2 = b(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(b2 ? 1 : 0);
                        return true;
                    case 6:
                        parcel.enforceInterface(f7929c);
                        e();
                        parcel2.writeNoException();
                        return true;
                    case 7:
                        parcel.enforceInterface(f7929c);
                        boolean c2 = c(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(c2 ? 1 : 0);
                        return true;
                    case 8:
                        parcel.enforceInterface(f7929c);
                        long f2 = f(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeLong(f2);
                        return true;
                    case 9:
                        parcel.enforceInterface(f7929c);
                        long e2 = e(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeLong(e2);
                        return true;
                    case 10:
                        parcel.enforceInterface(f7929c);
                        byte a3 = a(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeByte(a3);
                        return true;
                    case 11:
                        parcel.enforceInterface(f7929c);
                        boolean d2 = d();
                        parcel2.writeNoException();
                        parcel2.writeInt(d2 ? 1 : 0);
                        return true;
                    case 12:
                        parcel.enforceInterface(f7929c);
                        int readInt = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            notification = (Notification) Notification.CREATOR.createFromParcel(parcel);
                        }
                        a(readInt, notification);
                        return true;
                    case 13:
                        parcel.enforceInterface(f7929c);
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        a(z);
                        return true;
                    case 14:
                        parcel.enforceInterface(f7929c);
                        boolean d3 = d(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(d3 ? 1 : 0);
                        return true;
                    case 15:
                        parcel.enforceInterface(f7929c);
                        b();
                        parcel2.writeNoException();
                        return true;
                    default:
                        return super.onTransact(i2, parcel, parcel2, i3);
                }
            } else {
                parcel2.writeString(f7929c);
                return true;
            }
        }

        /* compiled from: IFileDownloadIPCService.java */
        /* renamed from: com.liulishuo.filedownloader.k0.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        private static class C0267a implements b {

            /* renamed from: c  reason: collision with root package name */
            private IBinder f7931c;

            C0267a(IBinder iBinder) {
                this.f7931c = iBinder;
            }

            public String a() {
                return a.f7929c;
            }

            @Override // com.liulishuo.filedownloader.k0.b
            public void a(com.liulishuo.filedownloader.k0.a aVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f7929c);
                    obtain.writeStrongBinder(aVar != null ? aVar.asBinder() : null);
                    this.f7931c.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f7931c;
            }

            @Override // com.liulishuo.filedownloader.k0.b
            public void b(com.liulishuo.filedownloader.k0.a aVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f7929c);
                    obtain.writeStrongBinder(aVar != null ? aVar.asBinder() : null);
                    this.f7931c.transact(2, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.k0.b
            public boolean c(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f7929c);
                    obtain.writeInt(i);
                    boolean z = false;
                    this.f7931c.transact(7, obtain, obtain2, 0);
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

            @Override // com.liulishuo.filedownloader.k0.b
            public boolean d() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f7929c);
                    boolean z = false;
                    this.f7931c.transact(11, obtain, obtain2, 0);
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

            @Override // com.liulishuo.filedownloader.k0.b
            public void e() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f7929c);
                    this.f7931c.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.k0.b
            public long f(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f7929c);
                    obtain.writeInt(i);
                    this.f7931c.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readLong();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.k0.b
            public boolean a(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f7929c);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    boolean z = false;
                    this.f7931c.transact(3, obtain, obtain2, 0);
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

            @Override // com.liulishuo.filedownloader.k0.b
            public boolean b(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f7929c);
                    obtain.writeInt(i);
                    boolean z = false;
                    this.f7931c.transact(5, obtain, obtain2, 0);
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

            @Override // com.liulishuo.filedownloader.k0.b
            public long e(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f7929c);
                    obtain.writeInt(i);
                    this.f7931c.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readLong();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.k0.b
            public boolean d(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f7929c);
                    obtain.writeInt(i);
                    boolean z = false;
                    this.f7931c.transact(14, obtain, obtain2, 0);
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

            @Override // com.liulishuo.filedownloader.k0.b
            public void b() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f7929c);
                    this.f7931c.transact(15, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.k0.b
            public void a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f7929c);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    int i4 = 1;
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    obtain.writeInt(z2 ? 1 : 0);
                    if (fileDownloadHeader != null) {
                        obtain.writeInt(1);
                        fileDownloadHeader.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!z3) {
                        i4 = 0;
                    }
                    obtain.writeInt(i4);
                    this.f7931c.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.k0.b
            public byte a(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f7929c);
                    obtain.writeInt(i);
                    this.f7931c.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readByte();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.k0.b
            public void a(int i, Notification notification) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f7929c);
                    obtain.writeInt(i);
                    if (notification != null) {
                        obtain.writeInt(1);
                        notification.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.f7931c.transact(12, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.k0.b
            public void a(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f7929c);
                    obtain.writeInt(z ? 1 : 0);
                    this.f7931c.transact(13, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }
    }
}
