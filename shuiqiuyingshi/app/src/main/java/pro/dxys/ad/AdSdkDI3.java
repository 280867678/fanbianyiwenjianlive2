package pro.dxys.ad;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.kuaishou.weapon.p0.C0171;
import com.kwad.sdk.api.KsInterstitialAd;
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
import pro.dxys.ad.listener.OnAdSdkDialogListener;
import pro.dxys.ad.util.AdSdkHttpUtil;
import pro.dxys.ad.util.AdSdkLogger;
import pro.dxys.ad.util.AdSdkPlatformUtil;
import pro.dxys.ad.util.AdSdkSPUtil;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b5\u00106J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\u0006J\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\nR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0013\u001a\u00020\u00128\u0006@\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010$\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001b\u0010*\u001a\u0004\u0018\u00010)8\u0006@\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010\u0019R\u0016\u0010/\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010\u0019R\"\u00100\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010\u0019\u001a\u0004\b0\u0010&\"\u0004\b1\u0010(R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00067"}, d2 = {"Lpro/dxys/ad/AdSdkDI3;", "", "Lpro/dxys/ad/bean/AdSdkConfigBean$Data;", "sConfig", "", "loadGdt", "(Lpro/dxys/ad/bean/AdSdkConfigBean$Data;)V", "loadCsj", "loadKs", "load", "()V", "show", "Lcom/kwad/sdk/api/KsInterstitialAd;", "ksAd", "Lcom/kwad/sdk/api/KsInterstitialAd;", "Lcom/bytedance/sdk/openadsdk/TTFullScreenVideoAd;", "csjAd", "Lcom/bytedance/sdk/openadsdk/TTFullScreenVideoAd;", "Landroid/app/Activity;", TTDownloadField.TT_ACTIVITY, "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "", "isNeedShowWhenLoad", "Z", "Lcom/qq/e/ads/interstitial2/UnifiedInterstitialAD;", "gdtAd", "Lcom/qq/e/ads/interstitial2/UnifiedInterstitialAD;", "Lpro/dxys/ad/util/AdSdkPlatformUtil;", "adSdkPlatformUtil", "Lpro/dxys/ad/util/AdSdkPlatformUtil;", "getAdSdkPlatformUtil", "()Lpro/dxys/ad/util/AdSdkPlatformUtil;", "setAdSdkPlatformUtil", "(Lpro/dxys/ad/util/AdSdkPlatformUtil;)V", "hasVoice", "getHasVoice", "()Z", "setHasVoice", "(Z)V", "Lpro/dxys/ad/listener/OnAdSdkDialogListener;", "onLis", "Lpro/dxys/ad/listener/OnAdSdkDialogListener;", "getOnLis", "()Lpro/dxys/ad/listener/OnAdSdkDialogListener;", "isCalledPreload", "isShowed", "isLoaded", "setLoaded", "", "showPlatform", "Ljava/lang/String;", "<init>", "(Landroid/app/Activity;Lpro/dxys/ad/listener/OnAdSdkDialogListener;)V", "adsdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkDI3 {
    private final Activity activity;
    public AdSdkPlatformUtil adSdkPlatformUtil;
    private TTFullScreenVideoAd csjAd;
    private UnifiedInterstitialAD gdtAd;
    private boolean isCalledPreload;
    private boolean isLoaded;
    private boolean isNeedShowWhenLoad;
    private boolean isShowed;
    private KsInterstitialAd ksAd;
    private final OnAdSdkDialogListener onLis;
    private boolean hasVoice = true;
    private String showPlatform = "";

    public AdSdkDI3(Activity activity, OnAdSdkDialogListener onAdSdkDialogListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.onLis = onAdSdkDialogListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadCsj(final AdSdkConfigBean.Data data) {
        try {
            this.showPlatform = "c";
            TTAdManager adManager = TTAdSdk.getAdManager();
            if (adManager != null) {
                adManager.createAdNative(this.activity).loadFullScreenVideoAd(new AdSlot.Builder().setCodeId(data.getCsjChaping()).setExpressViewAcceptedSize(1080.0f, 1920.0f).setImageAcceptedSize(1080, 1920).build(), new TTAdNative.FullScreenVideoAdListener() { // from class: pro.dxys.ad.AdSdkDI3$loadCsj$$inlined$let$lambda$1
                    @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener, com.bytedance.sdk.openadsdk.common.CommonListener
                    public void onError(int i, String str) {
                        AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                        companion.e("AdSdkDI3.loadCsj: code:" + i + " msg:" + str);
                        AdSdkDI3.this.getAdSdkPlatformUtil().failedPlatform("c");
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
                        r4 = r3.this$0.csjAd;
                     */
                    @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void onFullScreenVideoAdLoad(TTFullScreenVideoAd tTFullScreenVideoAd) {
                        TTFullScreenVideoAd tTFullScreenVideoAd2;
                        boolean z;
                        TTFullScreenVideoAd tTFullScreenVideoAd3;
                        try {
                            AdSdkDI3.this.csjAd = tTFullScreenVideoAd;
                            OnAdSdkDialogListener onLis = AdSdkDI3.this.getOnLis();
                            if (onLis != null) {
                                onLis.onLoaded();
                            }
                            AdSdkDI3.this.setLoaded(true);
                            tTFullScreenVideoAd2 = AdSdkDI3.this.csjAd;
                            if (tTFullScreenVideoAd2 != null) {
                                tTFullScreenVideoAd2.setFullScreenVideoAdInteractionListener(new TTFullScreenVideoAd.FullScreenVideoAdInteractionListener() { // from class: pro.dxys.ad.AdSdkDI3$loadCsj$$inlined$let$lambda$1.1
                                    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
                                    public void onAdClose() {
                                        OnAdSdkDialogListener onLis2 = AdSdkDI3.this.getOnLis();
                                        if (onLis2 != null) {
                                            onLis2.onAdClose();
                                        }
                                    }

                                    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
                                    public void onAdShow() {
                                        AdSdkHttpUtil.Companion.upload(7, 1);
                                        OnAdSdkDialogListener onLis2 = AdSdkDI3.this.getOnLis();
                                        if (onLis2 != null) {
                                            onLis2.onAdShow();
                                        }
                                        AdSdkDI3.this.getAdSdkPlatformUtil().success("c");
                                    }

                                    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
                                    public void onAdVideoBarClick() {
                                        AdSdkHttpUtil.Companion.upload(7, 2);
                                        OnAdSdkDialogListener onLis2 = AdSdkDI3.this.getOnLis();
                                        if (onLis2 != null) {
                                            onLis2.onAdClick();
                                        }
                                    }

                                    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
                                    public void onSkippedVideo() {
                                    }

                                    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
                                    public void onVideoComplete() {
                                    }
                                });
                            }
                            z = AdSdkDI3.this.isNeedShowWhenLoad;
                            if (!z || tTFullScreenVideoAd3 == null) {
                                return;
                            }
                            tTFullScreenVideoAd3.showFullScreenVideoAd(AdSdkDI3.this.getActivity());
                        } catch (Throwable th) {
                            OnAdSdkDialogListener onLis2 = AdSdkDI3.this.getOnLis();
                            if (onLis2 != null) {
                                onLis2.onError(AdSdkLogger.Companion.e("AdSdkDI3.loadCsj:异常"));
                            }
                            th.printStackTrace();
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
                    public void onFullScreenVideoCached() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
                    public void onFullScreenVideoCached(TTFullScreenVideoAd tTFullScreenVideoAd) {
                    }
                });
            } else {
                AdSdkLogger.Companion.e("AdSdkDI3.loadCsj:csj初始化未成功");
            }
        } catch (Throwable th) {
            OnAdSdkDialogListener onAdSdkDialogListener = this.onLis;
            if (onAdSdkDialogListener != null) {
                onAdSdkDialogListener.onError(AdSdkLogger.Companion.e("AdSdkDI3.loadCsj:异常"));
            }
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadGdt(AdSdkConfigBean.Data data) {
        try {
            this.showPlatform = "g";
            this.gdtAd = new UnifiedInterstitialAD(this.activity, data.getGdtChaping(), new UnifiedInterstitialADListener() { // from class: pro.dxys.ad.AdSdkDI3$loadGdt$1
                @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADClicked() {
                    AdSdkHttpUtil.Companion.upload(7, 2);
                    OnAdSdkDialogListener onLis = AdSdkDI3.this.getOnLis();
                    if (onLis != null) {
                        onLis.onAdClick();
                    }
                }

                @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADClosed() {
                    OnAdSdkDialogListener onLis = AdSdkDI3.this.getOnLis();
                    if (onLis != null) {
                        onLis.onAdClose();
                    }
                }

                @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADExposure() {
                    AdSdkDI3.this.getAdSdkPlatformUtil().success("g");
                    AdSdkHttpUtil.Companion.upload(7, 1);
                    OnAdSdkDialogListener onLis = AdSdkDI3.this.getOnLis();
                    if (onLis != null) {
                        onLis.onAdShow();
                    }
                }

                @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADLeftApplication() {
                }

                @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADOpened() {
                }

                @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADReceive() {
                }

                @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
                public void onNoAD(AdError adError) {
                    AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                    StringBuilder sb = new StringBuilder();
                    sb.append("AdSdkDI3.loadGdt:gdtFail:code:");
                    String str = null;
                    sb.append(adError != null ? Integer.valueOf(adError.getErrorCode()) : null);
                    sb.append(" msg:");
                    if (adError != null) {
                        str = adError.getErrorMsg();
                    }
                    sb.append(str);
                    companion.e(sb.toString());
                    AdSdkDI3.this.getAdSdkPlatformUtil().failedPlatform("g");
                }

                @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
                public void onRenderFail() {
                    AdSdkLogger.Companion.e("AdSdkDI3.loadGdt:onRenderFail渲染失败");
                    AdSdkDI3.this.getAdSdkPlatformUtil().failedPlatform("g");
                }

                /* JADX WARN: Code restructure failed: missing block: B:4:0x0008, code lost:
                    r0 = r4.this$0.gdtAd;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
                    r0 = r4.this$0.gdtAd;
                 */
                @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onRenderSuccess() {
                    boolean z;
                    UnifiedInterstitialAD unifiedInterstitialAD;
                    UnifiedInterstitialAD unifiedInterstitialAD2;
                    try {
                        if (AdSdk.Companion.isOpenDownloadConfirm() && unifiedInterstitialAD2 != null) {
                            unifiedInterstitialAD2.setDownloadConfirmListener(new DownloadConfirmListener() { // from class: pro.dxys.ad.AdSdkDI3$loadGdt$1$onRenderSuccess$1
                                @Override // com.qq.e.comm.compliance.DownloadConfirmListener
                                public void onDownloadConfirm(Activity activity, int i, String str, DownloadConfirmCallBack downloadConfirmCallBack) {
                                    new AdSdkDownloadApkConfirmDialogWebView(activity, i, str, downloadConfirmCallBack).show();
                                }
                            });
                        }
                        AdSdkDI3.this.setLoaded(true);
                        z = AdSdkDI3.this.isNeedShowWhenLoad;
                        if (z && unifiedInterstitialAD != null) {
                            unifiedInterstitialAD.show(AdSdkDI3.this.getActivity());
                        }
                        OnAdSdkDialogListener onLis = AdSdkDI3.this.getOnLis();
                        if (onLis == null) {
                            return;
                        }
                        onLis.onLoaded();
                    } catch (Throwable th) {
                        OnAdSdkDialogListener onLis2 = AdSdkDI3.this.getOnLis();
                        if (onLis2 != null) {
                            onLis2.onError(AdSdkLogger.Companion.e("AdSdkDI3.loadGdt:异常"));
                        }
                        th.printStackTrace();
                    }
                }

                @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
                public void onVideoCached() {
                }
            });
            VideoOption.Builder autoPlayMuted = new VideoOption.Builder().setAutoPlayPolicy(1).setAutoPlayMuted(true ^ this.hasVoice);
            UnifiedInterstitialAD unifiedInterstitialAD = this.gdtAd;
            if (unifiedInterstitialAD != null) {
                unifiedInterstitialAD.setVideoOption(autoPlayMuted.build());
            }
            UnifiedInterstitialAD unifiedInterstitialAD2 = this.gdtAd;
            if (unifiedInterstitialAD2 != null) {
                unifiedInterstitialAD2.loadAD();
                return;
            }
            AdSdkHttpUtil.Companion.upload(7, 3);
            OnAdSdkDialogListener onAdSdkDialogListener = this.onLis;
            if (onAdSdkDialogListener == null) {
                return;
            }
            onAdSdkDialogListener.onError(AdSdkLogger.Companion.e("AdSdkDI3.load:gdtAd为null"));
        } catch (Throwable th) {
            OnAdSdkDialogListener onAdSdkDialogListener2 = this.onLis;
            if (onAdSdkDialogListener2 != null) {
                onAdSdkDialogListener2.onError(AdSdkLogger.Companion.e("AdSdkDI3.loadGdt:异常"));
            }
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadKs(AdSdkConfigBean.Data data) {
        try {
            this.showPlatform = C0171.f403;
            if (Intrinsics.areEqual(data.getKsChaping(), "")) {
                AdSdkLogger.Companion.e("AdSdkDI3.loadKs:id为空");
                AdSdkPlatformUtil adSdkPlatformUtil = this.adSdkPlatformUtil;
                if (adSdkPlatformUtil == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adSdkPlatformUtil");
                }
                adSdkPlatformUtil.failedPlatform(C0171.f403);
                return;
            }
            final KsScene build = new KsScene.Builder(Long.parseLong(data.getKsChaping())).build();
            KsLoadManager ksManager = AdSdk.Companion.getKsManager();
            if (ksManager != null) {
                ksManager.loadInterstitialAd(build, new KsLoadManager.InterstitialAdListener() { // from class: pro.dxys.ad.AdSdkDI3$loadKs$$inlined$let$lambda$1
                    @Override // com.kwad.sdk.api.KsLoadManager.InterstitialAdListener
                    public void onError(int i, String str) {
                        AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                        companion.e("AdSdkDI3.loadKs:ksFail code:" + i + " msg:" + str);
                        AdSdkDI3.this.getAdSdkPlatformUtil().failedPlatform(C0171.f403);
                    }

                    @Override // com.kwad.sdk.api.KsLoadManager.InterstitialAdListener
                    public void onInterstitialAdLoad(List<KsInterstitialAd> list) {
                        KsInterstitialAd ksInterstitialAd;
                        boolean z;
                        KsInterstitialAd ksInterstitialAd2;
                        if (list != null) {
                            try {
                                if (list.size() <= 0) {
                                    return;
                                }
                                OnAdSdkDialogListener onLis = AdSdkDI3.this.getOnLis();
                                if (onLis != null) {
                                    onLis.onLoaded();
                                }
                                AdSdkDI3.this.ksAd = list.get(0);
                                AdSdkDI3.this.setLoaded(true);
                                ksInterstitialAd = AdSdkDI3.this.ksAd;
                                if (ksInterstitialAd != null) {
                                    ksInterstitialAd.setAdInteractionListener(new KsInterstitialAd.AdInteractionListener() { // from class: pro.dxys.ad.AdSdkDI3$loadKs$$inlined$let$lambda$1.1
                                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                                        public void onAdClicked() {
                                            AdSdkHttpUtil.Companion.upload(7, 2);
                                            OnAdSdkDialogListener onLis2 = AdSdkDI3.this.getOnLis();
                                            if (onLis2 != null) {
                                                onLis2.onAdClick();
                                            }
                                        }

                                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                                        public void onAdClosed() {
                                            OnAdSdkDialogListener onLis2 = AdSdkDI3.this.getOnLis();
                                            if (onLis2 != null) {
                                                onLis2.onAdClose();
                                            }
                                        }

                                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                                        public void onAdShow() {
                                            AdSdkHttpUtil.Companion.upload(7, 1);
                                            OnAdSdkDialogListener onLis2 = AdSdkDI3.this.getOnLis();
                                            if (onLis2 != null) {
                                                onLis2.onAdShow();
                                            }
                                            AdSdkDI3.this.getAdSdkPlatformUtil().success(C0171.f403);
                                        }

                                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                                        public void onPageDismiss() {
                                        }

                                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                                        public void onSkippedAd() {
                                        }

                                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                                        public void onVideoPlayEnd() {
                                        }

                                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                                        public void onVideoPlayError(int i, int i2) {
                                            AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                                            companion.e("AdSdkDI3.loadKs: ksonVideoPlayError: code1:" + i + " code2:" + i2);
                                            AdSdkDI3.this.getAdSdkPlatformUtil().failedPlatform(C0171.f403);
                                        }

                                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                                        public void onVideoPlayStart() {
                                        }
                                    });
                                }
                                z = AdSdkDI3.this.isNeedShowWhenLoad;
                                if (!z) {
                                    return;
                                }
                                KsVideoPlayConfig build2 = new KsVideoPlayConfig.Builder().videoSoundEnable(AdSdkDI3.this.getHasVoice()).build();
                                ksInterstitialAd2 = AdSdkDI3.this.ksAd;
                                if (ksInterstitialAd2 == null) {
                                    return;
                                }
                                ksInterstitialAd2.showInterstitialAd(AdSdkDI3.this.getActivity(), build2);
                            } catch (Throwable th) {
                                OnAdSdkDialogListener onLis2 = AdSdkDI3.this.getOnLis();
                                if (onLis2 != null) {
                                    onLis2.onError(AdSdkLogger.Companion.e("AdSdkDI3.loadKs:异常"));
                                }
                                th.printStackTrace();
                            }
                        }
                    }

                    @Override // com.kwad.sdk.api.KsLoadManager.InterstitialAdListener
                    public void onRequestResult(int i) {
                    }
                });
                return;
            }
            AdSdkLogger.Companion.e("AdSdkDI3.loadKs:ks初始化未成功");
            AdSdkPlatformUtil adSdkPlatformUtil2 = this.adSdkPlatformUtil;
            if (adSdkPlatformUtil2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adSdkPlatformUtil");
            }
            adSdkPlatformUtil2.failedPlatform(C0171.f403);
        } catch (Throwable th) {
            OnAdSdkDialogListener onAdSdkDialogListener = this.onLis;
            if (onAdSdkDialogListener != null) {
                onAdSdkDialogListener.onError(AdSdkLogger.Companion.e("AdSdkDI3.loadKs:异常"));
            }
            th.printStackTrace();
        }
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final AdSdkPlatformUtil getAdSdkPlatformUtil() {
        AdSdkPlatformUtil adSdkPlatformUtil = this.adSdkPlatformUtil;
        if (adSdkPlatformUtil == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adSdkPlatformUtil");
        }
        return adSdkPlatformUtil;
    }

    public final boolean getHasVoice() {
        return this.hasVoice;
    }

    public final OnAdSdkDialogListener getOnLis() {
        return this.onLis;
    }

    public final boolean isLoaded() {
        return this.isLoaded;
    }

    public final void load() {
        try {
            this.isCalledPreload = true;
            final AdSdkConfigBean.Data sConfig = AdSdk.Companion.getSConfig();
            if (sConfig != null) {
                AdSdkPlatformUtil adSdkPlatformUtil = new AdSdkPlatformUtil(AdSdkSPUtil.AdType_interstitial, sConfig.getChaping1(), sConfig.getChaping2(), sConfig.getChaping3(), sConfig.getChapingGdt(), sConfig.getChapingCsj(), sConfig.getChapingKs(), new AdSdkPlatformUtil.OnShowWhichPlatformLis() { // from class: pro.dxys.ad.AdSdkDI3$load$$inlined$let$lambda$1
                    @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                    public void onCsj() {
                        this.loadCsj(AdSdkConfigBean.Data.this);
                    }

                    @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                    public void onFailed(String s) {
                        Intrinsics.checkNotNullParameter(s, "s");
                        AdSdkHttpUtil.Companion.upload(7, 3);
                        OnAdSdkDialogListener onLis = this.getOnLis();
                        if (onLis != null) {
                            AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                            onLis.onError(companion.e("AdSdkDI3.load:" + s));
                        }
                    }

                    @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                    public void onGdt() {
                        this.loadGdt(AdSdkConfigBean.Data.this);
                    }

                    @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                    public void onKs() {
                        this.loadKs(AdSdkConfigBean.Data.this);
                    }
                });
                this.adSdkPlatformUtil = adSdkPlatformUtil;
                adSdkPlatformUtil.start();
            } else {
                AdSdkHttpUtil.Companion.upload(7, 3);
                OnAdSdkDialogListener onAdSdkDialogListener = this.onLis;
                if (onAdSdkDialogListener != null) {
                    onAdSdkDialogListener.onError(AdSdkLogger.Companion.e("AdSdkDI3.load:AdSdk.sConfig为空:初始化未成功"));
                }
            }
        } catch (Throwable th) {
            OnAdSdkDialogListener onAdSdkDialogListener2 = this.onLis;
            if (onAdSdkDialogListener2 != null) {
                onAdSdkDialogListener2.onError(AdSdkLogger.Companion.e("AdSdkDI3.load:异常"));
            }
            th.printStackTrace();
        }
    }

    public final void setAdSdkPlatformUtil(AdSdkPlatformUtil adSdkPlatformUtil) {
        Intrinsics.checkNotNullParameter(adSdkPlatformUtil, "<set-?>");
        this.adSdkPlatformUtil = adSdkPlatformUtil;
    }

    public final void setHasVoice(boolean z) {
        this.hasVoice = z;
    }

    public final void setLoaded(boolean z) {
        this.isLoaded = z;
    }

    public final void show() {
        OnAdSdkDialogListener onAdSdkDialogListener;
        AdSdkLogger.Companion companion;
        String str;
        try {
            if (this.isShowed) {
                OnAdSdkDialogListener onAdSdkDialogListener2 = this.onLis;
                if (onAdSdkDialogListener2 == null) {
                    return;
                }
                onAdSdkDialogListener2.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdsdkDialog1.show:一个广告对象只能show一次"));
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
                        KsVideoPlayConfig build = new KsVideoPlayConfig.Builder().videoSoundEnable(this.hasVoice).build();
                        KsInterstitialAd ksInterstitialAd = this.ksAd;
                        if (ksInterstitialAd != null) {
                            ksInterstitialAd.showInterstitialAd(this.activity, build);
                            return;
                        }
                        AdSdkHttpUtil.Companion.upload(7, 3);
                        onAdSdkDialogListener = this.onLis;
                        if (onAdSdkDialogListener == null) {
                            return;
                        }
                        companion = AdSdkLogger.Companion;
                        str = "AdSdkDI3.show:ksAd为null";
                    } else if (!str2.equals("g")) {
                        return;
                    } else {
                        UnifiedInterstitialAD unifiedInterstitialAD = this.gdtAd;
                        if (unifiedInterstitialAD != null) {
                            unifiedInterstitialAD.show(this.activity);
                            return;
                        }
                        AdSdkHttpUtil.Companion.upload(7, 3);
                        onAdSdkDialogListener = this.onLis;
                        if (onAdSdkDialogListener == null) {
                            return;
                        }
                        companion = AdSdkLogger.Companion;
                        str = "AdSdkDI3.show:gdtAd为null";
                    }
                } else if (!str2.equals("c")) {
                    return;
                } else {
                    TTFullScreenVideoAd tTFullScreenVideoAd = this.csjAd;
                    if (tTFullScreenVideoAd != null) {
                        tTFullScreenVideoAd.showFullScreenVideoAd(this.activity);
                        return;
                    }
                    AdSdkHttpUtil.Companion.upload(7, 3);
                    onAdSdkDialogListener = this.onLis;
                    if (onAdSdkDialogListener == null) {
                        return;
                    }
                    companion = AdSdkLogger.Companion;
                    str = "AdSdkDI3.show:csjAd为null";
                }
                onAdSdkDialogListener.onError(companion.e(str));
            }
        } catch (Throwable th) {
            OnAdSdkDialogListener onAdSdkDialogListener3 = this.onLis;
            if (onAdSdkDialogListener3 != null) {
                onAdSdkDialogListener3.onError(AdSdkLogger.Companion.e("AdSdkDI3.show:异常"));
            }
            th.printStackTrace();
        }
    }
}
