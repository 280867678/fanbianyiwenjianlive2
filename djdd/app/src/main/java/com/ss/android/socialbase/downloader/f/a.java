package com.ss.android.socialbase.downloader.f;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.pgl.sys.ces.out.ISdkLite;
import d.k.a.d.a.d.c;
import d.k.a.d.a.d.e;
import d.k.a.d.a.d.f0;
import d.k.a.d.a.d.l;
import d.k.a.d.a.d.m;
import d.k.a.d.a.d.n;
import d.k.a.d.a.d.o;
import d.k.a.d.a.d.p;
import d.k.a.d.a.d.q;
import d.k.a.d.a.d.u;
import d.k.a.d.a.d.z;

/* compiled from: DownloadAidlTask.java */
/* loaded from: classes.dex */
public interface a extends IInterface {
    /* renamed from: ٌٌٌٌٍٍٍَََِِِِْْْٜٟٟٜٜٝٝ٘ٛٞٞٚٙٚٝٛٝٚٗٚ٘ٞٝ  reason: not valid java name and contains not printable characters */
    private static String m5052(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 37843));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 27357));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 20679));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍٍٍََُِِّٜٟٕٟٟٟٜٔٛٓٙٓٔ٘ٚٞٚٚٓٚ٘ٗٚٓٞٗ  reason: not valid java name and contains not printable characters */
    private static int m5053(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1237335533);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    int a(int i2) throws RemoteException;

    c a() throws RemoteException;

    p a(int i2, int i3) throws RemoteException;

    l b() throws RemoteException;

    f0 c() throws RemoteException;

    c d() throws RemoteException;

    o e() throws RemoteException;

    m f() throws RemoteException;

    z g() throws RemoteException;

    e h() throws RemoteException;

    u i() throws RemoteException;

    p j(int i2) throws RemoteException;

    q j() throws RemoteException;

    n k() throws RemoteException;

    /* compiled from: DownloadAidlTask.java */
    /* renamed from: com.ss.android.socialbase.downloader.f.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC0144a extends Binder implements a {
        public AbstractBinderC0144a() {
            attachInterface(this, m5054("亲げ懲\uffd1亢ぎ糖ﾞ亿す著ﾐ亸す糖ﾌ亾ぞ梅ﾞ亽た社ﾌ亴〓爫ﾐ亦こ敏ﾐ亰す煮ﾍ仿ぐ既ﾛ亴け糖ﾻ亾お暑ﾓ亾ぜ爫ﾾ亸す敏ﾫ亰ぎ渚").intern());
        }

        public static a a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(m5054("亲げ懲\uffd1亢ぎ糖ﾞ亿す著ﾐ亸す糖ﾌ亾ぞ梅ﾞ亽た社ﾌ亴〓爫ﾐ亦こ敏ﾐ亰す煮ﾍ仿ぐ既ﾛ亴け糖ﾻ亾お暑ﾓ亾ぜ爫ﾾ亸す敏ﾫ亰ぎ渚").intern());
            if (queryLocalInterface == null || !(queryLocalInterface instanceof a)) {
                return new C0145a(iBinder);
            }
            return (a) queryLocalInterface;
        }

        /* renamed from: ًًًٍٍَِِِِِّّْْٜٟٕٕٖٜ٘ٝٝ٘ٓٗٞٓٚٞٞٛٞٔٙٗٛٔٞ  reason: not valid java name and contains not printable characters */
        private static String m5054(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 20177));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 12349));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 64045));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍُُُّْْْٕٟٕٕٕٕٜٜٞٚٛٔٗٔٓٝ٘ٞٔٙٗٗٛٚٗٝ٘ٚ  reason: not valid java name and contains not printable characters */
        private static int m5055(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 51124903;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            String intern = m5054("亲げ懲\uffd1亢ぎ糖ﾞ亿す著ﾐ亸す糖ﾌ亾ぞ梅ﾞ亽た社ﾌ亴〓爫ﾐ亦こ敏ﾐ亰す煮ﾍ仿ぐ既ﾛ亴け糖ﾻ亾お暑ﾓ亾ぜ爫ﾾ亸す敏ﾫ亰ぎ渚").intern();
            if (i2 != 1598968902) {
                IBinder iBinder = null;
                switch (i2) {
                    case 1:
                        parcel.enforceInterface(intern);
                        c a2 = a();
                        parcel2.writeNoException();
                        if (a2 != null) {
                            parcel2.writeInt(1);
                            a2.writeToParcel(parcel2, 1);
                        } else {
                            parcel2.writeInt(0);
                        }
                        return true;
                    case 2:
                        parcel.enforceInterface(intern);
                        l b2 = b();
                        parcel2.writeNoException();
                        if (b2 != null) {
                            iBinder = b2.asBinder();
                        }
                        parcel2.writeStrongBinder(iBinder);
                        return true;
                    case 3:
                        parcel.enforceInterface(intern);
                        int a3 = a(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(a3);
                        return true;
                    case 4:
                        parcel.enforceInterface(intern);
                        p a4 = a(parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        if (a4 != null) {
                            iBinder = a4.asBinder();
                        }
                        parcel2.writeStrongBinder(iBinder);
                        return true;
                    case 5:
                        parcel.enforceInterface(intern);
                        p j2 = j(parcel.readInt());
                        parcel2.writeNoException();
                        if (j2 != null) {
                            iBinder = j2.asBinder();
                        }
                        parcel2.writeStrongBinder(iBinder);
                        return true;
                    case 6:
                        parcel.enforceInterface(intern);
                        f0 c2 = c();
                        parcel2.writeNoException();
                        if (c2 != null) {
                            iBinder = c2.asBinder();
                        }
                        parcel2.writeStrongBinder(iBinder);
                        return true;
                    case 7:
                        parcel.enforceInterface(intern);
                        c d2 = d();
                        parcel2.writeNoException();
                        if (d2 != null) {
                            iBinder = d2.asBinder();
                        }
                        parcel2.writeStrongBinder(iBinder);
                        return true;
                    case 8:
                        parcel.enforceInterface(intern);
                        o e2 = e();
                        parcel2.writeNoException();
                        if (e2 != null) {
                            iBinder = e2.asBinder();
                        }
                        parcel2.writeStrongBinder(iBinder);
                        return true;
                    case 9:
                        parcel.enforceInterface(intern);
                        m f2 = f();
                        parcel2.writeNoException();
                        if (f2 != null) {
                            iBinder = f2.asBinder();
                        }
                        parcel2.writeStrongBinder(iBinder);
                        return true;
                    case 10:
                        parcel.enforceInterface(intern);
                        z g2 = g();
                        parcel2.writeNoException();
                        if (g2 != null) {
                            iBinder = g2.asBinder();
                        }
                        parcel2.writeStrongBinder(iBinder);
                        return true;
                    case 11:
                        parcel.enforceInterface(intern);
                        e h2 = h();
                        parcel2.writeNoException();
                        if (h2 != null) {
                            iBinder = h2.asBinder();
                        }
                        parcel2.writeStrongBinder(iBinder);
                        return true;
                    case 12:
                        parcel.enforceInterface(intern);
                        u i4 = i();
                        parcel2.writeNoException();
                        if (i4 != null) {
                            iBinder = i4.asBinder();
                        }
                        parcel2.writeStrongBinder(iBinder);
                        return true;
                    case 13:
                        parcel.enforceInterface(intern);
                        q j3 = j();
                        parcel2.writeNoException();
                        if (j3 != null) {
                            iBinder = j3.asBinder();
                        }
                        parcel2.writeStrongBinder(iBinder);
                        return true;
                    case 14:
                        parcel.enforceInterface(intern);
                        n k2 = k();
                        parcel2.writeNoException();
                        if (k2 != null) {
                            iBinder = k2.asBinder();
                        }
                        parcel2.writeStrongBinder(iBinder);
                        return true;
                    default:
                        return super.onTransact(i2, parcel, parcel2, i3);
                }
            } else {
                parcel2.writeString(intern);
                return true;
            }
        }

        /* compiled from: DownloadAidlTask.java */
        /* renamed from: com.ss.android.socialbase.downloader.f.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0145a implements a {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f5920a;

            C0145a(IBinder iBinder) {
                this.f5920a = iBinder;
            }

            /* renamed from: ًٌٌٌٍٍٍَِِّّّّْْْٕٜٟٟٖٜٙٞٙٞٝٚ٘ٙٗٗٞٚٗٛٛ٘ٗ  reason: not valid java name and contains not printable characters */
            private static String m5056(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 44390));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 50218));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 4850));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ٌٌَُُِّّْْْْٖٖٟٜٕٕٜ٘٘ٞٛ٘ٛ٘٘ٛٝٗٓٚٗٛٔٓٝٔٚٓ  reason: not valid java name and contains not printable characters */
            private static int m5057(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1955610663);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public c a() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5056("괅쑅ኟ\uffd1괕쑙ዜﾞ괈쑎ኀﾐ괏쑎ዜﾌ괉쑉ኛﾞ괊쑈ናﾌ괃쐄ኖﾐ광쑄ኞﾐ괇쑎ኗﾍ굈쑇ኝﾛ괃쑆ዜﾻ괉쑝ኜﾓ괉쑋ኖﾾ괏쑎ኞﾫ괇쑙ኙ").intern());
                    this.f5920a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0 ? c.CREATOR.createFromParcel(obtain2) : null;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f5920a;
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public l b() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5056("괅쑅ኟ\uffd1괕쑙ዜﾞ괈쑎ኀﾐ괏쑎ዜﾌ괉쑉ኛﾞ괊쑈ናﾌ괃쐄ኖﾐ광쑄ኞﾐ괇쑎ኗﾍ굈쑇ኝﾛ괃쑆ዜﾻ괉쑝ኜﾓ괉쑋ኖﾾ괏쑎ኞﾫ괇쑙ኙ").intern());
                    this.f5920a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return l.a.a(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public f0 c() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5056("괅쑅ኟ\uffd1괕쑙ዜﾞ괈쑎ኀﾐ괏쑎ዜﾌ괉쑉ኛﾞ괊쑈ናﾌ괃쐄ኖﾐ광쑄ኞﾐ괇쑎ኗﾍ굈쑇ኝﾛ괃쑆ዜﾻ괉쑝ኜﾓ괉쑋ኖﾾ괏쑎ኞﾫ괇쑙ኙ").intern());
                    this.f5920a.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                    return f0.a.a(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public c d() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5056("괅쑅ኟ\uffd1괕쑙ዜﾞ괈쑎ኀﾐ괏쑎ዜﾌ괉쑉ኛﾞ괊쑈ናﾌ괃쐄ኖﾐ광쑄ኞﾐ괇쑎ኗﾍ굈쑇ኝﾛ괃쑆ዜﾻ괉쑝ኜﾓ괉쑋ኖﾾ괏쑎ኞﾫ괇쑙ኙ").intern());
                    this.f5920a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return c.a.a(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public o e() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5056("괅쑅ኟ\uffd1괕쑙ዜﾞ괈쑎ኀﾐ괏쑎ዜﾌ괉쑉ኛﾞ괊쑈ናﾌ괃쐄ኖﾐ광쑄ኞﾐ괇쑎ኗﾍ굈쑇ኝﾛ괃쑆ዜﾻ괉쑝ኜﾓ괉쑋ኖﾾ괏쑎ኞﾫ괇쑙ኙ").intern());
                    this.f5920a.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                    return o.a.a(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public m f() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5056("괅쑅ኟ\uffd1괕쑙ዜﾞ괈쑎ኀﾐ괏쑎ዜﾌ괉쑉ኛﾞ괊쑈ናﾌ괃쐄ኖﾐ광쑄ኞﾐ괇쑎ኗﾍ굈쑇ኝﾛ괃쑆ዜﾻ괉쑝ኜﾓ괉쑋ኖﾾ괏쑎ኞﾫ괇쑙ኙ").intern());
                    this.f5920a.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                    return m.a.a(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public z g() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5056("괅쑅ኟ\uffd1괕쑙ዜﾞ괈쑎ኀﾐ괏쑎ዜﾌ괉쑉ኛﾞ괊쑈ናﾌ괃쐄ኖﾐ광쑄ኞﾐ괇쑎ኗﾍ굈쑇ኝﾛ괃쑆ዜﾻ괉쑝ኜﾓ괉쑋ኖﾾ괏쑎ኞﾫ괇쑙ኙ").intern());
                    this.f5920a.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                    return z.a.a(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public e h() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5056("괅쑅ኟ\uffd1괕쑙ዜﾞ괈쑎ኀﾐ괏쑎ዜﾌ괉쑉ኛﾞ괊쑈ናﾌ괃쐄ኖﾐ광쑄ኞﾐ괇쑎ኗﾍ굈쑇ኝﾛ괃쑆ዜﾻ괉쑝ኜﾓ괉쑋ኖﾾ괏쑎ኞﾫ괇쑙ኙ").intern());
                    this.f5920a.transact(11, obtain, obtain2, 0);
                    obtain2.readException();
                    return e.a.a(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public u i() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5056("괅쑅ኟ\uffd1괕쑙ዜﾞ괈쑎ኀﾐ괏쑎ዜﾌ괉쑉ኛﾞ괊쑈ናﾌ괃쐄ኖﾐ광쑄ኞﾐ괇쑎ኗﾍ굈쑇ኝﾛ괃쑆ዜﾻ괉쑝ኜﾓ괉쑋ኖﾾ괏쑎ኞﾫ괇쑙ኙ").intern());
                    this.f5920a.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return u.a.a(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public p j(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5056("괅쑅ኟ\uffd1괕쑙ዜﾞ괈쑎ኀﾐ괏쑎ዜﾌ괉쑉ኛﾞ괊쑈ናﾌ괃쐄ኖﾐ광쑄ኞﾐ괇쑎ኗﾍ굈쑇ኝﾛ괃쑆ዜﾻ괉쑝ኜﾓ괉쑋ኖﾾ괏쑎ኞﾫ괇쑙ኙ").intern());
                    obtain.writeInt(i2);
                    this.f5920a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                    return p.a.a(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public n k() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5056("괅쑅ኟ\uffd1괕쑙ዜﾞ괈쑎ኀﾐ괏쑎ዜﾌ괉쑉ኛﾞ괊쑈ናﾌ괃쐄ኖﾐ광쑄ኞﾐ괇쑎ኗﾍ굈쑇ኝﾛ괃쑆ዜﾻ괉쑝ኜﾓ괉쑋ኖﾾ괏쑎ኞﾫ괇쑙ኙ").intern());
                    this.f5920a.transact(14, obtain, obtain2, 0);
                    obtain2.readException();
                    return n.a.a(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public int a(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5056("괅쑅ኟ\uffd1괕쑙ዜﾞ괈쑎ኀﾐ괏쑎ዜﾌ괉쑉ኛﾞ괊쑈ናﾌ괃쐄ኖﾐ광쑄ኞﾐ괇쑎ኗﾍ굈쑇ኝﾛ괃쑆ዜﾻ괉쑝ኜﾓ괉쑋ኖﾾ괏쑎ኞﾫ괇쑙ኙ").intern());
                    obtain.writeInt(i2);
                    this.f5920a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public q j() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5056("괅쑅ኟ\uffd1괕쑙ዜﾞ괈쑎ኀﾐ괏쑎ዜﾌ괉쑉ኛﾞ괊쑈ናﾌ괃쐄ኖﾐ광쑄ኞﾐ괇쑎ኗﾍ굈쑇ኝﾛ괃쑆ዜﾻ괉쑝ኜﾓ괉쑋ኖﾾ괏쑎ኞﾫ괇쑙ኙ").intern());
                    this.f5920a.transact(13, obtain, obtain2, 0);
                    obtain2.readException();
                    return q.a.a(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public p a(int i2, int i3) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5056("괅쑅ኟ\uffd1괕쑙ዜﾞ괈쑎ኀﾐ괏쑎ዜﾌ괉쑉ኛﾞ괊쑈ናﾌ괃쐄ኖﾐ광쑄ኞﾐ괇쑎ኗﾍ굈쑇ኝﾛ괃쑆ዜﾻ괉쑝ኜﾓ괉쑋ኖﾾ괏쑎ኞﾫ괇쑙ኙ").intern());
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    this.f5920a.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    return p.a.a(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }
}
