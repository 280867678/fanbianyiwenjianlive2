package com.jg.ids.c;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public abstract class b extends Binder implements a {
    /* renamed from: ًًًَُُِِِّْٜٖٟٖٟٜٖٖٜٜٕٝٚٔٗٓٔٙٗٝٔٙ٘ٛٗٙٗ٘ٙ  reason: not valid java name and contains not printable characters */
    private static String m4479(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 42789));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 53291));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 23915));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌََُُُُُِِِْْٟٜٖٟٖٜٖٜٟٜٕٜٟٟٞٚٞٚٙ٘ٚٚٓ  reason: not valid java name and contains not printable characters */
    private static int m4480(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1738082255;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static a a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        try {
            IInterface queryLocalInterface = iBinder.queryLocalInterface(m4479("Ꝇ큄崆\uffd1ꝟ큞崂\uffd1ꝁ큎崝ﾖꝆ큎崂ﾛꝖ큎崙ﾉꝌ큈崎\uffd1Ꝭ큯崎ﾉꝌ큈崎ﾖꝁ큢崅ﾋꝀ큙崍ﾞꝆ큎").intern());
            return (queryLocalInterface == null || !(queryLocalInterface instanceof a)) ? new c(iBinder) : (a) queryLocalInterface;
        } catch (Throwable th) {
            return null;
        }
    }

    @Override // android.os.Binder
    public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        boolean z = true;
        String intern = m4479("Ꝇ큄崆\uffd1ꝟ큞崂\uffd1ꝁ큎崝ﾖꝆ큎崂ﾛꝖ큎崙ﾉꝌ큈崎\uffd1Ꝭ큯崎ﾉꝌ큈崎ﾖꝁ큢崅ﾋꝀ큙崍ﾞꝆ큎").intern();
        try {
            switch (i2) {
                case 1:
                    parcel.enforceInterface(intern);
                    String a2 = a();
                    parcel2.writeNoException();
                    parcel2.writeString(a2);
                    break;
                case 2:
                    parcel.enforceInterface(intern);
                    String b2 = b();
                    parcel2.writeNoException();
                    parcel2.writeString(b2);
                    break;
                case 3:
                    parcel.enforceInterface(intern);
                    boolean c2 = c();
                    parcel2.writeNoException();
                    parcel2.writeInt(c2 ? 1 : 0);
                    break;
                case 4:
                    parcel.enforceInterface(intern);
                    String a3 = a(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(a3);
                    break;
                case 5:
                    parcel.enforceInterface(intern);
                    String b3 = b(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(b3);
                    break;
                case 1598968902:
                    parcel2.writeString(intern);
                    break;
                default:
                    z = super.onTransact(i2, parcel, parcel2, i3);
                    break;
            }
        } catch (Throwable th) {
        }
        return z;
    }
}
