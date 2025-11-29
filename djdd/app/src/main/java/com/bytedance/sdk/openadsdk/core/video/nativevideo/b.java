package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: IMediaLayout.java */
/* loaded from: classes.dex */
public interface b {

    /* compiled from: IMediaLayout.java */
    /* loaded from: classes.dex */
    public enum a {
        f2493a,
        f2494b,
        f2495c,
        f2496d,
        f2497e,
        f2498f;

        /* renamed from: ًٌٌٍٍٍٍُُِّْْْٖٖٕٖٟٕٟٕٕٕٝٓٞٚٚٝٗٚٗٚٓٝٙٛٝٝ  reason: not valid java name and contains not printable characters */
        private static int m1617(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 297479009;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٍٍٍَََُُُُّّْْٖٖٕٕٜٕٜٕٞٛٞٗٛٙٛٔٗٛٓٔٙٙٚٞ  reason: not valid java name and contains not printable characters */
        private static String m1618(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 53000));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 14400));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 26783));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* renamed from: ٌََُُُُُِِّّْْْْٕٕٜٕٜٕٖٕٜٜٓٞٓٔٗٛٔٓٛٚٓٗٚٓ  reason: not valid java name and contains not printable characters */
    private static String m1615(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 54965));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 57669));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 10654));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٌٍََُُُُّٕٕٕٖٟٕٖٕٛٗٛٝٚٚٓٙٓٛٝٚٚٙٗٗٚٛ  reason: not valid java name and contains not printable characters */
    private static int m1616(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1273818943;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
