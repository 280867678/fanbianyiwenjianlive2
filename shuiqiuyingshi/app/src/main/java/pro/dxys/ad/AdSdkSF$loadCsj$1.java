package pro.dxys.ad;

import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.kuaishou.weapon.p0.C0074;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import pro.dxys.ad.bean.AdSdkConfigBean;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"pro/dxys/ad/AdSdkSF$loadCsj$1", "Lcom/bytedance/sdk/openadsdk/TTAdNative$NativeExpressAdListener;", "", C0074.f36, "", "p1", "", "onError", "(ILjava/lang/String;)V", "", "Lcom/bytedance/sdk/openadsdk/TTNativeExpressAd;", "onNativeExpressAdLoad", "(Ljava/util/List;)V", "adsdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkSF$loadCsj$1 implements TTAdNative.NativeExpressAdListener {
    public final /* synthetic */ AdSdkConfigBean.Data $sConfig;
    public final /* synthetic */ AdSdkSF this$0;

    public AdSdkSF$loadCsj$1(AdSdkSF adSdkSF, AdSdkConfigBean.Data data) {
        this.this$0 = adSdkSF;
        this.$sConfig = data;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener, com.bytedance.sdk.openadsdk.common.CommonListener
    public void onError(int i, String str) {
        AdSdkSF adSdkSF = this.this$0;
        adSdkSF.failPlatform("pro.dxys.ad.ADSdkSF.loadCsj:csj开屏f失败:code:" + i + ",msg:" + str, "c");
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
    public void onNativeExpressAdLoad(List<TTNativeExpressAd> list) {
        TTNativeExpressAd tTNativeExpressAd;
        TTNativeExpressAd tTNativeExpressAd2;
        if (list != null) {
            try {
                if (list.size() > 0) {
                    this.this$0.csjSplash = list.get(0);
                    tTNativeExpressAd = this.this$0.csjSplash;
                    Intrinsics.checkNotNull(tTNativeExpressAd);
                    tTNativeExpressAd.setExpressInteractionListener(new AdSdkSF$loadCsj$1$onNativeExpressAdLoad$1(this));
                    tTNativeExpressAd2 = this.this$0.csjSplash;
                    Intrinsics.checkNotNull(tTNativeExpressAd2);
                    tTNativeExpressAd2.render();
                }
            } catch (Exception e) {
                this.this$0.failPlatform("pro.dxys.ad.AdSdkSF.loadCsj.onNativeExpressAdLoad:异常", "c");
                e.printStackTrace();
                return;
            }
        }
        this.this$0.failPlatform("pro.dxys.ad.AdSdkSF.loadCsj:csj广告数量为0", "c");
    }
}
