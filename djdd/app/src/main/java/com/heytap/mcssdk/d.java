package com.heytap.mcssdk;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f5317a = false;

    /* renamed from: b  reason: collision with root package name */
    public static final String f5318b = "com.heytap.mcssdk";

    /* renamed from: c  reason: collision with root package name */
    public static final String f5319c = "release";

    /* renamed from: d  reason: collision with root package name */
    public static final String f5320d = "";

    /* renamed from: e  reason: collision with root package name */
    public static final int f5321e = 2002;

    /* renamed from: f  reason: collision with root package name */
    public static final String f5322f = "2.0.2";

    /* renamed from: ًًٌٌٌٌَََُُِِِّّْٜٖٖٕٓٗٓٞٔٗٞ٘ٛٛٚٔٔٗ٘ٗٔٞٛ  reason: not valid java name and contains not printable characters */
    private static String m4343(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 44194));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 48972));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 17690));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٍَََُُُُِّّْْٜٕٜٟٖٖٜٕٔ٘ٞٛٓٔٝٚٝٙٔٚٓٛ  reason: not valid java name and contains not printable characters */
    private static int m4344(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1315643538);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
