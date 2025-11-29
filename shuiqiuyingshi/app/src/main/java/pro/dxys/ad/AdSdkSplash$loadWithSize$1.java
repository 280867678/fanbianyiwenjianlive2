package pro.dxys.ad;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import pro.dxys.ad.AdSdk;
import pro.dxys.ad.bean.AdSdkConfigBean;
import pro.dxys.ad.listener.OnAdSdkSplashListener;
import pro.dxys.ad.util.AdSdkDialogUtil;
import pro.dxys.ad.util.AdSdkSPUtil;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"pro/dxys/ad/AdSdkSplash$loadWithSize$1", "Lpro/dxys/ad/AdSdk$OnAdSdkInitListener;", "", "onSuccess", "()V", "onFailed", "adsdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkSplash$loadWithSize$1 implements AdSdk.OnAdSdkInitListener {
    public final /* synthetic */ int $heightPx;
    public final /* synthetic */ int $widthPx;
    public final /* synthetic */ AdSdkSplash this$0;

    public AdSdkSplash$loadWithSize$1(AdSdkSplash adSdkSplash, int i, int i2) {
        this.this$0 = adSdkSplash;
        this.$widthPx = i;
        this.$heightPx = i2;
    }

    @Override // pro.dxys.ad.AdSdk.OnAdSdkInitListener
    public void onFailed() {
        this.this$0.onCompleteSplash(false, "pro.dxys.ad.AdSdkSplash.load init 初始化失败");
    }

    @Override // pro.dxys.ad.AdSdk.OnAdSdkInitListener
    public void onSuccess() {
        try {
            AdSdkConfigBean.Data sConfig = AdSdk.Companion.getSConfig();
            if (sConfig != null) {
                AdSdkSplash adSdkSplash = this.this$0;
                String str = "g";
                String str2 = sConfig.isKaipingYuanshengg() == 1 ? "c" : str;
                if (sConfig.isKaipingYuanshengg() != 1) {
                    str = "c";
                }
                adSdkSplash.setAdSdkDialogUtil(new AdSdkDialogUtil(AdSdkSPUtil.AdType_splashOrFeed, str2, str, "", sConfig.getKaipingKaiping(), sConfig.getKaipingYuansheng(), 0, new AdSdkDialogUtil.OnShowWhichPlatformLis() { // from class: pro.dxys.ad.AdSdkSplash$loadWithSize$1$onSuccess$$inlined$let$lambda$1
                    @Override // pro.dxys.ad.util.AdSdkDialogUtil.OnShowWhichPlatformLis
                    public void onCsj() {
                        boolean z;
                        AdSdkSF adSdkSF;
                        AdSdkSF adSdkSF2;
                        AdSdkSplash$loadWithSize$1.this.this$0.adSdkSF = new AdSdkSF(AdSdkSplash$loadWithSize$1.this.this$0.getContext(), AdSdkSplash$loadWithSize$1.this.this$0.getAdContainer(), new OnAdSdkSplashListener() { // from class: pro.dxys.ad.AdSdkSplash$loadWithSize$1$onSuccess$$inlined$let$lambda$1.2
                            @Override // pro.dxys.ad.listener.OnAdSdkSplashListener
                            public void onAdClick() {
                                AdSdkSplash$loadWithSize$1.this.this$0.getOnLis().onAdClick();
                            }

                            @Override // pro.dxys.ad.listener.OnAdSdkSplashListener
                            public void onAdLoaded() {
                                AdSdkSplash$loadWithSize$1.this.this$0.getOnLis().onAdLoaded();
                            }

                            @Override // pro.dxys.ad.listener.OnAdSdkSplashListener
                            public void onAdShow() {
                                AdSdkSplash$loadWithSize$1.this.this$0.getOnLis().onAdShow();
                                AdSdkSplash$loadWithSize$1.this.this$0.getAdSdkDialogUtil().success("c");
                            }

                            @Override // pro.dxys.ad.listener.OnAdSdkSplashListener
                            public /* bridge */ /* synthetic */ void onComplete(Boolean bool, String str3) {
                                onComplete(bool.booleanValue(), str3);
                            }

                            public void onComplete(boolean z2, String msg) {
                                Intrinsics.checkNotNullParameter(msg, "msg");
                                if (!z2) {
                                    AdSdkSplash$loadWithSize$1.this.this$0.getAdSdkDialogUtil().failedPlatform("c");
                                } else {
                                    AdSdkSplash$loadWithSize$1.this.this$0.onCompleteSplash(z2, msg);
                                }
                            }
                        });
                        z = AdSdkSplash$loadWithSize$1.this.this$0.isNeedShowWhenLoaded;
                        if (z) {
                            adSdkSF2 = AdSdkSplash$loadWithSize$1.this.this$0.adSdkSF;
                            if (adSdkSF2 == null) {
                                return;
                            }
                            adSdkSF2.show();
                            return;
                        }
                        adSdkSF = AdSdkSplash$loadWithSize$1.this.this$0.adSdkSF;
                        if (adSdkSF == null) {
                            return;
                        }
                        adSdkSF.load();
                    }

                    @Override // pro.dxys.ad.util.AdSdkDialogUtil.OnShowWhichPlatformLis
                    public void onFailed(String s) {
                        Intrinsics.checkNotNullParameter(s, "s");
                        AdSdkSplash$loadWithSize$1.this.this$0.onCompleteSplash(false, "pro.dxys.ad.AdSdkSplash.load:onFailed");
                    }

                    @Override // pro.dxys.ad.util.AdSdkDialogUtil.OnShowWhichPlatformLis
                    public void onGdt() {
                        boolean z;
                        AdSdkS adSdkS;
                        AdSdkS adSdkS2;
                        AdSdkS adSdkS3;
                        AdSdkSplash$loadWithSize$1.this.this$0.adSdkS = new AdSdkS(AdSdkSplash$loadWithSize$1.this.this$0.getContext(), AdSdkSplash$loadWithSize$1.this.this$0.getAdContainer(), new OnAdSdkSplashListener() { // from class: pro.dxys.ad.AdSdkSplash$loadWithSize$1$onSuccess$$inlined$let$lambda$1.1
                            @Override // pro.dxys.ad.listener.OnAdSdkSplashListener
                            public void onAdClick() {
                                AdSdkSplash$loadWithSize$1.this.this$0.getOnLis().onAdClick();
                            }

                            @Override // pro.dxys.ad.listener.OnAdSdkSplashListener
                            public void onAdLoaded() {
                                AdSdkSplash$loadWithSize$1.this.this$0.getOnLis().onAdLoaded();
                            }

                            @Override // pro.dxys.ad.listener.OnAdSdkSplashListener
                            public void onAdShow() {
                                AdSdkSplash$loadWithSize$1.this.this$0.getOnLis().onAdShow();
                                AdSdkSplash$loadWithSize$1.this.this$0.getAdSdkDialogUtil().success("g");
                            }

                            @Override // pro.dxys.ad.listener.OnAdSdkSplashListener
                            public /* bridge */ /* synthetic */ void onComplete(Boolean bool, String str3) {
                                onComplete(bool.booleanValue(), str3);
                            }

                            public void onComplete(boolean z2, String msg) {
                                Intrinsics.checkNotNullParameter(msg, "msg");
                                if (!z2) {
                                    AdSdkSplash$loadWithSize$1.this.this$0.getAdSdkDialogUtil().failedPlatform("g");
                                } else {
                                    AdSdkSplash$loadWithSize$1.this.this$0.onCompleteSplash(z2, msg);
                                }
                            }
                        });
                        z = AdSdkSplash$loadWithSize$1.this.this$0.isNeedShowWhenLoaded;
                        if (z) {
                            adSdkS3 = AdSdkSplash$loadWithSize$1.this.this$0.adSdkS;
                            if (adSdkS3 == null) {
                                return;
                            }
                            adSdkS3.show();
                            return;
                        }
                        AdSdkSplash$loadWithSize$1 adSdkSplash$loadWithSize$1 = AdSdkSplash$loadWithSize$1.this;
                        if (adSdkSplash$loadWithSize$1.$widthPx == 0 || adSdkSplash$loadWithSize$1.$heightPx == 0) {
                            adSdkS = adSdkSplash$loadWithSize$1.this$0.adSdkS;
                            if (adSdkS == null) {
                                return;
                            }
                            adSdkS.load();
                            return;
                        }
                        adSdkS2 = adSdkSplash$loadWithSize$1.this$0.adSdkS;
                        if (adSdkS2 == null) {
                            return;
                        }
                        AdSdkSplash$loadWithSize$1 adSdkSplash$loadWithSize$12 = AdSdkSplash$loadWithSize$1.this;
                        adSdkS2.loadWithSize(adSdkSplash$loadWithSize$12.$widthPx, adSdkSplash$loadWithSize$12.$heightPx);
                    }

                    @Override // pro.dxys.ad.util.AdSdkDialogUtil.OnShowWhichPlatformLis
                    public void onKs() {
                    }
                }));
                this.this$0.getAdSdkDialogUtil().start();
            } else {
                this.this$0.onCompleteSplash(false, "pro.dxys.ad.AdSdkSplash.load:开屏时初始化异常");
            }
        } catch (Exception e) {
            this.this$0.onCompleteSplash(false, "pro.dxys.ad.AdSdkSplash.load:异常");
            e.printStackTrace();
        }
    }
}
