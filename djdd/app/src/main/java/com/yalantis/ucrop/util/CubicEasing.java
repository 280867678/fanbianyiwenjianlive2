package com.yalantis.ucrop.util;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public final class CubicEasing {
    public static float easeIn(float f2, float f3, float f4, float f5) {
        float f6 = f2 / f5;
        return (f4 * f6 * f6 * f6) + f3;
    }

    public static float easeInOut(float f2, float f3, float f4, float f5) {
        float f6;
        float f7 = f2 / (f5 / 2.0f);
        float f8 = f4 / 2.0f;
        if (f7 < 1.0f) {
            f6 = f8 * f7 * f7 * f7;
        } else {
            float f9 = f7 - 2.0f;
            f6 = f8 * ((f9 * f9 * f9) + 2.0f);
        }
        return f6 + f3;
    }

    public static float easeOut(float f2, float f3, float f4, float f5) {
        float f6 = (f2 / f5) - 1.0f;
        return (f4 * ((f6 * f6 * f6) + 1.0f)) + f3;
    }

    /* renamed from: ًًًٌٌٌٍٍَُُِْْْٟٜٕٟٟٟٟٜٖٓٓٛٗٚٛٚٝٙٔٓٓٛٓٚ٘  reason: not valid java name and contains not printable characters */
    private static String m5298(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20254));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13245));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 27335));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍٍٍٍُِّّْْْْْٕٕٖٜٟٟٕٟٝٗٞٚٛٞٙ٘ٙٓٛٔٙٗٔ  reason: not valid java name and contains not printable characters */
    private static int m5299(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1921068863);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
