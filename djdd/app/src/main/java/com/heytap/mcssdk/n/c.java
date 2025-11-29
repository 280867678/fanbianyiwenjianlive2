package com.heytap.mcssdk.n;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class c {
    public static final int APP_CALL_LIMITED = 13;
    public static final int ERROR = -2;
    public static final int HTTP_ACTION_NOT_ALLOWED = 12;
    public static final int INSUFFICIENT_ISV_PERMISSIONS = 11;
    public static final int INVALID_APP_KEY = 14;
    public static final int INVALID_ARGUMENTS = 41;
    public static final int INVALID_ENCODING = 25;
    public static final int INVALID_METHOD = 20;
    public static final int INVALID_SIGNATURE_SIGN = 16;
    public static final int INVALID_TIMESTAMP = 19;
    public static final int INVALID_VERSION = 23;
    public static final int IP_BLACK_LIST = 26;
    public static final int MISSING_APP_KEY = 15;
    public static final int MISSING_METHOD = 21;
    public static final int MISSING_REQUIRED_ARGUMENTS = 40;
    public static final int MISSING_SIGNATURE = 17;
    public static final int MISSING_TIMESTAMP = 18;
    public static final int MISSING_VERSION = 22;
    public static final int SERVICE_CURRENTLY_UNAVAILABLE = -1;
    public static final int SUCCESS = 0;
    public static final int UNSUPPORTED_VERSION = 24;

    /* renamed from: ٌََُُِِِِّٟٟٖٖٜٜٜٜٙٗٙٓٓٗٙٞٚٔٙٛٚٝٗٝٙٓٞٚٝٞ  reason: not valid java name and contains not printable characters */
    private static String m4377(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 7795));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 9153));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 40964));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍٍََُِِّْْْٕٟٟٟٟٜٕٕٟٜٛٞٓ٘ٔٛٗٙ٘ٝٙٚٛٝ  reason: not valid java name and contains not printable characters */
    private static int m4378(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1668488200;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
