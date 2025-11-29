package com.bytedance.sdk.openadsdk;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public interface TTFeedAd extends TTNativeAd {

    /* loaded from: classes.dex */
    public interface VideoAdListener {
        /* renamed from: ًًًًٌٌٍٍَُُُِْْْٕٟٟٜٟٛ٘ٝٞٗٓٔٓٔٛٔٗٛٚٓٓٗٗٓ  reason: not valid java name and contains not printable characters */
        private static String m861(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 42290));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 30786));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 60615));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍَََِّْْٟٟٖٕٜٖٟٟٝٝٞٙ٘ٚٝٚٓٔٛٚٚٗٔٛٗٗٗٗ  reason: not valid java name and contains not printable characters */
        private static int m862(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 852028150;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void onProgressUpdate(long j2, long j3);

        void onVideoAdComplete(TTFeedAd tTFeedAd);

        void onVideoAdContinuePlay(TTFeedAd tTFeedAd);

        void onVideoAdPaused(TTFeedAd tTFeedAd);

        void onVideoAdStartPlay(TTFeedAd tTFeedAd);

        void onVideoError(int i2, int i3);

        void onVideoLoad(TTFeedAd tTFeedAd);
    }

    /* renamed from: ًٌٍُُُُُِِِّّّْْٜٟٟٟٜٜٖٚٛٞٚٚٚ٘ٚ٘ٞٙٚٙٗٝٝٛ  reason: not valid java name and contains not printable characters */
    private static int m859(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1577035431;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٍٍٍَََُُِّْْٟٜٜٖٟٙ٘ٓٗٛٞٙٔٚٝٛٛٗٗٔ٘ٚٙٓ٘ٝ  reason: not valid java name and contains not printable characters */
    private static String m860(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24783));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 56206));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 57401));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    double getVideoDuration();

    void setVideoAdListener(VideoAdListener videoAdListener);
}
