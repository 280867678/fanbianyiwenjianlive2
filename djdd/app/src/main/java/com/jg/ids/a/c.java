package com.jg.ids.a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public abstract class c extends Binder implements b {
    /* renamed from: ًًٌٌٌٌٍٍٍَُْْٖٕٟٕٕٜٖٜٕ٘ٔٛٗٚٔٓٝٗٚٗ٘ٚٝٚ٘ٞ٘  reason: not valid java name and contains not printable characters */
    private static String m4467(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 59514));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 30462));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 15751));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍَُُُُُّّْْْٜٖٟٕٟٛٞٝٝٓٚٔ٘٘٘ٓٚٙٓٚٓٞٞٗٓ  reason: not valid java name and contains not printable characters */
    private static int m4468(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-941145146);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static b a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        try {
            IInterface queryLocalInterface = iBinder.queryLocalInterface(m4467("\ue819皑㷪\uffd1\ue81b皍㷲ﾌ\ue854皓㷴ﾞ\ue854皭㷲ﾏ\ue80a皒㷢ﾒ\ue81f皐㷳ﾞ\ue808皇㷃ﾶ\ue83e盐㷎ﾻ\ue813皚㷆ﾖ\ue81e皒㷎ﾑ\ue80e皛㷵ﾙ\ue81b皝㷢").intern());
            return (queryLocalInterface == null || !(queryLocalInterface instanceof b)) ? new d(iBinder) : (b) queryLocalInterface;
        } catch (Throwable th) {
            return null;
        }
    }

    @Override // android.os.Binder
    public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        int i4;
        boolean z = true;
        String intern = m4467("\ue819皑㷪\uffd1\ue81b皍㷲ﾌ\ue854皓㷴ﾞ\ue854皭㷲ﾏ\ue80a皒㷢ﾒ\ue81f皐㷳ﾞ\ue808皇㷃ﾶ\ue83e盐㷎ﾻ\ue813皚㷆ﾖ\ue81e皒㷎ﾑ\ue80e皛㷵ﾙ\ue81b皝㷢").intern();
        if (i2 != 1598968902) {
            switch (i2) {
                case 1:
                    parcel.enforceInterface(intern);
                    boolean a2 = a();
                    parcel2.writeNoException();
                    if (a2) {
                        i4 = 1;
                    } else {
                        i4 = 0;
                    }
                    parcel2.writeInt(i4);
                    break;
                case 2:
                    parcel.enforceInterface(intern);
                    String b2 = b();
                    parcel2.writeNoException();
                    parcel2.writeString(b2);
                    break;
                case 3:
                    parcel.enforceInterface(intern);
                    String c2 = c();
                    parcel2.writeNoException();
                    parcel2.writeString(c2);
                    break;
                case 4:
                    parcel.enforceInterface(intern);
                    String d2 = d();
                    parcel2.writeNoException();
                    parcel2.writeString(d2);
                    break;
                case 5:
                    parcel.enforceInterface(intern);
                    String e2 = e();
                    parcel2.writeNoException();
                    parcel2.writeString(e2);
                    break;
                default:
                    try {
                        z = super.onTransact(i2, parcel, parcel2, i3);
                        break;
                    } catch (RemoteException e3) {
                        break;
                    }
            }
            return z;
        }
        parcel2.writeString(intern);
        return z;
    }
}
