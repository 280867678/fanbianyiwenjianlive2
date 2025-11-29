package com.ta.utdid2.a.a;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class d {
    public static byte[] getBytes(int i2) {
        byte[] bArr = {(byte) ((r3 >> 8) % 256), (byte) (r3 % 256), (byte) (r3 % 256), (byte) (i2 % 256)};
        int i3 = i2 >> 8;
        int i4 = i3 >> 8;
        return bArr;
    }

    /* renamed from: ًًٌٌٌٍََََُُُِِّْْْٖٖٜٟٜٝٛٞٓٛٚٝٗ٘ٓ٘ٔٞٓ٘ٛ  reason: not valid java name and contains not printable characters */
    private static String m5169(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 58194));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 22151));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 3177));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍٍَُُِِِِّٟٖٖٖٗٚٙٓٛٛٚٝٚٙ٘ٙٔٛٚٛ٘ٔٛٚٙٚ  reason: not valid java name and contains not printable characters */
    private static int m5170(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1808218761;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
