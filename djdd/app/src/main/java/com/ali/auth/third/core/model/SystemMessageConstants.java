package com.ali.auth.third.core.model;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class SystemMessageConstants extends KernelMessageConstants {
    public static final int BIND_CANCEL_CODE = 10102;
    public static final int H5_LOGIN_FAILURE = 10101;
    public static final int INVALID_CALL = 10096;
    public static final int INVALID_PARAM = 10097;
    public static final int JS_BRIDGE_ANNOTATION_NOT_PRESENT = 952;
    public static final int JS_BRIDGE_METHOD_NOT_FOUND = 951;
    public static final int JS_BRIDGE_MODULE_NOT_FOUND = 10000;
    public static final int NET_WORK_ERROR = 10099;
    public static final int NPE_ERROR = 10098;
    public static final int TAOBAO_CANCEL_CODE = 10004;
    public static final int TAOBAO_ERROR_CODE = 10005;
    public static final int USER_CANCEL_CODE = 10003;

    /* renamed from: ًًًًًٌَُُّّّْٖٜٕٖٕٖٕٕٜٕ٘٘ٙ٘ٛ٘ٞ٘٘ٔ٘ٞٓ٘ٞٙٞ  reason: not valid java name and contains not printable characters */
    private static String m106(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 39378));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 7877));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 41218));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍٍَُِِّٟٖٟٕٜٜٟٖٟٟٕٕٟٜٖٝٔٛٝٝٝٞ٘ٔٓٙٗٗ  reason: not valid java name and contains not printable characters */
    private static int m107(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 308799867;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
