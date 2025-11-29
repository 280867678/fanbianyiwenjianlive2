package pro.dxys.ad;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.kuaishou.weapon.p0.C0171;
import com.kwad.sdk.api.KsFeedAd;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.qq.e.ads.banner2.UnifiedBannerADListener;
import com.qq.e.ads.banner2.UnifiedBannerView;
import com.qq.e.comm.compliance.DownloadConfirmCallBack;
import com.qq.e.comm.compliance.DownloadConfirmListener;
import com.qq.e.comm.util.AdError;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import pro.dxys.ad.bean.AdSdkConfigBean;
import pro.dxys.ad.confirm.AdSdkDownloadApkConfirmDialogWebView;
import pro.dxys.ad.listener.OnAdSdkBannerListener;
import pro.dxys.ad.util.AdSdkBigDecimalUtil;
import pro.dxys.ad.util.AdSdkHttpUtil;
import pro.dxys.ad.util.AdSdkLogger;
import pro.dxys.ad.util.AdSdkPlatformUtil;
import pro.dxys.ad.util.AdSdkUnitUtil;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B!\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u0010:\u001a\u00020\u0007\u0012\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b=\u0010>B\u001b\b\u0016\u0012\u0006\u00105\u001a\u000204\u0012\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b=\u0010?J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001b\u0010$\u001a\u0004\u0018\u00010#8\u0006@\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010\u000e\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010\u0017R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u00103R\u0019\u00105\u001a\u0002048\u0006@\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0016\u00109\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010\u0017R\u0019\u0010:\u001a\u00020\u00078\u0006@\u0006¢\u0006\f\n\u0004\b:\u0010(\u001a\u0004\b;\u0010<¨\u0006@"}, d2 = {"Lpro/dxys/ad/AdSdkBanner;", "", "Lpro/dxys/ad/bean/AdSdkConfigBean$Data;", "sConfig", "", "loadGdt", "(Lpro/dxys/ad/bean/AdSdkConfigBean$Data;)V", "", "px2dp", "loadCsj", "(Lpro/dxys/ad/bean/AdSdkConfigBean$Data;I)V", "loadKs", "load", "()V", "refreshTime", "setRefreshTime", "(I)V", "Landroid/view/ViewGroup;", "adContainer", "showIn", "(Landroid/view/ViewGroup;)V", "", "isShowed", "Z", "isCalledPreload", "Lcom/qq/e/ads/banner2/UnifiedBannerView;", "gdtAdView", "Lcom/qq/e/ads/banner2/UnifiedBannerView;", "Lpro/dxys/ad/util/AdSdkPlatformUtil;", "adSdkPlatformUtil", "Lpro/dxys/ad/util/AdSdkPlatformUtil;", "getAdSdkPlatformUtil", "()Lpro/dxys/ad/util/AdSdkPlatformUtil;", "setAdSdkPlatformUtil", "(Lpro/dxys/ad/util/AdSdkPlatformUtil;)V", "Lpro/dxys/ad/listener/OnAdSdkBannerListener;", "onLis", "Lpro/dxys/ad/listener/OnAdSdkBannerListener;", "getOnLis", "()Lpro/dxys/ad/listener/OnAdSdkBannerListener;", "I", "", "showPlatform", "Ljava/lang/String;", "Lcom/kwad/sdk/api/KsFeedAd;", "ksAd", "Lcom/kwad/sdk/api/KsFeedAd;", "Lcom/bytedance/sdk/openadsdk/TTNativeExpressAd;", "csjAd", "Lcom/bytedance/sdk/openadsdk/TTNativeExpressAd;", "isLoaded", "Landroid/view/ViewGroup;", "Landroid/app/Activity;", TTDownloadField.TT_ACTIVITY, "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "isNeedShowWhenLoad", "adWidthDp", "getAdWidthDp", "()I", "<init>", "(Landroid/app/Activity;ILpro/dxys/ad/listener/OnAdSdkBannerListener;)V", "(Landroid/app/Activity;Lpro/dxys/ad/listener/OnAdSdkBannerListener;)V", "adsdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkBanner {
    private final Activity activity;
    private ViewGroup adContainer;
    public AdSdkPlatformUtil adSdkPlatformUtil;
    private final int adWidthDp;
    private TTNativeExpressAd csjAd;
    private UnifiedBannerView gdtAdView;
    private boolean isCalledPreload;
    private boolean isLoaded;
    private boolean isNeedShowWhenLoad;
    private boolean isShowed;
    private KsFeedAd ksAd;
    private final OnAdSdkBannerListener onLis;
    private int refreshTime;
    private String showPlatform;

    public AdSdkBanner(Activity activity, int i, OnAdSdkBannerListener onAdSdkBannerListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.adWidthDp = i;
        this.onLis = onAdSdkBannerListener;
        this.showPlatform = "";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdSdkBanner(Activity activity, OnAdSdkBannerListener onAdSdkBannerListener) {
        this(activity, 0, onAdSdkBannerListener);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadCsj(final AdSdkConfigBean.Data data, final int i) {
        try {
            final long mulRound = AdSdkBigDecimalUtil.INSTANCE.mulRound(i, 0.15625f);
            TTAdManager adManager = TTAdSdk.getAdManager();
            if (adManager != null) {
                AdSlot build = new AdSlot.Builder().setCodeId(data.getCsjBanner()).setSupportDeepLink(true).setAdCount(1).setExpressViewAcceptedSize(i, (float) mulRound).setImageAcceptedSize(640, 320).build();
                TTAdNative createAdNative = adManager.createAdNative(this.activity);
                Intrinsics.checkNotNullExpressionValue(createAdNative, "ttAdManager.createAdNative(activity)");
                createAdNative.loadBannerExpressAd(build, new TTAdNative.NativeExpressAdListener() { // from class: pro.dxys.ad.AdSdkBanner$loadCsj$$inlined$let$lambda$1
                    @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener, com.bytedance.sdk.openadsdk.common.CommonListener
                    public void onError(int i2, String str) {
                        AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                        companion.e("pro.dxys.ad.AdSdkBanner.csjLoad:code:" + i2 + " msg:" + str);
                        AdSdkBanner.this.getAdSdkPlatformUtil().failedPlatform("c");
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:7:0x001c, code lost:
                        r4 = r3.this$0.csjAd;
                     */
                    @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void onNativeExpressAdLoad(List<TTNativeExpressAd> list) {
                        int i2;
                        TTNativeExpressAd tTNativeExpressAd;
                        TTNativeExpressAd tTNativeExpressAd2;
                        TTNativeExpressAd tTNativeExpressAd3;
                        TTNativeExpressAd tTNativeExpressAd4;
                        int i3;
                        if (list != null) {
                            try {
                                if (list.size() == 0) {
                                    return;
                                }
                                AdSdkBanner.this.csjAd = list.get(0);
                                i2 = AdSdkBanner.this.refreshTime;
                                if (i2 != 0 && tTNativeExpressAd4 != null) {
                                    i3 = AdSdkBanner.this.refreshTime;
                                    tTNativeExpressAd4.setSlideIntervalTime(i3 * 1000);
                                }
                                AdSdkBanner.this.isLoaded = true;
                                tTNativeExpressAd = AdSdkBanner.this.csjAd;
                                if (tTNativeExpressAd != null) {
                                    tTNativeExpressAd.setDislikeCallback(AdSdkBanner.this.getActivity(), new TTAdDislike.DislikeInteractionCallback() { // from class: pro.dxys.ad.AdSdkBanner$loadCsj$$inlined$let$lambda$1.1
                                        @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
                                        public void onCancel() {
                                        }

                                        @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
                                        public void onSelected(int i4, String str, boolean z) {
                                            ViewGroup viewGroup;
                                            TTNativeExpressAd tTNativeExpressAd5;
                                            try {
                                                viewGroup = AdSdkBanner.this.adContainer;
                                                if (viewGroup != null) {
                                                    viewGroup.removeAllViews();
                                                }
                                                OnAdSdkBannerListener onLis = AdSdkBanner.this.getOnLis();
                                                if (onLis != null) {
                                                    onLis.onAdClose();
                                                }
                                                tTNativeExpressAd5 = AdSdkBanner.this.csjAd;
                                                if (tTNativeExpressAd5 == null) {
                                                    return;
                                                }
                                                tTNativeExpressAd5.destroy();
                                            } catch (Throwable th) {
                                                th.printStackTrace();
                                                OnAdSdkBannerListener onLis2 = AdSdkBanner.this.getOnLis();
                                                if (onLis2 == null) {
                                                    return;
                                                }
                                                onLis2.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.loadCsj:异常"));
                                            }
                                        }

                                        @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
                                        public void onShow() {
                                        }
                                    });
                                }
                                tTNativeExpressAd2 = AdSdkBanner.this.csjAd;
                                if (tTNativeExpressAd2 != null) {
                                    tTNativeExpressAd2.setExpressInteractionListener(new TTNativeExpressAd.ExpressAdInteractionListener() { // from class: pro.dxys.ad.AdSdkBanner$loadCsj$$inlined$let$lambda$1.2
                                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                                        public void onAdClicked(View view, int i4) {
                                            AdSdkHttpUtil.Companion.upload(3, 2);
                                            OnAdSdkBannerListener onLis = AdSdkBanner.this.getOnLis();
                                            if (onLis != null) {
                                                onLis.onAdClick();
                                            }
                                        }

                                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                                        public void onAdShow(View view, int i4) {
                                            AdSdkHttpUtil.Companion.upload(3, 1);
                                            OnAdSdkBannerListener onLis = AdSdkBanner.this.getOnLis();
                                            if (onLis != null) {
                                                onLis.onAdShow();
                                            }
                                            AdSdkBanner.this.getAdSdkPlatformUtil().success("c");
                                        }

                                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                                        public void onRenderFail(View view, String str, int i4) {
                                            AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                                            companion.e("pro.dxys.ad.AdSdkBanner.csjLoad:onRenderFail code:" + i4 + " msg:" + str);
                                            AdSdkBanner.this.getAdSdkPlatformUtil().failedPlatform("c");
                                        }

                                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                                        public void onRenderSuccess(View view, float f, float f2) {
                                            boolean z;
                                            TTNativeExpressAd tTNativeExpressAd5;
                                            ViewGroup viewGroup;
                                            TTNativeExpressAd tTNativeExpressAd6;
                                            try {
                                                z = AdSdkBanner.this.isNeedShowWhenLoad;
                                                View view2 = null;
                                                if (z) {
                                                    viewGroup = AdSdkBanner.this.adContainer;
                                                    if (viewGroup != null) {
                                                        viewGroup.removeAllViews();
                                                        tTNativeExpressAd6 = AdSdkBanner.this.csjAd;
                                                        viewGroup.addView(tTNativeExpressAd6 != null ? tTNativeExpressAd6.getExpressAdView() : null);
                                                    } else {
                                                        AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.csjLoad:adContainer为空");
                                                        AdSdkBanner.this.getAdSdkPlatformUtil().failedPlatform("c");
                                                    }
                                                }
                                                OnAdSdkBannerListener onLis = AdSdkBanner.this.getOnLis();
                                                if (onLis == null) {
                                                    return;
                                                }
                                                tTNativeExpressAd5 = AdSdkBanner.this.csjAd;
                                                if (tTNativeExpressAd5 != null) {
                                                    view2 = tTNativeExpressAd5.getExpressAdView();
                                                }
                                                onLis.onLoaded(view2);
                                            } catch (Throwable th) {
                                                OnAdSdkBannerListener onLis2 = AdSdkBanner.this.getOnLis();
                                                if (onLis2 != null) {
                                                    onLis2.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.loadCsj:异常"));
                                                }
                                                th.printStackTrace();
                                            }
                                        }
                                    });
                                }
                                tTNativeExpressAd3 = AdSdkBanner.this.csjAd;
                                if (tTNativeExpressAd3 == null) {
                                    return;
                                }
                                tTNativeExpressAd3.render();
                            } catch (Throwable th) {
                                OnAdSdkBannerListener onLis = AdSdkBanner.this.getOnLis();
                                if (onLis != null) {
                                    onLis.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.loadCsj:异常"));
                                }
                                th.printStackTrace();
                            }
                        }
                    }
                });
            } else {
                AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.csjLoad:TTAdSdk.getAdManager()为空");
            }
        } catch (Throwable th) {
            OnAdSdkBannerListener onAdSdkBannerListener = this.onLis;
            if (onAdSdkBannerListener != null) {
                onAdSdkBannerListener.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.loadCsj:异常"));
            }
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
        if (r4 == null) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void loadGdt(AdSdkConfigBean.Data data) {
        AdSdkPlatformUtil adSdkPlatformUtil;
        try {
            UnifiedBannerView unifiedBannerView = new UnifiedBannerView(this.activity, data.getGdtBanner(), new UnifiedBannerADListener() { // from class: pro.dxys.ad.AdSdkBanner$loadGdt$1
                @Override // com.qq.e.ads.banner2.UnifiedBannerADListener
                public void onADClicked() {
                    AdSdkHttpUtil.Companion.upload(3, 2);
                    OnAdSdkBannerListener onLis = AdSdkBanner.this.getOnLis();
                    if (onLis != null) {
                        onLis.onAdClick();
                    }
                }

                @Override // com.qq.e.ads.banner2.UnifiedBannerADListener
                public void onADClosed() {
                    UnifiedBannerView unifiedBannerView2;
                    OnAdSdkBannerListener onLis = AdSdkBanner.this.getOnLis();
                    if (onLis != null) {
                        onLis.onAdClose();
                    }
                    unifiedBannerView2 = AdSdkBanner.this.gdtAdView;
                    if (unifiedBannerView2 != null) {
                        unifiedBannerView2.destroy();
                    }
                }

                @Override // com.qq.e.ads.banner2.UnifiedBannerADListener
                public void onADExposure() {
                    AdSdkHttpUtil.Companion.upload(3, 1);
                    OnAdSdkBannerListener onLis = AdSdkBanner.this.getOnLis();
                    if (onLis != null) {
                        onLis.onAdShow();
                    }
                    AdSdkBanner.this.getAdSdkPlatformUtil().success("g");
                }

                @Override // com.qq.e.ads.banner2.UnifiedBannerADListener
                public void onADLeftApplication() {
                }

                /* JADX WARN: Code restructure failed: missing block: B:3:0x0008, code lost:
                    r0 = r2.this$0.gdtAdView;
                 */
                @Override // com.qq.e.ads.banner2.UnifiedBannerADListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onADReceive() {
                    UnifiedBannerView unifiedBannerView2;
                    if (!AdSdk.Companion.isOpenDownloadConfirm() || unifiedBannerView2 == null) {
                        return;
                    }
                    unifiedBannerView2.setDownloadConfirmListener(new DownloadConfirmListener() { // from class: pro.dxys.ad.AdSdkBanner$loadGdt$1$onADReceive$1
                        @Override // com.qq.e.comm.compliance.DownloadConfirmListener
                        public void onDownloadConfirm(Activity activity, int i, String str, DownloadConfirmCallBack downloadConfirmCallBack) {
                            new AdSdkDownloadApkConfirmDialogWebView(activity, i, str, downloadConfirmCallBack).show();
                        }
                    });
                }

                @Override // com.qq.e.ads.banner2.UnifiedBannerADListener
                public void onNoAD(AdError adError) {
                    AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                    StringBuilder sb = new StringBuilder();
                    sb.append("pro.dxys.ad.AdSdkBanner.gdtLoad: code:");
                    String str = null;
                    sb.append(adError != null ? Integer.valueOf(adError.getErrorCode()) : null);
                    sb.append(" msg:");
                    if (adError != null) {
                        str = adError.getErrorMsg();
                    }
                    sb.append(str);
                    companion.e(sb.toString());
                    AdSdkBanner.this.getAdSdkPlatformUtil().failedPlatform("g");
                }
            });
            this.gdtAdView = unifiedBannerView;
            unifiedBannerView.loadAD();
            UnifiedBannerView unifiedBannerView2 = this.gdtAdView;
            if (unifiedBannerView2 != null) {
                unifiedBannerView2.setRefresh(this.refreshTime);
            }
            this.isLoaded = true;
            if (this.isNeedShowWhenLoad) {
                if (this.gdtAdView != null) {
                    ViewGroup viewGroup = this.adContainer;
                    if (viewGroup != null) {
                        viewGroup.removeAllViews();
                        viewGroup.addView(this.gdtAdView);
                    } else {
                        AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.gdtLoad: adContainer为空");
                        adSdkPlatformUtil = this.adSdkPlatformUtil;
                    }
                } else {
                    AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.gdtLoad: gdtAdView为空");
                    adSdkPlatformUtil = this.adSdkPlatformUtil;
                    if (adSdkPlatformUtil == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adSdkPlatformUtil");
                    }
                    adSdkPlatformUtil.failedPlatform("g");
                }
            }
            OnAdSdkBannerListener onAdSdkBannerListener = this.onLis;
            if (onAdSdkBannerListener == null) {
                return;
            }
            onAdSdkBannerListener.onLoaded(this.gdtAdView);
        } catch (Throwable th) {
            OnAdSdkBannerListener onAdSdkBannerListener2 = this.onLis;
            if (onAdSdkBannerListener2 != null) {
                onAdSdkBannerListener2.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.loadGdt:异常"));
            }
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadKs(AdSdkConfigBean.Data data) {
        try {
            if (Intrinsics.areEqual(data.getKsBanner(), "")) {
                AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.loadKs:id为空");
                AdSdkPlatformUtil adSdkPlatformUtil = this.adSdkPlatformUtil;
                if (adSdkPlatformUtil == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adSdkPlatformUtil");
                }
                adSdkPlatformUtil.failedPlatform(C0171.f403);
                return;
            }
            final KsScene build = new KsScene.Builder(Long.parseLong(data.getKsBanner())).width(AdSdkUnitUtil.INSTANCE.dp2px(this.activity, this.adWidthDp)).adNum(1).build();
            KsLoadManager ksManager = AdSdk.Companion.getKsManager();
            if (ksManager != null) {
                ksManager.loadConfigFeedAd(build, new KsLoadManager.FeedAdListener() { // from class: pro.dxys.ad.AdSdkBanner$loadKs$$inlined$let$lambda$1
                    @Override // com.kwad.sdk.api.KsLoadManager.FeedAdListener
                    public void onError(int i, String str) {
                        AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                        companion.e("pro.dxys.ad.AdSdkBanner.loadKs:ksFail msg:" + str + " code:" + i);
                        AdSdkBanner.this.getAdSdkPlatformUtil().failedPlatform(C0171.f403);
                    }

                    @Override // com.kwad.sdk.api.KsLoadManager.FeedAdListener
                    public void onFeedAdLoad(List<KsFeedAd> list) {
                        KsFeedAd ksFeedAd;
                        boolean z;
                        KsFeedAd ksFeedAd2;
                        ViewGroup viewGroup;
                        KsFeedAd ksFeedAd3;
                        if (list != null) {
                            try {
                                if (list.size() <= 0) {
                                    return;
                                }
                                AdSdkBanner.this.ksAd = list.get(0);
                                ksFeedAd = AdSdkBanner.this.ksAd;
                                if (ksFeedAd != null) {
                                    ksFeedAd.setAdInteractionListener(new KsFeedAd.AdInteractionListener() { // from class: pro.dxys.ad.AdSdkBanner$loadKs$$inlined$let$lambda$1.1
                                        @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
                                        public void onAdClicked() {
                                            AdSdkHttpUtil.Companion.upload(3, 2);
                                            OnAdSdkBannerListener onLis = AdSdkBanner.this.getOnLis();
                                            if (onLis != null) {
                                                onLis.onAdClick();
                                            }
                                        }

                                        @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
                                        public void onAdShow() {
                                            AdSdkHttpUtil.Companion.upload(3, 1);
                                            OnAdSdkBannerListener onLis = AdSdkBanner.this.getOnLis();
                                            if (onLis != null) {
                                                onLis.onAdShow();
                                            }
                                            AdSdkBanner.this.getAdSdkPlatformUtil().success(C0171.f403);
                                        }

                                        @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
                                        public void onDislikeClicked() {
                                            OnAdSdkBannerListener onLis = AdSdkBanner.this.getOnLis();
                                            if (onLis != null) {
                                                onLis.onAdClose();
                                            }
                                        }

                                        @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
                                        public void onDownloadTipsDialogDismiss() {
                                        }

                                        @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
                                        public void onDownloadTipsDialogShow() {
                                        }
                                    });
                                }
                                AdSdkBanner.this.isLoaded = true;
                                z = AdSdkBanner.this.isNeedShowWhenLoad;
                                View view = null;
                                if (z) {
                                    viewGroup = AdSdkBanner.this.adContainer;
                                    if (viewGroup != null) {
                                        viewGroup.removeAllViews();
                                        ksFeedAd3 = AdSdkBanner.this.ksAd;
                                        viewGroup.addView(ksFeedAd3 != null ? ksFeedAd3.getFeedView(AdSdkBanner.this.getActivity()) : null);
                                    } else {
                                        AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.loadKs:adContainer为空");
                                        AdSdkBanner.this.getAdSdkPlatformUtil().failedPlatform(C0171.f403);
                                    }
                                }
                                OnAdSdkBannerListener onLis = AdSdkBanner.this.getOnLis();
                                if (onLis == null) {
                                    return;
                                }
                                ksFeedAd2 = AdSdkBanner.this.ksAd;
                                if (ksFeedAd2 != null) {
                                    view = ksFeedAd2.getFeedView(AdSdkBanner.this.getActivity());
                                }
                                onLis.onLoaded(view);
                            } catch (Throwable th) {
                                OnAdSdkBannerListener onLis2 = AdSdkBanner.this.getOnLis();
                                if (onLis2 != null) {
                                    onLis2.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.loadKs:异常"));
                                }
                                th.printStackTrace();
                            }
                        }
                    }
                });
                return;
            }
            AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.loadKs:ks初始化未成功");
            AdSdkPlatformUtil adSdkPlatformUtil2 = this.adSdkPlatformUtil;
            if (adSdkPlatformUtil2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adSdkPlatformUtil");
            }
            adSdkPlatformUtil2.failedPlatform(C0171.f403);
        } catch (Throwable th) {
            OnAdSdkBannerListener onAdSdkBannerListener = this.onLis;
            if (onAdSdkBannerListener != null) {
                onAdSdkBannerListener.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.loadKs:异常"));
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

    public final int getAdWidthDp() {
        return this.adWidthDp;
    }

    public final OnAdSdkBannerListener getOnLis() {
        return this.onLis;
    }

    public final void load() {
        try {
            this.isCalledPreload = true;
            AdSdk.Companion.checkIsInitFinish(new AdSdkBanner$load$1(this));
        } catch (Throwable th) {
            OnAdSdkBannerListener onAdSdkBannerListener = this.onLis;
            if (onAdSdkBannerListener != null) {
                onAdSdkBannerListener.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.load:异常"));
            }
            th.printStackTrace();
        }
    }

    public final void setAdSdkPlatformUtil(AdSdkPlatformUtil adSdkPlatformUtil) {
        Intrinsics.checkNotNullParameter(adSdkPlatformUtil, "<set-?>");
        this.adSdkPlatformUtil = adSdkPlatformUtil;
    }

    public final void setRefreshTime(int i) {
        if (1 <= i && 29 >= i) {
            AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.setRefreshTime:banner轮播时间需要设置为0（关闭）或在30到120秒之间");
        }
        this.refreshTime = i;
    }

    public final void showIn(ViewGroup adContainer) {
        View expressAdView;
        Intrinsics.checkNotNullParameter(adContainer, "adContainer");
        try {
            if (this.isShowed) {
                OnAdSdkBannerListener onAdSdkBannerListener = this.onLis;
                if (onAdSdkBannerListener == null) {
                    return;
                }
                onAdSdkBannerListener.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.show:一个广告对象只能show一次"));
                return;
            }
            this.isShowed = true;
            this.adContainer = adContainer;
            if (!this.isCalledPreload) {
                this.isNeedShowWhenLoad = true;
                load();
            } else if (!this.isLoaded) {
                this.isNeedShowWhenLoad = true;
            } else {
                String str = this.showPlatform;
                int hashCode = str.hashCode();
                if (hashCode != 99) {
                    if (hashCode != 103) {
                        if (hashCode != 107 || !str.equals(C0171.f403)) {
                            return;
                        }
                        KsFeedAd ksFeedAd = this.ksAd;
                        if (ksFeedAd == null) {
                            AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.showIn:ksAd为null");
                            AdSdkPlatformUtil adSdkPlatformUtil = this.adSdkPlatformUtil;
                            if (adSdkPlatformUtil == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("adSdkPlatformUtil");
                            }
                            adSdkPlatformUtil.failedPlatform(C0171.f403);
                            return;
                        }
                        adContainer.removeAllViews();
                        expressAdView = ksFeedAd.getFeedView(this.activity);
                    } else if (!str.equals("g")) {
                        return;
                    } else {
                        if (this.gdtAdView == null) {
                            AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.showIn:gdtAdView为null");
                            AdSdkPlatformUtil adSdkPlatformUtil2 = this.adSdkPlatformUtil;
                            if (adSdkPlatformUtil2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("adSdkPlatformUtil");
                            }
                            adSdkPlatformUtil2.failedPlatform("g");
                            return;
                        }
                        adContainer.removeAllViews();
                        expressAdView = this.gdtAdView;
                    }
                } else if (!str.equals("c")) {
                    return;
                } else {
                    TTNativeExpressAd tTNativeExpressAd = this.csjAd;
                    if (tTNativeExpressAd == null) {
                        AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.showIn:csjAd为null");
                        AdSdkPlatformUtil adSdkPlatformUtil3 = this.adSdkPlatformUtil;
                        if (adSdkPlatformUtil3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adSdkPlatformUtil");
                        }
                        adSdkPlatformUtil3.failedPlatform("c");
                        return;
                    }
                    adContainer.removeAllViews();
                    expressAdView = tTNativeExpressAd.getExpressAdView();
                }
                adContainer.addView(expressAdView);
            }
        } catch (Throwable th) {
            OnAdSdkBannerListener onAdSdkBannerListener2 = this.onLis;
            if (onAdSdkBannerListener2 != null) {
                onAdSdkBannerListener2.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.showIn:异常"));
            }
            th.printStackTrace();
        }
    }
}
