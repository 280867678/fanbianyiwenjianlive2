package com.ali.auth.third.core.model;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class SNSConfig {
    public String app_id;
    public String appsecret;
    public String pid;
    public SNSPlatform platform;
    public String sign_type;
    public String trustOpenId;
    public String callback = "";
    public String target_id = "";

    /* renamed from: ًًٌٍٍٍٍُِِِّّْْٕٜٜٖٟٟٜٖٞٝٝٛٞٞٙٗٝٛٛ٘ٔٚٓٔٓ  reason: not valid java name and contains not printable characters */
    private static String m90(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 42697));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 3038));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 22550));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍَُُُُِِِّْٟٜٖٕٜٕٜٕٛٔٙٗٔٝٙٝ٘ٗٞٛٗٞٔٙ  reason: not valid java name and contains not printable characters */
    private static int m91(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1959441673);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
