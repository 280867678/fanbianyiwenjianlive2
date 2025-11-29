package com.ali.auth.third.core.rpc.protocol;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static ThreadLocal<String> f982a = new ThreadLocal<>();

    public static String a() {
        return f982a.get();
    }

    public static void a(String str) {
        f982a.set(str);
    }

    /* renamed from: ًًًٍٍٍَُُِِِِِْْْٕٖٜٕٜٟٖٖٕٖٜٞٚٛ٘ٝٙٚٔٔٝٗٔ  reason: not valid java name and contains not printable characters */
    private static String m136(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 40415));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 53983));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 40110));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌََُُِّّّّْْٜٕٖٖٟٟٜٝٞٙ٘ٞٝٛٚٔٙ٘ٚٗٞٗٔٓ  reason: not valid java name and contains not printable characters */
    private static int m137(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1991105140);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
