package pro.dxys.ad;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.kuaishou.weapon.p0.C0171;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsRewardVideoAd;
import com.kwad.sdk.api.KsScene;
import com.qq.e.ads.rewardvideo.RewardVideoAD;
import com.qq.e.ads.rewardvideo.RewardVideoADListener;
import com.qq.e.ads.rewardvideo.ServerSideVerificationOptions;
import com.qq.e.comm.compliance.DownloadConfirmCallBack;
import com.qq.e.comm.compliance.DownloadConfirmListener;
import com.qq.e.comm.util.AdError;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pro.dxys.ad.bean.AdSdkConfigBean;
import pro.dxys.ad.confirm.AdSdkDownloadApkConfirmDialogWebView;
import pro.dxys.ad.listener.OnAdSdkRewardListener;
import pro.dxys.ad.util.AdSdkHttpUtil;
import pro.dxys.ad.util.AdSdkLogger;
import pro.dxys.ad.util.AdSdkPlatformUtil;
import pro.dxys.ad.util.AdSdkSPUtil;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 22\u00020\u0001:\u00012B\u0019\u0012\u0006\u0010,\u001a\u00020+\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b0\u00101J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u001d\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010'\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010\u0013R\u0016\u0010(\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u0014R\u0016\u0010)\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u0013R\u0016\u0010*\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u0013R\u0019\u0010,\u001a\u00020+8\u0006@\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00063"}, d2 = {"Lpro/dxys/ad/AdSdkReward;", "", "Lpro/dxys/ad/bean/AdSdkConfigBean$Data;", "sConfig", "", "loadGdt", "(Lpro/dxys/ad/bean/AdSdkConfigBean$Data;)V", "loadCsj", "loadKs", "", "userId", "data", "setServerCallBack", "(Ljava/lang/String;Ljava/lang/String;)V", "load", "()V", "show", "", "isShowed", "Z", "Ljava/lang/String;", "isNeedShowWhenLoad", "Lpro/dxys/ad/util/AdSdkPlatformUtil;", "platformUtil", "Lpro/dxys/ad/util/AdSdkPlatformUtil;", "Lcom/bytedance/sdk/openadsdk/TTRewardVideoAd;", "csjAd", "Lcom/bytedance/sdk/openadsdk/TTRewardVideoAd;", "Lpro/dxys/ad/listener/OnAdSdkRewardListener;", "onLis", "Lpro/dxys/ad/listener/OnAdSdkRewardListener;", "getOnLis", "()Lpro/dxys/ad/listener/OnAdSdkRewardListener;", "Lcom/kwad/sdk/api/KsRewardVideoAd;", "ksAd", "Lcom/kwad/sdk/api/KsRewardVideoAd;", "Lcom/qq/e/ads/rewardvideo/RewardVideoAD;", "gdtAd", "Lcom/qq/e/ads/rewardvideo/RewardVideoAD;", "isCalledPreload", "showPlatform", "isLoaded", "isRewarded", "Landroid/app/Activity;", TTDownloadField.TT_ACTIVITY, "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "<init>", "(Landroid/app/Activity;Lpro/dxys/ad/listener/OnAdSdkRewardListener;)V", "Companion", "adsdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkReward {
    public static final Companion Companion = new Companion(null);
    public static TTAdNative.RewardVideoAdListener csjListener;
    public static RewardVideoADListener gdtListener;
    public static KsLoadManager.RewardVideoAdListener ksListener;
    private final Activity activity;
    private TTRewardVideoAd csjAd;
    private RewardVideoAD gdtAd;
    private boolean isCalledPreload;
    private boolean isLoaded;
    private boolean isNeedShowWhenLoad;
    private boolean isRewarded;
    private boolean isShowed;
    private KsRewardVideoAd ksAd;
    private final OnAdSdkRewardListener onLis;
    private AdSdkPlatformUtil platformUtil;
    private String userId = "";
    private String data = "";
    private String showPlatform = "";

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lpro/dxys/ad/AdSdkReward$Companion;", "", "Lcom/kwad/sdk/api/KsLoadManager$RewardVideoAdListener;", "ksListener", "Lcom/kwad/sdk/api/KsLoadManager$RewardVideoAdListener;", "getKsListener", "()Lcom/kwad/sdk/api/KsLoadManager$RewardVideoAdListener;", "setKsListener", "(Lcom/kwad/sdk/api/KsLoadManager$RewardVideoAdListener;)V", "Lcom/bytedance/sdk/openadsdk/TTAdNative$RewardVideoAdListener;", "csjListener", "Lcom/bytedance/sdk/openadsdk/TTAdNative$RewardVideoAdListener;", "getCsjListener", "()Lcom/bytedance/sdk/openadsdk/TTAdNative$RewardVideoAdListener;", "setCsjListener", "(Lcom/bytedance/sdk/openadsdk/TTAdNative$RewardVideoAdListener;)V", "Lcom/qq/e/ads/rewardvideo/RewardVideoADListener;", "gdtListener", "Lcom/qq/e/ads/rewardvideo/RewardVideoADListener;", "getGdtListener", "()Lcom/qq/e/ads/rewardvideo/RewardVideoADListener;", "setGdtListener", "(Lcom/qq/e/ads/rewardvideo/RewardVideoADListener;)V", "<init>", "()V", "adsdk_release"}, k = 1, mv = {1, 4, 2})
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TTAdNative.RewardVideoAdListener getCsjListener() {
            TTAdNative.RewardVideoAdListener rewardVideoAdListener = AdSdkReward.csjListener;
            if (rewardVideoAdListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("csjListener");
            }
            return rewardVideoAdListener;
        }

        public final RewardVideoADListener getGdtListener() {
            RewardVideoADListener rewardVideoADListener = AdSdkReward.gdtListener;
            if (rewardVideoADListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gdtListener");
            }
            return rewardVideoADListener;
        }

        public final KsLoadManager.RewardVideoAdListener getKsListener() {
            KsLoadManager.RewardVideoAdListener rewardVideoAdListener = AdSdkReward.ksListener;
            if (rewardVideoAdListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ksListener");
            }
            return rewardVideoAdListener;
        }

        public final void setCsjListener(TTAdNative.RewardVideoAdListener rewardVideoAdListener) {
            Intrinsics.checkNotNullParameter(rewardVideoAdListener, "<set-?>");
            AdSdkReward.csjListener = rewardVideoAdListener;
        }

        public final void setGdtListener(RewardVideoADListener rewardVideoADListener) {
            Intrinsics.checkNotNullParameter(rewardVideoADListener, "<set-?>");
            AdSdkReward.gdtListener = rewardVideoADListener;
        }

        public final void setKsListener(KsLoadManager.RewardVideoAdListener rewardVideoAdListener) {
            Intrinsics.checkNotNullParameter(rewardVideoAdListener, "<set-?>");
            AdSdkReward.ksListener = rewardVideoAdListener;
        }
    }

    public AdSdkReward(Activity activity, OnAdSdkRewardListener onAdSdkRewardListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.onLis = onAdSdkRewardListener;
    }

    public static final /* synthetic */ AdSdkPlatformUtil access$getPlatformUtil$p(AdSdkReward adSdkReward) {
        AdSdkPlatformUtil adSdkPlatformUtil = adSdkReward.platformUtil;
        if (adSdkPlatformUtil == null) {
            Intrinsics.throwUninitializedPropertyAccessException("platformUtil");
        }
        return adSdkPlatformUtil;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadCsj(final AdSdkConfigBean.Data data) {
        try {
            TTAdManager adManager = TTAdSdk.getAdManager();
            if (adManager == null) {
                return;
            }
            AdSlot build = new AdSlot.Builder().setCodeId(data.getCsjJili()).setImageAcceptedSize(1080, 1920).setExpressViewAcceptedSize(1080.0f, 1920.0f).setUserID(this.userId).setMediaExtra(this.data).build();
            TTAdNative createAdNative = adManager.createAdNative(this.activity);
            TTAdNative.RewardVideoAdListener rewardVideoAdListener = new TTAdNative.RewardVideoAdListener() { // from class: pro.dxys.ad.AdSdkReward$loadCsj$$inlined$let$lambda$1
                @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener, com.bytedance.sdk.openadsdk.common.CommonListener
                public void onError(int i, String str) {
                    AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                    companion.e("pro.dxys.ad.AdSdkReward.loadCsj:csjRewardFail code:" + i + " msg:" + str);
                    AdSdkReward.access$getPlatformUtil$p(AdSdkReward.this).failedPlatform("c");
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
                public void onRewardVideoAdLoad(TTRewardVideoAd tTRewardVideoAd) {
                    TTRewardVideoAd tTRewardVideoAd2;
                    boolean z;
                    try {
                        AdSdkReward.this.isLoaded = true;
                        AdSdkReward.this.csjAd = tTRewardVideoAd;
                        tTRewardVideoAd2 = AdSdkReward.this.csjAd;
                        if (tTRewardVideoAd2 != null) {
                            tTRewardVideoAd2.setRewardAdInteractionListener(new TTRewardVideoAd.RewardAdInteractionListener() { // from class: pro.dxys.ad.AdSdkReward$loadCsj$$inlined$let$lambda$1.1
                                @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                                public void onAdClose() {
                                    boolean z2;
                                    OnAdSdkRewardListener onLis = AdSdkReward.this.getOnLis();
                                    if (onLis == null) {
                                        AdSdkLogger.Companion.e("reward监听器为空");
                                        return;
                                    }
                                    z2 = AdSdkReward.this.isRewarded;
                                    onLis.onAdClose(z2);
                                }

                                @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                                public void onAdShow() {
                                    AdSdkHttpUtil.Companion.upload(8, 1);
                                    OnAdSdkRewardListener onLis = AdSdkReward.this.getOnLis();
                                    if (onLis != null) {
                                        onLis.onAdShow();
                                    } else {
                                        AdSdkLogger.Companion.e("reward监听器为空");
                                    }
                                    AdSdkReward.access$getPlatformUtil$p(AdSdkReward.this).success("c");
                                }

                                @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                                public void onAdVideoBarClick() {
                                    AdSdkHttpUtil.Companion.upload(8, 2);
                                    OnAdSdkRewardListener onLis = AdSdkReward.this.getOnLis();
                                    if (onLis != null) {
                                        onLis.onAdClick();
                                    } else {
                                        AdSdkLogger.Companion.e("reward监听器为空");
                                    }
                                }

                                @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                                public void onRewardArrived(boolean z2, int i, Bundle bundle) {
                                }

                                @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                                public void onRewardVerify(boolean z2, int i, String str, int i2, String str2) {
                                    AdSdkReward.this.isRewarded = true;
                                    OnAdSdkRewardListener onLis = AdSdkReward.this.getOnLis();
                                    if (onLis != null) {
                                        onLis.onReward();
                                    } else {
                                        AdSdkLogger.Companion.e("reward监听器为空");
                                    }
                                }

                                @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                                public void onSkippedVideo() {
                                }

                                @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                                public void onVideoComplete() {
                                    OnAdSdkRewardListener onLis = AdSdkReward.this.getOnLis();
                                    if (onLis != null) {
                                        onLis.onVideoComplete();
                                    } else {
                                        AdSdkLogger.Companion.e("reward监听器为空");
                                    }
                                }

                                @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                                public void onVideoError() {
                                    AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkReward.loadCsj:");
                                    AdSdkReward.access$getPlatformUtil$p(AdSdkReward.this).failedPlatform("c");
                                }
                            });
                            z = AdSdkReward.this.isNeedShowWhenLoad;
                            if (z) {
                                tTRewardVideoAd2.showRewardVideoAd(AdSdkReward.this.getActivity());
                            }
                        } else {
                            AdSdkHttpUtil.Companion.upload(8, 3);
                            OnAdSdkRewardListener onLis = AdSdkReward.this.getOnLis();
                            if (onLis != null) {
                                onLis.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkReward.loadCsj:csjAd为null"));
                            } else {
                                AdSdkLogger.Companion.e("reward监听器为空");
                            }
                        }
                        OnAdSdkRewardListener onLis2 = AdSdkReward.this.getOnLis();
                        if (onLis2 != null) {
                            onLis2.onAdLoad();
                        } else {
                            AdSdkLogger.Companion.e("reward监听器为空");
                        }
                    } catch (Throwable th) {
                        OnAdSdkRewardListener onLis3 = AdSdkReward.this.getOnLis();
                        if (onLis3 != null) {
                            onLis3.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkReward.loadCsj:异常"));
                        } else {
                            AdSdkLogger.Companion.e("reward监听器为空");
                        }
                        th.printStackTrace();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
                public void onRewardVideoCached() {
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
                public void onRewardVideoCached(TTRewardVideoAd tTRewardVideoAd) {
                    OnAdSdkRewardListener onLis = AdSdkReward.this.getOnLis();
                    if (onLis != null) {
                        onLis.onVideoCached();
                    } else {
                        AdSdkLogger.Companion.e("reward监听器为空");
                    }
                }
            };
            csjListener = rewardVideoAdListener;
            createAdNative.loadRewardVideoAd(build, rewardVideoAdListener);
        } catch (Throwable th) {
            OnAdSdkRewardListener onAdSdkRewardListener = this.onLis;
            if (onAdSdkRewardListener != null) {
                onAdSdkRewardListener.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkReward.loadCsj:异常"));
            } else {
                AdSdkLogger.Companion.e("reward监听器为空");
            }
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadGdt(AdSdkConfigBean.Data data) {
        try {
            gdtListener = new RewardVideoADListener() { // from class: pro.dxys.ad.AdSdkReward$loadGdt$1
                @Override // com.qq.e.ads.rewardvideo.RewardVideoADListener
                public void onADClick() {
                    AdSdkHttpUtil.Companion.upload(8, 2);
                    OnAdSdkRewardListener onLis = AdSdkReward.this.getOnLis();
                    if (onLis != null) {
                        onLis.onAdClick();
                    } else {
                        AdSdkLogger.Companion.e("reward监听器为空");
                    }
                }

                @Override // com.qq.e.ads.rewardvideo.RewardVideoADListener
                public void onADClose() {
                    boolean z;
                    OnAdSdkRewardListener onLis = AdSdkReward.this.getOnLis();
                    if (onLis == null) {
                        AdSdkLogger.Companion.e("reward监听器为空");
                        return;
                    }
                    z = AdSdkReward.this.isRewarded;
                    onLis.onAdClose(z);
                }

                @Override // com.qq.e.ads.rewardvideo.RewardVideoADListener
                public void onADExpose() {
                }

                /* JADX WARN: Code restructure failed: missing block: B:5:0x000a, code lost:
                    r1 = r4.this$0.gdtAd;
                 */
                @Override // com.qq.e.ads.rewardvideo.RewardVideoADListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onADLoad() {
                    boolean z;
                    RewardVideoAD rewardVideoAD;
                    RewardVideoAD rewardVideoAD2;
                    try {
                        if (AdSdk.Companion.isOpenDownloadConfirm() && rewardVideoAD2 != null) {
                            rewardVideoAD2.setDownloadConfirmListener(new DownloadConfirmListener() { // from class: pro.dxys.ad.AdSdkReward$loadGdt$1$onADLoad$1
                                @Override // com.qq.e.comm.compliance.DownloadConfirmListener
                                public void onDownloadConfirm(Activity activity, int i, String str, DownloadConfirmCallBack downloadConfirmCallBack) {
                                    new AdSdkDownloadApkConfirmDialogWebView(activity, i, str, downloadConfirmCallBack).show();
                                }
                            });
                        }
                        AdSdkReward.this.isLoaded = true;
                        z = AdSdkReward.this.isNeedShowWhenLoad;
                        if (z) {
                            rewardVideoAD = AdSdkReward.this.gdtAd;
                            if (rewardVideoAD != null) {
                                rewardVideoAD.showAD(AdSdkReward.this.getActivity());
                            } else {
                                AdSdkHttpUtil.Companion.upload(8, 3);
                                OnAdSdkRewardListener onLis = AdSdkReward.this.getOnLis();
                                if (onLis != null) {
                                    onLis.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkReward.loadGdt:gdtAd为null"));
                                } else {
                                    AdSdkLogger.Companion.e("reward监听器为空");
                                }
                            }
                        }
                        OnAdSdkRewardListener onLis2 = AdSdkReward.this.getOnLis();
                        if (onLis2 != null) {
                            onLis2.onAdLoad();
                        } else {
                            AdSdkLogger.Companion.e("reward监听器为空");
                        }
                    } catch (Throwable th) {
                        OnAdSdkRewardListener onLis3 = AdSdkReward.this.getOnLis();
                        if (onLis3 != null) {
                            onLis3.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkReward.loadGdt:异常"));
                        } else {
                            AdSdkLogger.Companion.e("reward监听器为空");
                        }
                        th.printStackTrace();
                    }
                }

                @Override // com.qq.e.ads.rewardvideo.RewardVideoADListener
                public void onADShow() {
                    AdSdkHttpUtil.Companion.upload(8, 1);
                    OnAdSdkRewardListener onLis = AdSdkReward.this.getOnLis();
                    if (onLis != null) {
                        onLis.onAdShow();
                    } else {
                        AdSdkLogger.Companion.e("reward监听器为空");
                    }
                    AdSdkReward.access$getPlatformUtil$p(AdSdkReward.this).success("g");
                }

                @Override // com.qq.e.ads.rewardvideo.RewardVideoADListener
                public void onError(AdError adError) {
                    AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                    StringBuilder sb = new StringBuilder();
                    sb.append("pro.dxys.ad.AdSdkReward.loadGdt:gdtRewardFail code:");
                    String str = null;
                    sb.append(adError != null ? Integer.valueOf(adError.getErrorCode()) : null);
                    sb.append(" msg:");
                    if (adError != null) {
                        str = adError.getErrorMsg();
                    }
                    sb.append(str);
                    companion.e(sb.toString());
                    AdSdkReward.access$getPlatformUtil$p(AdSdkReward.this).failedPlatform("g");
                }

                @Override // com.qq.e.ads.rewardvideo.RewardVideoADListener
                public void onReward(Map<String, Object> map) {
                    AdSdkReward.this.isRewarded = true;
                    OnAdSdkRewardListener onLis = AdSdkReward.this.getOnLis();
                    if (onLis != null) {
                        onLis.onReward();
                    } else {
                        AdSdkLogger.Companion.e("reward监听器为空");
                    }
                }

                @Override // com.qq.e.ads.rewardvideo.RewardVideoADListener
                public void onVideoCached() {
                    OnAdSdkRewardListener onLis = AdSdkReward.this.getOnLis();
                    if (onLis != null) {
                        onLis.onVideoCached();
                    } else {
                        AdSdkLogger.Companion.e("reward监听器为空");
                    }
                }

                @Override // com.qq.e.ads.rewardvideo.RewardVideoADListener
                public void onVideoComplete() {
                    OnAdSdkRewardListener onLis = AdSdkReward.this.getOnLis();
                    if (onLis != null) {
                        onLis.onVideoComplete();
                    } else {
                        AdSdkLogger.Companion.e("reward监听器为空");
                    }
                }
            };
            Activity activity = this.activity;
            String gdtJili = data.getGdtJili();
            RewardVideoADListener rewardVideoADListener = gdtListener;
            if (rewardVideoADListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gdtListener");
            }
            RewardVideoAD rewardVideoAD = new RewardVideoAD(activity, gdtJili, rewardVideoADListener);
            this.gdtAd = rewardVideoAD;
            ServerSideVerificationOptions.Builder builder = new ServerSideVerificationOptions.Builder();
            builder.setUserId(this.userId);
            builder.setCustomData(this.data);
            rewardVideoAD.setServerSideVerificationOptions(builder.build());
            rewardVideoAD.loadAD();
        } catch (Throwable th) {
            OnAdSdkRewardListener onAdSdkRewardListener = this.onLis;
            if (onAdSdkRewardListener != null) {
                onAdSdkRewardListener.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkReward.loadGdt:异常"));
            } else {
                AdSdkLogger.Companion.e("reward监听器为空");
            }
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadKs(AdSdkConfigBean.Data data) {
        try {
            if (Intrinsics.areEqual(data.getKsJili(), "")) {
                AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkReward.loadKs:id为空");
                AdSdkPlatformUtil adSdkPlatformUtil = this.platformUtil;
                if (adSdkPlatformUtil == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("platformUtil");
                }
                adSdkPlatformUtil.failedPlatform(C0171.f403);
            }
            final KsScene.Builder screenOrientation = new KsScene.Builder(Long.parseLong(data.getKsJili())).screenOrientation(0);
            HashMap hashMap = new HashMap();
            hashMap.put("thirdUserId", this.userId);
            hashMap.put("extraData", this.data);
            screenOrientation.rewardCallbackExtraData(hashMap);
            KsLoadManager ksManager = AdSdk.Companion.getKsManager();
            if (ksManager == null) {
                AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkReward.loadKs:ks未初始化");
                AdSdkPlatformUtil adSdkPlatformUtil2 = this.platformUtil;
                if (adSdkPlatformUtil2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("platformUtil");
                }
                adSdkPlatformUtil2.failedPlatform(C0171.f403);
                return;
            }
            ksListener = new KsLoadManager.RewardVideoAdListener() { // from class: pro.dxys.ad.AdSdkReward$loadKs$$inlined$let$lambda$1
                @Override // com.kwad.sdk.api.KsLoadManager.RewardVideoAdListener
                public void onError(int i, String str) {
                    AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                    companion.e("pro.dxys.ad.AdSdkReward.loadKs:ksFail code:" + i + " msg:" + str);
                    AdSdkReward.access$getPlatformUtil$p(AdSdkReward.this).failedPlatform(C0171.f403);
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0075 A[Catch: all -> 0x007f, TryCatch #0 {all -> 0x007f, blocks: (B:3:0x0002, B:5:0x0010, B:7:0x001b, B:9:0x0021, B:11:0x0035, B:13:0x0045, B:14:0x006d, B:16:0x0075, B:19:0x0079, B:21:0x0050, B:22:0x0059, B:23:0x0068, B:24:0x005e, B:25:0x0014), top: B:2:0x0002 }] */
                /* JADX WARN: Removed duplicated region for block: B:19:0x0079 A[Catch: all -> 0x007f, TRY_LEAVE, TryCatch #0 {all -> 0x007f, blocks: (B:3:0x0002, B:5:0x0010, B:7:0x001b, B:9:0x0021, B:11:0x0035, B:13:0x0045, B:14:0x006d, B:16:0x0075, B:19:0x0079, B:21:0x0050, B:22:0x0059, B:23:0x0068, B:24:0x005e, B:25:0x0014), top: B:2:0x0002 }] */
                @Override // com.kwad.sdk.api.KsLoadManager.RewardVideoAdListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onRewardVideoAdLoad(List<KsRewardVideoAd> list) {
                    AdSdkReward adSdkReward;
                    OnAdSdkRewardListener onLis;
                    KsRewardVideoAd ksRewardVideoAd;
                    boolean z;
                    try {
                        AdSdkReward.this.isLoaded = true;
                        OnAdSdkRewardListener onLis2 = AdSdkReward.this.getOnLis();
                        if (onLis2 != null) {
                            onLis2.onVideoCached();
                        } else {
                            AdSdkLogger.Companion.e("reward监听器为空");
                        }
                        if (list == null || list.size() <= 0) {
                            AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkReward.loadKs:ksAdCount is 0");
                            adSdkReward = AdSdkReward.this;
                        } else {
                            AdSdkReward.this.ksAd = list.get(0);
                            ksRewardVideoAd = AdSdkReward.this.ksAd;
                            if (ksRewardVideoAd != null) {
                                ksRewardVideoAd.setRewardAdInteractionListener(new KsRewardVideoAd.RewardAdInteractionListener() { // from class: pro.dxys.ad.AdSdkReward$loadKs$$inlined$let$lambda$1.1
                                    @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
                                    public void onAdClicked() {
                                        AdSdkHttpUtil.Companion.upload(8, 2);
                                        OnAdSdkRewardListener onLis3 = AdSdkReward.this.getOnLis();
                                        if (onLis3 != null) {
                                            onLis3.onAdClick();
                                        } else {
                                            AdSdkLogger.Companion.e("reward监听器为空");
                                        }
                                    }

                                    @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
                                    public void onPageDismiss() {
                                        boolean z2;
                                        OnAdSdkRewardListener onLis3 = AdSdkReward.this.getOnLis();
                                        if (onLis3 == null) {
                                            AdSdkLogger.Companion.e("reward监听器为空");
                                            return;
                                        }
                                        z2 = AdSdkReward.this.isRewarded;
                                        onLis3.onAdClose(z2);
                                    }

                                    @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
                                    public void onRewardStepVerify(int i, int i2) {
                                    }

                                    @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
                                    public void onRewardVerify() {
                                        AdSdkReward.this.isRewarded = true;
                                        OnAdSdkRewardListener onLis3 = AdSdkReward.this.getOnLis();
                                        if (onLis3 != null) {
                                            onLis3.onReward();
                                        } else {
                                            AdSdkLogger.Companion.e("reward监听器为空");
                                        }
                                    }

                                    @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
                                    public void onVideoPlayEnd() {
                                        OnAdSdkRewardListener onLis3 = AdSdkReward.this.getOnLis();
                                        if (onLis3 != null) {
                                            onLis3.onVideoComplete();
                                        } else {
                                            AdSdkLogger.Companion.e("reward监听器为空");
                                        }
                                    }

                                    @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
                                    public void onVideoPlayError(int i, int i2) {
                                        AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                                        companion.e("pro.dxys.ad.AdSdkReward.loadKs:ksFail code:" + i + " msg:" + i2);
                                        AdSdkReward.access$getPlatformUtil$p(AdSdkReward.this).failedPlatform(C0171.f403);
                                    }

                                    @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
                                    public void onVideoPlayStart() {
                                        AdSdkHttpUtil.Companion.upload(8, 1);
                                        OnAdSdkRewardListener onLis3 = AdSdkReward.this.getOnLis();
                                        if (onLis3 != null) {
                                            onLis3.onAdShow();
                                        } else {
                                            AdSdkLogger.Companion.e("reward监听器为空");
                                        }
                                        AdSdkReward.access$getPlatformUtil$p(AdSdkReward.this).success(C0171.f403);
                                    }

                                    @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
                                    public void onVideoSkipToEnd(long j) {
                                    }
                                });
                                z = AdSdkReward.this.isNeedShowWhenLoad;
                                if (z) {
                                    ksRewardVideoAd.showRewardVideoAd(AdSdkReward.this.getActivity(), null);
                                }
                                onLis = AdSdkReward.this.getOnLis();
                                if (onLis == null) {
                                    onLis.onAdLoad();
                                    return;
                                } else {
                                    AdSdkLogger.Companion.e("reward监听器为空");
                                    return;
                                }
                            }
                            AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkReward.loadKs:ksAd为null");
                            adSdkReward = AdSdkReward.this;
                        }
                        AdSdkReward.access$getPlatformUtil$p(adSdkReward).failedPlatform(C0171.f403);
                        onLis = AdSdkReward.this.getOnLis();
                        if (onLis == null) {
                        }
                    } catch (Throwable th) {
                        OnAdSdkRewardListener onLis3 = AdSdkReward.this.getOnLis();
                        if (onLis3 != null) {
                            onLis3.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkReward.loadKs:异常"));
                        } else {
                            AdSdkLogger.Companion.e("reward监听器为空");
                        }
                        th.printStackTrace();
                    }
                }

                @Override // com.kwad.sdk.api.KsLoadManager.RewardVideoAdListener
                public void onRewardVideoResult(List<KsRewardVideoAd> list) {
                }
            };
            KsScene build = screenOrientation.build();
            KsLoadManager.RewardVideoAdListener rewardVideoAdListener = ksListener;
            if (rewardVideoAdListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ksListener");
            }
            ksManager.loadRewardVideoAd(build, rewardVideoAdListener);
        } catch (Throwable th) {
            OnAdSdkRewardListener onAdSdkRewardListener = this.onLis;
            if (onAdSdkRewardListener != null) {
                onAdSdkRewardListener.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkReward.loadKs:异常"));
            } else {
                AdSdkLogger.Companion.e("reward监听器为空");
            }
            th.printStackTrace();
        }
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final OnAdSdkRewardListener getOnLis() {
        return this.onLis;
    }

    public final void load() {
        try {
            this.isCalledPreload = true;
            final AdSdkConfigBean.Data sConfig = AdSdk.Companion.getSConfig();
            if (sConfig == null) {
                return;
            }
            AdSdkPlatformUtil adSdkPlatformUtil = new AdSdkPlatformUtil(AdSdkSPUtil.AdType_reward, sConfig.getJili1(), sConfig.getJili2(), sConfig.getJili3(), sConfig.getJiliGdt(), sConfig.getJiliCsj(), sConfig.getJiliKs(), new AdSdkPlatformUtil.OnShowWhichPlatformLis() { // from class: pro.dxys.ad.AdSdkReward$load$$inlined$let$lambda$1
                @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                public void onCsj() {
                    this.showPlatform = "c";
                    this.loadCsj(AdSdkConfigBean.Data.this);
                }

                @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                public void onFailed(String s) {
                    Intrinsics.checkNotNullParameter(s, "s");
                    AdSdkHttpUtil.Companion.upload(9, 3);
                    OnAdSdkRewardListener onLis = this.getOnLis();
                    if (onLis == null) {
                        AdSdkLogger.Companion.e("reward监听器为空");
                        return;
                    }
                    AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                    onLis.onError(companion.e("pro.dxys.ad.AdSdkDialog3.load:" + s));
                }

                @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                public void onGdt() {
                    this.showPlatform = "g";
                    this.loadGdt(AdSdkConfigBean.Data.this);
                }

                @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                public void onKs() {
                    this.showPlatform = C0171.f403;
                    this.loadKs(AdSdkConfigBean.Data.this);
                }
            });
            this.platformUtil = adSdkPlatformUtil;
            adSdkPlatformUtil.start();
        } catch (Throwable th) {
            OnAdSdkRewardListener onAdSdkRewardListener = this.onLis;
            if (onAdSdkRewardListener != null) {
                onAdSdkRewardListener.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkReward.load:异常"));
            } else {
                AdSdkLogger.Companion.e("reward监听器为空");
            }
            th.printStackTrace();
        }
    }

    public final void setServerCallBack(String userId, String data) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(data, "data");
        this.userId = userId;
        this.data = data;
    }

    public final void show() {
        OnAdSdkRewardListener onAdSdkRewardListener;
        AdSdkLogger.Companion companion;
        String str;
        try {
            if (this.isShowed) {
                OnAdSdkRewardListener onAdSdkRewardListener2 = this.onLis;
                if (onAdSdkRewardListener2 != null) {
                    onAdSdkRewardListener2.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkReward.show:一个广告对象只能show一次"));
                    return;
                } else {
                    AdSdkLogger.Companion.e("reward监听器为空");
                    return;
                }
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
                if (hashCode == 99) {
                    if (!str2.equals("c")) {
                        return;
                    }
                    TTRewardVideoAd tTRewardVideoAd = this.csjAd;
                    if (tTRewardVideoAd != null) {
                        tTRewardVideoAd.showRewardVideoAd(this.activity);
                        return;
                    }
                    AdSdkHttpUtil.Companion.upload(8, 3);
                    onAdSdkRewardListener = this.onLis;
                    if (onAdSdkRewardListener != null) {
                        companion = AdSdkLogger.Companion;
                        str = "pro.dxys.ad.AdSdkReward.show:csjAd为null";
                        onAdSdkRewardListener.onError(companion.e(str));
                        return;
                    }
                    AdSdkLogger.Companion.e("reward监听器为空");
                } else if (hashCode == 103) {
                    if (!str2.equals("g")) {
                        return;
                    }
                    RewardVideoAD rewardVideoAD = this.gdtAd;
                    if (rewardVideoAD != null) {
                        rewardVideoAD.showAD(this.activity);
                        return;
                    }
                    AdSdkHttpUtil.Companion.upload(8, 3);
                    onAdSdkRewardListener = this.onLis;
                    if (onAdSdkRewardListener != null) {
                        companion = AdSdkLogger.Companion;
                        str = "pro.dxys.ad.AdSdkReward.show:gdtAd为null";
                        onAdSdkRewardListener.onError(companion.e(str));
                        return;
                    }
                    AdSdkLogger.Companion.e("reward监听器为空");
                } else if (hashCode != 107 || !str2.equals(C0171.f403)) {
                } else {
                    KsRewardVideoAd ksRewardVideoAd = this.ksAd;
                    if (ksRewardVideoAd != null) {
                        ksRewardVideoAd.showRewardVideoAd(this.activity, null);
                        return;
                    }
                    AdSdkHttpUtil.Companion.upload(8, 3);
                    onAdSdkRewardListener = this.onLis;
                    if (onAdSdkRewardListener != null) {
                        companion = AdSdkLogger.Companion;
                        str = "pro.dxys.ad.AdSdkReward.show:ksad为null";
                        onAdSdkRewardListener.onError(companion.e(str));
                        return;
                    }
                    AdSdkLogger.Companion.e("reward监听器为空");
                }
            }
        } catch (Throwable th) {
            OnAdSdkRewardListener onAdSdkRewardListener3 = this.onLis;
            if (onAdSdkRewardListener3 != null) {
                onAdSdkRewardListener3.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkReward.show:异常"));
            } else {
                AdSdkLogger.Companion.e("reward监听器为空");
            }
            th.printStackTrace();
        }
    }
}
