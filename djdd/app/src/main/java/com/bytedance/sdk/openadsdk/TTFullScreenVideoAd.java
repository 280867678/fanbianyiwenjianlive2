package com.bytedance.sdk.openadsdk;

import a.b.a.d0;
import android.app.Activity;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;

/* loaded from: classes.dex */
public interface TTFullScreenVideoAd {

    /* loaded from: classes.dex */
    public interface FullScreenVideoAdInteractionListener {
        /* renamed from: ًًًًٌٍُُّّّْْْٜٜٟٖٖٜٛٚٔ٘ٔٙٛٔٚٝٛٚٛٓٝٚٚٝٔٞ  reason: not valid java name and contains not printable characters */
        private static int m867(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1727505631;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌٍَُِِّّْْْْْٖٟٜٖٕٖٟٕٜٔٛٞٚٙٙٝٗٗٓٛٚٓ  reason: not valid java name and contains not printable characters */
        private static String m868(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 30504));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 42171));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 28264));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void onAdClose();

        void onAdShow();

        void onAdVideoBarClick();

        void onSkippedVideo();

        void onVideoComplete();
    }

    /* renamed from: ًًًٌٌٌٌٍٍَُِِِّّْْْْٜٜٜٜٖٟٞٞٝٛٓٗٓٞٝٙٚٝٞٓ  reason: not valid java name and contains not printable characters */
    private static int m865(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1564991839);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌَُِّّّّّّْْْٕٕٖٕٖٟٗٞٗٓٞٝٓٓٗٝٔٚٛٔٞٔٔٗ  reason: not valid java name and contains not printable characters */
    private static String m866(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 8110));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 61414));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 47274));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    int getInteractionType();

    Map<String, Object> getMediaExtraInfo();

    void setDownloadListener(TTAppDownloadListener tTAppDownloadListener);

    void setFullScreenVideoAdInteractionListener(FullScreenVideoAdInteractionListener fullScreenVideoAdInteractionListener);

    void setShowDownLoadBar(boolean z);

    @d0
    void showFullScreenVideoAd(Activity activity);

    void showFullScreenVideoAd(Activity activity, TTAdConstant.RitScenes ritScenes, String str);
}
