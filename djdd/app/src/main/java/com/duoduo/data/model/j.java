package com.duoduo.data.model;

import com.duoduo.util.c;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: History.java */
/* loaded from: classes.dex */
public class j extends r {
    public int M;

    /* renamed from: ًًٌٌٌٌٍٍَََُِِّّّْْْْْٖٕٟٜٟٜٖٞٓٛٛ٘ٚٛٔ٘٘ٔ  reason: not valid java name and contains not printable characters */
    private static String m2581(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 64071));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 34883));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 29481));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍَََُِٕٕٛ٘ٛٝٔٝٛٝٛٚٓٛٔٔٗ٘ٗ٘ٔٗٝٝٔ٘ٗٞٞٓ  reason: not valid java name and contains not printable characters */
    private static int m2582(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 816537642;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String n() {
        return m2581("黪\ued7dℙ").intern() + c.c(this.M / 1000);
    }
}
