package com.bytedance.embed_bdtracker;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public interface bt extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class a extends Binder implements bt {

        /* renamed from: com.bytedance.embed_bdtracker.bt$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0055a implements bt {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f1226a;

            C0055a(IBinder iBinder) {
                this.f1226a = iBinder;
            }

            /* renamed from: ٌٍٍَََُُُِِِّّْْْٟٕٜٜٟٙٛٓٛ٘ٝٗٓٞٚٞٛٛٗ٘ٙٙٛ  reason: not valid java name and contains not printable characters */
            private static int m523(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1211199286);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٌٌٍََُُُُْْٕٖٜٕٜٖٕٟ٘٘ٛٚٝٛٞ٘ٙٝٗٙٝٔٛٚٗٓٗ  reason: not valid java name and contains not printable characters */
            private static String m524(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 40365));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 19548));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 58702));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.bytedance.embed_bdtracker.bt
            public String a() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m524("鷎䰳\ue523\uffd1鷘䰳\ue52aﾖ鷞䱲\ue521ﾏ鷈䰲\ue52aﾚ鷛䰵\ue52dﾚ鶃䰽\ue527ﾛ鷁䱲\ue501ﾏ鷈䰲\ue50aﾚ鷛䰵\ue52dﾚ鷤䰸\ue52bﾑ鷙䰵\ue528ﾖ鷈䰮\ue51dﾚ鷟䰪\ue527ﾜ鷈").intern());
                    this.f1226a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1226a;
            }

            @Override // com.bytedance.embed_bdtracker.bt
            public boolean b() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m524("鷎䰳\ue523\uffd1鷘䰳\ue52aﾖ鷞䱲\ue521ﾏ鷈䰲\ue52aﾚ鷛䰵\ue52dﾚ鶃䰽\ue527ﾛ鷁䱲\ue501ﾏ鷈䰲\ue50aﾚ鷛䰵\ue52dﾚ鷤䰸\ue52bﾑ鷙䰵\ue528ﾖ鷈䰮\ue51dﾚ鷟䰪\ue527ﾜ鷈").intern());
                    boolean z = false;
                    this.f1226a.transact(2, obtain, obtain2, 0);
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
        }

        public static bt a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(m521("蠶ꔰ猉\uffd1蠠ꔰ猀ﾖ蠦ꕱ猋ﾏ蠰ꔱ猀ﾚ蠣ꔶ猇ﾚ衻ꔾ猍ﾛ蠹ꕱ猫ﾏ蠰ꔱ猠ﾚ蠣ꔶ猇ﾚ蠜ꔻ猁ﾑ蠡ꔶ猂ﾖ蠰ꔭ猷ﾚ蠧ꔩ猍ﾜ蠰").intern());
            if (queryLocalInterface == null || !(queryLocalInterface instanceof bt)) {
                return new C0055a(iBinder);
            }
            return (bt) queryLocalInterface;
        }

        /* renamed from: ًًٌٌََُُُِِِْٖٜٕٜٟٟٕٔٞٝٗٙٙٝٔٓٙٚٚٚٞٝٗٚٗٝٚ  reason: not valid java name and contains not printable characters */
        private static String m521(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 34901));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 42335));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 29540));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٍٍٍُِِِِّٟٕٜٕٕٟٟٜٜٗٙٚٞٞٓٞٔٚٝٛٛٙٗٞٗٛٞٝ  reason: not valid java name and contains not printable characters */
        private static int m522(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 822913704;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            String intern = m521("蠶ꔰ猉\uffd1蠠ꔰ猀ﾖ蠦ꕱ猋ﾏ蠰ꔱ猀ﾚ蠣ꔶ猇ﾚ衻ꔾ猍ﾛ蠹ꕱ猫ﾏ蠰ꔱ猠ﾚ蠣ꔶ猇ﾚ蠜ꔻ猁ﾑ蠡ꔶ猂ﾖ蠰ꔭ猷ﾚ蠧ꔩ猍ﾜ蠰").intern();
            if (i2 == 1) {
                parcel.enforceInterface(intern);
                String a2 = a();
                parcel2.writeNoException();
                parcel2.writeString(a2);
                return true;
            } else if (i2 == 2) {
                parcel.enforceInterface(intern);
                boolean b2 = b();
                parcel2.writeNoException();
                parcel2.writeInt(b2 ? 1 : 0);
                return true;
            } else if (i2 != 1598968902) {
                return super.onTransact(i2, parcel, parcel2, i3);
            } else {
                parcel2.writeString(intern);
                return true;
            }
        }
    }

    /* renamed from: ًٌٌٍٍََََُِِِِّْْْٜٖٖٖٕٕٗٝٗٙٓٗ٘ٗٝٓ٘ٞٛٛٙٛ  reason: not valid java name and contains not printable characters */
    private static int m519(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1216293615;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٌٍََُّّّّْٜٕٖٜٟٖٟٞٓٞٗٛٗٚ٘ٞٙ٘ٙٔٞٓٝٗٞٔ  reason: not valid java name and contains not printable characters */
    private static String m520(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 44820));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 63646));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 64447));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    String a();

    boolean b();
}
