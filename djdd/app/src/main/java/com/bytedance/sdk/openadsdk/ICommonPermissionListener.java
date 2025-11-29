package com.bytedance.sdk.openadsdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public interface ICommonPermissionListener extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class Stub extends Binder implements ICommonPermissionListener {

        /* loaded from: classes.dex */
        private static class a implements ICommonPermissionListener {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f1520a;

            a(IBinder iBinder) {
                this.f1520a = iBinder;
            }

            /* renamed from: ًًٌٍٍٍٍٍُُِِّّّْْٖٖٜٖٖٖٗٙٝٙٞٞٛٗٛٗ٘٘ٚٙ٘ٞٝ  reason: not valid java name and contains not printable characters */
            private static String m743(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 22869));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 42156));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 40574));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ٌَُُِِّْْٟٟٖٕٕٕٟ٘ٝٝٗٚٞٚٞٚٚٙٞٞٛٚٓٛٙٔٝٙٚٛٓ  reason: not valid java name and contains not printable characters */
            private static int m744(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1658864316);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1520a;
            }

            @Override // com.bytedance.sdk.openadsdk.ICommonPermissionListener
            public void onDenied(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m743("夶꓃鸓\uffd1夷ꓕ鸊ﾚ失\ua4cd鸐ﾜ夰ꒂ鸍ﾛ夾ꒂ鸑ﾏ夰꓂鸟ﾛ夦\ua4c8鸕\uffd1夜ꓯ鸑ﾒ夸꓃鸐ﾯ夰ꓞ鸓ﾖ夦ꓟ鸗ﾐ夻ꓠ鸗ﾌ夡\ua4c9鸐ﾚ大").intern());
                    obtain.writeString(str);
                    this.f1520a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ICommonPermissionListener
            public void onGranted() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m743("夶꓃鸓\uffd1夷ꓕ鸊ﾚ失\ua4cd鸐ﾜ夰ꒂ鸍ﾛ夾ꒂ鸑ﾏ夰꓂鸟ﾛ夦\ua4c8鸕\uffd1夜ꓯ鸑ﾒ夸꓃鸐ﾯ夰ꓞ鸓ﾖ夦ꓟ鸗ﾐ夻ꓠ鸗ﾌ夡\ua4c9鸐ﾚ大").intern());
                    this.f1520a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, m742("㍩熗兕\uffd1㍨熁兌ﾚ㍮熙兖ﾜ㍯燖克ﾛ㍡燖兗ﾏ㍯熖兙ﾛ㍹熜兓\uffd1㍃熻兗ﾒ㍧熗兖ﾯ㍯熊兕ﾖ㍹熋兑ﾐ㍤熴兑ﾌ㍾熝兖ﾚ㍸").intern());
        }

        public static ICommonPermissionListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(m742("㍩熗兕\uffd1㍨熁兌ﾚ㍮熙兖ﾜ㍯燖克ﾛ㍡燖兗ﾏ㍯熖兙ﾛ㍹熜兓\uffd1㍃熻兗ﾒ㍧熗兖ﾯ㍯熊兕ﾖ㍹熋兑ﾐ㍤熴兑ﾌ㍾熝兖ﾚ㍸").intern());
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ICommonPermissionListener)) {
                return new a(iBinder);
            }
            return (ICommonPermissionListener) queryLocalInterface;
        }

        /* renamed from: ًًًٌٍٍٍََُِِِّْٟٕٟٟٜٕٜٟٕٖٙٗٝٝٗٚ٘٘ٔٝٞٞٗٔٛ  reason: not valid java name and contains not printable characters */
        private static int m741(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1717121484;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌٍََُِِّّْٟٖٟٕٖٜٟٕٛٙٚٝٗٗٔٗٙٗٛ٘ٛ٘ٛ٘ٓ  reason: not valid java name and contains not printable characters */
        private static String m742(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 13066));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 29176));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 20792));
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
            String intern = m742("㍩熗兕\uffd1㍨熁兌ﾚ㍮熙兖ﾜ㍯燖克ﾛ㍡燖兗ﾏ㍯熖兙ﾛ㍹熜兓\uffd1㍃熻兗ﾒ㍧熗兖ﾯ㍯熊兕ﾖ㍹熋兑ﾐ㍤熴兑ﾌ㍾熝兖ﾚ㍸").intern();
            if (i2 == 1) {
                parcel.enforceInterface(intern);
                onGranted();
                parcel2.writeNoException();
                return true;
            } else if (i2 == 2) {
                parcel.enforceInterface(intern);
                onDenied(parcel.readString());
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

    /* renamed from: ًًًٌٌٍَُُِِِِِّٕٕٖٟٟٜ٘ٙٚٓٓٞٗٙٞٚٚٙٙٓٞٝ٘ٙٞ  reason: not valid java name and contains not printable characters */
    private static String m739(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 14058));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 2284));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 58405));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍُِِّْْْْْٖٕٕٟٜٖٕٜٕٞٛٙٔٔٔ٘٘ٙٝٔٓٔٙٗٝٙٞ  reason: not valid java name and contains not printable characters */
    private static int m740(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1152343852;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    void onDenied(String str) throws RemoteException;

    void onGranted() throws RemoteException;
}
