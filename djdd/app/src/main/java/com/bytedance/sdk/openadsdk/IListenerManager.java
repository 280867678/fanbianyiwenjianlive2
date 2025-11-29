package com.bytedance.sdk.openadsdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.ICommonDialogListener;
import com.bytedance.sdk.openadsdk.ICommonPermissionListener;
import com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener;
import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;
import com.bytedance.sdk.openadsdk.ITTAppDownloadListener;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public interface IListenerManager extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class Stub extends Binder implements IListenerManager {

        /* loaded from: classes.dex */
        private static class a implements IListenerManager {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f1522a;

            a(IBinder iBinder) {
                this.f1522a = iBinder;
            }

            /* renamed from: ًًًًٌٍََََُُُِِّّٟٟٟٕٖٖٓٗٞٔٞٗٙٚٗٔٓٝٗٚٝٞٛ  reason: not valid java name and contains not printable characters */
            private static String m755(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 35130));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 19903));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 20580));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٍٍٍٍُُُُِّْْْْْٟٕٕٜٖٕٕٝٔٝٝٔٞ٘ٛٗٙٞٚ٘ٙٝٞ  reason: not valid java name and contains not printable characters */
            private static int m756(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1686333091;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1522a;
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void broadcastDialogListener(String str, int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m755("襙䷐倉\uffd1襘䷆倐ﾚ襞䷞倊ﾜ襟䶑倗ﾛ襑䶑個ﾏ襟䷑倅ﾛ襉䷛倏\uffd1襳䷳倍ﾌ襎䷚倊ﾚ襈䷲倅ﾑ襛䷘倁ﾍ").intern());
                    obtain.writeString(str);
                    obtain.writeInt(i2);
                    this.f1522a.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void broadcastPermissionListener(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m755("襙䷐倉\uffd1襘䷆倐ﾚ襞䷞倊ﾜ襟䶑倗ﾛ襑䶑個ﾏ襟䷑倅ﾛ襉䷛倏\uffd1襳䷳倍ﾌ襎䷚倊ﾚ襈䷲倅ﾑ襛䷘倁ﾍ").intern());
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    this.f1522a.transact(11, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void executeAppDownloadCallback(String str, String str2, long j2, long j3, String str3, String str4) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m755("襙䷐倉\uffd1襘䷆倐ﾚ襞䷞倊ﾜ襟䶑倗ﾛ襑䶑個ﾏ襟䷑倅ﾛ襉䷛倏\uffd1襳䷳倍ﾌ襎䷚倊ﾚ襈䷲倅ﾑ襛䷘倁ﾍ").intern());
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeLong(j2);
                    obtain.writeLong(j3);
                    obtain.writeString(str3);
                    obtain.writeString(str4);
                    this.f1522a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void executeFullVideoCallback(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m755("襙䷐倉\uffd1襘䷆倐ﾚ襞䷞倊ﾜ襟䶑倗ﾛ襑䶑個ﾏ襟䷑倅ﾛ襉䷛倏\uffd1襳䷳倍ﾌ襎䷚倊ﾚ襈䷲倅ﾑ襛䷘倁ﾍ").intern());
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    this.f1522a.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void executeRewardVideoCallback(String str, String str2, boolean z, int i2, String str3) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m755("襙䷐倉\uffd1襘䷆倐ﾚ襞䷞倊ﾜ襟䶑倗ﾛ襑䶑個ﾏ襟䷑倅ﾛ襉䷛倏\uffd1襳䷳倍ﾌ襎䷚倊ﾚ襈䷲倅ﾑ襛䷘倁ﾍ").intern());
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeInt(i2);
                    obtain.writeString(str3);
                    this.f1522a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void registerDialogListener(String str, ICommonDialogListener iCommonDialogListener) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m755("襙䷐倉\uffd1襘䷆倐ﾚ襞䷞倊ﾜ襟䶑倗ﾛ襑䶑個ﾏ襟䷑倅ﾛ襉䷛倏\uffd1襳䷳倍ﾌ襎䷚倊ﾚ襈䷲倅ﾑ襛䷘倁ﾍ").intern());
                    obtain.writeString(str);
                    obtain.writeStrongBinder(iCommonDialogListener != null ? iCommonDialogListener.asBinder() : null);
                    this.f1522a.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void registerFullVideoListener(String str, IFullScreenVideoAdInteractionListener iFullScreenVideoAdInteractionListener) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m755("襙䷐倉\uffd1襘䷆倐ﾚ襞䷞倊ﾜ襟䶑倗ﾛ襑䶑個ﾏ襟䷑倅ﾛ襉䷛倏\uffd1襳䷳倍ﾌ襎䷚倊ﾚ襈䷲倅ﾑ襛䷘倁ﾍ").intern());
                    obtain.writeString(str);
                    obtain.writeStrongBinder(iFullScreenVideoAdInteractionListener != null ? iFullScreenVideoAdInteractionListener.asBinder() : null);
                    this.f1522a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void registerPermissionListener(String str, ICommonPermissionListener iCommonPermissionListener) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m755("襙䷐倉\uffd1襘䷆倐ﾚ襞䷞倊ﾜ襟䶑倗ﾛ襑䶑個ﾏ襟䷑倅ﾛ襉䷛倏\uffd1襳䷳倍ﾌ襎䷚倊ﾚ襈䷲倅ﾑ襛䷘倁ﾍ").intern());
                    obtain.writeString(str);
                    obtain.writeStrongBinder(iCommonPermissionListener != null ? iCommonPermissionListener.asBinder() : null);
                    this.f1522a.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void registerRewardVideoListener(String str, IRewardAdInteractionListener iRewardAdInteractionListener) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m755("襙䷐倉\uffd1襘䷆倐ﾚ襞䷞倊ﾜ襟䶑倗ﾛ襑䶑個ﾏ襟䷑倅ﾛ襉䷛倏\uffd1襳䷳倍ﾌ襎䷚倊ﾚ襈䷲倅ﾑ襛䷘倁ﾍ").intern());
                    obtain.writeString(str);
                    obtain.writeStrongBinder(iRewardAdInteractionListener != null ? iRewardAdInteractionListener.asBinder() : null);
                    this.f1522a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void registerTTAppDownloadListener(String str, ITTAppDownloadListener iTTAppDownloadListener) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m755("襙䷐倉\uffd1襘䷆倐ﾚ襞䷞倊ﾜ襟䶑倗ﾛ襑䶑個ﾏ襟䷑倅ﾛ襉䷛倏\uffd1襳䷳倍ﾌ襎䷚倊ﾚ襈䷲倅ﾑ襛䷘倁ﾍ").intern());
                    obtain.writeString(str);
                    obtain.writeStrongBinder(iTTAppDownloadListener != null ? iTTAppDownloadListener.asBinder() : null);
                    this.f1522a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void unregisterTTAppDownloadListener(String str, ITTAppDownloadListener iTTAppDownloadListener) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m755("襙䷐倉\uffd1襘䷆倐ﾚ襞䷞倊ﾜ襟䶑倗ﾛ襑䶑個ﾏ襟䷑倅ﾛ襉䷛倏\uffd1襳䷳倍ﾌ襎䷚倊ﾚ襈䷲倅ﾑ襛䷘倁ﾍ").intern());
                    obtain.writeString(str);
                    obtain.writeStrongBinder(iTTAppDownloadListener != null ? iTTAppDownloadListener.asBinder() : null);
                    this.f1522a.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, m753("穴\ueb84쪌\uffd1穵\ueb92쪕ﾚ穳\ueb8a쪏ﾜ穲\uebc5쪒ﾛ穼\uebc5쪎ﾏ穲\ueb85쪀ﾛ穤\ueb8f쪊\uffd1穞\ueba7쪈ﾌ穣\ueb8e쪏ﾚ穥\ueba6쪀ﾑ究\ueb8c쪄ﾍ").intern());
        }

        public static IListenerManager asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(m753("穴\ueb84쪌\uffd1穵\ueb92쪕ﾚ穳\ueb8a쪏ﾜ穲\uebc5쪒ﾛ穼\uebc5쪎ﾏ穲\ueb85쪀ﾛ穤\ueb8f쪊\uffd1穞\ueba7쪈ﾌ穣\ueb8e쪏ﾚ穥\ueba6쪀ﾑ究\ueb8c쪄ﾍ").intern());
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IListenerManager)) {
                return new a(iBinder);
            }
            return (IListenerManager) queryLocalInterface;
        }

        /* renamed from: ًًٌٌٌٌٍََُِِِّّّْْٕٕٜٕٖٕٟٔٝٙٔٝٝ٘ٓٝٛٗٚٓٗٔ  reason: not valid java name and contains not printable characters */
        private static String m753(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 31255));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 60395));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 51937));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍٍَّّّّْْْٕٟٟٜٖٕٜٜٟٚٛٚٝٗٚ٘ٓٚ٘ٓٚٓٓٝٙٗٓ٘  reason: not valid java name and contains not printable characters */
        private static int m754(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1851290087);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            String intern = m753("穴\ueb84쪌\uffd1穵\ueb92쪕ﾚ穳\ueb8a쪏ﾜ穲\uebc5쪒ﾛ穼\uebc5쪎ﾏ穲\ueb85쪀ﾛ穤\ueb8f쪊\uffd1穞\ueba7쪈ﾌ穣\ueb8e쪏ﾚ穥\ueba6쪀ﾑ究\ueb8c쪄ﾍ").intern();
            if (i2 != 1598968902) {
                switch (i2) {
                    case 1:
                        parcel.enforceInterface(intern);
                        registerRewardVideoListener(parcel.readString(), IRewardAdInteractionListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 2:
                        parcel.enforceInterface(intern);
                        executeRewardVideoCallback(parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        parcel.enforceInterface(intern);
                        registerFullVideoListener(parcel.readString(), IFullScreenVideoAdInteractionListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        parcel.enforceInterface(intern);
                        executeFullVideoCallback(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        parcel.enforceInterface(intern);
                        registerTTAppDownloadListener(parcel.readString(), ITTAppDownloadListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 6:
                        parcel.enforceInterface(intern);
                        unregisterTTAppDownloadListener(parcel.readString(), ITTAppDownloadListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 7:
                        parcel.enforceInterface(intern);
                        executeAppDownloadCallback(parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        parcel.enforceInterface(intern);
                        registerDialogListener(parcel.readString(), ICommonDialogListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        parcel.enforceInterface(intern);
                        broadcastDialogListener(parcel.readString(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 10:
                        parcel.enforceInterface(intern);
                        registerPermissionListener(parcel.readString(), ICommonPermissionListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 11:
                        parcel.enforceInterface(intern);
                        broadcastPermissionListener(parcel.readString(), parcel.readString());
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

    /* renamed from: ًًًًٌٍٍٍََُِِّّْْٖٟٟٕٜٖ٘ٝٔٔٙٙٔٛٝٞٙٞٚٙ٘ٚٓ  reason: not valid java name and contains not printable characters */
    private static int m751(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 493371026;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٌٌٍٍََُِِِّّّّْْٟٟٟٟٖٖٜٟٔٙٓ٘ٝٙٛٗٝٙٙ  reason: not valid java name and contains not printable characters */
    private static String m752(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 17284));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 30591));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 37314));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    void broadcastDialogListener(String str, int i2) throws RemoteException;

    void broadcastPermissionListener(String str, String str2) throws RemoteException;

    void executeAppDownloadCallback(String str, String str2, long j2, long j3, String str3, String str4) throws RemoteException;

    void executeFullVideoCallback(String str, String str2) throws RemoteException;

    void executeRewardVideoCallback(String str, String str2, boolean z, int i2, String str3) throws RemoteException;

    void registerDialogListener(String str, ICommonDialogListener iCommonDialogListener) throws RemoteException;

    void registerFullVideoListener(String str, IFullScreenVideoAdInteractionListener iFullScreenVideoAdInteractionListener) throws RemoteException;

    void registerPermissionListener(String str, ICommonPermissionListener iCommonPermissionListener) throws RemoteException;

    void registerRewardVideoListener(String str, IRewardAdInteractionListener iRewardAdInteractionListener) throws RemoteException;

    void registerTTAppDownloadListener(String str, ITTAppDownloadListener iTTAppDownloadListener) throws RemoteException;

    void unregisterTTAppDownloadListener(String str, ITTAppDownloadListener iTTAppDownloadListener) throws RemoteException;
}
