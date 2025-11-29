package com.kwad.sdk.core.b.kwai;

import com.ksad.annotation.invoker.ForInvoker;
import com.kwad.sdk.commercial.model.HybridLoadMsg;
import com.kwad.sdk.commercial.model.SDKInitMsg;
import com.kwad.sdk.commercial.model.WebViewLoadMsg;
import com.kwad.sdk.core.request.model.StatusInfo;
import com.kwad.sdk.core.response.model.ABParams;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdStyleInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.CouponInfo;
import com.kwad.sdk.core.response.model.HttpDnsInfo;
import com.kwad.sdk.core.response.model.PageInfo;
import com.kwad.sdk.core.response.model.PhotoInfo;
import com.kwad.sdk.core.response.model.TemplateConfig;
import com.kwad.sdk.core.response.model.VideoPlayerStatus;
import com.kwad.sdk.core.scene.URLPackage;
import com.kwad.sdk.internal.api.SceneImpl;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class cz {

    /* renamed from: a  reason: collision with root package name */
    public static Map<Class<? extends com.kwad.sdk.core.response.kwai.a>, com.kwad.sdk.core.d> f3164a;

    static {
        HashMap hashMap = new HashMap();
        f3164a = hashMap;
        hashMap.put(PageInfo.class, new dr());
        f3164a.put(AdInfo.FullScreenVideoInfo.class, new cf());
        f3164a.put(AdMatrixInfo.FullScreenInfo.class, new ce());
        f3164a.put(AdStyleInfo.ExtraDisplayInfo.class, new bx());
        f3164a.put(AdMatrixInfo.EndCardInfo.class, new bt());
        f3164a.put(AdInfo.DownloadSafeInfo.class, new bp());
        f3164a.put(AdTemplate.class, new ab());
        f3164a.put(AdInfo.ComplianceInfo.class, new ax());
        f3164a.put(com.kwad.sdk.e.kwai.a.class, new Cdo());
        f3164a.put(ABParams.class, new a());
        f3164a.put(AdInfo.AdInsertScreenInfo.class, new q());
        f3164a.put(AdInfo.AdFeedInfo.class, new m());
        f3164a.put(URLPackage.class, new fm());
        f3164a.put(AdStyleInfo.AdBrowseInfo.class, new i());
        f3164a.put(AdInfo.UnDownloadConf.class, new fn());
        f3164a.put(AdMatrixInfo.RotateInfo.class, new ek());
        f3164a.put(AdStyleInfo.FeedAdInfo.class, new by());
        f3164a.put(AdMatrixInfo.AdInteractionInfo.class, new r());
        f3164a.put(AdMatrixInfo.FullPageActionBarInfo.class, new cd());
        f3164a.put(AdMatrixInfo.RotateDegreeInfo.class, new ej());
        f3164a.put(WebViewLoadMsg.class, new fv());
        f3164a.put(AdMatrixInfo.MerchantLiveReservationInfo.LiveReservationPlayEndInfo.class, new db());
        f3164a.put(com.kwad.sdk.core.network.i.class, new dk());
        f3164a.put(AdInfo.AdMaterialInfo.MaterialFeature.class, new df());
        f3164a.put(AdMatrixInfo.BaseMatrixTemplate.class, new an());
        f3164a.put(AdStyleInfo.PlayDetailInfo.PatchAdInfo.class, new dt());
        f3164a.put(AdStyleInfo.PlayDetailInfo.PatchEcInfo.class, new du());
        f3164a.put(SceneImpl.class, new em());
        f3164a.put(AdInfo.AdSplashInfo.class, new y());
        f3164a.put(PhotoInfo.VideoInfo.class, new fq());
        f3164a.put(AdStyleInfo.ExposeTagInfo.class, new bw());
        f3164a.put(AdInfo.AdAggregateInfo.class, new f());
        f3164a.put(StatusInfo.SplashAdInfo.class, new ev());
        f3164a.put(AdStyleInfo.PlayDetailInfo.DetailTopToolBarInfo.class, new bk());
        f3164a.put(AdInfo.UnDownloadRegionConf.class, new fo());
        f3164a.put(com.kwad.sdk.internal.api.b.class, new ew());
        f3164a.put(AdMatrixInfo.class, new u());
        f3164a.put(com.kwad.sdk.core.request.model.f.class, new fg());
        f3164a.put(TemplateConfig.class, new fi());
        f3164a.put(AdStyleInfo.PlayEndInfo.EndTopToolBarInfo.class, new bu());
        f3164a.put(AdMatrixInfo.DownloadTexts.class, new br());
        f3164a.put(com.kwad.sdk.e.kwai.b.class, new dp());
        f3164a.put(AdInfo.AdBaseInfo.class, new g());
        f3164a.put(AdMatrixInfo.SplashActionBarInfo.class, new eu());
        f3164a.put(AdMatrixInfo.BottomBannerInfo.class, new ao());
        f3164a.put(AdMatrixInfo.MatrixTemplate.class, new dh());
        f3164a.put(AdStyleInfo.PlayDetailInfo.ActionBarInfo.class, new b());
        f3164a.put(AdInfo.AdPreloadInfo.class, new v());
        f3164a.put(AdMatrixInfo.AggregationCardInfo.class, new af());
        f3164a.put(AdMatrixInfo.InterstitialCardInfo.class, new ct());
        f3164a.put(AdMatrixInfo.SplashSlideInfo.class, new fc());
        f3164a.put(HttpDnsInfo.class, new cn());
        f3164a.put(AdMatrixInfo.TemplateData.class, new fk());
        f3164a.put(VideoPlayerStatus.class, new fr());
        f3164a.put(AdInfo.AdConversionInfo.class, new j());
        f3164a.put(AdInfo.AdStyleConfInfo.class, new z());
        f3164a.put(AdStyleInfo.class, new aa());
        f3164a.put(AdStyleInfo.PlayDetailInfo.DetailCommonInfo.class, new bj());
        f3164a.put(AdMatrixInfo.AdDataV2.class, new l());
        f3164a.put(com.kwad.sdk.core.network.j.class, new dl());
        f3164a.put(AdInfo.class, new p());
        f3164a.put(AdMatrixInfo.ActionBarInfoNew.class, new c());
        f3164a.put(AdStyleInfo.PlayDetailInfo.WidgetAdInfo.class, new fw());
        f3164a.put(PhotoInfo.class, new dv());
        f3164a.put(AdStyleInfo.PlayEndInfo.class, new dz());
        f3164a.put(AdMatrixInfo.SplashInfo.class, new ex());
        f3164a.put(AdInfo.H5Config.class, new ci());
        f3164a.put(AdInfo.SmallAppJumpInfo.class, new es());
        f3164a.put(AdProductInfo.SpikeInfo.class, new et());
        f3164a.put(AdStyleInfo.PlayDetailInfo.DrawAdInfo.class, new bs());
        f3164a.put(AdInfo.MaterialSize.class, new dg());
        f3164a.put(AdInfo.AdTrackInfo.class, new ac());
        f3164a.put(AdProductInfo.class, new w());
        f3164a.put(AdInfo.PlayableStyleInfo.class, new ec());
        f3164a.put(AdInfo.AdRewardInfo.class, new x());
        f3164a.put(SDKInitMsg.class, new el());
        f3164a.put(StatusInfo.class, new fe());
        f3164a.put(AdMatrixInfo.ShakeInfo.class, new en());
        f3164a.put(HttpDnsInfo.IpInfo.class, new cv());
        f3164a.put(StatusInfo.SplashStyleControl.class, new fd());
        f3164a.put(AdStyleInfo.PlayDetailInfo.class, new dx());
        f3164a.put(HybridLoadMsg.class, new co());
        f3164a.put(AdStyleInfo.PlayDetailInfo.DetailWebCardInfo.class, new bl());
        f3164a.put(AdInfo.AdMaterialInfo.class, new t());
        f3164a.put(AdMatrixInfo.Styles.class, new ff());
        f3164a.put(CouponInfo.class, new bg());
        f3164a.put(PhotoInfo.BaseInfo.class, new am());
        f3164a.put(AdMatrixInfo.MerchantLiveReservationInfo.class, new di());
        f3164a.put(com.kwad.sdk.internal.api.a.class, new s());
        f3164a.put(com.kwad.sdk.core.request.model.b.class, new bm());
        f3164a.put(AdInfo.AdvertiserInfo.class, new ae());
        f3164a.put(AdStyleInfo.PlayEndInfo.AdWebCardInfo.class, new ad());
        b();
    }

    public static com.kwad.sdk.core.d a(Class<? extends com.kwad.sdk.core.response.kwai.a> cls) {
        return f3164a.get(cls);
    }

    public static Map<Class<? extends com.kwad.sdk.core.response.kwai.a>, com.kwad.sdk.core.d> a() {
        return f3164a;
    }

    @ForInvoker(methodId = "registerHolder")
    private static void b() {
        ay.a();
        az.a();
        ba.a();
        bb.a();
        bc.a();
        bd.a();
        be.a();
        bz.a();
        ca.a();
        cb.a();
        cc.a();
    }
}
