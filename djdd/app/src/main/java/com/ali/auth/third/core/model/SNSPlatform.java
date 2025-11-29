package com.ali.auth.third.core.model;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public enum SNSPlatform {
    PLATFORM_ALIPAY3(m92("꺤↱鰐ﾏ꺄↤鱊").intern());
    
    private String platform;

    SNSPlatform(String str) {
        this.platform = str;
    }

    /* renamed from: ًٌٌٍٍََُُُِِّّّْٟٟٖٕٟٜٕٕٟٟ٘ٝٔٞ٘٘ٝٛٔٚٞ٘ٞٗ  reason: not valid java name and contains not printable characters */
    private static String m92(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 44773));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 8669));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 40057));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍٍٍٍٍَََِِِِّْْٟٖٟٟٟٖٟٛٓ٘ٙٚٓٓٛٛٝٔٚٝ٘  reason: not valid java name and contains not printable characters */
    private static int m93(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2033591234);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String getPlatform() {
        return this.platform;
    }
}
