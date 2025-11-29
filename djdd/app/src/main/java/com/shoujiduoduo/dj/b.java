package com.shoujiduoduo.dj;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: Manifest.java */
/* loaded from: classes.dex */
public final class b {

    /* compiled from: Manifest.java */
    /* loaded from: classes.dex */
    public static final class a {
        public static final String MIPUSH_RECEIVE = "com.shoujiduoduo.dj.permission.MIPUSH_RECEIVE";

        /* renamed from: ًًٍََُُُُُِِِِِِِّّّّْْٜٕٖٟٙٞٓٝٙٗٛٝ٘ٙٚٝٙ  reason: not valid java name and contains not printable characters */
        private static String m4680(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 16064));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 5197));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61861));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٍٍُُُُِِّّّٖٜٕٖٕٖٖٕٕٜٟٓٛٛٔٝٗٚ٘ٗٛٞٞٞٛٚ  reason: not valid java name and contains not printable characters */
        private static int m4681(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1737380283);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* renamed from: ًًٌٌٍٍٍٍََِّْٟٟٜٖٜٟٖٜٕٖٝٙٓٞٛٓٗ٘ٙٔٗٚٚٗٓٞ٘  reason: not valid java name and contains not printable characters */
    private static int m4678(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1651877831;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍٍَََُِِّّٜٟٜٜٕٜٖٝٝٝٗٛٔٞ٘ٝ٘ٝٞٞٗ٘ٚٛٝٚ  reason: not valid java name and contains not printable characters */
    private static String m4679(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 33826));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 60175));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 21896));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
