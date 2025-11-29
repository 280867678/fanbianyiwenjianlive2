package com.bytedance.sdk.openadsdk.downloadnew.core;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: ITTJSDownloadAdapter.java */
/* loaded from: classes.dex */
public interface b extends com.bytedance.sdk.openadsdk.downloadnew.core.a {

    /* compiled from: ITTJSDownloadAdapter.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًٌٍٍٍٍََََُِِِّّّّْٜٜٟٖٕٟٓٔ٘ٞٛٗٙٞٞٙٝٝٛٞٞ  reason: not valid java name and contains not printable characters */
        private static String m2037(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 11713));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 52389));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 23748));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍَُُُُُُُِِّّّٜٜٜٖٟٖٜٖٞٓٝٚٔ٘ٞٓٞٚٗٝٝٙٗ  reason: not valid java name and contains not printable characters */
        private static int m2038(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1639019617);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* renamed from: ًًٌٍٍٍَُُِِِّْْٜٟٕٟٕٕٟٙٓٗٛٓٓٞٔٚٗٔٝٔٗٛٚٚٛ  reason: not valid java name and contains not printable characters */
    private static String m2035(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 22429));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 20487));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 40357));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٌٍََُُُُّٟٖٜٖٕٜٟٟٟٞٔٞٛٓٗٗٙٗٓٞٙٗٗٗٞٙ  reason: not valid java name and contains not printable characters */
    private static int m2036(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 690907424;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    void a(a aVar);
}
