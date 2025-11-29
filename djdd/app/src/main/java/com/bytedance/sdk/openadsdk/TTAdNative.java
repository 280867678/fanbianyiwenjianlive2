package com.bytedance.sdk.openadsdk;

import a.b.a.d0;
import a.b.a.g0;
import com.bytedance.sdk.openadsdk.a.b;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;

/* loaded from: classes.dex */
public interface TTAdNative {

    /* loaded from: classes.dex */
    public interface BannerAdListener extends b {
        /* renamed from: ًًًٌٌٍٍََََُُِِّّْْْٖٖٜٕٟٜٜٟٝٙ٘ٚٝٞٓٗٓٙٙٓ  reason: not valid java name and contains not printable characters */
        private static String m817(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 3966));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 22240));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 33093));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٍٍَِّّّٖٖٖٖٕٜٟٕٛٞ٘ٝٙٞٓٞٚٔٝٗٝٙٔٙٔٝٝٗٗ  reason: not valid java name and contains not printable characters */
        private static int m818(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2134619422);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @d0
        void onBannerAdLoad(TTBannerAd tTBannerAd);

        @Override // com.bytedance.sdk.openadsdk.a.b
        @d0
        void onError(int i2, String str);
    }

    /* loaded from: classes.dex */
    public interface DrawFeedAdListener extends b {
        /* renamed from: ًًٌٌٍٍَََِِّّْْٟٟٖٟٛٗٙ٘ٗٓٝٓٞٚ٘ٛٔٝٚٚٗٝٞٝٙ  reason: not valid java name and contains not printable characters */
        private static int m819(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1966254423;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍََََِّّّّّْْْْٜٖٕٜٔٔٗٔٚٞٝٝٔٗٝٗٗٛٗٙ٘ٞٞ  reason: not valid java name and contains not printable characters */
        private static String m820(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 37903));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 7264));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 59366));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @d0
        void onDrawFeedAdLoad(List<TTDrawFeedAd> list);

        @Override // com.bytedance.sdk.openadsdk.a.b
        @d0
        void onError(int i2, String str);
    }

    /* loaded from: classes.dex */
    public interface FeedAdListener extends b {
        /* renamed from: ًٌٌٌٍٍٍََََُُِِْْْْْٖٟٖٜٖٖٖٟ٘ٙٚ٘ٙٔٞٝٞٗٓٓ  reason: not valid java name and contains not printable characters */
        private static int m821(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-606189328);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٌٌٍٍُِّّْٜٕٜٖٕٖٜٜٟٕٜٜٗٚٗٗٛٗٗٚٚٓ٘٘ٔٙ  reason: not valid java name and contains not printable characters */
        private static String m822(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 25379));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 49878));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 24448));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.bytedance.sdk.openadsdk.a.b
        @d0
        void onError(int i2, String str);

        @d0
        void onFeedAdLoad(List<TTFeedAd> list);
    }

    /* loaded from: classes.dex */
    public interface FullScreenVideoAdListener extends b {
        /* renamed from: ًًًًٌٌٌٍٍُِّْٟٕٟٖٟٜٟ٘ٞٗٛٙٛٔٝٗ٘ٗٔٔ٘ٞٔٝٝٗٝ  reason: not valid java name and contains not printable characters */
        private static String m823(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 3514));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 18239));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 45000));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٍٍٍٍِِِّّٜٜٕٟٜٖٟٞٓ٘ٝٙٓٓٙ٘ٙٞٓٗٓٚٚٗٔٛٓٝٗ  reason: not valid java name and contains not printable characters */
        private static int m824(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1844487351);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.bytedance.sdk.openadsdk.a.b
        @d0
        void onError(int i2, String str);

        @d0
        void onFullScreenVideoAdLoad(TTFullScreenVideoAd tTFullScreenVideoAd);

        void onFullScreenVideoCached();
    }

    /* loaded from: classes.dex */
    public interface InteractionAdListener extends b {
        /* renamed from: ًًٌٌٍٍٍَُِِّٟٜٜٜٟٞٙٚٚٛ٘ٓٝٙٗٛٔٙٞٓ٘ٔٙٙٝٔٓٙ  reason: not valid java name and contains not printable characters */
        private static String m825(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 29492));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 50327));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 6561));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٍٍٍَُُُُِِّْْٟٖٜٟٕٖٜٕٜٜٟٟٕٗٛٝ٘ٞٓٞٚٗ٘ٛٓٗ  reason: not valid java name and contains not printable characters */
        private static int m826(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-663410069);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.bytedance.sdk.openadsdk.a.b
        @d0
        void onError(int i2, String str);

        @d0
        void onInteractionAdLoad(TTInteractionAd tTInteractionAd);
    }

    /* loaded from: classes.dex */
    public interface NativeAdListener extends b {
        /* renamed from: ًًٌٌٌٌٌٍٍَُِِّّّْْْٟٟٖٕٖٖٚٙٗٝٛٙٛٙ٘ٔٞٝٗٔٝ  reason: not valid java name and contains not printable characters */
        private static int m827(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1728816214);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٍٍٍَُُُُِِّّّْْْْٖٟٟٕٟٟٖٕٝٔٚٞ٘٘ٝٓٙٚٔٔ  reason: not valid java name and contains not printable characters */
        private static String m828(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 52079));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 23487));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 40479));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.bytedance.sdk.openadsdk.a.b
        @d0
        void onError(int i2, String str);

        @d0
        void onNativeAdLoad(List<TTNativeAd> list);
    }

    /* loaded from: classes.dex */
    public interface NativeExpressAdListener extends b {
        /* renamed from: ًًٌٌٌٌٍٍَُُْٟٖٟٜٜٟٕٟٜٜٖٟٕٖٖٓٙٓٗٗٔٞ٘ٔٚٔٙٚ  reason: not valid java name and contains not printable characters */
        private static int m829(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-133353006);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٍٍَََُُِْٟٜٜٜٕٕٟٖٚٙٛٞٝٝٗٙ٘ٞٗٗ٘ٓ٘ٞٛٞ  reason: not valid java name and contains not printable characters */
        private static String m830(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 674));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 55089));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 37283));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.bytedance.sdk.openadsdk.a.b
        @d0
        void onError(int i2, String str);

        @d0
        void onNativeExpressAdLoad(List<TTNativeExpressAd> list);
    }

    /* loaded from: classes.dex */
    public interface RewardVideoAdListener extends b {
        /* renamed from: ًًًًًٌَََُُُُِِِّّْْٕٖٟٖٖٖٝٛٙٙٗٝٝٙٝٗٔٛٞٓ  reason: not valid java name and contains not printable characters */
        private static String m831(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 39456));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 17593));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61310));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍٍٍٍٍَََُِِِِّٟٜٟٟٖٜٕٖٖٖٗٛٔٛٔ٘ٚٞٙٛٙٚ  reason: not valid java name and contains not printable characters */
        private static int m832(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1976561088);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.bytedance.sdk.openadsdk.a.b
        @d0
        void onError(int i2, String str);

        @d0
        void onRewardVideoAdLoad(TTRewardVideoAd tTRewardVideoAd);

        void onRewardVideoCached();
    }

    /* loaded from: classes.dex */
    public interface SplashAdListener extends b {
        /* renamed from: ًًًٌٌٍٍَّّّْْٜٟٕٕٟٕٖٖ٘ٚٓٓٓٛٔٔ٘ٝٚٗٛٔٓٛٝٗٔ  reason: not valid java name and contains not printable characters */
        private static String m833(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 53277));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 55198));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 49725));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٍٍٍٍَُِِِِِّّّْٜٜٖٜٖٙٓٝٔٞٙٔٛٚٓٗٚٝٚٗ٘ٓٞ  reason: not valid java name and contains not printable characters */
        private static int m834(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1877377277;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.bytedance.sdk.openadsdk.a.b
        @d0
        void onError(int i2, String str);

        @d0
        void onSplashAdLoad(TTSplashAd tTSplashAd);

        void onTimeout();
    }

    /* renamed from: ًًٌٌٍََُُِِّّّْْٟٟٟٜٖٟٕٟ٘٘٘ٙٛٙٝٝ٘ٛٝ٘ٚٛٛٛ  reason: not valid java name and contains not printable characters */
    private static int m815(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 556781098;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌَّّّْْْْٜٟٜٜٖٖٟٟٖٜٟٖٗٔٗٞٗٔٛ٘ٚٗٓ٘ٛٓٙٓٝ  reason: not valid java name and contains not printable characters */
    private static String m816(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 21456));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 65141));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 45765));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    void loadBannerAd(AdSlot adSlot, @g0 BannerAdListener bannerAdListener);

    void loadBannerExpressAd(AdSlot adSlot, @g0 NativeExpressAdListener nativeExpressAdListener);

    void loadDrawFeedAd(AdSlot adSlot, @g0 DrawFeedAdListener drawFeedAdListener);

    void loadExpressDrawFeedAd(AdSlot adSlot, @g0 NativeExpressAdListener nativeExpressAdListener);

    void loadFeedAd(AdSlot adSlot, @g0 FeedAdListener feedAdListener);

    void loadFullScreenVideoAd(AdSlot adSlot, @g0 FullScreenVideoAdListener fullScreenVideoAdListener);

    void loadInteractionAd(AdSlot adSlot, @g0 InteractionAdListener interactionAdListener);

    void loadInteractionExpressAd(AdSlot adSlot, @g0 NativeExpressAdListener nativeExpressAdListener);

    void loadNativeAd(AdSlot adSlot, @g0 NativeAdListener nativeAdListener);

    void loadNativeExpressAd(AdSlot adSlot, @g0 NativeExpressAdListener nativeExpressAdListener);

    void loadRewardVideoAd(AdSlot adSlot, @g0 RewardVideoAdListener rewardVideoAdListener);

    void loadSplashAd(AdSlot adSlot, @g0 SplashAdListener splashAdListener);

    void loadSplashAd(AdSlot adSlot, @g0 SplashAdListener splashAdListener, int i2);
}
