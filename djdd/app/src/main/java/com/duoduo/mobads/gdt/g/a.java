package com.duoduo.mobads.gdt.g;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: GdtAdPatternType.java */
/* loaded from: classes.dex */
public class a {
    public static final int NATIVE_1IMAGE_2TEXT = 4;
    public static final int NATIVE_2IMAGE_2TEXT = 1;
    public static final int NATIVE_3IMAGE = 3;
    public static final int NATIVE_VIDEO = 2;

    /* renamed from: ًٌٌٌٍٍٍََُُُِِّٖٜٖٜٜٟٜٔٗ٘ٙٚ٘ٓٔٗٛٚٗٞٙٞٗٝٛ  reason: not valid java name and contains not printable characters */
    private static String m3025(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 65412));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 36062));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 59434));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًٌََُُِِّّّْْٟٖٖٕٕٕٜٖٚٚٝٞٔٝٓٚٓٚٗٝٚٓٙ  reason: not valid java name and contains not printable characters */
    private static int m3026(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2132869424);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
