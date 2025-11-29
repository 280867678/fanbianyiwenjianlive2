package com.liulishuo.filedownloader.p271d;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.p271d.IFileDownloadIPCCallback;

/* renamed from: com.liulishuo.filedownloader.d.b */
/* loaded from: classes2.dex */
public interface IFileDownloadIPCService extends IInterface {
    /* renamed from: a */
    void mo13466a() throws RemoteException;

    /* renamed from: a */
    void mo13464a(int i, Notification notification) throws RemoteException;

    /* renamed from: a */
    void mo13463a(IFileDownloadIPCCallback aVar) throws RemoteException;

    /* renamed from: a */
    void mo13461a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) throws RemoteException;

    /* renamed from: a */
    void mo13460a(boolean z) throws RemoteException;

    /* renamed from: a */
    boolean mo13465a(int i) throws RemoteException;

    /* renamed from: a */
    boolean mo13462a(String str, String str2) throws RemoteException;

    /* renamed from: b */
    void mo13457b(IFileDownloadIPCCallback aVar) throws RemoteException;

    /* renamed from: b */
    boolean mo13459b() throws RemoteException;

    /* renamed from: b */
    boolean mo13458b(int i) throws RemoteException;

    /* renamed from: c */
    long mo13455c(int i) throws RemoteException;

    /* renamed from: c */
    void mo13456c() throws RemoteException;

    /* renamed from: d */
    long mo13454d(int i) throws RemoteException;

    /* renamed from: e */
    byte mo13453e(int i) throws RemoteException;

    /* renamed from: f */
    boolean mo13452f(int i) throws RemoteException;

    /* compiled from: IFileDownloadIPCService.java */
    /* renamed from: com.liulishuo.filedownloader.d.b$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractBinderC4806a extends Binder implements IFileDownloadIPCService {

        /* renamed from: a */
        static final int f27358a = 1;

        /* renamed from: b */
        static final int f27359b = 2;

        /* renamed from: c */
        static final int f27360c = 3;

        /* renamed from: d */
        static final int f27361d = 4;

        /* renamed from: e */
        static final int f27362e = 5;

        /* renamed from: f */
        static final int f27363f = 6;

        /* renamed from: g */
        static final int f27364g = 7;

        /* renamed from: h */
        static final int f27365h = 8;

        /* renamed from: i */
        static final int f27366i = 9;

        /* renamed from: j */
        static final int f27367j = 10;

        /* renamed from: k */
        static final int f27368k = 11;

        /* renamed from: l */
        static final int f27369l = 12;

        /* renamed from: m */
        static final int f27370m = 13;

        /* renamed from: n */
        static final int f27371n = 14;

        /* renamed from: o */
        static final int f27372o = 15;

        /* renamed from: p */
        private static final String f27373p = "com.liulishuo.filedownloader.i.IFileDownloadIPCService";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public AbstractBinderC4806a() {
            attachInterface(this, f27373p);
        }

        /* renamed from: a */
        public static IFileDownloadIPCService m13861a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f27373p);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IFileDownloadIPCService)) {
                return new C4807a(iBinder);
            }
            return (IFileDownloadIPCService) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1598968902) {
                Notification notification = null;
                boolean z = false;
                switch (i) {
                    case 1:
                        parcel.enforceInterface(f27373p);
                        mo13463a(IFileDownloadIPCCallback.AbstractBinderC4804a.m13863a(parcel.readStrongBinder()));
                        return true;
                    case 2:
                        parcel.enforceInterface(f27373p);
                        mo13457b(IFileDownloadIPCCallback.AbstractBinderC4804a.m13863a(parcel.readStrongBinder()));
                        return true;
                    case 3:
                        parcel.enforceInterface(f27373p);
                        boolean a = mo13462a(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(a ? 1 : 0);
                        return true;
                    case 4:
                        parcel.enforceInterface(f27373p);
                        mo13461a(parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0 ? FileDownloadHeader.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0);
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        parcel.enforceInterface(f27373p);
                        boolean a2 = mo13465a(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(a2 ? 1 : 0);
                        return true;
                    case 6:
                        parcel.enforceInterface(f27373p);
                        mo13466a();
                        parcel2.writeNoException();
                        return true;
                    case 7:
                        parcel.enforceInterface(f27373p);
                        boolean b = mo13458b(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(b ? 1 : 0);
                        return true;
                    case 8:
                        parcel.enforceInterface(f27373p);
                        long c = mo13455c(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeLong(c);
                        return true;
                    case 9:
                        parcel.enforceInterface(f27373p);
                        long d = mo13454d(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeLong(d);
                        return true;
                    case 10:
                        parcel.enforceInterface(f27373p);
                        byte e = mo13453e(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeByte(e);
                        return true;
                    case 11:
                        parcel.enforceInterface(f27373p);
                        boolean b2 = mo13459b();
                        parcel2.writeNoException();
                        parcel2.writeInt(b2 ? 1 : 0);
                        return true;
                    case 12:
                        parcel.enforceInterface(f27373p);
                        int readInt = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            notification = (Notification) Notification.CREATOR.createFromParcel(parcel);
                        }
                        mo13464a(readInt, notification);
                        return true;
                    case 13:
                        parcel.enforceInterface(f27373p);
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        mo13460a(z);
                        return true;
                    case 14:
                        parcel.enforceInterface(f27373p);
                        boolean f = mo13452f(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(f ? 1 : 0);
                        return true;
                    case 15:
                        parcel.enforceInterface(f27373p);
                        mo13456c();
                        parcel2.writeNoException();
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
            } else {
                parcel2.writeString(f27373p);
                return true;
            }
        }

        /* compiled from: IFileDownloadIPCService.java */
        /* renamed from: com.liulishuo.filedownloader.d.b$a$a */
        /* loaded from: classes2.dex */
        private static class C4807a implements IFileDownloadIPCService {

            /* renamed from: a */
            private IBinder f27374a;

            /* renamed from: d */
            public String m13860d() {
                return AbstractBinderC4806a.f27373p;
            }

            C4807a(IBinder iBinder) {
                this.f27374a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f27374a;
            }

            @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
            /* renamed from: a */
            public void mo13463a(IFileDownloadIPCCallback aVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4806a.f27373p);
                    obtain.writeStrongBinder(aVar != null ? aVar.asBinder() : null);
                    this.f27374a.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
            /* renamed from: b */
            public void mo13457b(IFileDownloadIPCCallback aVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4806a.f27373p);
                    obtain.writeStrongBinder(aVar != null ? aVar.asBinder() : null);
                    this.f27374a.transact(2, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
            /* renamed from: a */
            public boolean mo13462a(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4806a.f27373p);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    boolean z = false;
                    this.f27374a.transact(3, obtain, obtain2, 0);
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

            @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
            /* renamed from: a */
            public void mo13461a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4806a.f27373p);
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
                    this.f27374a.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
            /* renamed from: a */
            public boolean mo13465a(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4806a.f27373p);
                    obtain.writeInt(i);
                    boolean z = false;
                    this.f27374a.transact(5, obtain, obtain2, 0);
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

            @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
            /* renamed from: a */
            public void mo13466a() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4806a.f27373p);
                    this.f27374a.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
            /* renamed from: b */
            public boolean mo13458b(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4806a.f27373p);
                    obtain.writeInt(i);
                    boolean z = false;
                    this.f27374a.transact(7, obtain, obtain2, 0);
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

            @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
            /* renamed from: c */
            public long mo13455c(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4806a.f27373p);
                    obtain.writeInt(i);
                    this.f27374a.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readLong();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
            /* renamed from: d */
            public long mo13454d(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4806a.f27373p);
                    obtain.writeInt(i);
                    this.f27374a.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readLong();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
            /* renamed from: e */
            public byte mo13453e(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4806a.f27373p);
                    obtain.writeInt(i);
                    this.f27374a.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readByte();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
            /* renamed from: b */
            public boolean mo13459b() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4806a.f27373p);
                    boolean z = false;
                    this.f27374a.transact(11, obtain, obtain2, 0);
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

            @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
            /* renamed from: a */
            public void mo13464a(int i, Notification notification) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4806a.f27373p);
                    obtain.writeInt(i);
                    if (notification != null) {
                        obtain.writeInt(1);
                        notification.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.f27374a.transact(12, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
            /* renamed from: a */
            public void mo13460a(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4806a.f27373p);
                    obtain.writeInt(z ? 1 : 0);
                    this.f27374a.transact(13, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
            /* renamed from: f */
            public boolean mo13452f(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4806a.f27373p);
                    obtain.writeInt(i);
                    boolean z = false;
                    this.f27374a.transact(14, obtain, obtain2, 0);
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

            @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
            /* renamed from: c */
            public void mo13456c() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4806a.f27373p);
                    this.f27374a.transact(15, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }
}
