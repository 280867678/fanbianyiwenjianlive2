package com.kwad.sdk.core.response.a;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ae;
import com.kwad.sdk.utils.at;
import java.util.Random;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a */
    private static Random f3425a = new Random();

    public static boolean A(AdTemplate adTemplate) {
        if (adTemplate.adInfoList != null && adTemplate.adInfoList.size() != 0) {
            AdInfo adInfo = adTemplate.adInfoList.get(0);
            if (!a.ar(adInfo) && adInfo.adBaseInfo.taskType == 4) {
                return true;
            }
        }
        return false;
    }

    public static String B(AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate a2 = a(adTemplate, P(adTemplate).templateId);
        if (a2 != null) {
            return a2.templateUrl;
        }
        return null;
    }

    public static AdMatrixInfo.MerchantLiveReservationInfo C(AdTemplate adTemplate) {
        return E(adTemplate).adDataV2.merchantLiveReservationInfo;
    }

    public static boolean D(AdTemplate adTemplate) {
        AdInfo i = d.i(adTemplate);
        if (!n(i) && !d.w(adTemplate)) {
            return !(F(adTemplate).cardType == 4) && d.i(adTemplate).adStyleInfo2.playDetailInfo.detailCommonInfo.rewardInteractionType <= 0 && i.adMatrixInfo.adDataV2.fullScreenInfo.interactionInfo.interactiveStyle == 2;
        }
        return false;
    }

    private static AdMatrixInfo E(AdTemplate adTemplate) {
        return d.a(adTemplate) ? d.i(adTemplate).adMatrixInfo : new AdMatrixInfo();
    }

    private static AdMatrixInfo.ActionBarInfoNew F(AdTemplate adTemplate) {
        return E(adTemplate).adDataV2.actionBarInfo;
    }

    private static AdMatrixInfo.AggregationCardInfo G(AdTemplate adTemplate) {
        return E(adTemplate).adDataV2.aggregationCardInfo;
    }

    private static AdMatrixInfo.HalfCardInfo H(AdTemplate adTemplate) {
        return E(adTemplate).adDataV2.halfCardInfo;
    }

    private static AdMatrixInfo.EndCardInfo I(AdTemplate adTemplate) {
        return E(adTemplate).adDataV2.endCardInfo;
    }

    @Deprecated
    private static String J(AdTemplate adTemplate) {
        return c.e(adTemplate).playEndInfo.adWebCardInfo.cardUrl;
    }

    private static AdMatrixInfo.InteractionInfo K(AdTemplate adTemplate) {
        return E(adTemplate).adDataV2.interactionInfo;
    }

    private static AdMatrixInfo.FeedInfo L(AdTemplate adTemplate) {
        return E(adTemplate).adDataV2.feedInfo;
    }

    private static AdMatrixInfo.InterstitialCardInfo M(AdTemplate adTemplate) {
        return E(adTemplate).adDataV2.interstitialCardInfo;
    }

    private static AdMatrixInfo.ComplianceCardInfo N(AdTemplate adTemplate) {
        return E(adTemplate).adDataV2.complianceCardInfo;
    }

    private static AdMatrixInfo.DownloadConfirmCardInfo O(AdTemplate adTemplate) {
        return E(adTemplate).adDataV2.downloadConfirmCardInfo;
    }

    private static AdMatrixInfo.RewardWatchOnceInfo P(AdTemplate adTemplate) {
        return E(adTemplate).adDataV2.rewardWatchOnceInfo;
    }

    public static AdMatrixInfo.DownloadTexts a(AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.rotateInfo.downloadTexts;
    }

    private static AdMatrixInfo.MatrixTemplate a(AdTemplate adTemplate, String str) {
        for (AdMatrixInfo.MatrixTemplate matrixTemplate : E(adTemplate).styles.templateList) {
            if (at.a(str, matrixTemplate.templateId)) {
                return matrixTemplate;
            }
        }
        return null;
    }

    public static String a(AdTemplate adTemplate) {
        AdInfo i = d.i(adTemplate);
        int c = d.c(adTemplate);
        boolean z = c == 3 || c == 2;
        if (!z || !a.aV(i)) {
            if (!z || !a.b(adTemplate)) {
                AdMatrixInfo.MatrixTemplate a2 = a(adTemplate, F(adTemplate).templateId);
                return a2 != null ? a2.templateUrl : "";
            }
            AdMatrixInfo.MatrixTemplate a3 = a(adTemplate, C(adTemplate).templateId);
            return a3 != null ? a3.templateUrl : "";
        }
        return s(i);
    }

    public static boolean a(Context context, AdTemplate adTemplate) {
        AdInfo i = d.i(adTemplate);
        if (!d.w(adTemplate) && a.aa(i)) {
            return ae.e(context) ? !a.j(i) : a.j(i);
        }
        return false;
    }

    public static long b(AdTemplate adTemplate) {
        return F(adTemplate).maxTimeOut;
    }

    public static AdMatrixInfo.DownloadTexts b(AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.slideInfo.downloadTexts;
    }

    private static AdMatrixInfo.TemplateData b(AdTemplate adTemplate, String str) {
        for (AdMatrixInfo.TemplateData templateData : E(adTemplate).adDataV2.templateDataList) {
            if (at.a(str, templateData.templateId)) {
                return templateData;
            }
        }
        return null;
    }

    private static long c(AdTemplate adTemplate, String str) {
        AdMatrixInfo.TemplateData b2 = b(adTemplate, str);
        if (b2 != null) {
            return b2.templateDelayTime;
        }
        return 0L;
    }

    public static String c(AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.rotateInfo.title;
    }

    public static boolean c(AdTemplate adTemplate) {
        return !TextUtils.isEmpty(a(adTemplate));
    }

    public static String d(AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.rotateInfo.subTitle;
    }

    public static String d(AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate a2 = a(adTemplate, G(adTemplate).templateId);
        return a2 != null ? a2.templateUrl : "";
    }

    public static long e(AdTemplate adTemplate) {
        return c(adTemplate, G(adTemplate).templateId);
    }

    public static AdMatrixInfo.DownloadTexts e(AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.splashActionBarInfo.downloadTexts;
    }

    public static long f(AdTemplate adTemplate) {
        return G(adTemplate).changeTime * 1000;
    }

    public static String f(AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.splashActionBarInfo.title;
    }

    public static int g(AdTemplate adTemplate) {
        return G(adTemplate).maxTimesPerDay;
    }

    public static boolean g(AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.interstitialCardInfo.interactionInfo.interactiveStyle == 2;
    }

    public static int h(AdInfo adInfo) {
        int i = 1;
        try {
            int i2 = adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.shakeInfo.componentIndex;
            if (i2 != 0) {
                return i2;
            }
            if (!f3425a.nextBoolean()) {
                i = 2;
            }
            return i;
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.b(e);
            return 1;
        }
    }

    public static long h(AdTemplate adTemplate) {
        return G(adTemplate).intervalTime;
    }

    public static boolean i(AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactiveStyle == 2;
    }

    public static boolean i(AdTemplate adTemplate) {
        AdInfo i = d.i(adTemplate);
        return !a.I(i) && a.x(i);
    }

    public static boolean j(AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactiveStyle == 1;
    }

    public static boolean j(AdTemplate adTemplate) {
        AdInfo i = d.i(adTemplate);
        if (TextUtils.isEmpty(d(adTemplate))) {
            return false;
        }
        long e = e(adTemplate);
        if (e > 0 && e <= a.c(i) * 1000) {
            return ae.a();
        }
        return false;
    }

    public static String k(AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate a2 = a(adTemplate, H(adTemplate).templateId);
        return a2 != null ? a2.templateUrl : "";
    }

    public static boolean k(AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactiveStyle == 3;
    }

    public static String l(AdTemplate adTemplate) {
        AdInfo i = d.i(adTemplate);
        int c = d.c(adTemplate);
        if (!(c == 3 || c == 2) || !a.aV(i)) {
            AdMatrixInfo.MatrixTemplate a2 = a(adTemplate, I(adTemplate).templateId);
            return a2 != null ? a2.templateUrl : "";
        }
        return J(adTemplate);
    }

    public static boolean l(AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactiveStyle != 0;
    }

    public static boolean m(AdInfo adInfo) {
        return !adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.shakeInfo.clickDisabled;
    }

    public static boolean m(AdTemplate adTemplate) {
        return !TextUtils.isEmpty(l(adTemplate));
    }

    public static String n(AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate a2 = a(adTemplate, K(adTemplate).templateId);
        return a2 != null ? a2.templateUrl : "";
    }

    public static boolean n(AdInfo adInfo) {
        return adInfo.adRewardInfo.recommendAggregateSwitch && !t(adInfo);
    }

    public static float o(AdInfo adInfo) {
        int i;
        try {
            i = adInfo.adMatrixInfo.adDataV2.fullScreenInfo.interactionInfo.shakeInfo.acceleration;
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.b(e);
            i = 7;
        }
        return i;
    }

    public static boolean o(AdTemplate adTemplate) {
        if (adTemplate.mAdScene != null && ae.a() && !((com.kwad.sdk.service.kwai.f) ServiceProvider.a(com.kwad.sdk.service.kwai.f.class)).k() && !TextUtils.isEmpty(n(adTemplate))) {
            int adStyle = adTemplate.mAdScene.getAdStyle();
            if (adStyle != 1 && adStyle != 3 && adStyle != 2) {
                return false;
            }
            AdInfo i = d.i(adTemplate);
            return a.J(i) && a.I(i);
        }
        return false;
    }

    public static String p(AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.fullScreenInfo.interactionInfo.shakeInfo.title;
    }

    public static String p(AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate a2 = a(adTemplate, L(adTemplate).templateId);
        return a2 != null ? a2.templateUrl : "";
    }

    public static float q(AdTemplate adTemplate) {
        return (float) d.i(adTemplate).adStyleInfo.feedAdInfo.heightRatio;
    }

    public static String q(AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.fullScreenInfo.interactionInfo.shakeInfo.subtitle;
    }

    public static AdMatrixInfo.DownloadTexts r(AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.fullScreenInfo.interactionInfo.splashActionBarInfo.downloadTexts;
    }

    public static boolean r(AdTemplate adTemplate) {
        return !TextUtils.isEmpty(p(adTemplate)) && !TextUtils.isEmpty(d.i(adTemplate).adStyleInfo.feedAdInfo.templateConfig);
    }

    public static float s(AdTemplate adTemplate) {
        int i;
        try {
            i = d.i(adTemplate).adMatrixInfo.adDataV2.interstitialCardInfo.interactionInfo.shakeInfo.acceleration;
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.b(e);
            i = 7;
        }
        if (i > 0) {
            return i;
        }
        return 7.0f;
    }

    @Deprecated
    private static String s(AdInfo adInfo) {
        if (adInfo == null) {
            return null;
        }
        String str = adInfo.adStyleInfo.playDetailInfo.detailWebCardInfo.cardUrl;
        try {
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.b(e);
        }
        if (!((com.kwad.sdk.service.kwai.f) ServiceProvider.a(com.kwad.sdk.service.kwai.f.class)).a(str)) {
            return null;
        }
        return str;
    }

    public static String t(AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate a2 = a(adTemplate, M(adTemplate).templateId);
        return a2 != null ? a2.templateUrl : "";
    }

    private static boolean t(AdInfo adInfo) {
        return adInfo.adBaseInfo.taskType == 4;
    }

    public static float u(AdTemplate adTemplate) {
        int i;
        try {
            i = d.i(adTemplate).adMatrixInfo.adDataV2.splashInfo.interactionInfo.shakeInfo.acceleration;
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.b(e);
            i = 7;
        }
        return i;
    }

    public static AdMatrixInfo.RotateInfo v(AdTemplate adTemplate) {
        try {
            return d.i(adTemplate).adMatrixInfo.adDataV2.splashInfo.interactionInfo.rotateInfo;
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.b(e);
            return null;
        }
    }

    public static String w(AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate a2 = a(adTemplate, N(adTemplate).templateId);
        return a2 != null ? a2.templateUrl : "";
    }

    public static boolean x(AdTemplate adTemplate) {
        return !TextUtils.isEmpty(w(adTemplate));
    }

    public static String y(AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate a2 = a(adTemplate, O(adTemplate).templateId);
        return a2 != null ? a2.templateUrl : "";
    }

    public static boolean z(AdTemplate adTemplate) {
        return !TextUtils.isEmpty(y(adTemplate));
    }
}
