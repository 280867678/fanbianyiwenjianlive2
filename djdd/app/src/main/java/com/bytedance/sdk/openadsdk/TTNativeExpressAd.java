package com.bytedance.sdk.openadsdk;

import a.b.a.d0;
import android.app.Activity;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.multipro.b.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public interface TTNativeExpressAd {

    /* loaded from: classes.dex */
    public interface AdInteractionListener extends ExpressAdInteractionListener {
        /* renamed from: ًًٌٌٍٍٍَُُُِْٜٕٜٖٜٟٕٖٖٗ٘ٝٗٛٛٝٛٚٚٚٓٚٙٗٙٗٝ  reason: not valid java name and contains not printable characters */
        private static int m887(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1134329277;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍَُُِّّْْٟٜٜٟٕٜٚٛٝٓٝٝ٘ٙٔٔٝٓٔٞٛٗٛٙٝٙٚٛ٘  reason: not valid java name and contains not printable characters */
        private static String m888(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 619));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 29832));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 20261));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void onAdDismiss();
    }

    /* loaded from: classes.dex */
    public interface ExpressAdInteractionListener {
        /* renamed from: ٌٌٍَُُُُِِِِّّْْٜٕٖٟٖٕٜٕٖٜٟٖٖٙٔٗٛٛ٘ٗٓٝٓٛ  reason: not valid java name and contains not printable characters */
        private static String m889(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 58420));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 19995));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 26950));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍَِّْْْٕٖٖٖٕٜٕٕٕٔٞ٘ٗ٘ٚٝٙٗٙٝ٘٘ٓٓٔٙٞ٘ٗ  reason: not valid java name and contains not printable characters */
        private static int m890(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-814781730);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void onAdClicked(View view, int i2);

        void onAdShow(View view, int i2);

        void onRenderFail(View view, String str, int i2);

        void onRenderSuccess(View view, float f2, float f3);
    }

    /* loaded from: classes.dex */
    public interface ExpressVideoAdListener {
        /* renamed from: ٌٌٍٍٍٍََُِِِّّٖٖٕٟٖٗٝٞٙ٘ٚٓٚٓٝٙ٘ٞٛٗٛٛٛٔٗٛ  reason: not valid java name and contains not printable characters */
        private static String m891(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 51159));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 60131));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 57924));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍَُِّّّٖٜٕٕٟٟٕٖٟٝٛٔ٘ٙٝٝٝٗٙٚ٘ٓٛٞٝٗٓٝٔ  reason: not valid java name and contains not printable characters */
        private static int m892(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1203571453);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void onClickRetry();

        void onProgressUpdate(long j2, long j3);

        void onVideoAdComplete();

        void onVideoAdContinuePlay();

        void onVideoAdPaused();

        void onVideoAdStartPlay();

        void onVideoError(int i2, int i3);

        void onVideoLoad();
    }

    /* renamed from: ًًًٌٌٍٍٍَََُُُِِِّّّْٜٜٟٕٖٖ٘ٓٔٝ٘ٓٞٙٗٞٛٗ٘  reason: not valid java name and contains not printable characters */
    private static int m885(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 327946623;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًَُُِِّّْٕٜٕٜٖٜٖٖٓٓٔٚٙٛٙٚٔٙٚٛ٘ٚٗٙٝٗٛٛ٘٘  reason: not valid java name and contains not printable characters */
    private static String m886(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 36269));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12798));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42854));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    void destroy();

    View getExpressAdView();

    List<FilterWord> getFilterWords();

    int getImageMode();

    int getInteractionType();

    Map<String, Object> getMediaExtraInfo();

    a getVideoModel();

    void render();

    void setCanInterruptVideoPlay(boolean z);

    void setDislikeCallback(Activity activity, TTAdDislike.DislikeInteractionCallback dislikeInteractionCallback);

    void setDislikeDialog(TTDislikeDialogAbstract tTDislikeDialogAbstract);

    void setDownloadListener(TTAppDownloadListener tTAppDownloadListener);

    void setExpressInteractionListener(AdInteractionListener adInteractionListener);

    void setExpressInteractionListener(ExpressAdInteractionListener expressAdInteractionListener);

    void setSlideIntervalTime(int i2);

    void setVideoAdListener(ExpressVideoAdListener expressVideoAdListener);

    @d0
    void showInteractionExpressAd(Activity activity);
}
