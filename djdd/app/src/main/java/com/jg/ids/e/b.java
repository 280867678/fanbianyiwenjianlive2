package com.jg.ids.e;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public abstract class b extends Binder implements a {
    /* renamed from: ًًًٌٌٍٍَُُُِّّّّْْْٜٕٜٟٙ٘ٚٞٛٓٞٚ٘ٓٛٛ٘ٔٛٗٚ  reason: not valid java name and contains not printable characters */
    private static String m4495(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 30321));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 30817));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 58647));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍََِِِّّْْٜٜٟٕٟٜٕٕٜ٘٘ٗٝٞٛٛٞ٘ٓ٘ٔ٘ٚٙٗٞ  reason: not valid java name and contains not printable characters */
    private static int m4496(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1577697725;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static a a(IBinder iBinder) {
        a aVar;
        if (iBinder == null) {
            return null;
        }
        try {
            IInterface queryLocalInterface = iBinder.queryLocalInterface(m4495("瘒砎\ue57a\uffd1瘙砄\ue56eﾋ瘐砑\ue539ﾐ瘁砄\ue579ﾖ瘕硏\ue55eﾰ瘁砄\ue579ﾶ瘵").intern());
            if (queryLocalInterface == null || !(queryLocalInterface instanceof a)) {
                aVar = new c(iBinder);
            } else {
                aVar = (a) queryLocalInterface;
            }
            return aVar;
        } catch (Throwable th) {
            return null;
        }
    }
}
