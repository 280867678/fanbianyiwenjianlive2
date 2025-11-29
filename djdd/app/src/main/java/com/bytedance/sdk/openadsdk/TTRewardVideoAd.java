package com.bytedance.sdk.openadsdk;

import a.b.a.d0;
import android.app.Activity;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;

/* loaded from: classes.dex */
public interface TTRewardVideoAd {

    /* loaded from: classes.dex */
    public interface RewardAdInteractionListener {
        /* renamed from: ًًٌٌٍٍِِّّّّْْْْْٖٕٟٟٕٟٖٝٗٗٓ٘ٗٞٛٔٔٙٚٗٔٙٓ  reason: not valid java name and contains not printable characters */
        private static String m895(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 58756));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 2719));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 60038));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٌٌَُِْْْٖٖٟٕٟٟٕٖٟٕٞٝٞ٘ٛٞٞٚٓٓٓٞٚٚٓٗٗٔ  reason: not valid java name and contains not printable characters */
        private static int m896(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2061230566;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void onAdClose();

        void onAdShow();

        void onAdVideoBarClick();

        void onRewardVerify(boolean z, int i2, String str);

        void onSkippedVideo();

        void onVideoComplete();

        void onVideoError();
    }

    /* renamed from: ًٍُُُِّّّّّْٜٜٜٖٓٚٞٔٔٙٙٗٗٓٙٙ٘ٓٙٝ٘ٓٔٛٗٗٞٗ  reason: not valid java name and contains not printable characters */
    private static String m893(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 63544));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 9807));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 64205));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٍََُُُِِِّْْْْْٕٜٕٕٜ٘ٚ٘ٞٙٔٞٝٔ٘ٚٚٙٔٓ٘  reason: not valid java name and contains not printable characters */
    private static int m894(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1085688631);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    int getInteractionType();

    Map<String, Object> getMediaExtraInfo();

    void setDownloadListener(TTAppDownloadListener tTAppDownloadListener);

    void setRewardAdInteractionListener(RewardAdInteractionListener rewardAdInteractionListener);

    void setShowDownLoadBar(boolean z);

    @d0
    void showRewardVideoAd(Activity activity);

    void showRewardVideoAd(Activity activity, TTAdConstant.RitScenes ritScenes, String str);
}
