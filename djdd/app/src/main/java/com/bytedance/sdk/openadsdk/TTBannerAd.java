package com.bytedance.sdk.openadsdk;

import android.view.View;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;

/* loaded from: classes.dex */
public interface TTBannerAd {

    /* loaded from: classes.dex */
    public interface AdInteractionListener {
        /* renamed from: ًٌٌٍٍٍٍُُِِِِّّْٜٜٟٜٜٖٖٜٛٛٛٝٝٗٚٙٔٙٙٚٗٞ٘ٔ  reason: not valid java name and contains not printable characters */
        private static int m843(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-404191097);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍٍٍَُِِْْْٖٟٜٟٟٟٖٜٖٞٞٝٓٗٚٚٞٙٓٞٗٔٙٚٙٝٔ  reason: not valid java name and contains not printable characters */
        private static String m844(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 14840));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 12392));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 38335));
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

    /* renamed from: ًٌٍٍََُُِِِِّّّّْْْٟٜٕٜٕ٘ٗٛٓٓٗ٘ٚٓٞٓٔٓٞٞٛ  reason: not valid java name and contains not printable characters */
    private static String m841(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 23220));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 36964));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 49064));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍٍٍٍٍََُُُِِِِّْْْٕٕٖٖ٘ٔٗٙٓٔٔٚٗٙٛٞ٘ٛ  reason: not valid java name and contains not printable characters */
    private static int m842(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1141566923;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    View getBannerView();

    TTAdDislike getDislikeDialog(TTAdDislike.DislikeInteractionCallback dislikeInteractionCallback);

    int getInteractionType();

    Map<String, Object> getMediaExtraInfo();

    void setBannerInteractionListener(AdInteractionListener adInteractionListener);

    void setDownloadListener(TTAppDownloadListener tTAppDownloadListener);

    void setShowDislikeIcon(TTAdDislike.DislikeInteractionCallback dislikeInteractionCallback);

    void setSlideIntervalTime(int i2);
}
