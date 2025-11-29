package pro.dxys.ad;

import com.kuaishou.weapon.p0.C0171;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import pro.dxys.ad.AdSdk;
import pro.dxys.ad.bean.AdSdkConfigBean;
import pro.dxys.ad.listener.OnAdSdkBannerListener;
import pro.dxys.ad.util.AdSdkHttpUtil;
import pro.dxys.ad.util.AdSdkLogger;
import pro.dxys.ad.util.AdSdkPlatformUtil;
import pro.dxys.ad.util.AdSdkSPUtil;
import pro.dxys.ad.util.AdSdkScreenUtil;
import pro.dxys.ad.util.AdSdkUnitUtil;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"pro/dxys/ad/AdSdkBanner$load$1", "Lpro/dxys/ad/AdSdk$OnAdSdkInitListener;", "", "onSuccess", "()V", "onFailed", "adsdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkBanner$load$1 implements AdSdk.OnAdSdkInitListener {
    public final /* synthetic */ AdSdkBanner this$0;

    public AdSdkBanner$load$1(AdSdkBanner adSdkBanner) {
        this.this$0 = adSdkBanner;
    }

    @Override // pro.dxys.ad.AdSdk.OnAdSdkInitListener
    public void onFailed() {
        OnAdSdkBannerListener onLis = this.this$0.getOnLis();
        if (onLis != null) {
            onLis.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.load:初始化失败"));
        }
    }

    @Override // pro.dxys.ad.AdSdk.OnAdSdkInitListener
    public void onSuccess() {
        final AdSdkConfigBean.Data sConfig = AdSdk.Companion.getSConfig();
        if (sConfig != null) {
            this.this$0.setAdSdkPlatformUtil(new AdSdkPlatformUtil(AdSdkSPUtil.AdType_banner, sConfig.getBanner1(), sConfig.getBanner2(), sConfig.getBanner3(), sConfig.getBannerGdt(), sConfig.getBannerCsj(), 0, new AdSdkPlatformUtil.OnShowWhichPlatformLis() { // from class: pro.dxys.ad.AdSdkBanner$load$1$onSuccess$$inlined$let$lambda$1
                @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                public void onCsj() {
                    this.this$0.showPlatform = "c";
                    if (this.this$0.getAdWidthDp() != 0) {
                        AdSdkBanner adSdkBanner = this.this$0;
                        adSdkBanner.loadCsj(sConfig, adSdkBanner.getAdWidthDp());
                        return;
                    }
                    int px2dp = AdSdkUnitUtil.INSTANCE.px2dp(this.this$0.getActivity(), AdSdkScreenUtil.INSTANCE.getScreenWidth(this.this$0.getActivity()));
                    if (px2dp == 0) {
                        px2dp = 360;
                    }
                    this.this$0.loadCsj(sConfig, px2dp);
                }

                @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                public void onFailed(String s) {
                    Intrinsics.checkNotNullParameter(s, "s");
                    AdSdkHttpUtil.Companion.upload(3, 3);
                    OnAdSdkBannerListener onLis = this.this$0.getOnLis();
                    if (onLis != null) {
                        onLis.onError(s);
                    }
                }

                @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                public void onGdt() {
                    this.this$0.showPlatform = "g";
                    this.this$0.loadGdt(sConfig);
                }

                @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                public void onKs() {
                    this.this$0.showPlatform = C0171.f403;
                    this.this$0.loadKs(sConfig);
                }
            }));
            this.this$0.getAdSdkPlatformUtil().start();
            return;
        }
        OnAdSdkBannerListener onLis = this.this$0.getOnLis();
        if (onLis == null) {
            return;
        }
        onLis.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkBanner.load:AdSdk.sConfig为空"));
    }
}
