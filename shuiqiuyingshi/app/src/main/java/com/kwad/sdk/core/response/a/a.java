package com.kwad.sdk.core.response.a;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ae;
import com.kwad.sdk.utils.at;
import com.kwad.sdk.utils.y;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class a {
    public static String A(AdInfo adInfo) {
        return adInfo.adBaseInfo.appName;
    }

    public static String B(AdInfo adInfo) {
        return adInfo.adBaseInfo.productName;
    }

    public static String C(AdInfo adInfo) {
        if (adInfo == null || adInfo.adBaseInfo == null) {
            return null;
        }
        return adInfo.adBaseInfo.appPackageName;
    }

    public static String D(AdInfo adInfo) {
        return adInfo.adBaseInfo.appDownloadCountDesc;
    }

    public static float E(AdInfo adInfo) {
        if (adInfo.adBaseInfo.appScore <= 0) {
            return 0.0f;
        }
        return adInfo.adBaseInfo.appScore / 10.0f;
    }

    public static float F(AdInfo adInfo) {
        float f = adInfo.adBaseInfo.appScore;
        if (f < 30.0f) {
            return 3.0f;
        }
        if (f < 35.0f) {
            return 3.5f;
        }
        if (f < 40.0f) {
            return 4.0f;
        }
        return f < 45.0f ? 4.5f : 5.0f;
    }

    public static String G(AdInfo adInfo) {
        return at.a(adInfo.adBaseInfo.adSourceDescription) ? "广告" : adInfo.adBaseInfo.adSourceDescription;
    }

    public static String H(AdInfo adInfo) {
        String str = "立即下载";
        if (adInfo == null) {
            return str;
        }
        String str2 = adInfo.adBaseInfo.adActionDescription;
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        if (!I(adInfo)) {
            str = "查看详情";
        }
        return str;
    }

    public static boolean I(AdInfo adInfo) {
        return L(adInfo) == 1;
    }

    public static boolean J(AdInfo adInfo) {
        return adInfo.adBaseInfo.adAttributeType == 1;
    }

    public static boolean K(AdInfo adInfo) {
        return adInfo.downloadSafeInfo.complianceInfo != null && I(adInfo) && adInfo.downloadSafeInfo.complianceInfo.titleBarTextSwitch == 1;
    }

    public static int L(AdInfo adInfo) {
        int i = adInfo.adBaseInfo.adOperationType;
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                return 0;
            }
        }
        return i2;
    }

    public static int M(AdInfo adInfo) {
        return adInfo.adBaseInfo.ecpm;
    }

    public static String N(AdInfo adInfo) {
        com.kwad.sdk.service.kwai.d dVar = (com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class);
        return y.a(dVar == null ? null : dVar.a(), adInfo.adConversionInfo.h5Url);
    }

    public static int O(AdInfo adInfo) {
        return adInfo.adConversionInfo.h5Type;
    }

    public static AdInfo.AdMaterialInfo.MaterialFeature P(AdInfo adInfo) {
        for (AdInfo.AdMaterialInfo.MaterialFeature materialFeature : adInfo.adMaterialInfo.materialFeatureList) {
            if (materialFeature != null && materialFeature.featureType == 2 && !TextUtils.isEmpty(materialFeature.materialUrl)) {
                return materialFeature;
            }
        }
        com.kwad.sdk.core.d.b.e("AdInfoHelper", "getImageMaterialFeature in null");
        return new AdInfo.AdMaterialInfo.MaterialFeature();
    }

    public static AdInfo.AdMaterialInfo.MaterialFeature Q(AdInfo adInfo) {
        for (AdInfo.AdMaterialInfo.MaterialFeature materialFeature : adInfo.adMaterialInfo.materialFeatureList) {
            if (materialFeature != null && materialFeature.featureType == 1 && !TextUtils.isEmpty(materialFeature.materialUrl)) {
                return materialFeature;
            }
        }
        com.kwad.sdk.core.d.b.e("AdInfoHelper", "getVideoMaterialFeature in null");
        return new AdInfo.AdMaterialInfo.MaterialFeature();
    }

    public static boolean R(AdInfo adInfo) {
        AdInfo.AdMaterialInfo.MaterialFeature Q = W(adInfo) ? Q(adInfo) : P(adInfo);
        return Q.height > Q.width;
    }

    public static float S(AdInfo adInfo) {
        AdInfo.AdMaterialInfo.MaterialFeature Q = W(adInfo) ? Q(adInfo) : P(adInfo);
        if (Q == null || Q.width == 0) {
            return -1.0f;
        }
        com.kwad.sdk.core.d.b.a("AdInfoHelper", "getMaterialRatio: height: " + Q.height + ", width: " + Q.width);
        return Q.height / Q.width;
    }

    public static boolean T(AdInfo adInfo) {
        AdInfo.AdMaterialInfo.MaterialFeature Q = Q(adInfo);
        return Q.height > Q.width;
    }

    public static String U(AdInfo adInfo) {
        return adInfo.adPreloadInfo.preloadId;
    }

    public static List<String> V(AdInfo adInfo) {
        ArrayList arrayList = new ArrayList();
        int Y = Y(adInfo);
        if (Y == 2 || Y == 3) {
            for (AdInfo.AdMaterialInfo.MaterialFeature materialFeature : adInfo.adMaterialInfo.materialFeatureList) {
                if (materialFeature.featureType == 2 && !TextUtils.isEmpty(materialFeature.materialUrl)) {
                    arrayList.add(materialFeature.materialUrl);
                }
            }
            return arrayList;
        }
        return arrayList;
    }

    public static boolean W(AdInfo adInfo) {
        return Y(adInfo) == 1;
    }

    public static boolean X(AdInfo adInfo) {
        return P(adInfo).featureType == 2;
    }

    public static int Y(AdInfo adInfo) {
        int i = adInfo.adMaterialInfo.materialType;
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    return 0;
                }
            }
        }
        return i2;
    }

    public static List<Integer> Z(AdInfo adInfo) {
        String str = adInfo.adBaseInfo.videoPlayedNS;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            try {
                for (String str2 : str.split(",")) {
                    int parseInt = Integer.parseInt(str2);
                    if (parseInt > 0) {
                        arrayList.add(Integer.valueOf(parseInt));
                    }
                }
            } catch (Exception e) {
                com.kwad.sdk.core.d.b.a(e);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(3);
        }
        return arrayList;
    }

    public static long a(AdInfo adInfo) {
        return adInfo.adBaseInfo.creativeId;
    }

    public static SpannableString a(AdInfo adInfo, int i) {
        String format;
        int indexOf;
        String aW = aW(adInfo);
        if (aW == null || (indexOf = (format = String.format("已有%s粉丝关注了TA", aW)).indexOf(aW)) < 0) {
            return null;
        }
        SpannableString spannableString = new SpannableString(format);
        spannableString.setSpan(new ForegroundColorSpan(i), indexOf, aW.length() + indexOf, 18);
        return spannableString;
    }

    public static String a() {
        return "继续下载";
    }

    @Deprecated
    public static String a(int i) {
        return a(i, "下载中  %s%%");
    }

    public static String a(int i, String str) {
        if (str == null) {
            str = "下载中  %s%%";
        }
        return String.format(str, Integer.valueOf(i));
    }

    public static String a(AdTemplate adTemplate) {
        if (adTemplate == null || adTemplate.mAdScene == null || adTemplate.mAdScene.getAdStyle() != 2 || bb(d.i(adTemplate))) {
            if (adTemplate == null) {
                return "立即安装";
            }
            AdInfo i = d.i(adTemplate);
            return TextUtils.isEmpty(i.adBaseInfo.installAppLabel) ? "立即安装" : i.adBaseInfo.installAppLabel;
        }
        return "安装获取奖励";
    }

    public static boolean a(AdInfo adInfo, boolean z) {
        return !(z && I(adInfo)) && adInfo.adBaseInfo.mABParams.showVideoAtH5 != 0 && !at.a(N(adInfo));
    }

    public static boolean a(AdTemplate adTemplate, AdInfo adInfo) {
        if (!d.w(adTemplate) && adInfo.adBaseInfo.mABParams.videoBlackAreaNewStyle != 0) {
            return ae.a() ? !j(adInfo) : j(adInfo);
        }
        return false;
    }

    public static boolean aA(AdInfo adInfo) {
        return (adInfo == null || adInfo.adFeedInfo == null || adInfo.adFeedInfo.videoAutoPlayType != 2) ? false : true;
    }

    public static boolean aB(AdInfo adInfo) {
        return !TextUtils.isEmpty(N(adInfo)) && !I(adInfo) && adInfo.adStyleInfo.adBrowseInfo.enableAdBrowse == 1;
    }

    public static String aC(AdInfo adInfo) {
        String A = I(adInfo) ? A(adInfo) : B(adInfo);
        if (TextUtils.isEmpty(A)) {
            A = adInfo.advertiserInfo.rawUserName;
        }
        return TextUtils.isEmpty(A) ? "可爱的广告君" : A;
    }

    public static String aD(AdInfo adInfo) {
        return adInfo.advertiserInfo.rawUserName;
    }

    public static String aE(AdInfo adInfo) {
        String str = adInfo.adBaseInfo.appIconUrl;
        return (TextUtils.isEmpty(str) || !I(adInfo)) ? adInfo.advertiserInfo.portraitUrl : str;
    }

    public static String aF(AdInfo adInfo) {
        return (adInfo == null || adInfo.adSplashInfo == null || adInfo.adSplashInfo.skipTips == null || TextUtils.isEmpty(adInfo.adSplashInfo.skipTips)) ? "跳过" : adInfo.adSplashInfo.skipTips;
    }

    public static int aG(AdInfo adInfo) {
        return adInfo.adInsertScreenInfo.retainWindowBasedAdShowCount;
    }

    public static int aH(AdInfo adInfo) {
        return adInfo.adInsertScreenInfo.retainWindowDailyShowCount;
    }

    public static int aI(AdInfo adInfo) {
        return adInfo.adInsertScreenInfo.retainWindowStyle;
    }

    public static String aJ(AdInfo adInfo) {
        return adInfo.adInsertScreenInfo.retainWindowText;
    }

    public static boolean aK(AdInfo adInfo) {
        return adInfo.adInsertScreenInfo.cycleAggregateSwitch;
    }

    public static int aL(AdInfo adInfo) {
        return adInfo.adInsertScreenInfo.cycleAggregateStyle;
    }

    public static int aM(AdInfo adInfo) {
        return adInfo.adInsertScreenInfo.cycleAggregateInterval;
    }

    public static int aN(AdInfo adInfo) {
        return adInfo.adInsertScreenInfo.cycleAggregateDailyShowCount;
    }

    public static boolean aO(AdInfo adInfo) {
        return adInfo.adSplashInfo.skipType == 2 || adInfo.adSplashInfo.skipType == 3;
    }

    public static boolean aP(AdInfo adInfo) {
        return adInfo.adSplashInfo.skipType == 0 || adInfo.adSplashInfo.skipType == 2;
    }

    public static boolean aQ(AdInfo adInfo) {
        return (adInfo == null || adInfo.adSplashInfo == null || adInfo.adSplashInfo.countdownShow != 1) ? false : true;
    }

    public static boolean aR(AdInfo adInfo) {
        if (adInfo == null || adInfo.downloadSafeInfo == null) {
            return false;
        }
        return adInfo.downloadSafeInfo.downloadPauseEnable;
    }

    public static String aS(AdInfo adInfo) {
        return adInfo.adBaseInfo.sdkExtraData;
    }

    public static boolean aT(AdInfo adInfo) {
        return adInfo.ocpcActionType == 72 && adInfo.adBaseInfo.campaignType == 13;
    }

    public static boolean aU(AdInfo adInfo) {
        return adInfo.advertiserInfo.followed;
    }

    public static boolean aV(AdInfo adInfo) {
        if (adInfo.adBaseInfo.industryFirstLevelId != 1022) {
            return false;
        }
        return adInfo.ocpcActionType == 192 || adInfo.ocpcActionType == 53;
    }

    public static String aW(AdInfo adInfo) {
        int i = adInfo.advertiserInfo.fansCount;
        if (i < 200 || i >= 10000) {
            if (i < 10000) {
                return null;
            }
            DecimalFormat decimalFormat = new DecimalFormat("0.0");
            return decimalFormat.format(i / 10000.0d) + "w";
        }
        return String.valueOf(i);
    }

    public static String aX(AdInfo adInfo) {
        return adInfo.advertiserInfo.brief;
    }

    public static String aY(AdInfo adInfo) {
        return adInfo.advertiserInfo.userName;
    }

    public static String aZ(AdInfo adInfo) {
        return adInfo.advertiserInfo.portraitUrl;
    }

    public static boolean aa(AdInfo adInfo) {
        return adInfo.adBaseInfo.mABParams.videoBlackAreaNewStyle == 1;
    }

    public static int ab(AdInfo adInfo) {
        int[] bl = bl(adInfo);
        if (bl[0] > 0) {
            return bl[0];
        }
        return 3;
    }

    public static int ac(AdInfo adInfo) {
        int[] bl = bl(adInfo);
        return (bl[1] > 0 ? bl[1] : 3) + ab(adInfo);
    }

    public static int ad(AdInfo adInfo) {
        int[] bl = bl(adInfo);
        return (bl[2] > 0 ? bl[2] : 3) + ac(adInfo);
    }

    public static com.kwad.sdk.core.response.model.b ae(AdInfo adInfo) {
        String str;
        int bg;
        int bh;
        boolean z;
        String e = e(adInfo);
        int g = g(adInfo);
        int h = h(adInfo);
        if (at.a(e) || at.b(e) || g == 0 || h == 0) {
            String k = k(adInfo);
            str = k;
            bg = bg(adInfo);
            bh = bh(adInfo);
            z = true;
        } else {
            str = e;
            bg = g;
            bh = h;
            z = false;
        }
        com.kwad.sdk.core.d.b.a("AdInfoHelper", "frameUrl=" + str + " useCover=" + z + " isAd=true");
        return new com.kwad.sdk.core.response.model.b(str, bg, bh, true, z);
    }

    public static String af(AdInfo adInfo) {
        String str = adInfo.downloadSafeInfo.webPageTipbarText;
        return !TextUtils.isEmpty(str) ? str : "您访问的网站由第三方提供";
    }

    public static boolean ag(AdInfo adInfo) {
        return adInfo.downloadSafeInfo.secWindowPopSwitch;
    }

    public static boolean ah(AdInfo adInfo) {
        return adInfo.downloadSafeInfo.secWindowPopNoWifiSwitch;
    }

    public static int ai(AdInfo adInfo) {
        if (adInfo.downloadSafeInfo.complianceInfo == null) {
            return -1;
        }
        return adInfo.downloadSafeInfo.complianceInfo.materialJumpType;
    }

    public static boolean aj(AdInfo adInfo) {
        return adInfo.downloadSafeInfo.webPageTipbarSwitch;
    }

    public static int ak(AdInfo adInfo) {
        if (adInfo != null) {
            int i = adInfo.status;
            if (i == 0) {
                return 1;
            }
            if (1 == i || 2 == i || 3 == i || 4 == i) {
                return 2;
            }
            return 8 == i ? 3 : 0;
        }
        return 0;
    }

    public static String al(AdInfo adInfo) {
        if (adInfo != null) {
            return adInfo.adBaseInfo.corporationName;
        }
        return null;
    }

    public static String am(AdInfo adInfo) {
        if (adInfo != null) {
            return adInfo.downloadSafeInfo.permissionInfo;
        }
        return null;
    }

    public static String an(AdInfo adInfo) {
        if (adInfo != null) {
            return adInfo.downloadSafeInfo.appPermissionInfoUrl;
        }
        return null;
    }

    public static String ao(AdInfo adInfo) {
        if (adInfo != null) {
            return adInfo.downloadSafeInfo.appPrivacyUrl;
        }
        return null;
    }

    public static String ap(AdInfo adInfo) {
        if (adInfo != null) {
            return adInfo.adBaseInfo.appVersion;
        }
        return null;
    }

    public static long aq(AdInfo adInfo) {
        if (adInfo != null) {
            return adInfo.adBaseInfo.packageSize;
        }
        return 0L;
    }

    public static boolean ar(AdInfo adInfo) {
        if (adInfo != null && adInfo.adConversionInfo != null) {
            boolean z = (adInfo.adConversionInfo.playableUrl == null || adInfo.adConversionInfo.playableStyleInfo == null || TextUtils.isEmpty(adInfo.adConversionInfo.playableUrl.trim())) ? false : true;
            if (as(adInfo) && z) {
                return true;
            }
        }
        return false;
    }

    public static boolean as(AdInfo adInfo) {
        return ae.a() ? bn(adInfo) : bm(adInfo);
    }

    public static String at(AdInfo adInfo) {
        if (adInfo == null || adInfo.adConversionInfo == null) {
            return null;
        }
        return adInfo.adConversionInfo.playableUrl;
    }

    public static String au(AdInfo adInfo) {
        if (adInfo == null || adInfo.adConversionInfo == null) {
            return null;
        }
        return adInfo.adConversionInfo.callbackUrl;
    }

    public static String av(AdInfo adInfo) {
        if (adInfo == null || adInfo.adConversionInfo == null) {
            return null;
        }
        return adInfo.adConversionInfo.callbackUrlInfo;
    }

    public static boolean aw(AdInfo adInfo) {
        return adInfo.fullScreenVideoInfo.fullScreenEndCardSwitch;
    }

    public static boolean ax(AdInfo adInfo) {
        return adInfo.adRewardInfo.rewardVideoEndCardSwitch;
    }

    public static boolean ay(AdInfo adInfo) {
        return (adInfo == null || adInfo.adFeedInfo == null || adInfo.adFeedInfo.videoSoundType != 2) ? false : true;
    }

    public static boolean az(AdInfo adInfo) {
        if (adInfo == null || adInfo.adFeedInfo == null) {
            return false;
        }
        return adInfo.adFeedInfo.videoAutoPlayType == 1 || adInfo.adFeedInfo.videoAutoPlayType == 0;
    }

    public static String b(int i) {
        return "继续下载 " + i + "%";
    }

    public static String b(AdInfo adInfo) {
        return Q(adInfo).materialUrl;
    }

    public static boolean b(AdTemplate adTemplate) {
        AdInfo i = d.i(adTemplate);
        AdMatrixInfo.MerchantLiveReservationInfo C = b.C(adTemplate);
        return (C != null && !C.isEmpty()) && i.adBaseInfo.campaignType == 13 && i.ocpcActionType == 2;
    }

    public static boolean ba(AdInfo adInfo) {
        if (aV(adInfo)) {
            return false;
        }
        return (adInfo.ocpcActionType == 395 || adInfo.ocpcActionType == 192) && adInfo.adBaseInfo.campaignType == 13;
    }

    public static boolean bb(AdInfo adInfo) {
        return adInfo.adBaseInfo.itemType == 1 && adInfo.adBaseInfo.campaignType == 14;
    }

    public static String bc(AdInfo adInfo) {
        com.kwad.sdk.service.kwai.d dVar = (com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class);
        return y.a(dVar == null ? null : dVar.a(), adInfo.adConversionInfo.deeplinkUrl);
    }

    public static AdProductInfo bd(AdInfo adInfo) {
        return adInfo.adProductInfo;
    }

    public static String be(AdInfo adInfo) {
        return adInfo.adConversionInfo.marketUrl;
    }

    public static boolean bf(AdInfo adInfo) {
        return adInfo.adStyleConfInfo.rewardReflowSwitch;
    }

    private static int bg(AdInfo adInfo) {
        return Q(adInfo).width;
    }

    private static int bh(AdInfo adInfo) {
        return Q(adInfo).height;
    }

    private static int bi(AdInfo adInfo) {
        if (adInfo.adStyleConfInfo != null) {
            return adInfo.adStyleConfInfo.rewardSkipConfirmSwitch;
        }
        com.kwad.sdk.core.d.b.d("AdInfoHelper", "adInfo.adStyleConfInfo is null");
        return 1;
    }

    private static boolean bj(AdInfo adInfo) {
        return adInfo.adBaseInfo.taskType == 4;
    }

    private static AdInfo.AdMaterialInfo.MaterialFeature bk(AdInfo adInfo) {
        List<AdInfo.AdMaterialInfo.MaterialFeature> list = adInfo.adMaterialInfo.materialFeatureList;
        AdInfo.AdMaterialInfo.MaterialFeature materialFeature = list.size() > 0 ? list.get(0) : null;
        return materialFeature == null ? new AdInfo.AdMaterialInfo.MaterialFeature() : materialFeature;
    }

    private static int[] bl(AdInfo adInfo) {
        String[] split;
        int[] iArr = {3, 3, 3};
        String str = adInfo.adBaseInfo.mABParams.drawActionBarTimes;
        if (TextUtils.isEmpty(str)) {
            return iArr;
        }
        try {
            split = str.split(",");
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.a(e);
        }
        if (split.length < 3) {
            return iArr;
        }
        iArr[0] = Integer.parseInt(split[0]);
        iArr[1] = Integer.parseInt(split[1]);
        iArr[2] = Integer.parseInt(split[2]);
        return iArr;
    }

    private static boolean bm(AdInfo adInfo) {
        if (adInfo == null || adInfo.adConversionInfo == null || adInfo.adConversionInfo.playableStyleInfo == null) {
            return false;
        }
        int i = adInfo.adConversionInfo.playableStyleInfo.playableOrientation;
        return i == 0 || i == 2;
    }

    private static boolean bn(AdInfo adInfo) {
        if (adInfo == null || adInfo.adConversionInfo == null || adInfo.adConversionInfo.playableStyleInfo == null) {
            return false;
        }
        int i = adInfo.adConversionInfo.playableStyleInfo.playableOrientation;
        return i == 0 || i == 1;
    }

    public static int c(AdInfo adInfo) {
        return Q(adInfo).videoDuration;
    }

    public static long d(AdInfo adInfo) {
        return c(adInfo) * 1000;
    }

    public static String e(AdInfo adInfo) {
        int Y = Y(adInfo);
        if (Y != 1) {
            if (Y != 2 && Y != 3) {
                return "";
            }
            for (AdInfo.AdMaterialInfo.MaterialFeature materialFeature : adInfo.adMaterialInfo.materialFeatureList) {
                if (materialFeature.featureType == 2 && !TextUtils.isEmpty(materialFeature.firstFrame)) {
                    return materialFeature.firstFrame;
                }
            }
        }
        for (AdInfo.AdMaterialInfo.MaterialFeature materialFeature2 : adInfo.adMaterialInfo.materialFeatureList) {
            if (materialFeature2.featureType == 1 && !TextUtils.isEmpty(materialFeature2.firstFrame)) {
                return materialFeature2.firstFrame;
            }
        }
        return "";
    }

    public static boolean f(AdInfo adInfo) {
        return adInfo.adConversionInfo.supportThirdDownload == 1;
    }

    public static int g(AdInfo adInfo) {
        return Q(adInfo).videoWidth;
    }

    public static int h(AdInfo adInfo) {
        return Q(adInfo).videoHeight;
    }

    public static boolean i(AdInfo adInfo) {
        return adInfo.adConversionInfo.smallAppJumpInfo == null || TextUtils.isEmpty(adInfo.adConversionInfo.smallAppJumpInfo.mediaSmallAppId) || TextUtils.isEmpty(adInfo.adConversionInfo.smallAppJumpInfo.originId) || TextUtils.isEmpty(adInfo.adConversionInfo.smallAppJumpInfo.smallAppJumpUrl);
    }

    public static boolean j(AdInfo adInfo) {
        AdInfo.AdMaterialInfo.MaterialFeature Q = Q(adInfo);
        return Q.videoWidth <= Q.videoHeight;
    }

    public static String k(AdInfo adInfo) {
        int Y = Y(adInfo);
        if (Y != 1) {
            if (Y != 2 && Y != 3) {
                return "";
            }
            for (AdInfo.AdMaterialInfo.MaterialFeature materialFeature : adInfo.adMaterialInfo.materialFeatureList) {
                if (materialFeature.featureType == 2) {
                    if (!TextUtils.isEmpty(materialFeature.materialUrl)) {
                        return materialFeature.materialUrl;
                    }
                    if (!TextUtils.isEmpty(materialFeature.coverUrl)) {
                        return materialFeature.coverUrl;
                    }
                }
            }
        }
        for (AdInfo.AdMaterialInfo.MaterialFeature materialFeature2 : adInfo.adMaterialInfo.materialFeatureList) {
            if (materialFeature2.featureType == 1 && !TextUtils.isEmpty(materialFeature2.coverUrl)) {
                return materialFeature2.coverUrl;
            }
        }
        return "";
    }

    public static String l(AdInfo adInfo) {
        int Y = Y(adInfo);
        if (Y != 1) {
            if (Y != 2 && Y != 3) {
                return "";
            }
            for (AdInfo.AdMaterialInfo.MaterialFeature materialFeature : adInfo.adMaterialInfo.materialFeatureList) {
                if (materialFeature.featureType == 2 && !TextUtils.isEmpty(materialFeature.blurBackgroundUrl)) {
                    return materialFeature.blurBackgroundUrl;
                }
            }
        }
        return bk(adInfo).blurBackgroundUrl;
    }

    public static long m(AdInfo adInfo) {
        return Q(adInfo).photoId;
    }

    public static String n(AdInfo adInfo) {
        return (adInfo == null || TextUtils.isEmpty(adInfo.adBaseInfo.openAppLabel)) ? "立即打开" : adInfo.adBaseInfo.openAppLabel;
    }

    public static long o(AdInfo adInfo) {
        return adInfo.adRewardInfo.rewardTime;
    }

    public static int p(AdInfo adInfo) {
        return adInfo.adRewardInfo.skipShowTime;
    }

    public static long q(AdInfo adInfo) {
        return adInfo.adRewardInfo.skipShowTime * 1000;
    }

    public static long r(AdInfo adInfo) {
        return adInfo.adRewardInfo.rewardTime * 1000;
    }

    public static boolean s(AdInfo adInfo) {
        return bi(adInfo) != 0;
    }

    public static long t(AdInfo adInfo) {
        if (adInfo.adStyleConfInfo != null) {
            return adInfo.adStyleConfInfo.fullScreenSkipShowTime * 1000;
        }
        com.kwad.sdk.core.d.b.d("AdInfoHelper", "adInfo.adStyleConfInfo is null");
        return DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
    }

    public static long u(AdInfo adInfo) {
        if (adInfo.adStyleConfInfo != null) {
            return adInfo.adStyleConfInfo.closeDelaySeconds * 1000;
        }
        com.kwad.sdk.core.d.b.d("AdInfoHelper", "adInfo.adStyleConfInfo is null");
        return 0L;
    }

    public static long v(AdInfo adInfo) {
        if (adInfo.adStyleConfInfo != null) {
            return adInfo.adStyleConfInfo.playableCloseSeconds * 1000;
        }
        com.kwad.sdk.core.d.b.d("AdInfoHelper", "adInfo.adStyleConfInfo is null");
        return 0L;
    }

    public static boolean w(AdInfo adInfo) {
        return !I(adInfo) && x(adInfo);
    }

    public static boolean x(AdInfo adInfo) {
        return adInfo.adRewardInfo.showLandingPage == 1 && !bj(adInfo);
    }

    public static boolean y(AdInfo adInfo) {
        return adInfo.fullScreenVideoInfo.showLandingPage == 1;
    }

    public static String z(AdInfo adInfo) {
        return adInfo.adBaseInfo.adDescription;
    }
}
