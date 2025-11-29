package pro.dxys.ad;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import pro.dxys.ad.AdSdk;
import pro.dxys.ad.bean.AdSdkConfigBean;
import pro.dxys.ad.listener.OnAdSdkFullScreenListener;
import pro.dxys.ad.util.AdSdkHttpUtil;
import pro.dxys.ad.util.AdSdkLogger;
import pro.dxys.ad.util.AdSdkPlatformUtil;
import pro.dxys.ad.util.AdSdkSPUtil;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"pro/dxys/ad/AdSdkFullScreen$load$1", "Lpro/dxys/ad/AdSdk$OnAdSdkInitListener;", "", "onSuccess", "()V", "onFailed", "adsdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkFullScreen$load$1 implements AdSdk.OnAdSdkInitListener {
    public final /* synthetic */ AdSdkFullScreen this$0;

    public AdSdkFullScreen$load$1(AdSdkFullScreen adSdkFullScreen) {
        this.this$0 = adSdkFullScreen;
    }

    @Override // pro.dxys.ad.AdSdk.OnAdSdkInitListener
    public void onFailed() {
        OnAdSdkFullScreenListener onLis = this.this$0.getOnLis();
        if (onLis != null) {
            onLis.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFullScreen.load:AdSdk.sConfig为空:初始化未成功"));
        }
    }

    @Override // pro.dxys.ad.AdSdk.OnAdSdkInitListener
    public void onSuccess() {
        final AdSdkConfigBean.Data sConfig = AdSdk.Companion.getSConfig();
        if (sConfig != null) {
            this.this$0.adSdkPlatformUtil = new AdSdkPlatformUtil(AdSdkSPUtil.AdType_fullScreen, sConfig.getShipin1(), sConfig.getShipin2(), sConfig.getShipin3(), sConfig.getShipinGdt(), sConfig.getShipinCsj(), sConfig.getShipinKs(), new AdSdkPlatformUtil.OnShowWhichPlatformLis() { // from class: pro.dxys.ad.AdSdkFullScreen$load$1$onSuccess$$inlined$let$lambda$1
                @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                public void onCsj() {
                    this.this$0.loadCsj(AdSdkConfigBean.Data.this);
                }

                @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                public void onFailed(String s) {
                    Intrinsics.checkNotNullParameter(s, "s");
                    AdSdkHttpUtil.Companion.upload(9, 3);
                    OnAdSdkFullScreenListener onLis = this.this$0.getOnLis();
                    if (onLis != null) {
                        AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                        onLis.onError(companion.e("pro.dxys.ad.AdSdkFullScreen.load:" + s));
                    }
                }

                @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                public void onGdt() {
                    this.this$0.loadGdt(AdSdkConfigBean.Data.this);
                }

                @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                public void onKs() {
                    this.this$0.loadKs(AdSdkConfigBean.Data.this);
                }
            });
            AdSdkFullScreen.access$getAdSdkPlatformUtil$p(this.this$0).start();
            return;
        }
        AdSdkHttpUtil.Companion.upload(9, 3);
        OnAdSdkFullScreenListener onLis = this.this$0.getOnLis();
        if (onLis == null) {
            return;
        }
        onLis.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFullScreen.load:AdSdk.sConfig为空:初始化未成功"));
    }
}
