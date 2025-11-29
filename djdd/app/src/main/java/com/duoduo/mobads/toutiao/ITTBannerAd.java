package com.duoduo.mobads.toutiao;

import android.view.View;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public interface ITTBannerAd {

    /* loaded from: classes.dex */
    public interface AdInteractionListener {
        /* renamed from: ًًًًٌٌٌٍََُُّْْْٜٖٜٟٖٜٟٜٓٓٚ٘ٞٙٚٞٗٗٝٚٚٚٓٙ  reason: not valid java name and contains not printable characters */
        private static int m3073(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-194906314);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٍٍٍُِّّّٖٜٖٟٟٟٜٟٕٕٖٕٖ٘ٚٛ٘ٚٔٓٝٔٛٔٝٛٞ  reason: not valid java name and contains not printable characters */
        private static String m3074(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 52463));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 38635));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 48572));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void onAdClicked(View view, int i2);

        void onAdShow(View view, int i2);
    }

    /* renamed from: ًًٌٌٌٍٍٍَََُُِِّّْْٖٟٖٜٟٕ٘ٔٔٗٚٗ٘ٙٙٓ٘ٔٓٗٚ  reason: not valid java name and contains not printable characters */
    private static String m3071(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 7560));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 6461));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 20018));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٍَُِْْْْٖٟٖٖٖٖٙٝٚٗ٘٘ٝٛ٘ٚٚٙ٘ٗٙٙٛٗٙٞٛٛ  reason: not valid java name and contains not printable characters */
    private static int m3072(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 158989014;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    View getBannerView();

    int getInteractionType();

    void setBannerInteractionListener(AdInteractionListener adInteractionListener);

    void setDownloadListener(ITTAppDownloadListener iTTAppDownloadListener);

    void setSlideIntervalTime(int i2);
}
