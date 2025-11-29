package com.ss.android.socialbase.downloader.downloader;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.f.a;
import com.ss.android.socialbase.downloader.f.b;
import com.ss.android.socialbase.downloader.f.c;
import d.k.a.d.a.d.c;
import d.k.a.d.a.d.f0;
import d.k.a.d.a.d.g;
import d.k.a.d.a.d.n;
import d.k.a.d.a.d.p;
import java.util.List;

/* compiled from: IDownloadAidlService.java */
/* loaded from: classes.dex */
public interface j extends IInterface {
    /* renamed from: ًًًًٌٌٍٍٍُُِّّْْٕٖٕٖٖٜٓٙ٘٘ٛٔٝٛٙٙٓٞ٘ٞٚٙٞٓ  reason: not valid java name and contains not printable characters */
    private static int m5030(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1479591895);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٌٍٍََِّّّّٜٟٕٖٖٖٖٕٖٙٚٚٚٝٞ٘ٙٓٞ٘ٞٔٙٔٛٙ  reason: not valid java name and contains not printable characters */
    private static String m5031(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 49170));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 11943));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 3075));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    int a(String str, String str2) throws RemoteException;

    List<c> a(String str) throws RemoteException;

    void a() throws RemoteException;

    void a(int i2) throws RemoteException;

    void a(int i2, int i3) throws RemoteException;

    void a(int i2, int i3, int i4, int i5) throws RemoteException;

    void a(int i2, int i3, int i4, long j2) throws RemoteException;

    void a(int i2, int i3, long j2) throws RemoteException;

    void a(int i2, int i3, p pVar, int i4, boolean z) throws RemoteException;

    void a(int i2, Notification notification) throws RemoteException;

    void a(int i2, f0 f0Var) throws RemoteException;

    void a(int i2, List<b> list) throws RemoteException;

    void a(int i2, boolean z) throws RemoteException;

    void a(com.ss.android.socialbase.downloader.f.a aVar) throws RemoteException;

    void a(b bVar) throws RemoteException;

    void a(g gVar) throws RemoteException;

    void a(List<String> list) throws RemoteException;

    void a(boolean z) throws RemoteException;

    boolean a(c cVar) throws RemoteException;

    long b(int i2) throws RemoteException;

    c b(String str, String str2) throws RemoteException;

    List<c> b(String str) throws RemoteException;

    void b(int i2, int i3, p pVar, int i4, boolean z) throws RemoteException;

    void b(int i2, List<b> list) throws RemoteException;

    boolean b() throws RemoteException;

    boolean b(c cVar) throws RemoteException;

    List<c> c(String str) throws RemoteException;

    boolean c() throws RemoteException;

    boolean c(int i2) throws RemoteException;

    int d(int i2) throws RemoteException;

    List<c> d(String str) throws RemoteException;

    void d() throws RemoteException;

    void e(int i2) throws RemoteException;

    boolean f(int i2) throws RemoteException;

    c g(int i2) throws RemoteException;

    List<b> h(int i2) throws RemoteException;

    void i(int i2) throws RemoteException;

    void j(int i2) throws RemoteException;

    int k(int i2) throws RemoteException;

    boolean l(int i2) throws RemoteException;

    void m(int i2) throws RemoteException;

    boolean n(int i2) throws RemoteException;

    f0 o(int i2) throws RemoteException;

    void p(int i2) throws RemoteException;

    d.k.a.d.a.d.c q(int i2) throws RemoteException;

    void r(int i2) throws RemoteException;

    n t(int i2) throws RemoteException;

    boolean u(int i2) throws RemoteException;

    void w(int i2) throws RemoteException;

    /* compiled from: IDownloadAidlService.java */
    /* loaded from: classes.dex */
    public static abstract class a extends Binder implements j {
        public a() {
            attachInterface(this, m5033("䶀\ue890都\uffd1䶐\ue88c邾ﾞ䶍\ue89b郢ﾐ䶊\ue89b邾ﾌ䶌\ue89c郹ﾞ䶏\ue89d郱ﾌ䶆\ue8d1郴ﾐ䶔\ue891郼ﾐ䶂\ue89b郵ﾍ䷍\ue89b郿ﾈ䶍\ue893郿ﾞ䶇\ue89a郢\uffd1䶪\ue8bb郿ﾈ䶍\ue893郿ﾞ䶇\ue8be郹ﾛ䶏\ue8ac郵ﾍ䶕\ue896郳ﾚ").intern());
        }

        public static j a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(m5033("䶀\ue890都\uffd1䶐\ue88c邾ﾞ䶍\ue89b郢ﾐ䶊\ue89b邾ﾌ䶌\ue89c郹ﾞ䶏\ue89d郱ﾌ䶆\ue8d1郴ﾐ䶔\ue891郼ﾐ䶂\ue89b郵ﾍ䷍\ue89b郿ﾈ䶍\ue893郿ﾞ䶇\ue89a郢\uffd1䶪\ue8bb郿ﾈ䶍\ue893郿ﾞ䶇\ue8be郹ﾛ䶏\ue8ac郵ﾍ䶕\ue896郳ﾚ").intern());
            if (queryLocalInterface == null || !(queryLocalInterface instanceof j)) {
                return new C0143a(iBinder);
            }
            return (j) queryLocalInterface;
        }

        /* renamed from: ًًًٌٍٍٍَََِِّّْٜٖٜٟٟٕٟٕٚٓٗٝٙٞٓٓٗٔٓٛٛٚ٘ٓٔ  reason: not valid java name and contains not printable characters */
        private static int m5032(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1029274693;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٌَََُُُِّّْْٖٕٕٕٟٖٛٚٔٛٚٙٞٙٚٔٓٚٞٛٛٓٝ  reason: not valid java name and contains not printable characters */
        private static String m5033(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 19939));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 59647));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 37008));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            String intern = m5033("䶀\ue890都\uffd1䶐\ue88c邾ﾞ䶍\ue89b郢ﾐ䶊\ue89b邾ﾌ䶌\ue89c郹ﾞ䶏\ue89d郱ﾌ䶆\ue8d1郴ﾐ䶔\ue891郼ﾐ䶂\ue89b郵ﾍ䷍\ue89b郿ﾈ䶍\ue893郿ﾞ䶇\ue89a郢\uffd1䶪\ue8bb郿ﾈ䶍\ue893郿ﾞ䶇\ue8be郹ﾛ䶏\ue8ac郵ﾍ䶕\ue896郳ﾚ").intern();
            if (i2 != 1598968902) {
                boolean z = false;
                c cVar = null;
                IBinder iBinder = null;
                IBinder iBinder2 = null;
                IBinder iBinder3 = null;
                c cVar2 = null;
                b bVar = null;
                Notification notification = null;
                switch (i2) {
                    case 1:
                        parcel.enforceInterface(intern);
                        a(a.AbstractBinderC0144a.a(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 2:
                        parcel.enforceInterface(intern);
                        a(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        parcel.enforceInterface(intern);
                        j(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        parcel.enforceInterface(intern);
                        boolean c2 = c(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(c2 ? 1 : 0);
                        return true;
                    case 5:
                        parcel.enforceInterface(intern);
                        i(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 6:
                        parcel.enforceInterface(intern);
                        e(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 7:
                        parcel.enforceInterface(intern);
                        a();
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        parcel.enforceInterface(intern);
                        long b2 = b(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeLong(b2);
                        return true;
                    case 9:
                        parcel.enforceInterface(intern);
                        int d2 = d(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(d2);
                        return true;
                    case 10:
                        parcel.enforceInterface(intern);
                        boolean f2 = f(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(f2 ? 1 : 0);
                        return true;
                    case 11:
                        parcel.enforceInterface(intern);
                        c g2 = g(parcel.readInt());
                        parcel2.writeNoException();
                        if (g2 != null) {
                            parcel2.writeInt(1);
                            g2.writeToParcel(parcel2, 1);
                        } else {
                            parcel2.writeInt(0);
                        }
                        return true;
                    case 12:
                        parcel.enforceInterface(intern);
                        List<b> h2 = h(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeTypedList(h2);
                        return true;
                    case 13:
                        parcel.enforceInterface(intern);
                        int a2 = a(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(a2);
                        return true;
                    case 14:
                        parcel.enforceInterface(intern);
                        c b3 = b(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        if (b3 != null) {
                            parcel2.writeInt(1);
                            b3.writeToParcel(parcel2, 1);
                        } else {
                            parcel2.writeInt(0);
                        }
                        return true;
                    case 15:
                        parcel.enforceInterface(intern);
                        List<c> a3 = a(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeTypedList(a3);
                        return true;
                    case 16:
                        parcel.enforceInterface(intern);
                        List<c> b4 = b(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeTypedList(b4);
                        return true;
                    case 17:
                        parcel.enforceInterface(intern);
                        List<c> c3 = c(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeTypedList(c3);
                        return true;
                    case 18:
                        parcel.enforceInterface(intern);
                        a(parcel.createStringArrayList());
                        parcel2.writeNoException();
                        return true;
                    case 19:
                        parcel.enforceInterface(intern);
                        p(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 20:
                        parcel.enforceInterface(intern);
                        r(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 21:
                        parcel.enforceInterface(intern);
                        b(parcel.readInt(), parcel.readInt(), p.a.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                        parcel2.writeNoException();
                        return true;
                    case 22:
                        parcel.enforceInterface(intern);
                        a(parcel.readInt(), parcel.readInt(), p.a.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                        parcel2.writeNoException();
                        return true;
                    case 23:
                        parcel.enforceInterface(intern);
                        if (parcel.readInt() != 0) {
                            cVar = c.CREATOR.createFromParcel(parcel);
                        }
                        boolean a4 = a(cVar);
                        parcel2.writeNoException();
                        parcel2.writeInt(a4 ? 1 : 0);
                        return true;
                    case 24:
                        parcel.enforceInterface(intern);
                        int readInt = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            notification = (Notification) Notification.CREATOR.createFromParcel(parcel);
                        }
                        a(readInt, notification);
                        return true;
                    case 25:
                        parcel.enforceInterface(intern);
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        a(z);
                        return true;
                    case 26:
                        parcel.enforceInterface(intern);
                        boolean b5 = b();
                        parcel2.writeNoException();
                        parcel2.writeInt(b5 ? 1 : 0);
                        return true;
                    case 27:
                        parcel.enforceInterface(intern);
                        List<c> d3 = d(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeTypedList(d3);
                        return true;
                    case 28:
                        parcel.enforceInterface(intern);
                        boolean u = u(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(u ? 1 : 0);
                        return true;
                    case 29:
                        parcel.enforceInterface(intern);
                        w(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 30:
                        parcel.enforceInterface(intern);
                        boolean c4 = c();
                        parcel2.writeNoException();
                        parcel2.writeInt(c4 ? 1 : 0);
                        return true;
                    case 31:
                        parcel.enforceInterface(intern);
                        int readInt2 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        a(readInt2, z);
                        parcel2.writeNoException();
                        return true;
                    case 32:
                        parcel.enforceInterface(intern);
                        int k2 = k(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(k2);
                        return true;
                    case 33:
                        parcel.enforceInterface(intern);
                        if (parcel.readInt() != 0) {
                            bVar = b.CREATOR.createFromParcel(parcel);
                        }
                        a(bVar);
                        parcel2.writeNoException();
                        return true;
                    case 34:
                        parcel.enforceInterface(intern);
                        if (parcel.readInt() != 0) {
                            cVar2 = c.CREATOR.createFromParcel(parcel);
                        }
                        boolean b6 = b(cVar2);
                        parcel2.writeNoException();
                        parcel2.writeInt(b6 ? 1 : 0);
                        return true;
                    case 35:
                        parcel.enforceInterface(intern);
                        boolean l = l(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(l ? 1 : 0);
                        return true;
                    case 36:
                        parcel.enforceInterface(intern);
                        m(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 37:
                        parcel.enforceInterface(intern);
                        a(parcel.readInt(), parcel.readInt(), parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 38:
                        parcel.enforceInterface(intern);
                        a(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 39:
                        parcel.enforceInterface(intern);
                        a(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 40:
                        parcel.enforceInterface(intern);
                        boolean n = n(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(n ? 1 : 0);
                        return true;
                    case 41:
                        parcel.enforceInterface(intern);
                        d();
                        parcel2.writeNoException();
                        return true;
                    case 42:
                        parcel.enforceInterface(intern);
                        b(parcel.readInt(), parcel.createTypedArrayList(b.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 43:
                        parcel.enforceInterface(intern);
                        a(parcel.readInt(), parcel.createTypedArrayList(b.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 44:
                        parcel.enforceInterface(intern);
                        a(g.a.a(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 45:
                        parcel.enforceInterface(intern);
                        a(parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 46:
                        parcel.enforceInterface(intern);
                        f0 o = o(parcel.readInt());
                        parcel2.writeNoException();
                        if (o != null) {
                            iBinder3 = o.asBinder();
                        }
                        parcel2.writeStrongBinder(iBinder3);
                        return true;
                    case 47:
                        parcel.enforceInterface(intern);
                        d.k.a.d.a.d.c q = q(parcel.readInt());
                        parcel2.writeNoException();
                        if (q != null) {
                            iBinder2 = q.asBinder();
                        }
                        parcel2.writeStrongBinder(iBinder2);
                        return true;
                    case 48:
                        parcel.enforceInterface(intern);
                        a(parcel.readInt(), f0.a.a(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 49:
                        parcel.enforceInterface(intern);
                        n t = t(parcel.readInt());
                        parcel2.writeNoException();
                        if (t != null) {
                            iBinder = t.asBinder();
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

        /* compiled from: IDownloadAidlService.java */
        /* renamed from: com.ss.android.socialbase.downloader.downloader.j$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0143a implements j {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f5919a;

            C0143a(IBinder iBinder) {
                this.f5919a = iBinder;
            }

            /* renamed from: ًٍٍٍٍَََُُُُِِِّْْٖٕٕٕٜٟٖٕٙٓٞ٘ٗٞٝٔٝٛٞٔٚٙ  reason: not valid java name and contains not printable characters */
            private static String m5034(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 27966));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 6823));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 37662));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٍٍٍِِِِّّْْٕٕٜٖٜٟٟٖٟٙٝٗٚ٘٘ٞٙٔٔٙٙٗٝٞٙٚٙٔ  reason: not valid java name and contains not printable characters */
            private static int m5035(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 813817134;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void a(com.ss.android.socialbase.downloader.f.a aVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeStrongBinder(aVar != null ? aVar.asBinder() : null);
                    this.f5919a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f5919a;
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public long b(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    this.f5919a.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readLong();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public boolean c(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    boolean z = false;
                    this.f5919a.transact(4, obtain, obtain2, 0);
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

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public int d(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    this.f5919a.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void e(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    this.f5919a.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public boolean f(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    boolean z = false;
                    this.f5919a.transact(10, obtain, obtain2, 0);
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

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public c g(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    this.f5919a.transact(11, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0 ? c.CREATOR.createFromParcel(obtain2) : null;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public List<b> h(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    this.f5919a.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createTypedArrayList(b.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void i(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    this.f5919a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void j(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    this.f5919a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public int k(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    this.f5919a.transact(32, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public boolean l(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    boolean z = false;
                    this.f5919a.transact(35, obtain, obtain2, 0);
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

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void m(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    this.f5919a.transact(36, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public boolean n(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    boolean z = false;
                    this.f5919a.transact(40, obtain, obtain2, 0);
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

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public f0 o(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    this.f5919a.transact(46, obtain, obtain2, 0);
                    obtain2.readException();
                    return f0.a.a(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void p(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    this.f5919a.transact(19, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public d.k.a.d.a.d.c q(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    this.f5919a.transact(47, obtain, obtain2, 0);
                    obtain2.readException();
                    return c.a.a(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void r(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    this.f5919a.transact(20, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public n t(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    this.f5919a.transact(49, obtain, obtain2, 0);
                    obtain2.readException();
                    return n.a.a(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public boolean u(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    boolean z = false;
                    this.f5919a.transact(28, obtain, obtain2, 0);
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

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void w(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    this.f5919a.transact(29, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void a(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    this.f5919a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public com.ss.android.socialbase.downloader.f.c b(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    this.f5919a.transact(14, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0 ? com.ss.android.socialbase.downloader.f.c.CREATOR.createFromParcel(obtain2) : null;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public List<com.ss.android.socialbase.downloader.f.c> c(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeString(str);
                    this.f5919a.transact(17, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createTypedArrayList(com.ss.android.socialbase.downloader.f.c.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public List<com.ss.android.socialbase.downloader.f.c> d(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeString(str);
                    this.f5919a.transact(27, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createTypedArrayList(com.ss.android.socialbase.downloader.f.c.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void a() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    this.f5919a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public boolean c() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    boolean z = false;
                    this.f5919a.transact(30, obtain, obtain2, 0);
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

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void d() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    this.f5919a.transact(41, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public List<com.ss.android.socialbase.downloader.f.c> b(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeString(str);
                    this.f5919a.transact(16, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createTypedArrayList(com.ss.android.socialbase.downloader.f.c.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public int a(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    this.f5919a.transact(13, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void b(int i2, int i3, p pVar, int i4, boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    obtain.writeStrongBinder(pVar != null ? pVar.asBinder() : null);
                    obtain.writeInt(i4);
                    obtain.writeInt(z ? 1 : 0);
                    this.f5919a.transact(21, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public List<com.ss.android.socialbase.downloader.f.c> a(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeString(str);
                    this.f5919a.transact(15, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createTypedArrayList(com.ss.android.socialbase.downloader.f.c.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public boolean b() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    boolean z = false;
                    this.f5919a.transact(26, obtain, obtain2, 0);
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

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void a(List<String> list) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeStringList(list);
                    this.f5919a.transact(18, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public boolean b(com.ss.android.socialbase.downloader.f.c cVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    boolean z = true;
                    if (cVar != null) {
                        obtain.writeInt(1);
                        cVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.f5919a.transact(34, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() == 0) {
                        z = false;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void a(int i2, int i3, p pVar, int i4, boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    obtain.writeStrongBinder(pVar != null ? pVar.asBinder() : null);
                    obtain.writeInt(i4);
                    obtain.writeInt(z ? 1 : 0);
                    this.f5919a.transact(22, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void b(int i2, List<b> list) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    obtain.writeTypedList(list);
                    this.f5919a.transact(42, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public boolean a(com.ss.android.socialbase.downloader.f.c cVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    boolean z = true;
                    if (cVar != null) {
                        obtain.writeInt(1);
                        cVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.f5919a.transact(23, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() == 0) {
                        z = false;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void a(int i2, Notification notification) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    if (notification != null) {
                        obtain.writeInt(1);
                        notification.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.f5919a.transact(24, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void a(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(z ? 1 : 0);
                    this.f5919a.transact(25, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void a(int i2, boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    obtain.writeInt(z ? 1 : 0);
                    this.f5919a.transact(31, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void a(b bVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    if (bVar != null) {
                        obtain.writeInt(1);
                        bVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.f5919a.transact(33, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void a(int i2, int i3, long j2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    obtain.writeLong(j2);
                    this.f5919a.transact(37, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void a(int i2, int i3, int i4, long j2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    obtain.writeInt(i4);
                    obtain.writeLong(j2);
                    this.f5919a.transact(38, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void a(int i2, int i3, int i4, int i5) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    obtain.writeInt(i4);
                    obtain.writeInt(i5);
                    this.f5919a.transact(39, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void a(int i2, List<b> list) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    obtain.writeTypedList(list);
                    this.f5919a.transact(43, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void a(g gVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeStrongBinder(gVar != null ? gVar.asBinder() : null);
                    this.f5919a.transact(44, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void a(int i2, int i3) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    this.f5919a.transact(45, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.downloader.j
            public void a(int i2, f0 f0Var) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m5034("浝\u1ac8鍳\uffd1浍\u1ad4錰ﾞ浐\u1ac3鍬ﾐ浗\u1ac3錰ﾌ浑\u1ac4鍷ﾞ浒\u1ac5鍿ﾌ浛᪉鍺ﾐ浉\u1ac9鍲ﾐ浟\u1ac3鍻ﾍ洐\u1ac3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ac2鍬\uffd1海\u1ae3鍱ﾈ浐\u1acb鍱ﾞ浚\u1ae6鍷ﾛ浒\u1af4鍻ﾍ浈\u1ace鍽ﾚ").intern());
                    obtain.writeInt(i2);
                    obtain.writeStrongBinder(f0Var != null ? f0Var.asBinder() : null);
                    this.f5919a.transact(48, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }
}
