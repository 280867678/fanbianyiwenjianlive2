package com.ali.auth.third.core.rpc.protocol;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.Random;

/* loaded from: classes.dex */
public class a {
    public static String a(int i2) {
        String str;
        double d2;
        double d3;
        Random random = new Random();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i3 = 0; i3 < i2; i3++) {
            int nextInt = random.nextInt(3);
            if (nextInt == 0) {
                d2 = Math.random() * 25.0d;
                d3 = 65.0d;
            } else if (nextInt == 1) {
                d2 = Math.random() * 25.0d;
                d3 = 97.0d;
            } else if (nextInt == 2) {
                str = String.valueOf(new Random().nextInt(10));
                stringBuffer.append(str);
            }
            str = String.valueOf((char) Math.round(d2 + d3));
            stringBuffer.append(str);
        }
        return stringBuffer.toString();
    }

    /* renamed from: ًًٌٍََُُِّْْْٖٖٖٖٕٖٓٙٚٛٞٞٗٝٝ٘ٝٗٓٗٚٚٝٝٚٗٙ  reason: not valid java name and contains not printable characters */
    private static String m134(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 26505));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 26524));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 49444));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍٍََُّّّّْٖٖٖٖٖٜٙٚٛٔٗٗٝٓٝٛٚ٘ٞٔٚٛٝٛٔ  reason: not valid java name and contains not printable characters */
    private static int m135(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1593079922);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
