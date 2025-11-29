package com.bytedance.sdk.openadsdk.core.c;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: FrequentCallControllerAdapter.java */
/* loaded from: classes.dex */
public class b {
    public static boolean a(String str) {
        return com.bytedance.sdk.openadsdk.multipro.b.b() ? com.bytedance.sdk.openadsdk.multipro.c.b.a(str) : a.a().a(str);
    }

    public static String b() {
        return com.bytedance.sdk.openadsdk.multipro.b.b() ? com.bytedance.sdk.openadsdk.multipro.c.b.d() : a.a().c();
    }

    /* renamed from: ًٌٌٍٍٍََُّْْْْٕٜٟٖٙٗٓٗٙٞٔٝٓٚٝ٘ٚٛ٘ٝٗٚ٘ٛ٘ٝ  reason: not valid java name and contains not printable characters */
    private static String m1279(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 54838));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 4187));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 15667));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٌَََُُِِِٖٜٕٟٖٖٟٛٔٓٚٙٙٙٔٙٗٛٚٝٔٙٓٓٙٞٛ  reason: not valid java name and contains not printable characters */
    private static int m1280(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-767676597);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static boolean a() {
        return com.bytedance.sdk.openadsdk.multipro.b.b() ? com.bytedance.sdk.openadsdk.multipro.c.b.c() : a.a().b();
    }
}
