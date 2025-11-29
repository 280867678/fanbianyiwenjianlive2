package com.bytedance.sdk.openadsdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public interface ITTAppDownloadListener extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class Stub extends Binder implements ITTAppDownloadListener {

        /* loaded from: classes.dex */
        private static class a implements ITTAppDownloadListener {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f1524a;

            a(IBinder iBinder) {
                this.f1524a = iBinder;
            }

            /* renamed from: ًٌٍََُُُّّْٖٜٜٕٟٚٞٓٚٚٝٚٓٗٝٚٞٛٞٗٛٙٙٝٝٗٛٓٓ  reason: not valid java name and contains not printable characters */
            private static String m767(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 63712));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 10983));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 30316));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٌٌٌٌٍََُُُِّْْْْْْٟٕٜٟٜٖٟٞٓٗٝٞٗٗٛٚٚ٘ٓٓ  reason: not valid java name and contains not printable characters */
            private static int m768(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1836909381;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1524a;
            }

            @Override // com.bytedance.sdk.openadsdk.ITTAppDownloadListener
            public void onDownloadActive(long j2, long j3, String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m767("\uf883⪈瘁\uffd1\uf882⪞瘘ﾚ\uf884⪆瘂ﾜ\uf885⫉瘟ﾛ\uf88b⫉瘃ﾏ\uf885⪉瘍ﾛ\uf893⪃瘇\uffd1\uf8a9⪳瘸ﾾ\uf890⪗瘨ﾐ\uf897⪉瘀ﾐ\uf881⪃瘠ﾖ\uf893⪓瘉ﾑ\uf885⪕").intern());
                    obtain.writeLong(j2);
                    obtain.writeLong(j3);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    this.f1524a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ITTAppDownloadListener
            public void onDownloadFailed(long j2, long j3, String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m767("\uf883⪈瘁\uffd1\uf882⪞瘘ﾚ\uf884⪆瘂ﾜ\uf885⫉瘟ﾛ\uf88b⫉瘃ﾏ\uf885⪉瘍ﾛ\uf893⪃瘇\uffd1\uf8a9⪳瘸ﾾ\uf890⪗瘨ﾐ\uf897⪉瘀ﾐ\uf881⪃瘠ﾖ\uf893⪓瘉ﾑ\uf885⪕").intern());
                    obtain.writeLong(j2);
                    obtain.writeLong(j3);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    this.f1524a.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ITTAppDownloadListener
            public void onDownloadFinished(long j2, String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m767("\uf883⪈瘁\uffd1\uf882⪞瘘ﾚ\uf884⪆瘂ﾜ\uf885⫉瘟ﾛ\uf88b⫉瘃ﾏ\uf885⪉瘍ﾛ\uf893⪃瘇\uffd1\uf8a9⪳瘸ﾾ\uf890⪗瘨ﾐ\uf897⪉瘀ﾐ\uf881⪃瘠ﾖ\uf893⪓瘉ﾑ\uf885⪕").intern());
                    obtain.writeLong(j2);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    this.f1524a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ITTAppDownloadListener
            public void onDownloadPaused(long j2, long j3, String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m767("\uf883⪈瘁\uffd1\uf882⪞瘘ﾚ\uf884⪆瘂ﾜ\uf885⫉瘟ﾛ\uf88b⫉瘃ﾏ\uf885⪉瘍ﾛ\uf893⪃瘇\uffd1\uf8a9⪳瘸ﾾ\uf890⪗瘨ﾐ\uf897⪉瘀ﾐ\uf881⪃瘠ﾖ\uf893⪓瘉ﾑ\uf885⪕").intern());
                    obtain.writeLong(j2);
                    obtain.writeLong(j3);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    this.f1524a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ITTAppDownloadListener
            public void onIdle() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m767("\uf883⪈瘁\uffd1\uf882⪞瘘ﾚ\uf884⪆瘂ﾜ\uf885⫉瘟ﾛ\uf88b⫉瘃ﾏ\uf885⪉瘍ﾛ\uf893⪃瘇\uffd1\uf8a9⪳瘸ﾾ\uf890⪗瘨ﾐ\uf897⪉瘀ﾐ\uf881⪃瘠ﾖ\uf893⪓瘉ﾑ\uf885⪕").intern());
                    this.f1524a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ITTAppDownloadListener
            public void onInstalled(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m767("\uf883⪈瘁\uffd1\uf882⪞瘘ﾚ\uf884⪆瘂ﾜ\uf885⫉瘟ﾛ\uf88b⫉瘃ﾏ\uf885⪉瘍ﾛ\uf893⪃瘇\uffd1\uf8a9⪳瘸ﾾ\uf890⪗瘨ﾐ\uf897⪉瘀ﾐ\uf881⪃瘠ﾖ\uf893⪓瘉ﾑ\uf885⪕").intern());
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    this.f1524a.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, m765("갵妶餰\uffd1갴妠餩ﾚ갲妸餳ﾜ갳姷餮ﾛ갽姷餲ﾏ갳妷餼ﾛ갥妽餶\uffd1갟妍餉ﾾ갦妩餙ﾐ갡妷餱ﾐ갷妽餑ﾖ갥妭餸ﾑ갳妫").intern());
        }

        public static ITTAppDownloadListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(m765("갵妶餰\uffd1갴妠餩ﾚ갲妸餳ﾜ갳姷餮ﾛ갽姷餲ﾏ갳妷餼ﾛ갥妽餶\uffd1갟妍餉ﾾ갦妩餙ﾐ갡妷餱ﾐ갷妽餑ﾖ갥妭餸ﾑ갳妫").intern());
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ITTAppDownloadListener)) {
                return new a(iBinder);
            }
            return (ITTAppDownloadListener) queryLocalInterface;
        }

        /* renamed from: ًًًٌٍٍٍٍَََُُُِِّّّٜٖٟٜٛٓٞٔ٘ٔٗٚٛٓٗٗٙٛٗ٘ٞ  reason: not valid java name and contains not printable characters */
        private static String m765(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 44118));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 23001));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 39261));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٍَََُُُِِِِِّٜٖٖٖٖٕٟٛٓٙٙٞٚٚٛٚٚٞٓٚٔٗٗٞٝٔٔ  reason: not valid java name and contains not printable characters */
        private static int m766(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1729079687;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            String intern = m765("갵妶餰\uffd1갴妠餩ﾚ갲妸餳ﾜ갳姷餮ﾛ갽姷餲ﾏ갳妷餼ﾛ갥妽餶\uffd1갟妍餉ﾾ갦妩餙ﾐ갡妷餱ﾐ갷妽餑ﾖ갥妭餸ﾑ갳妫").intern();
            if (i2 != 1598968902) {
                switch (i2) {
                    case 1:
                        parcel.enforceInterface(intern);
                        onIdle();
                        parcel2.writeNoException();
                        return true;
                    case 2:
                        parcel.enforceInterface(intern);
                        onDownloadActive(parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        parcel.enforceInterface(intern);
                        onDownloadPaused(parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        parcel.enforceInterface(intern);
                        onDownloadFailed(parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        parcel.enforceInterface(intern);
                        onDownloadFinished(parcel.readLong(), parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 6:
                        parcel.enforceInterface(intern);
                        onInstalled(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    default:
                        return super.onTransact(i2, parcel, parcel2, i3);
                }
            } else {
                parcel2.writeString(intern);
                return true;
            }
        }
    }

    /* renamed from: ٌٌٌٍٍََُِِِِِّّْْٖٖٟٖٜٕٔٞٞٞٝٝٝٚٗٙٙٙٝٙٛٚٛ  reason: not valid java name and contains not printable characters */
    private static int m763(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1411834711;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٌٍٍََُُِِّْْْٖٜٖٕٟٕٕٖٖٕٖٛٛٙٔٚٛٝ٘ٝ٘ٛ  reason: not valid java name and contains not printable characters */
    private static String m764(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 34996));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 18845));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 56162));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    void onDownloadActive(long j2, long j3, String str, String str2) throws RemoteException;

    void onDownloadFailed(long j2, long j3, String str, String str2) throws RemoteException;

    void onDownloadFinished(long j2, String str, String str2) throws RemoteException;

    void onDownloadPaused(long j2, long j3, String str, String str2) throws RemoteException;

    void onIdle() throws RemoteException;

    void onInstalled(String str, String str2) throws RemoteException;
}
