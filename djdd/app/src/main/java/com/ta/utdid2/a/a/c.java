package com.ta.utdid2.a.a;

import android.os.Build;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class c {
    public static boolean a() {
        if (Build.VERSION.SDK_INT < 29) {
            return Build.VERSION.CODENAME.length() == 1 && Build.VERSION.CODENAME.charAt(0) >= 'Q' && Build.VERSION.CODENAME.charAt(0) <= 'Z';
        }
        return true;
    }

    /* renamed from: ٌٌٍََُُِِِِِّّّّْْْٖٟٖٟٖٖٜٔٓٞٔٝٗٞٛٙٛٚٚ٘ٛ  reason: not valid java name and contains not printable characters */
    private static String m5167(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 12405));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13732));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 12223));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍَُُِِِِّّّْٟٖٖٖٕٖٕٖٙٚٔٗٝٓٙٞٔٓٚ٘ٙٝٝٔٓ  reason: not valid java name and contains not printable characters */
    private static int m5168(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1236798694;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
