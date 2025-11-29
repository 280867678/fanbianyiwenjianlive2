package com.bytedance.sdk.openadsdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public interface IBinderPool extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class Stub extends Binder implements IBinderPool {

        /* loaded from: classes.dex */
        private static class a implements IBinderPool {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f1518a;

            a(IBinder iBinder) {
                this.f1518a = iBinder;
            }

            /* renamed from: ًًًٌٌٌٍٍَُّّّْْْْْٜٕٕٖٖٜٖٟ٘ٔٛ٘ٓٗٓٝٚٝٚٔٔٓ  reason: not valid java name and contains not printable characters */
            private static int m731(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1285808336;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٌٍٍٍُُِِِّْٕٖٕٟٜٕٖٕٜٕٟٕٞٓٓٚٗٛٓ٘ٛٛٞٚٓٓ  reason: not valid java name and contains not printable characters */
            private static String m732(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 5595));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 51165));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 19240));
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
                return this.f1518a;
            }

            @Override // com.bytedance.sdk.openadsdk.IBinderPool
            public IBinder queryBinder(int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m732("ᖸ잲䭅\uffd1ᖹ잤䭜ﾚᖿ잼䭆ﾜᖾ쟳䭛ﾛᖰ쟳䭇ﾏᖾ잳䭉ﾛᖨ잹䭃\uffd1ᖒ잟䭁ﾑᖿ잸䭚ﾯᖴ잲䭄").intern());
                    obtain.writeInt(i2);
                    this.f1518a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readStrongBinder();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, m729("\ue923ኵ㏤\uffd1\ue922ኣ㏽ﾚ\ue924ኻ㏧ﾜ\ue925ዴ㏺ﾛ\ue92bዴ㏦ﾏ\ue925ኴ㏨ﾛ\ue933ኾ㏢\uffd1\ue909ኘ㏠ﾑ\ue924\u12bf㏻ﾯ\ue92fኵ㏥").intern());
        }

        public static IBinderPool asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(m729("\ue923ኵ㏤\uffd1\ue922ኣ㏽ﾚ\ue924ኻ㏧ﾜ\ue925ዴ㏺ﾛ\ue92bዴ㏦ﾏ\ue925ኴ㏨ﾛ\ue933ኾ㏢\uffd1\ue909ኘ㏠ﾑ\ue924\u12bf㏻ﾯ\ue92fኵ㏥").intern());
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IBinderPool)) {
                return new a(iBinder);
            }
            return (IBinderPool) queryLocalInterface;
        }

        /* renamed from: ًًًٍٍٍٍٍٍٍَُّْْْٖٜٜٕٕٕٕٟٕٖٕٓٔٔ٘ٓٝٛٛٔٝٓٝٗ  reason: not valid java name and contains not printable characters */
        private static String m729(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 59712));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 4826));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 13193));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٍٍَََُِِّّْْٟٖٜٟٜٔٝٛ٘ٛٝٓٞٙٗٚٚٗٔٗٛٞٙٔ  reason: not valid java name and contains not printable characters */
        private static int m730(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1193832744);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            String intern = m729("\ue923ኵ㏤\uffd1\ue922ኣ㏽ﾚ\ue924ኻ㏧ﾜ\ue925ዴ㏺ﾛ\ue92bዴ㏦ﾏ\ue925ኴ㏨ﾛ\ue933ኾ㏢\uffd1\ue909ኘ㏠ﾑ\ue924\u12bf㏻ﾯ\ue92fኵ㏥").intern();
            if (i2 == 1) {
                parcel.enforceInterface(intern);
                IBinder queryBinder = queryBinder(parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeStrongBinder(queryBinder);
                return true;
            } else if (i2 != 1598968902) {
                return super.onTransact(i2, parcel, parcel2, i3);
            } else {
                parcel2.writeString(intern);
                return true;
            }
        }
    }

    /* renamed from: ًًٌٌٍٍٍٍَُُِِّّْْٕٟٖٕٜٟٟٖٕٕٚٞٙٛ٘ٔٗ٘ٞٙ٘ٙٚ  reason: not valid java name and contains not printable characters */
    private static String m727(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 50172));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 41736));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 19176));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٍَُُِِِّْْْٖٟٟٜٗٙ٘ٚٔٔٝٞ٘ٙٗٗٚٓ٘ٗٗٙٗٞٚٙٛ  reason: not valid java name and contains not printable characters */
    private static int m728(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-793531213);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    IBinder queryBinder(int i2) throws RemoteException;
}
