package com.jg.ids.e;

import android.os.IBinder;
import android.os.Parcel;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public final class c implements a {

    /* renamed from: a  reason: collision with root package name */
    private IBinder f5450a;

    /* renamed from: ًٌٍٍٍٍٍَََِّّّّْْْْْٟٜٕٕٟٖٗٚٗٝٔ٘ٛٗٓٛٓ٘ٙٓ  reason: not valid java name and contains not printable characters */
    private static int m4497(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-907958935);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٌٍَُُُُُُِِِْْْْٕٖٕٖٟٚ٘ٝٚٗٝٙٓٝ٘٘ٛٔٗ  reason: not valid java name and contains not printable characters */
    private static String m4498(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 49589));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49764));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 50471));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public c(IBinder iBinder) {
        this.f5450a = iBinder;
    }

    @Override // com.jg.ids.e.a
    public final String a(String str, String str2, String str3) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(m4498("쇖숋않\uffd1쇝숁앞ﾋ쇔숔씉ﾐ쇅숁앉ﾖ쇑쉊앮ﾰ쇅숁앉ﾶ쇱").intern());
            obtain.writeString(str);
            obtain.writeString(str2);
            obtain.writeString(str3);
            this.f5450a.transact(1, obtain, obtain2, 0);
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
        return this.f5450a;
    }
}
