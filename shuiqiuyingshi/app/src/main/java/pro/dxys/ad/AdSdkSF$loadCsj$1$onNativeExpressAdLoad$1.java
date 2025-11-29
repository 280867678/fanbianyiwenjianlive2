package pro.dxys.ad;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.kuaishou.weapon.p0.C0074;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import pro.dxys.ad.util.AdSdkHttpUtil;
import pro.dxys.ad.util.AdSdkUnitUtil;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ+\u0010\f\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ)\u0010\u000f\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"pro/dxys/ad/AdSdkSF$loadCsj$1$onNativeExpressAdLoad$1", "Lcom/bytedance/sdk/openadsdk/TTNativeExpressAd$ExpressAdInteractionListener;", "Landroid/view/View;", C0074.f36, "", "p1", "", "onAdClicked", "(Landroid/view/View;I)V", "onAdShow", "", "p2", "onRenderFail", "(Landroid/view/View;Ljava/lang/String;I)V", "", "onRenderSuccess", "(Landroid/view/View;FF)V", "adsdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkSF$loadCsj$1$onNativeExpressAdLoad$1 implements TTNativeExpressAd.ExpressAdInteractionListener {
    public final /* synthetic */ AdSdkSF$loadCsj$1 this$0;

    public AdSdkSF$loadCsj$1$onNativeExpressAdLoad$1(AdSdkSF$loadCsj$1 adSdkSF$loadCsj$1) {
        this.this$0 = adSdkSF$loadCsj$1;
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
    public void onAdClicked(View view, int i) {
        this.this$0.this$0.getOnLis().onAdClick();
        AdSdkHttpUtil.Companion.upload(2, 2);
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
    public void onAdShow(View view, int i) {
        this.this$0.this$0.getOnLis().onAdShow();
        AdSdkHttpUtil.Companion.upload(2, 1);
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
    public void onRenderFail(View view, String str, int i) {
        AdSdkSF adSdkSF = this.this$0.this$0;
        adSdkSF.failPlatform("pro.dxys.ad.AdSdkSF.loadCsj:code:" + i + " msg:" + str, "c");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x01e5 A[Catch: Exception -> 0x01f3, TryCatch #0 {Exception -> 0x01f3, blocks: (B:2:0x0000, B:5:0x001d, B:8:0x0029, B:10:0x0033, B:12:0x0043, B:13:0x00cd, B:14:0x00d2, B:16:0x00fe, B:18:0x01e5, B:21:0x00d3, B:23:0x00e3, B:24:0x01ed, B:25:0x01f2), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onRenderSuccess(View view, float f, float f2) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        ViewGroup viewGroup4;
        ViewGroup viewGroup5;
        ViewGroup viewGroup6;
        View view2;
        boolean z;
        ViewGroup viewGroup7;
        ViewGroup viewGroup8;
        ViewGroup viewGroup9;
        ViewGroup viewGroup10;
        ViewGroup viewGroup11;
        ViewGroup viewGroup12;
        try {
            this.this$0.this$0.csjAdView = view;
            this.this$0.this$0.csjAdHeightDp = f2;
            if (this.this$0.$sConfig.getKaiPingYuanShengLeiXing() != 1 && this.this$0.$sConfig.getKaiPingYuanShengLeiXing() != 0) {
                if (this.this$0.$sConfig.getKaiPingYuanShengLeiXing() == 2) {
                    AdSdkSF adSdkSF = this.this$0.this$0;
                    View inflate = View.inflate(adSdkSF.getContext(), R.layout.adsdk_splash_f2_c, null);
                    if (inflate == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                    }
                    adSdkSF.csjInflateView = (ViewGroup) inflate;
                    viewGroup7 = this.this$0.this$0.csjInflateView;
                    Intrinsics.checkNotNull(viewGroup7);
                    viewGroup7.findViewById(R.id.v_clickad_above).setOnClickListener(AdSdkSF$loadCsj$1$onNativeExpressAdLoad$1$onRenderSuccess$1.INSTANCE);
                    viewGroup8 = this.this$0.this$0.csjInflateView;
                    Intrinsics.checkNotNull(viewGroup8);
                    viewGroup8.findViewById(R.id.v_clickad_bottom).setOnClickListener(AdSdkSF$loadCsj$1$onNativeExpressAdLoad$1$onRenderSuccess$2.INSTANCE);
                    viewGroup9 = this.this$0.this$0.csjInflateView;
                    Intrinsics.checkNotNull(viewGroup9);
                    viewGroup9.findViewById(R.id.v_clickad_left1).setOnClickListener(AdSdkSF$loadCsj$1$onNativeExpressAdLoad$1$onRenderSuccess$3.INSTANCE);
                    viewGroup10 = this.this$0.this$0.csjInflateView;
                    Intrinsics.checkNotNull(viewGroup10);
                    viewGroup10.findViewById(R.id.v_clickad_right1).setOnClickListener(AdSdkSF$loadCsj$1$onNativeExpressAdLoad$1$onRenderSuccess$4.INSTANCE);
                    viewGroup11 = this.this$0.this$0.csjInflateView;
                    Intrinsics.checkNotNull(viewGroup11);
                    viewGroup11.findViewById(R.id.v_clickad_left2).setOnClickListener(AdSdkSF$loadCsj$1$onNativeExpressAdLoad$1$onRenderSuccess$5.INSTANCE);
                    viewGroup12 = this.this$0.this$0.csjInflateView;
                    Intrinsics.checkNotNull(viewGroup12);
                    viewGroup12.findViewById(R.id.v_clickad_right2).setOnClickListener(AdSdkSF$loadCsj$1$onNativeExpressAdLoad$1$onRenderSuccess$6.INSTANCE);
                }
                AdSdkSF adSdkSF2 = this.this$0.this$0;
                viewGroup2 = adSdkSF2.csjInflateView;
                Intrinsics.checkNotNull(viewGroup2);
                adSdkSF2.tv_jump_csj = (TextView) viewGroup2.findViewById(R.id.tv_jump);
                AdSdkSF adSdkSF3 = this.this$0.this$0;
                viewGroup3 = adSdkSF3.csjInflateView;
                Intrinsics.checkNotNull(viewGroup3);
                adSdkSF3.rl_clickAd_csj = (ViewGroup) viewGroup3.findViewById(R.id.rl_clickAd);
                AdSdkSF adSdkSF4 = this.this$0.this$0;
                viewGroup4 = adSdkSF4.csjInflateView;
                Intrinsics.checkNotNull(viewGroup4);
                adSdkSF4.iv_logo_csj = (ImageView) viewGroup4.findViewById(R.id.iv_logo);
                viewGroup5 = this.this$0.this$0.csjInflateView;
                Intrinsics.checkNotNull(viewGroup5);
                View v_jump = viewGroup5.findViewById(R.id.v_jump);
                Intrinsics.checkNotNullExpressionValue(v_jump, "v_jump");
                ViewGroup.LayoutParams layoutParams = v_jump.getLayoutParams();
                AdSdkUnitUtil adSdkUnitUtil = AdSdkUnitUtil.INSTANCE;
                layoutParams.width = adSdkUnitUtil.dp2px(this.this$0.this$0.getContext(), this.this$0.$sConfig.getDaxiaoKaipingYuanshengKuanC());
                v_jump.getLayoutParams().height = adSdkUnitUtil.dp2px(this.this$0.this$0.getContext(), this.this$0.$sConfig.getDaxiaoKaipingYuanshengGaoC());
                v_jump.setOnClickListener(new View.OnClickListener() { // from class: pro.dxys.ad.AdSdkSF$loadCsj$1$onNativeExpressAdLoad$1$onRenderSuccess$7
                    {
                        AdSdkSF$loadCsj$1$onNativeExpressAdLoad$1.this = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        AdSdkSF$loadCsj$1$onNativeExpressAdLoad$1.this.this$0.this$0.onComplete();
                    }
                });
                viewGroup6 = this.this$0.this$0.csjInflateView;
                Intrinsics.checkNotNull(viewGroup6);
                View findViewById = viewGroup6.findViewById(R.id.adContainer);
                Intrinsics.checkNotNullExpressionValue(findViewById, "csjInflateView!!.findViewById(R.id.adContainer)");
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams2.addRule(2, R.id.v);
                layoutParams2.topMargin = -2000;
                view2 = this.this$0.this$0.csjAdView;
                ((RelativeLayout) findViewById).addView(view2, layoutParams2);
                this.this$0.this$0.isLoaded = true;
                this.this$0.this$0.getOnLis().onAdLoaded();
                z = this.this$0.this$0.isNeedShowWhenLoad;
                if (z) {
                    return;
                }
                this.this$0.this$0.showCsj();
                return;
            }
            AdSdkSF adSdkSF5 = this.this$0.this$0;
            View inflate2 = View.inflate(adSdkSF5.getContext(), R.layout.adsdk_splash_f1_c, null);
            if (inflate2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
            }
            adSdkSF5.csjInflateView = (ViewGroup) inflate2;
            AdSdkSF adSdkSF6 = this.this$0.this$0;
            viewGroup = adSdkSF6.csjInflateView;
            Intrinsics.checkNotNull(viewGroup);
            adSdkSF6.rl_jumpParent_csj = (RelativeLayout) viewGroup.findViewById(R.id.rl_jumpParent);
            AdSdkSF adSdkSF22 = this.this$0.this$0;
            viewGroup2 = adSdkSF22.csjInflateView;
            Intrinsics.checkNotNull(viewGroup2);
            adSdkSF22.tv_jump_csj = (TextView) viewGroup2.findViewById(R.id.tv_jump);
            AdSdkSF adSdkSF32 = this.this$0.this$0;
            viewGroup3 = adSdkSF32.csjInflateView;
            Intrinsics.checkNotNull(viewGroup3);
            adSdkSF32.rl_clickAd_csj = (ViewGroup) viewGroup3.findViewById(R.id.rl_clickAd);
            AdSdkSF adSdkSF42 = this.this$0.this$0;
            viewGroup4 = adSdkSF42.csjInflateView;
            Intrinsics.checkNotNull(viewGroup4);
            adSdkSF42.iv_logo_csj = (ImageView) viewGroup4.findViewById(R.id.iv_logo);
            viewGroup5 = this.this$0.this$0.csjInflateView;
            Intrinsics.checkNotNull(viewGroup5);
            View v_jump2 = viewGroup5.findViewById(R.id.v_jump);
            Intrinsics.checkNotNullExpressionValue(v_jump2, "v_jump");
            ViewGroup.LayoutParams layoutParams3 = v_jump2.getLayoutParams();
            AdSdkUnitUtil adSdkUnitUtil2 = AdSdkUnitUtil.INSTANCE;
            layoutParams3.width = adSdkUnitUtil2.dp2px(this.this$0.this$0.getContext(), this.this$0.$sConfig.getDaxiaoKaipingYuanshengKuanC());
            v_jump2.getLayoutParams().height = adSdkUnitUtil2.dp2px(this.this$0.this$0.getContext(), this.this$0.$sConfig.getDaxiaoKaipingYuanshengGaoC());
            v_jump2.setOnClickListener(new View.OnClickListener() { // from class: pro.dxys.ad.AdSdkSF$loadCsj$1$onNativeExpressAdLoad$1$onRenderSuccess$7
                {
                    AdSdkSF$loadCsj$1$onNativeExpressAdLoad$1.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    AdSdkSF$loadCsj$1$onNativeExpressAdLoad$1.this.this$0.this$0.onComplete();
                }
            });
            viewGroup6 = this.this$0.this$0.csjInflateView;
            Intrinsics.checkNotNull(viewGroup6);
            View findViewById2 = viewGroup6.findViewById(R.id.adContainer);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "csjInflateView!!.findViewById(R.id.adContainer)");
            RelativeLayout.LayoutParams layoutParams22 = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams22.addRule(2, R.id.v);
            layoutParams22.topMargin = -2000;
            view2 = this.this$0.this$0.csjAdView;
            ((RelativeLayout) findViewById2).addView(view2, layoutParams22);
            this.this$0.this$0.isLoaded = true;
            this.this$0.this$0.getOnLis().onAdLoaded();
            z = this.this$0.this$0.isNeedShowWhenLoad;
            if (z) {
            }
        } catch (Exception e) {
            this.this$0.this$0.failPlatform("pro.dxys.ad.AdSdkSF.loadCsj异常", "c");
            e.printStackTrace();
        }
    }
}
