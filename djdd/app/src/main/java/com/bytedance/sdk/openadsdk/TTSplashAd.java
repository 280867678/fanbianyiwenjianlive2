package com.bytedance.sdk.openadsdk;

import a.b.a.g0;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;

/* loaded from: classes.dex */
public interface TTSplashAd {

    /* loaded from: classes.dex */
    public interface AdInteractionListener {
        /* renamed from: ًٌٍٍٍٍٍٍَََِِّْْٖٜٖٕٕٟٔٓٗٝٓٓٚٞ٘ٔٞٗٞٗٗٚٓٝ  reason: not valid java name and contains not printable characters */
        private static int m901(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1168789614;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌََُِِْٕٕٜٕٟٜٕٜٞٓٛٛٛٞٗٗٚٓٗٓٝٔٗ٘٘ٔٞ٘ٝ  reason: not valid java name and contains not printable characters */
        private static String m902(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 49865));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 18644));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 27728));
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

        void onAdSkip();

        void onAdTimeOver();
    }

    /* renamed from: ًًًٍِِِِّّّْٜٜٕٖٟٖٜ٘ٚٚٛٞٓٔٓٙٓٝٚٙٔٓٓٔٓٚٛٞ  reason: not valid java name and contains not printable characters */
    private static int m899(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-608951923);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍَََُُِّّْْْٖٟٟٟٕٟ٘ٗٔٗٓٚ٘ٓٞٛٞٝٞٓٛٔٞٓ  reason: not valid java name and contains not printable characters */
    private static String m900(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24782));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 17574));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 26266));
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

    @g0
    View getSplashView();

    void renderExpressAd(TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener);

    void setDownloadListener(TTAppDownloadListener tTAppDownloadListener);

    void setNotAllowSdkCountdown();

    void setSplashInteractionListener(AdInteractionListener adInteractionListener);
}
