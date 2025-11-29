package com.bytedance.sdk.openadsdk;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public interface TTAdDislike {

    /* loaded from: classes.dex */
    public interface DislikeInteractionCallback {
        /* renamed from: ًٌٌٍٍٍَُِِِّّّْْٜٟٜٕٜٟٜٜٖٕٖٟٜٗٓٝٔٛٚٛٔٛٝ٘  reason: not valid java name and contains not printable characters */
        private static int m809(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1413971273);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٍَُُُِِّْٖٕٟٕٜٖٖٞٔٙٝٛٞٙ٘ٝ٘٘ٙٞٔٔٛٛٞٓ  reason: not valid java name and contains not printable characters */
        private static String m810(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 30321));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 20106));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 55785));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void onCancel();

        void onSelected(int i2, String str);
    }

    /* renamed from: ًًٍٍَََُُِِِّّّْْْْٕٜٕٖٜٖٖ٘٘ٛٓٛٝٔٝٔٝٔٚٓٔ  reason: not valid java name and contains not printable characters */
    private static int m807(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1525285603);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍٍٍَُُِِِْْْٜٟٖٜٜٟٕٜٜٟٖٜٕٓٝٗٞٙٞٗٓٙٚٛ  reason: not valid java name and contains not printable characters */
    private static String m808(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 59384));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 36132));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 30969));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    void setDislikeInteractionCallback(DislikeInteractionCallback dislikeInteractionCallback);

    void showDislikeDialog();
}
