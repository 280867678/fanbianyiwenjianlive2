package pro.dxys.ad;

import android.view.View;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTSplashAd;
import com.kuaishou.weapon.p0.C0074;
import kotlin.Metadata;
import pro.dxys.ad.listener.OnAdSdkSplashListener;
import pro.dxys.ad.util.AdSdkHttpUtil;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"pro/dxys/ad/AdSdkS$loadCsjWithSize$1", "Lcom/bytedance/sdk/openadsdk/TTAdNative$SplashAdListener;", "Lcom/bytedance/sdk/openadsdk/TTSplashAd;", "csjSplashAd", "Lpro/dxys/ad/listener/OnAdSdkSplashListener;", "onLis", "", "setUp", "(Lcom/bytedance/sdk/openadsdk/TTSplashAd;Lpro/dxys/ad/listener/OnAdSdkSplashListener;)V", "", C0074.f36, "", "p1", "onError", "(ILjava/lang/String;)V", "onTimeout", "()V", "onSplashAdLoad", "(Lcom/bytedance/sdk/openadsdk/TTSplashAd;)V", "adsdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkS$loadCsjWithSize$1 implements TTAdNative.SplashAdListener {
    public final /* synthetic */ AdSdkS this$0;

    public AdSdkS$loadCsjWithSize$1(AdSdkS adSdkS) {
        this.this$0 = adSdkS;
    }

    private final void setUp(TTSplashAd tTSplashAd, final OnAdSdkSplashListener onAdSdkSplashListener) {
        if (tTSplashAd != null) {
            tTSplashAd.setSplashInteractionListener(new TTSplashAd.AdInteractionListener() { // from class: pro.dxys.ad.AdSdkS$loadCsjWithSize$1$setUp$1
                @Override // com.bytedance.sdk.openadsdk.TTSplashAd.AdInteractionListener
                public void onAdClicked(View view, int i) {
                    AdSdkHttpUtil.Companion.upload(1, 2);
                    onAdSdkSplashListener.onAdClick();
                }

                @Override // com.bytedance.sdk.openadsdk.TTSplashAd.AdInteractionListener
                public void onAdShow(View view, int i) {
                    AdSdkHttpUtil.Companion.upload(1, 1);
                    onAdSdkSplashListener.onAdShow();
                }

                @Override // com.bytedance.sdk.openadsdk.TTSplashAd.AdInteractionListener
                public void onAdSkip() {
                    AdSdkS$loadCsjWithSize$1.this.this$0.onComplete(true, "成功");
                }

                @Override // com.bytedance.sdk.openadsdk.TTSplashAd.AdInteractionListener
                public void onAdTimeOver() {
                    AdSdkS$loadCsjWithSize$1.this.this$0.onComplete(true, "成功");
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative.SplashAdListener, com.bytedance.sdk.openadsdk.common.CommonListener
    public void onError(int i, String str) {
        try {
            AdSdkS adSdkS = this.this$0;
            adSdkS.failPlatform("pro.dxys.ad.ADSdkS.loadCsj:csj开屏失败:code:" + i + ",msg:" + str, "c");
        } catch (Throwable th) {
            this.this$0.failPlatform("pro.dxys.ad.ADSdkS.loadCsj:csj异常", "c");
            th.printStackTrace();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative.SplashAdListener
    public void onSplashAdLoad(TTSplashAd tTSplashAd) {
        TTSplashAd tTSplashAd2;
        boolean z;
        try {
            this.this$0.isLoaded = true;
            this.this$0.csjSplashAd = tTSplashAd;
            tTSplashAd2 = this.this$0.csjSplashAd;
            setUp(tTSplashAd2, this.this$0.getOnLis());
            z = this.this$0.isNeedShowWhenLoad;
            if (z) {
                this.this$0.showCsj();
            }
            this.this$0.getOnLis().onAdLoaded();
        } catch (Throwable th) {
            this.this$0.failPlatform("pro.dxys.ad.ADSdkS.loadCsj:csj异常", "c");
            th.printStackTrace();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative.SplashAdListener
    public void onTimeout() {
        try {
            this.this$0.failPlatform("pro.dxys.ad.ADSdkS.loadCsj:csj开屏超时", "c");
        } catch (Throwable th) {
            this.this$0.failPlatform("pro.dxys.ad.ADSdkS.loadCsj:csj异常", "c");
            th.printStackTrace();
        }
    }
}
