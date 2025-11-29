package com.liulishuo.filedownloader.p247d;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.p247d.IFileDownloadIPCCallback;

/* renamed from: com.liulishuo.filedownloader.d.b */
/* loaded from: classes2.dex */
public interface IFileDownloadIPCService extends IInterface {
    /* renamed from: a */
    void mo11064a() throws RemoteException;

    /* renamed from: a */
    void mo11062a(int i, Notification notification) throws RemoteException;

    /* renamed from: a */
    void mo11061a(IFileDownloadIPCCallback aVar) throws RemoteException;

    /* renamed from: a */
    void mo11059a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) throws RemoteException;

    /* renamed from: a */
    void mo11058a(boolean z) throws RemoteException;

    /* renamed from: a */
    boolean mo11063a(int i) throws RemoteException;

    /* renamed from: a */
    boolean mo11060a(String str, String str2) throws RemoteException;

    /* renamed from: b */
    void mo11055b(IFileDownloadIPCCallback aVar) throws RemoteException;

    /* renamed from: b */
    boolean mo11057b() throws RemoteException;

    /* renamed from: b */
    boolean mo11056b(int i) throws RemoteException;

    /* renamed from: c */
    long mo11053c(int i) throws RemoteException;

    /* renamed from: c */
    void mo11054c() throws RemoteException;

    /* renamed from: d */
    long mo11052d(int i) throws RemoteException;

    /* renamed from: e */
    byte mo11051e(int i) throws RemoteException;

    /* renamed from: f */
    boolean mo11050f(int i) throws RemoteException;

    /* compiled from: IFileDownloadIPCService.java */
    /* renamed from: com.liulishuo.filedownloader.d.b$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractBinderC4417a extends Binder implements IFileDownloadIPCService {

        /* renamed from: a */
        static final int f25174a = 1;

        /* renamed from: b */
        static final int f25175b = 2;

        /* renamed from: c */
        static final int f25176c = 3;

        /* renamed from: d */
        static final int f25177d = 4;

        /* renamed from: e */
        static final int f25178e = 5;

        /* renamed from: f */
        static final int f25179f = 6;

        /* renamed from: g */
        static final int f25180g = 7;

        /* renamed from: h */
        static final int f25181h = 8;

        /* renamed from: i */
        static final int f25182i = 9;

        /* renamed from: j */
        static final int f25183j = 10;

        /* renamed from: k */
        static final int f25184k = 11;

        /* renamed from: l */
        static final int f25185l = 12;

        /* renamed from: m */
        static final int f25186m = 13;

        /* renamed from: n */
        static final int f25187n = 14;

        /* renamed from: o */
        static final int f25188o = 15;

        /* renamed from: p */
        private static final String f25189p = "com.liulishuo.filedownloader.i.IFileDownloadIPCService";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public AbstractBinderC4417a() {
            attachInterface(this, f25189p);
        }

        /* renamed from: a */
        public static IFileDownloadIPCService m11459a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f25189p);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IFileDownloadIPCService)) {
                return new C4418a(iBinder);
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
                        parcel.enforceInterface(f25189p);
                        mo11061a(IFileDownloadIPCCallback.AbstractBinderC4415a.m11461a(parcel.readStrongBinder()));
                        return true;
                    case 2:
                        parcel.enforceInterface(f25189p);
                        mo11055b(IFileDownloadIPCCallback.AbstractBinderC4415a.m11461a(parcel.readStrongBinder()));
                        return true;
                    case 3:
                        parcel.enforceInterface(f25189p);
                        boolean a = mo11060a(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(a ? 1 : 0);
                        return true;
                    case 4:
                        parcel.enforceInterface(f25189p);
                        mo11059a(parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0 ? FileDownloadHeader.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0);
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        parcel.enforceInterface(f25189p);
                        boolean a2 = mo11063a(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(a2 ? 1 : 0);
                        return true;
                    case 6:
                        parcel.enforceInterface(f25189p);
                        mo11064a();
                        parcel2.writeNoException();
                        return true;
                    case 7:
                        parcel.enforceInterface(f25189p);
                        boolean b = mo11056b(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(b ? 1 : 0);
                        return true;
                    case 8:
                        parcel.enforceInterface(f25189p);
                        long c = mo11053c(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeLong(c);
                        return true;
                    case 9:
                        parcel.enforceInterface(f25189p);
                        long d = mo11052d(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeLong(d);
                        return true;
                    case 10:
                        parcel.enforceInterface(f25189p);
                        byte e = mo11051e(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeByte(e);
                        return true;
                    case 11:
                        parcel.enforceInterface(f25189p);
                        boolean b2 = mo11057b();
                        parcel2.writeNoException();
                        parcel2.writeInt(b2 ? 1 : 0);
                        return true;
                    case 12:
                        parcel.enforceInterface(f25189p);
                        int readInt = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            notification = (Notification) Notification.CREATOR.createFromParcel(parcel);
                        }
                        mo11062a(readInt, notification);
                        return true;
                    case 13:
                        parcel.enforceInterface(f25189p);
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        mo11058a(z);
                        return true;
                    case 14:
                        parcel.enforceInterface(f25189p);
                        boolean f = mo11050f(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(f ? 1 : 0);
                        return true;
                    case 15:
                        parcel.enforceInterface(f25189p);
                        mo11054c();
                        parcel2.writeNoException();
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
            } else {
                parcel2.writeString(f25189p);
                return true;
            }
        }

        /* compiled from: IFileDownloadIPCService.java */
        /* renamed from: com.liulishuo.filedownloader.d.b$a$a */
        /* loaded from: classes2.dex */
        private static class C4418a implements IFileDownloadIPCService {

            /* renamed from: a */
            private IBinder f25190a;

            /* renamed from: d */
            public String m11458d() {
                return AbstractBinderC4417a.f25189p;
            }

            C4418a(IBinder iBinder) {
                this.f25190a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f25190a;
            }

            @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
            /* renamed from: a */
            public void mo11061a(IFileDownloadIPCCallback aVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4417a.f25189p);
                    obtain.writeStrongBinder(aVar != null ? aVar.asBinder() : null);
                    this.f25190a.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
            /* renamed from: b */
            public void mo11055b(IFileDownloadIPCCallback aVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4417a.f25189p);
                    obtain.writeStrongBinder(aVar != null ? aVar.asBinder() : null);
                    this.f25190a.transact(2, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
            /* renamed from: a */
            public boolean mo11060a(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4417a.f25189p);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    boolean z = false;
                    this.f25190a.transact(3, obtain, obtain2, 0);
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

            @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
            /* renamed from: a */
            public void mo11059a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4417a.f25189p);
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
                    this.f25190a.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
            /* renamed from: a */
            public boolean mo11063a(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4417a.f25189p);
                    obtain.writeInt(i);
                    boolean z = false;
                    this.f25190a.transact(5, obtain, obtain2, 0);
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

            @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
            /* renamed from: a */
            public void mo11064a() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4417a.f25189p);
                    this.f25190a.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
            /* renamed from: b */
            public boolean mo11056b(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4417a.f25189p);
                    obtain.writeInt(i);
                    boolean z = false;
                    this.f25190a.transact(7, obtain, obtain2, 0);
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

            @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
            /* renamed from: c */
            public long mo11053c(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4417a.f25189p);
                    obtain.writeInt(i);
                    this.f25190a.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readLong();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
            /* renamed from: d */
            public long mo11052d(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4417a.f25189p);
                    obtain.writeInt(i);
                    this.f25190a.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readLong();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
            /* renamed from: e */
            public byte mo11051e(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4417a.f25189p);
                    obtain.writeInt(i);
                    this.f25190a.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readByte();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
            /* renamed from: b */
            public boolean mo11057b() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4417a.f25189p);
                    boolean z = false;
                    this.f25190a.transact(11, obtain, obtain2, 0);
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

            @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
            /* renamed from: a */
            public void mo11062a(int i, Notification notification) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4417a.f25189p);
                    obtain.writeInt(i);
                    if (notification != null) {
                        obtain.writeInt(1);
                        notification.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.f25190a.transact(12, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
            /* renamed from: a */
            public void mo11058a(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4417a.f25189p);
                    obtain.writeInt(z ? 1 : 0);
                    this.f25190a.transact(13, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
            /* renamed from: f */
            public boolean mo11050f(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4417a.f25189p);
                    obtain.writeInt(i);
                    boolean z = false;
                    this.f25190a.transact(14, obtain, obtain2, 0);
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

            @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
            /* renamed from: c */
            public void mo11054c() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC4417a.f25189p);
                    this.f25190a.transact(15, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }
}
