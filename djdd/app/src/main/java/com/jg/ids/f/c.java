package com.jg.ids.f;

import android.os.IBinder;
import android.os.Parcel;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
final class c implements a {

    /* renamed from: a  reason: collision with root package name */
    private IBinder f5457a;

    /* renamed from: ًًًٌَََُُُّّّْْْْٖٟٜٜٟٟٕٜٞٙ٘ٝٞٚٚٞٗٚٔ٘ٞٞ٘  reason: not valid java name and contains not printable characters */
    private static String m4505(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 22099));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 6149));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 3108));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍٍَُُِِّّٜٟٟٕٜٟٕٞٚٝ٘ٓٓٝٔ٘ٗٝٗٗ٘ٗٙٞٚٛ  reason: not valid java name and contains not printable characters */
    private static int m4506(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 650265563;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(IBinder iBinder) {
        this.f5457a = iBinder;
    }

    @Override // com.jg.ids.f.a
    public final String a() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(m4505("嘰ᡪ\u0c49\uffd1嘠ᡤ\u0c49ﾌ嘦ᡫృ\uffd1嘲ᡫీﾍ嘼ᡬీ\uffd1嘷ᡠ\u0c52ﾖ嘰ᡠ్ﾛ嘠ᡠౖﾉ嘺ᡦు\uffd1嘚ᡁుﾉ嘺ᡦుﾶ嘷ᡖుﾍ嘥ᡬేﾚ").intern());
            this.f5457a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            String readString = obtain2.readString();
            try {
                obtain2.recycle();
                obtain.recycle();
                return readString;
            } catch (Throwable th) {
                return readString;
            }
        } catch (Throwable th2) {
            try {
                obtain2.recycle();
                obtain.recycle();
            } catch (Throwable th3) {
            }
            return "";
        }
    }

    @Override // com.jg.ids.f.a
    public final String a(String str) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(m4505("嘰ᡪ\u0c49\uffd1嘠ᡤ\u0c49ﾌ嘦ᡫృ\uffd1嘲ᡫీﾍ嘼ᡬీ\uffd1嘷ᡠ\u0c52ﾖ嘰ᡠ్ﾛ嘠ᡠౖﾉ嘺ᡦు\uffd1嘚ᡁుﾉ嘺ᡦుﾶ嘷ᡖుﾍ嘥ᡬేﾚ").intern());
            obtain.writeString(str);
            this.f5457a.transact(2, obtain, obtain2, 0);
            obtain2.readException();
            String readString = obtain2.readString();
            try {
                obtain2.recycle();
                obtain.recycle();
                return readString;
            } catch (Throwable th) {
                return readString;
            }
        } catch (Throwable th2) {
            try {
                obtain2.recycle();
                obtain.recycle();
            } catch (Throwable th3) {
            }
            return "";
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f5457a;
    }

    @Override // com.jg.ids.f.a
    public final String b(String str) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(m4505("嘰ᡪ\u0c49\uffd1嘠ᡤ\u0c49ﾌ嘦ᡫృ\uffd1嘲ᡫీﾍ嘼ᡬీ\uffd1嘷ᡠ\u0c52ﾖ嘰ᡠ్ﾛ嘠ᡠౖﾉ嘺ᡦు\uffd1嘚ᡁుﾉ嘺ᡦుﾶ嘷ᡖుﾍ嘥ᡬేﾚ").intern());
            obtain.writeString(str);
            this.f5457a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
            String readString = obtain2.readString();
            try {
                obtain2.recycle();
                obtain.recycle();
                return readString;
            } catch (Throwable th) {
                return readString;
            }
        } catch (Throwable th2) {
            try {
                obtain2.recycle();
                obtain.recycle();
            } catch (Throwable th3) {
            }
            return "";
        }
    }
}
