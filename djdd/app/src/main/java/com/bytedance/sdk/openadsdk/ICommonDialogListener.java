package com.bytedance.sdk.openadsdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public interface ICommonDialogListener extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class Stub extends Binder implements ICommonDialogListener {

        /* loaded from: classes.dex */
        private static class a implements ICommonDialogListener {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f1519a;

            a(IBinder iBinder) {
                this.f1519a = iBinder;
            }

            /* renamed from: ًًًًٌٌٍٍٍََُِِِّّْْْْٖٜٜٟٖٕٞٛٝٙٛٝ٘ٓٔٞٗٔٛ  reason: not valid java name and contains not printable characters */
            private static String m737(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 51792));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 45735));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 50946));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ٌٌٌٌٍٍٍٍُُِِّّّّّْْٕٕٕٟٕٖٜٝٞٙٛٔٙٓٞٔ٘ٚ٘ٓٙ  reason: not valid java name and contains not printable characters */
            private static int m738(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1915001672;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1519a;
            }

            @Override // com.bytedance.sdk.openadsdk.ICommonDialogListener
            public void onDialogBtnNo() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m737("쨳니읯\uffd1쨲닞읶ﾚ쨴닆읬ﾜ쨵늉읱ﾛ쨻늉읭ﾏ쨵닉읣ﾛ쨣닃읩\uffd1쨙다읭ﾒ쨽니읬ﾻ쨹닆읮ﾐ쨷닫읫ﾌ쨤닂읬ﾚ쨢").intern());
                    this.f1519a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ICommonDialogListener
            public void onDialogBtnYes() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m737("쨳니읯\uffd1쨲닞읶ﾚ쨴닆읬ﾜ쨵늉읱ﾛ쨻늉읭ﾏ쨵닉읣ﾛ쨣닃읩\uffd1쨙다읭ﾒ쨽니읬ﾻ쨹닆읮ﾐ쨷닫읫ﾌ쨤닂읬ﾚ쨢").intern());
                    this.f1519a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ICommonDialogListener
            public void onDialogCancel() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m737("쨳니읯\uffd1쨲닞읶ﾚ쨴닆읬ﾜ쨵늉읱ﾛ쨻늉읭ﾏ쨵닉읣ﾛ쨣닃읩\uffd1쨙다읭ﾒ쨽니읬ﾻ쨹닆읮ﾐ쨷닫읫ﾌ쨤닂읬ﾚ쨢").intern());
                    this.f1519a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, m735("㬯\u218c檐\uffd1㬮↚檉ﾚ㬨ↂ檓ﾜ㬩⇍檎ﾛ㬧⇍檒ﾏ㬩\u218d檜ﾛ㬿ↇ檖\uffd1㬅↠檒ﾒ㬡\u218c檓ﾻ㬥ↂ檑ﾐ㬫↯檔ﾌ㬸ↆ檓ﾚ㬾").intern());
        }

        public static ICommonDialogListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(m735("㬯\u218c檐\uffd1㬮↚檉ﾚ㬨ↂ檓ﾜ㬩⇍檎ﾛ㬧⇍檒ﾏ㬩\u218d檜ﾛ㬿ↇ檖\uffd1㬅↠檒ﾒ㬡\u218c檓ﾻ㬥ↂ檑ﾐ㬫↯檔ﾌ㬸ↆ檓ﾚ㬾").intern());
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ICommonDialogListener)) {
                return new a(iBinder);
            }
            return (ICommonDialogListener) queryLocalInterface;
        }

        /* renamed from: ًًٌٌٌٌَََُُِّّّْٟٕٟٟٜٖٖٟٟٝٙ٘ٝٙٚٝٚ٘ٔٓٓٗ٘٘  reason: not valid java name and contains not printable characters */
        private static String m735(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 15180));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 8675));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 27389));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍٍََّْْْٟٟٜٟٟٜٕٖٖٜٟٝٙٙٙٛٛٚٝٙٙٚٔٔٚٙٚٛ  reason: not valid java name and contains not printable characters */
        private static int m736(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 656642076;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            String intern = m735("㬯\u218c檐\uffd1㬮↚檉ﾚ㬨ↂ檓ﾜ㬩⇍檎ﾛ㬧⇍檒ﾏ㬩\u218d檜ﾛ㬿ↇ檖\uffd1㬅↠檒ﾒ㬡\u218c檓ﾻ㬥ↂ檑ﾐ㬫↯檔ﾌ㬸ↆ檓ﾚ㬾").intern();
            if (i2 == 1) {
                parcel.enforceInterface(intern);
                onDialogBtnYes();
                parcel2.writeNoException();
                return true;
            } else if (i2 == 2) {
                parcel.enforceInterface(intern);
                onDialogBtnNo();
                parcel2.writeNoException();
                return true;
            } else if (i2 == 3) {
                parcel.enforceInterface(intern);
                onDialogCancel();
                parcel2.writeNoException();
                return true;
            } else if (i2 != 1598968902) {
                return super.onTransact(i2, parcel, parcel2, i3);
            } else {
                parcel2.writeString(intern);
                return true;
            }
        }
    }

    /* renamed from: ًٌٌٌٌُُُِِِِّّّّْٜٟٖٜٖٖٜٙٛٔٔٓٔٓٚ٘ٙٗٝٗٓٚٔ  reason: not valid java name and contains not printable characters */
    private static String m733(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 37857));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 7134));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 58312));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٌٌََََُُُُُِّْْٜٖٕٜٟٜٜٖٗٞٗٛٓ٘ٞٝٗٚٗٝ  reason: not valid java name and contains not printable characters */
    private static int m734(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1057618327;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    void onDialogBtnNo() throws RemoteException;

    void onDialogBtnYes() throws RemoteException;

    void onDialogCancel() throws RemoteException;
}
