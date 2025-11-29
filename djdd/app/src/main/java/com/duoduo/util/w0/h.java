package com.duoduo.util.w0;

import com.pgl.sys.ces.out.ISdkLite;
import g.d0;

/* compiled from: ProgressHelper.java */
/* loaded from: classes.dex */
public class h {
    public static j a(d0 d0Var, i iVar) {
        return new j(d0Var, iVar);
    }

    /* renamed from: ًًٌٌٌٌٍٍٍَََُِّّْٕٖٜٖٖٜٟٕٔٙٓٛٞٚ٘ٞ٘ٚٙ٘ٗٔٚ  reason: not valid java name and contains not printable characters */
    private static String m4171(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 37909));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 7291));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 59435));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍٍٍٍٍَََُّّْْْْْْٜٖٕٜٜٔٝٝ٘ٚٝٛٚٛٔٚ٘٘٘  reason: not valid java name and contains not printable characters */
    private static int m4172(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 724189076;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
