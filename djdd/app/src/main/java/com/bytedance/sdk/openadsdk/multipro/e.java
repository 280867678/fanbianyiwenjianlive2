package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.n;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: TTPathConst.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static String f3459a = "com.bytedance.openadsdk";

    /* renamed from: b  reason: collision with root package name */
    public static String f3460b = m2395("췎삹茵ﾋ췈삸茯ￅ춂샹").intern() + f3459a + m2395("춃삂茏ﾲ췘삺茯ﾖ췽삤茴ﾉ췄삲茾ﾍ").intern();

    static {
        a();
    }

    public static void a() {
        if (n.a() != null) {
            f3459a = n.a().getPackageName();
            f3460b = m2395("췎삹茵ﾋ췈삸茯ￅ춂샹").intern() + f3459a + m2395("춃삂茏ﾲ췘삺茯ﾖ췽삤茴ﾉ췄삲茾ﾍ").intern();
        }
    }

    /* renamed from: ًًًًٍٍِِِْْٕٕٖٖٖٟٜٕٕٓٝٝٛٝٙٗٗٝٞٗٞٓٛٝٗ٘ٞٗٔ  reason: not valid java name and contains not printable characters */
    private static String m2395(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 52653));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49366));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33627));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍَِِّّْٟٕٖٖٟٕٜٜٟٖٟٜٖٟٙٛٚٓٔٙٙٙ٘ٝٞٝٔٙٗٓ  reason: not valid java name and contains not printable characters */
    private static int m2396(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1541053565);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
