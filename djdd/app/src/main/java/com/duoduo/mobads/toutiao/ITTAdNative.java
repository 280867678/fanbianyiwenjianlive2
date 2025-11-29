package com.duoduo.mobads.toutiao;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;

/* loaded from: classes.dex */
public interface ITTAdNative {

    /* loaded from: classes.dex */
    public interface BannerAdListener {
        /* renamed from: ًًًٌٌٍٍََُُُِِِِّّّّّْٕٕٟٞٛٙٝٓٙٛ٘ٗٙ٘ٛٔٓ٘  reason: not valid java name and contains not printable characters */
        private static String m3057(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 22784));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 41252));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 11740));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٍٍَََِّّّّْْٕٖٜٕٜٖٟٖٕٗٓٗٝٞٙ٘ٓٗٙٗ٘ٝٛٔٙٙٚ  reason: not valid java name and contains not printable characters */
        private static int m3058(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1910045654;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void onBannerAdLoad(ITTBannerAd iTTBannerAd);

        void onError(int i2, String str);
    }

    /* loaded from: classes.dex */
    public interface FeedAdListener {
        /* renamed from: ًًًًًًٌٌٌٍٍََُُُِِّْٖٖٟٟٜٟٙٙٝ٘ٓٗٙٓٙٛٗٙٚ٘  reason: not valid java name and contains not printable characters */
        private static int m3059(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1211207436;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍََُُّّْْٜٜٖٜٕٓٗٙٞٙٔٔٗٓٝٔٛٞٗٓٝٝٓ٘ٗٔٙ  reason: not valid java name and contains not printable characters */
        private static String m3060(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 6304));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 57922));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 64235));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void onError(int i2, String str);

        void onFeedAdLoad(List<ITTFeedAd> list);
    }

    /* loaded from: classes.dex */
    public interface InteractionAdListener {
        /* renamed from: ًًًٌٌٍَََُِِّّْْٕٕٕٕٕٓ٘٘ٓٔٝ٘٘ٙٗ٘٘ٗٓٚ٘ٝٓٝ  reason: not valid java name and contains not printable characters */
        private static String m3061(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 14694));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 55907));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 19398));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٍُِّّّّْٜٜٖٖٟٖٞٚٗٗٚٗٗٞٔٚٔٗ٘ٚٗٛٝٝٗٔٗ  reason: not valid java name and contains not printable characters */
        private static int m3062(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1017240206);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void onError(int i2, String str);

        void onInteractionAdLoad(ITTInteractionAd iTTInteractionAd);
    }

    /* loaded from: classes.dex */
    public interface RewardVideoAdListener {
        /* renamed from: ًٌٌٌٌٌَََُُُِّّّْْْْٕٖٕٜٜٖٟٓٝ٘ٛٙٚ٘٘ٚٝٓٛٙ  reason: not valid java name and contains not printable characters */
        private static String m3063(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 29053));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 36869));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 51779));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍَََُِِِِّْْٜٜٕٟٕٜٕٝٗٝٔٔٗٙٙٞٚٚٛٝٛ٘ٞٓ  reason: not valid java name and contains not printable characters */
        private static int m3064(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 361726435;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void onError(int i2, String str);

        void onRewardVideoAdLoad(ITTRewardVideoAd iTTRewardVideoAd);

        void onRewardVideoCached();
    }

    /* loaded from: classes.dex */
    public interface SplashAdListener {
        /* renamed from: ًًًًٌٌٌٍٍََُِِٖٕٖٖٖٟٕٞٓٔٞٞ٘ٛٚٝٔٛٔٙٗٙٗٔٙٗ  reason: not valid java name and contains not printable characters */
        private static String m3065(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 61677));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 50755));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 42443));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍَََُُُِّْْٖٕٕٜٟٟٟٜٝٚٚٔٚٔٓٗٓٞٞٞٚ٘ٚ٘ٞ  reason: not valid java name and contains not printable characters */
        private static int m3066(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 994649003;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void onError(int i2, String str);

        void onSplashAdLoad(ITTSplashAd iTTSplashAd);

        void onTimeout();
    }

    /* renamed from: ًًًُُِِّّْْْْٟٖٕٖٟٖٖٟٜٕٜٔٓ٘ٙٞٚٙٙٝ٘ٓٙٛٔٓٙ  reason: not valid java name and contains not printable characters */
    private static String m3055(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 25497));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 44518));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 19668));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍَِِّّّّّْْٟٖٕٟٜٖٜٖ٘ٔ٘ٝٚٛٗٓٗٝٔٞٙٙٗ٘ٔٚٗ  reason: not valid java name and contains not printable characters */
    private static int m3056(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2047821176;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    void loadBannerAd(b bVar, BannerAdListener bannerAdListener);

    void loadFeedAd(b bVar, FeedAdListener feedAdListener);

    void loadSplashAd(b bVar, SplashAdListener splashAdListener, int i2);
}
