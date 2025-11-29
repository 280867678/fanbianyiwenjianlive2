package pro.dxys.ad;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.kuaishou.weapon.p0.C0171;
import com.kwad.sdk.api.KsFullScreenVideoAd;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.qq.e.ads.cfg.VideoOption;
import com.qq.e.ads.interstitial2.UnifiedInterstitialAD;
import com.qq.e.ads.interstitial2.UnifiedInterstitialADListener;
import com.qq.e.comm.compliance.DownloadConfirmCallBack;
import com.qq.e.comm.compliance.DownloadConfirmListener;
import com.qq.e.comm.util.AdError;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import pro.dxys.ad.bean.AdSdkConfigBean;
import pro.dxys.ad.confirm.AdSdkDownloadApkConfirmDialogWebView;
import pro.dxys.ad.listener.OnAdSdkFullScreenListener;
import pro.dxys.ad.util.AdSdkHttpUtil;
import pro.dxys.ad.util.AdSdkLogger;
import pro.dxys.ad.util.AdSdkPlatformUtil;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010)\u001a\u00020(\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b.\u0010/J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\u0006J\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\nR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u000eR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010$\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u000eR\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0019\u0010)\u001a\u00020(8\u0006@\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010\u000e¨\u00060"}, d2 = {"Lpro/dxys/ad/AdSdkFullScreen;", "", "Lpro/dxys/ad/bean/AdSdkConfigBean$Data;", "sConfig", "", "loadGdt", "(Lpro/dxys/ad/bean/AdSdkConfigBean$Data;)V", "loadCsj", "loadKs", "load", "()V", "show", "", "isCalledPreload", "Z", "Lpro/dxys/ad/listener/OnAdSdkFullScreenListener;", "onLis", "Lpro/dxys/ad/listener/OnAdSdkFullScreenListener;", "getOnLis", "()Lpro/dxys/ad/listener/OnAdSdkFullScreenListener;", "Lcom/bytedance/sdk/openadsdk/TTFullScreenVideoAd;", "csjAd", "Lcom/bytedance/sdk/openadsdk/TTFullScreenVideoAd;", "Lcom/qq/e/ads/interstitial2/UnifiedInterstitialAD;", "gdtAd", "Lcom/qq/e/ads/interstitial2/UnifiedInterstitialAD;", "isNeedShowWhenLoad", "", "showPlatform", "Ljava/lang/String;", "Lpro/dxys/ad/util/AdSdkPlatformUtil;", "adSdkPlatformUtil", "Lpro/dxys/ad/util/AdSdkPlatformUtil;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "isLoaded", "Lcom/kwad/sdk/api/KsFullScreenVideoAd;", "ksAd", "Lcom/kwad/sdk/api/KsFullScreenVideoAd;", "Landroid/app/Activity;", TTDownloadField.TT_ACTIVITY, "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "isShowed", "<init>", "(Landroid/app/Activity;Lpro/dxys/ad/listener/OnAdSdkFullScreenListener;)V", "adsdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkFullScreen {
    private final Activity activity;
    private AdSdkPlatformUtil adSdkPlatformUtil;
    private TTFullScreenVideoAd csjAd;
    private UnifiedInterstitialAD gdtAd;
    private boolean isCalledPreload;
    private boolean isLoaded;
    private boolean isNeedShowWhenLoad;
    private boolean isShowed;
    private KsFullScreenVideoAd ksAd;
    private final OnAdSdkFullScreenListener onLis;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private String showPlatform = "";

    public AdSdkFullScreen(Activity activity, OnAdSdkFullScreenListener onAdSdkFullScreenListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.onLis = onAdSdkFullScreenListener;
    }

    public static final /* synthetic */ AdSdkPlatformUtil access$getAdSdkPlatformUtil$p(AdSdkFullScreen adSdkFullScreen) {
        AdSdkPlatformUtil adSdkPlatformUtil = adSdkFullScreen.adSdkPlatformUtil;
        if (adSdkPlatformUtil == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adSdkPlatformUtil");
        }
        return adSdkPlatformUtil;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadCsj(final AdSdkConfigBean.Data data) {
        try {
            this.showPlatform = "c";
            TTAdManager adManager = TTAdSdk.getAdManager();
            if (adManager != null) {
                adManager.createAdNative(this.activity).loadFullScreenVideoAd(new AdSlot.Builder().setCodeId(data.getCsjShipin()).setExpressViewAcceptedSize(1080.0f, 1920.0f).setImageAcceptedSize(1080, 1920).build(), new TTAdNative.FullScreenVideoAdListener() { // from class: pro.dxys.ad.AdSdkFullScreen$loadCsj$$inlined$let$lambda$1
                    @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener, com.bytedance.sdk.openadsdk.common.CommonListener
                    public void onError(int i, String str) {
                        AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                        companion.e("pro.dxys.ad.AdSdkFullScreen.loadCsj:csjFail code:" + i + "  msg:" + str);
                        AdSdkFullScreen.access$getAdSdkPlatformUtil$p(AdSdkFullScreen.this).failedPlatform("c");
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
                    public void onFullScreenVideoAdLoad(TTFullScreenVideoAd tTFullScreenVideoAd) {
                        TTFullScreenVideoAd tTFullScreenVideoAd2;
                        boolean z;
                        Handler handler;
                        TTFullScreenVideoAd tTFullScreenVideoAd3;
                        AdSdkFullScreen.this.csjAd = tTFullScreenVideoAd;
                        AdSdkFullScreen.this.isLoaded = true;
                        tTFullScreenVideoAd2 = AdSdkFullScreen.this.csjAd;
                        if (tTFullScreenVideoAd2 != null) {
                            tTFullScreenVideoAd2.setFullScreenVideoAdInteractionListener(new TTFullScreenVideoAd.FullScreenVideoAdInteractionListener() { // from class: pro.dxys.ad.AdSdkFullScreen$loadCsj$$inlined$let$lambda$1.1
                                @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
                                public void onAdClose() {
                                    OnAdSdkFullScreenListener onLis = AdSdkFullScreen.this.getOnLis();
                                    if (onLis != null) {
                                        onLis.onAdClose();
                                    }
                                }

                                @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
                                public void onAdShow() {
                                    AdSdkHttpUtil.Companion.upload(9, 1);
                                    OnAdSdkFullScreenListener onLis = AdSdkFullScreen.this.getOnLis();
                                    if (onLis != null) {
                                        onLis.onAdShow();
                                    }
                                    AdSdkFullScreen.access$getAdSdkPlatformUtil$p(AdSdkFullScreen.this).success("c");
                                }

                                @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
                                public void onAdVideoBarClick() {
                                }

                                @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
                                public void onSkippedVideo() {
                                }

                                @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
                                public void onVideoComplete() {
                                }
                            });
                        }
                        z = AdSdkFullScreen.this.isNeedShowWhenLoad;
                        if (z) {
                            Toast.makeText(AdSdkFullScreen.this.getActivity(), "5秒后右上角可跳过广告", 1).show();
                            handler = AdSdkFullScreen.this.handler;
                            handler.postDelayed(new Runnable() { // from class: pro.dxys.ad.AdSdkFullScreen$loadCsj$$inlined$let$lambda$1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    Toast.makeText(AdSdkFullScreen.this.getActivity(), "5秒后右上角可跳过广告", 1).show();
                                }
                            }, 3400L);
                            tTFullScreenVideoAd3 = AdSdkFullScreen.this.csjAd;
                            if (tTFullScreenVideoAd3 != null) {
                                tTFullScreenVideoAd3.showFullScreenVideoAd(AdSdkFullScreen.this.getActivity());
                            }
                        }
                        OnAdSdkFullScreenListener onLis = AdSdkFullScreen.this.getOnLis();
                        if (onLis != null) {
                            onLis.onLoaded();
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
                    public void onFullScreenVideoCached() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
                    public void onFullScreenVideoCached(TTFullScreenVideoAd tTFullScreenVideoAd) {
                        OnAdSdkFullScreenListener onLis = AdSdkFullScreen.this.getOnLis();
                        if (onLis != null) {
                            onLis.onVideoCached();
                        }
                    }
                });
            } else {
                AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFullScreen.loadCsj:csj初始化未成功");
            }
        } catch (Throwable th) {
            OnAdSdkFullScreenListener onAdSdkFullScreenListener = this.onLis;
            if (onAdSdkFullScreenListener != null) {
                onAdSdkFullScreenListener.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFullScreen.loadCsj:异常"));
            }
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadGdt(AdSdkConfigBean.Data data) {
        try {
            this.showPlatform = "g";
            this.gdtAd = new UnifiedInterstitialAD(this.activity, data.getGdtShipin(), new UnifiedInterstitialADListener() { // from class: pro.dxys.ad.AdSdkFullScreen$loadGdt$1
                @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADClicked() {
                    AdSdkHttpUtil.Companion.upload(9, 2);
                    OnAdSdkFullScreenListener onLis = AdSdkFullScreen.this.getOnLis();
                    if (onLis != null) {
                        onLis.onAdClick();
                    }
                }

                @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADClosed() {
                    OnAdSdkFullScreenListener onLis = AdSdkFullScreen.this.getOnLis();
                    if (onLis != null) {
                        onLis.onAdClose();
                    }
                }

                @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADExposure() {
                    AdSdkHttpUtil.Companion.upload(9, 1);
                    OnAdSdkFullScreenListener onLis = AdSdkFullScreen.this.getOnLis();
                    if (onLis != null) {
                        onLis.onAdShow();
                    }
                    AdSdkFullScreen.access$getAdSdkPlatformUtil$p(AdSdkFullScreen.this).success("g");
                }

                @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADLeftApplication() {
                }

                @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADOpened() {
                }

                /* JADX WARN: Code restructure failed: missing block: B:4:0x0008, code lost:
                    r0 = r4.this$0.gdtAd;
                 */
                @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onADReceive() {
                    boolean z;
                    UnifiedInterstitialAD unifiedInterstitialAD;
                    UnifiedInterstitialAD unifiedInterstitialAD2;
                    try {
                        if (AdSdk.Companion.isOpenDownloadConfirm() && unifiedInterstitialAD2 != null) {
                            unifiedInterstitialAD2.setDownloadConfirmListener(new DownloadConfirmListener() { // from class: pro.dxys.ad.AdSdkFullScreen$loadGdt$1$onADReceive$1
                                @Override // com.qq.e.comm.compliance.DownloadConfirmListener
                                public void onDownloadConfirm(Activity activity, int i, String str, DownloadConfirmCallBack downloadConfirmCallBack) {
                                    new AdSdkDownloadApkConfirmDialogWebView(activity, i, str, downloadConfirmCallBack).show();
                                }
                            });
                        }
                        AdSdkFullScreen.this.isLoaded = true;
                        z = AdSdkFullScreen.this.isNeedShowWhenLoad;
                        if (z) {
                            unifiedInterstitialAD = AdSdkFullScreen.this.gdtAd;
                            if (unifiedInterstitialAD != null) {
                                unifiedInterstitialAD.showFullScreenAD(AdSdkFullScreen.this.getActivity());
                            } else {
                                AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFullScreen.loadGdt:gdtAd为null");
                                AdSdkFullScreen.access$getAdSdkPlatformUtil$p(AdSdkFullScreen.this).failedPlatform("g");
                            }
                        }
                        OnAdSdkFullScreenListener onLis = AdSdkFullScreen.this.getOnLis();
                        if (onLis == null) {
                            return;
                        }
                        onLis.onLoaded();
                    } catch (Throwable th) {
                        OnAdSdkFullScreenListener onLis2 = AdSdkFullScreen.this.getOnLis();
                        if (onLis2 != null) {
                            onLis2.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFullScreen.loadGdt:异常"));
                        }
                        th.printStackTrace();
                    }
                }

                @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
                public void onNoAD(AdError adError) {
                    AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                    StringBuilder sb = new StringBuilder();
                    sb.append("pro.dxys.ad.AdSdkFullScreen.loadGdt: gdtOnNoAD code:");
                    String str = null;
                    sb.append(adError != null ? Integer.valueOf(adError.getErrorCode()) : null);
                    sb.append(" msg:");
                    if (adError != null) {
                        str = adError.getErrorMsg();
                    }
                    sb.append(str);
                    companion.e(sb.toString());
                    AdSdkFullScreen.access$getAdSdkPlatformUtil$p(AdSdkFullScreen.this).failedPlatform("g");
                }

                @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
                public void onRenderFail() {
                    AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFullScreen.loadGdt:onRenderFail渲染失败");
                    AdSdkFullScreen.access$getAdSdkPlatformUtil$p(AdSdkFullScreen.this).failedPlatform("g");
                }

                @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
                public void onRenderSuccess() {
                }

                @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
                public void onVideoCached() {
                    OnAdSdkFullScreenListener onLis = AdSdkFullScreen.this.getOnLis();
                    if (onLis != null) {
                        onLis.onVideoCached();
                    }
                }
            });
            VideoOption build = new VideoOption.Builder().build();
            UnifiedInterstitialAD unifiedInterstitialAD = this.gdtAd;
            if (unifiedInterstitialAD != null) {
                unifiedInterstitialAD.setVideoOption(build);
                unifiedInterstitialAD.loadFullScreenAD();
            } else {
                AdSdkHttpUtil.Companion.upload(9, 3);
                OnAdSdkFullScreenListener onAdSdkFullScreenListener = this.onLis;
                if (onAdSdkFullScreenListener != null) {
                    onAdSdkFullScreenListener.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFullScreen.loadGdt:gdtAd为null"));
                }
            }
        } catch (Throwable th) {
            OnAdSdkFullScreenListener onAdSdkFullScreenListener2 = this.onLis;
            if (onAdSdkFullScreenListener2 != null) {
                onAdSdkFullScreenListener2.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFullScreen.loadGdt:异常"));
            }
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadKs(AdSdkConfigBean.Data data) {
        try {
            this.showPlatform = C0171.f403;
            if (Intrinsics.areEqual(data.getKsShipin(), "")) {
                AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkDialog3.loadKs:id为空");
                AdSdkPlatformUtil adSdkPlatformUtil = this.adSdkPlatformUtil;
                if (adSdkPlatformUtil == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adSdkPlatformUtil");
                }
                adSdkPlatformUtil.failedPlatform(C0171.f403);
            }
            final KsScene build = new KsScene.Builder(Long.parseLong(data.getKsShipin())).build();
            KsLoadManager ksManager = AdSdk.Companion.getKsManager();
            if (ksManager != null) {
                ksManager.loadFullScreenVideoAd(build, new KsLoadManager.FullScreenVideoAdListener() { // from class: pro.dxys.ad.AdSdkFullScreen$loadKs$$inlined$let$lambda$1
                    @Override // com.kwad.sdk.api.KsLoadManager.FullScreenVideoAdListener
                    public void onError(int i, String str) {
                        AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                        companion.e("pro.dxys.ad.AdSdkDialog3.loadKs:ksFail code:" + i + " msg:" + str);
                        AdSdkFullScreen.access$getAdSdkPlatformUtil$p(AdSdkFullScreen.this).failedPlatform(C0171.f403);
                    }

                    @Override // com.kwad.sdk.api.KsLoadManager.FullScreenVideoAdListener
                    public void onFullScreenVideoAdLoad(List<KsFullScreenVideoAd> list) {
                        KsFullScreenVideoAd ksFullScreenVideoAd;
                        boolean z;
                        Handler handler;
                        KsFullScreenVideoAd ksFullScreenVideoAd2;
                        if (list != null) {
                            try {
                                if (list.size() > 0) {
                                    OnAdSdkFullScreenListener onLis = AdSdkFullScreen.this.getOnLis();
                                    if (onLis != null) {
                                        onLis.onVideoCached();
                                    }
                                    AdSdkFullScreen.this.ksAd = list.get(0);
                                    AdSdkFullScreen.this.isLoaded = true;
                                    ksFullScreenVideoAd = AdSdkFullScreen.this.ksAd;
                                    if (ksFullScreenVideoAd != null) {
                                        ksFullScreenVideoAd.setFullScreenVideoAdInteractionListener(new KsFullScreenVideoAd.FullScreenVideoAdInteractionListener() { // from class: pro.dxys.ad.AdSdkFullScreen$loadKs$$inlined$let$lambda$1.1
                                            @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
                                            public void onAdClicked() {
                                                AdSdkHttpUtil.Companion.upload(9, 2);
                                                OnAdSdkFullScreenListener onLis2 = AdSdkFullScreen.this.getOnLis();
                                                if (onLis2 != null) {
                                                    onLis2.onAdClick();
                                                }
                                            }

                                            @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
                                            public void onPageDismiss() {
                                                OnAdSdkFullScreenListener onLis2 = AdSdkFullScreen.this.getOnLis();
                                                if (onLis2 != null) {
                                                    onLis2.onAdClose();
                                                }
                                            }

                                            @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
                                            public void onSkippedVideo() {
                                            }

                                            @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
                                            public void onVideoPlayEnd() {
                                            }

                                            @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
                                            public void onVideoPlayError(int i, int i2) {
                                                AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                                                companion.e("pro.dxys.ad.AdSdkFullScreen.loadKs: ksonVideoPlayError: code1:" + i + " code2:" + i2);
                                                AdSdkFullScreen.access$getAdSdkPlatformUtil$p(AdSdkFullScreen.this).failedPlatform(C0171.f403);
                                            }

                                            @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
                                            public void onVideoPlayStart() {
                                                AdSdkHttpUtil.Companion.upload(9, 1);
                                                OnAdSdkFullScreenListener onLis2 = AdSdkFullScreen.this.getOnLis();
                                                if (onLis2 != null) {
                                                    onLis2.onAdShow();
                                                }
                                                AdSdkFullScreen.access$getAdSdkPlatformUtil$p(AdSdkFullScreen.this).success(C0171.f403);
                                            }
                                        });
                                    }
                                    z = AdSdkFullScreen.this.isNeedShowWhenLoad;
                                    if (z) {
                                        KsVideoPlayConfig build2 = new KsVideoPlayConfig.Builder().videoSoundEnable(true).build();
                                        Toast.makeText(AdSdkFullScreen.this.getActivity(), "5秒后右上角可跳过广告", 1).show();
                                        handler = AdSdkFullScreen.this.handler;
                                        handler.postDelayed(new Runnable() { // from class: pro.dxys.ad.AdSdkFullScreen$loadKs$$inlined$let$lambda$1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Toast.makeText(AdSdkFullScreen.this.getActivity(), "5秒后右上角可跳过广告", 1).show();
                                            }
                                        }, 3400L);
                                        ksFullScreenVideoAd2 = AdSdkFullScreen.this.ksAd;
                                        if (ksFullScreenVideoAd2 != null) {
                                            ksFullScreenVideoAd2.showFullScreenVideoAd(AdSdkFullScreen.this.getActivity(), build2);
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                OnAdSdkFullScreenListener onLis2 = AdSdkFullScreen.this.getOnLis();
                                if (onLis2 != null) {
                                    onLis2.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFullScreen.loadKs:异常"));
                                }
                                th.printStackTrace();
                            }
                        }
                        OnAdSdkFullScreenListener onLis3 = AdSdkFullScreen.this.getOnLis();
                        if (onLis3 != null) {
                            onLis3.onLoaded();
                        }
                    }

                    @Override // com.kwad.sdk.api.KsLoadManager.FullScreenVideoAdListener
                    public void onFullScreenVideoResult(List<KsFullScreenVideoAd> list) {
                    }
                });
                return;
            }
            AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFullScreen.loadKs:ks未初始化");
            AdSdkPlatformUtil adSdkPlatformUtil2 = this.adSdkPlatformUtil;
            if (adSdkPlatformUtil2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adSdkPlatformUtil");
            }
            adSdkPlatformUtil2.failedPlatform(C0171.f403);
        } catch (Throwable th) {
            OnAdSdkFullScreenListener onAdSdkFullScreenListener = this.onLis;
            if (onAdSdkFullScreenListener != null) {
                onAdSdkFullScreenListener.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFullScreen.loadKs:异常"));
            }
            th.printStackTrace();
        }
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final OnAdSdkFullScreenListener getOnLis() {
        return this.onLis;
    }

    public final void load() {
        try {
            this.isCalledPreload = true;
            AdSdk.Companion.checkIsInitFinish(new AdSdkFullScreen$load$1(this));
        } catch (Throwable th) {
            OnAdSdkFullScreenListener onAdSdkFullScreenListener = this.onLis;
            if (onAdSdkFullScreenListener != null) {
                onAdSdkFullScreenListener.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFullScreen.load:异常"));
            }
            th.printStackTrace();
        }
    }

    public final void show() {
        OnAdSdkFullScreenListener onAdSdkFullScreenListener;
        AdSdkLogger.Companion companion;
        String str;
        try {
            if (this.isShowed) {
                OnAdSdkFullScreenListener onAdSdkFullScreenListener2 = this.onLis;
                if (onAdSdkFullScreenListener2 == null) {
                    return;
                }
                onAdSdkFullScreenListener2.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFullScreen.show:一个广告对象只能show一次"));
                return;
            }
            this.isShowed = true;
            if (!this.isCalledPreload) {
                this.isNeedShowWhenLoad = true;
                load();
            } else if (!this.isLoaded) {
                this.isNeedShowWhenLoad = true;
            } else {
                String str2 = this.showPlatform;
                int hashCode = str2.hashCode();
                if (hashCode != 99) {
                    if (hashCode != 103) {
                        if (hashCode != 107 || !str2.equals(C0171.f403)) {
                            return;
                        }
                        Toast.makeText(this.activity, "5秒后右上角可跳过广告", 1).show();
                        this.handler.postDelayed(new Runnable() { // from class: pro.dxys.ad.AdSdkFullScreen$show$4
                            @Override // java.lang.Runnable
                            public void run() {
                                Toast.makeText(AdSdkFullScreen.this.getActivity(), "5秒后右上角可跳过广告", 1).show();
                            }
                        }, 3400L);
                        KsVideoPlayConfig build = new KsVideoPlayConfig.Builder().videoSoundEnable(true).build();
                        KsFullScreenVideoAd ksFullScreenVideoAd = this.ksAd;
                        if (ksFullScreenVideoAd != null) {
                            ksFullScreenVideoAd.showFullScreenVideoAd(this.activity, build);
                            return;
                        }
                        AdSdkHttpUtil.Companion.upload(9, 3);
                        onAdSdkFullScreenListener = this.onLis;
                        if (onAdSdkFullScreenListener == null) {
                            return;
                        }
                        companion = AdSdkLogger.Companion;
                        str = "pro.dxys.ad.AdSdkDialog3.show:ksAd为null";
                    } else if (!str2.equals("g")) {
                        return;
                    } else {
                        UnifiedInterstitialAD unifiedInterstitialAD = this.gdtAd;
                        if (unifiedInterstitialAD != null) {
                            unifiedInterstitialAD.showFullScreenAD(this.activity);
                            return;
                        }
                        AdSdkHttpUtil.Companion.upload(9, 3);
                        onAdSdkFullScreenListener = this.onLis;
                        if (onAdSdkFullScreenListener == null) {
                            return;
                        }
                        companion = AdSdkLogger.Companion;
                        str = "pro.dxys.ad.AdSdkDialog3.show:gdtAd为null";
                    }
                } else if (!str2.equals("c")) {
                    return;
                } else {
                    Toast.makeText(this.activity, "5秒后右上角可跳过广告", 1).show();
                    this.handler.postDelayed(new Runnable() { // from class: pro.dxys.ad.AdSdkFullScreen$show$2
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(AdSdkFullScreen.this.getActivity(), "5秒后右上角可跳过广告", 1).show();
                        }
                    }, 3400L);
                    TTFullScreenVideoAd tTFullScreenVideoAd = this.csjAd;
                    if (tTFullScreenVideoAd != null) {
                        tTFullScreenVideoAd.showFullScreenVideoAd(this.activity);
                        return;
                    }
                    AdSdkHttpUtil.Companion.upload(9, 3);
                    onAdSdkFullScreenListener = this.onLis;
                    if (onAdSdkFullScreenListener == null) {
                        return;
                    }
                    companion = AdSdkLogger.Companion;
                    str = "pro.dxys.ad.AdSdkDialog3.show:csjAd为null";
                }
                onAdSdkFullScreenListener.onError(companion.e(str));
            }
        } catch (Throwable th) {
            OnAdSdkFullScreenListener onAdSdkFullScreenListener3 = this.onLis;
            if (onAdSdkFullScreenListener3 != null) {
                onAdSdkFullScreenListener3.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFullScreen.show:异常"));
            }
            th.printStackTrace();
        }
    }
}
