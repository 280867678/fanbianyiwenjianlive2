package com.bytedance.sdk.openadsdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public interface IRewardAdInteractionListener extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class Stub extends Binder implements IRewardAdInteractionListener {

        /* loaded from: classes.dex */
        private static class a implements IRewardAdInteractionListener {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f1523a;

            a(IBinder iBinder) {
                this.f1523a = iBinder;
            }

            /* renamed from: ٍٍََُُُُُِِّٜٕٟٖٟٟٕٕٕٜٕٓٗٝٔٛٞٞٗٞٗٓٞٔٙٛٞٛ  reason: not valid java name and contains not printable characters */
            private static String m761(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 36899));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 63914));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 32482));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٌٍٍََُُّّّْْْٕٜٟٕٜٜٚٙٚٛٚٗٙٗٔٓٓٙٚٗٔٗٗٔٝ  reason: not valid java name and contains not printable characters */
            private static int m762(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 2066692518;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1523a;
            }

            @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
            public void onAdClose() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m761("遀暈纏\uffd1遁陸纖ﾚ遇溜續ﾜ遆濾纑ﾛ遈濾纍ﾏ遆龍纃ﾛ遐硫纉\uffd1遪笠纇ﾈ遂律纆ﾾ遇泥續ﾋ遆律纃ﾜ遗遼纍ﾑ遯遼纑ﾋ遆龍纇ﾍ").intern());
                    this.f1523a.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
            public void onAdShow() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m761("遀暈纏\uffd1遁陸纖ﾚ遇溜續ﾜ遆濾纑ﾛ遈濾纍ﾏ遆龍纃ﾛ遐硫纉\uffd1遪笠纇ﾈ遂律纆ﾾ遇泥續ﾋ遆律纃ﾜ遗遼纍ﾑ遯遼纑ﾋ遆龍纇ﾍ").intern());
                    this.f1523a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
            public void onAdVideoBarClick() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m761("遀暈纏\uffd1遁陸纖ﾚ遇溜續ﾜ遆濾纑ﾛ遈濾纍ﾏ遆龍纃ﾛ遐硫纉\uffd1遪笠纇ﾈ遂律纆ﾾ遇泥續ﾋ遆律纃ﾜ遗遼纍ﾑ遯遼纑ﾋ遆龍纇ﾍ").intern());
                    this.f1523a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
            public void onDestroy() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m761("遀暈纏\uffd1遁陸纖ﾚ遇溜續ﾜ遆濾纑ﾛ遈濾纍ﾏ遆龍纃ﾛ遐硫纉\uffd1遪笠纇ﾈ遂律纆ﾾ遇泥續ﾋ遆律纃ﾜ遗遼纍ﾑ遯遼纑ﾋ遆龍纇ﾍ").intern());
                    this.f1523a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
            public void onRewardVerify(boolean z, int i2, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m761("遀暈纏\uffd1遁陸纖ﾚ遇溜續ﾜ遆濾纑ﾛ遈濾纍ﾏ遆龍纃ﾛ遐硫纉\uffd1遪笠纇ﾈ遂律纆ﾾ遇泥續ﾋ遆律纃ﾜ遗遼纍ﾑ遯遼纑ﾋ遆龍纇ﾍ").intern());
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeInt(i2);
                    obtain.writeString(str);
                    this.f1523a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
            public void onSkippedVideo() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m761("遀暈纏\uffd1遁陸纖ﾚ遇溜續ﾜ遆濾纑ﾛ遈濾纍ﾏ遆龍纃ﾛ遐硫纉\uffd1遪笠纇ﾈ遂律纆ﾾ遇泥續ﾋ遆律纃ﾜ遗遼纍ﾑ遯遼纑ﾋ遆龍纇ﾍ").intern());
                    this.f1523a.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
            public void onVideoComplete() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m761("遀暈纏\uffd1遁陸纖ﾚ遇溜續ﾜ遆濾纑ﾛ遈濾纍ﾏ遆龍纃ﾛ遐硫纉\uffd1遪笠纇ﾈ遂律纆ﾾ遇泥續ﾋ遆律纃ﾜ遗遼纍ﾑ遯遼纑ﾋ遆龍纇ﾍ").intern());
                    this.f1523a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
            public void onVideoError() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m761("遀暈纏\uffd1遁陸纖ﾚ遇溜續ﾜ遆濾纑ﾛ遈濾纍ﾏ遆龍纃ﾛ遐硫纉\uffd1遪笠纇ﾈ遂律纆ﾾ遇泥續ﾋ遆律纃ﾜ遗遼纍ﾑ遯遼纑ﾋ遆龍纇ﾍ").intern());
                    this.f1523a.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, m760("ദ⤎嫾\uffd1ധ⤘嫧ﾚഡ⤀嫽ﾜഠ⥏嫠ﾛമ⥏嫼ﾏഠ⤏嫲ﾛശ⤅嫸\uffd1ഌ⤳嫶ﾈത⤓嫷ﾾഡ⤨嫽ﾋഠ⤓嫲ﾜറ⤈嫼ﾑഉ⤈嫠ﾋഠ⤏嫶ﾍ").intern());
        }

        public static IRewardAdInteractionListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(m760("ദ⤎嫾\uffd1ധ⤘嫧ﾚഡ⤀嫽ﾜഠ⥏嫠ﾛമ⥏嫼ﾏഠ⤏嫲ﾛശ⤅嫸\uffd1ഌ⤳嫶ﾈത⤓嫷ﾾഡ⤨嫽ﾋഠ⤓嫲ﾜറ⤈嫼ﾑഉ⤈嫠ﾋഠ⤏嫶ﾍ").intern());
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IRewardAdInteractionListener)) {
                return new a(iBinder);
            }
            return (IRewardAdInteractionListener) queryLocalInterface;
        }

        /* renamed from: ًًًًًًًٌٌٌٌٌٍٍُُُُِّْٟٟٜٜٖٕٜٟٚ٘ٞٔٔٓٙٞٓ٘ٚ  reason: not valid java name and contains not printable characters */
        private static int m759(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 44801442;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌَُُِِّّّٕٜٟٟٖٟٓ٘٘ٞٓٔٙٝٓٛٙٔٝٗٛٝٔٛٞٔٝ  reason: not valid java name and contains not printable characters */
        private static String m760(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 3397));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 10593));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 23187));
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
            String intern = m760("ദ⤎嫾\uffd1ധ⤘嫧ﾚഡ⤀嫽ﾜഠ⥏嫠ﾛമ⥏嫼ﾏഠ⤏嫲ﾛശ⤅嫸\uffd1ഌ⤳嫶ﾈത⤓嫷ﾾഡ⤨嫽ﾋഠ⤓嫲ﾜറ⤈嫼ﾑഉ⤈嫠ﾋഠ⤏嫶ﾍ").intern();
            if (i2 != 1598968902) {
                switch (i2) {
                    case 1:
                        parcel.enforceInterface(intern);
                        onDestroy();
                        parcel2.writeNoException();
                        return true;
                    case 2:
                        parcel.enforceInterface(intern);
                        onAdShow();
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        parcel.enforceInterface(intern);
                        onAdVideoBarClick();
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        parcel.enforceInterface(intern);
                        onAdClose();
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        parcel.enforceInterface(intern);
                        onVideoComplete();
                        parcel2.writeNoException();
                        return true;
                    case 6:
                        parcel.enforceInterface(intern);
                        onVideoError();
                        parcel2.writeNoException();
                        return true;
                    case 7:
                        parcel.enforceInterface(intern);
                        onRewardVerify(parcel.readInt() != 0, parcel.readInt(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        parcel.enforceInterface(intern);
                        onSkippedVideo();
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

    /* renamed from: ًًٍَََُُُُُُِِّّٟٕٕٜٛٗٝٔٝٝٔٚٗٓٚ٘ٛٓٚٞ٘ٗ٘ٞ  reason: not valid java name and contains not printable characters */
    private static String m757(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 16015));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 63547));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 29732));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٍَُِِِِِِّْْٟٟٕٜٜٖٟٖٗٝٓٓ٘ٝ٘ٞٞٛٚ٘ٔٝٓٙٙٙ  reason: not valid java name and contains not printable characters */
    private static int m758(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1345326286);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    void onAdClose() throws RemoteException;

    void onAdShow() throws RemoteException;

    void onAdVideoBarClick() throws RemoteException;

    void onDestroy() throws RemoteException;

    void onRewardVerify(boolean z, int i2, String str) throws RemoteException;

    void onSkippedVideo() throws RemoteException;

    void onVideoComplete() throws RemoteException;

    void onVideoError() throws RemoteException;
}
