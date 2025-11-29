package com.bytedance.sdk.openadsdk;

import android.graphics.Bitmap;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public interface TTDrawFeedAd extends TTFeedAd {

    /* loaded from: classes.dex */
    public interface DrawVideoListener {
        /* renamed from: ًٌٌٌٍٍٍََُِِْٟٟٖٕٜٟٕٜٟٕٓٙٓٚٚٔٚٛٝ٘ٛٚٛٛٗٔ٘  reason: not valid java name and contains not printable characters */
        private static String m857(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 26735));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 29190));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 49469));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٌٌٌٌٍََُُُِِّّّْٖٖٟٖٜٕٜٗٞٛٗٚٔٔٞٓٙٛٛٔ  reason: not valid java name and contains not printable characters */
        private static int m858(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2085076037;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void onClick();

        void onClickRetry();
    }

    /* renamed from: ًًٍٍََُُِِّْٟٜٜٕٜٟٜٝٔٛٞٝٗٙٛٞ٘ٞٙٓٓٗٔٓٙٗٗٚ  reason: not valid java name and contains not printable characters */
    private static int m855(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1739629107;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٍٍٍَِِِِِِّّْْٕٕٕٖٟٞٚٗٝٝ٘ٓٗٛٓٚٛٗٙٛ  reason: not valid java name and contains not printable characters */
    private static String m856(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 53278));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 1025));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 6799));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    void setCanInterruptVideoPlay(boolean z);

    void setDrawVideoListener(DrawVideoListener drawVideoListener);

    void setPauseIcon(Bitmap bitmap, int i2);
}
