package com.jg.bh.a;

import com.jg.bh.QVMProtect;
import com.pgl.sys.ces.out.ISdkLite;

@QVMProtect
/* loaded from: classes.dex */
public final class b extends Exception {
    /* renamed from: ًٌٌٌٌٍٍٍِِّْْْْٖٟٖٟٟٜٕٟٝٛ٘ٓٛٔٙٚٛٙٔٛٓٔٛٛٗ  reason: not valid java name and contains not printable characters */
    private static int m4415(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1785571728;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍٍَََِِِّّّٟٟٜٕٜٖٜٕٟٜٟٗٔٚ٘٘ٔٙٚٔٔٝٓٞٞ  reason: not valid java name and contains not printable characters */
    private static String m4416(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 61965));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 8229));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 48596));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
