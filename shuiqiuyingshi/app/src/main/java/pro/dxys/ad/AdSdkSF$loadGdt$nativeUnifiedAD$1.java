package pro.dxys.ad;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kuaishou.weapon.p0.C0074;
import com.qq.e.ads.cfg.VideoOption;
import com.qq.e.ads.nativ.MediaView;
import com.qq.e.ads.nativ.NativeADEventListener;
import com.qq.e.ads.nativ.NativeADMediaListener;
import com.qq.e.ads.nativ.NativeADUnifiedListener;
import com.qq.e.ads.nativ.NativeUnifiedADData;
import com.qq.e.ads.nativ.widget.NativeAdContainer;
import com.qq.e.comm.compliance.DownloadConfirmCallBack;
import com.qq.e.comm.compliance.DownloadConfirmListener;
import com.qq.e.comm.util.AdError;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import pro.dxys.ad.bean.AdSdkConfigBean;
import pro.dxys.ad.confirm.AdSdkDownloadApkConfirmDialogWebView;
import pro.dxys.ad.util.AdSdkHttpUtil;
import pro.dxys.ad.util.AdSdkUnitUtil;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"pro/dxys/ad/AdSdkSF$loadGdt$nativeUnifiedAD$1", "Lcom/qq/e/ads/nativ/NativeADUnifiedListener;", "Lcom/qq/e/comm/util/AdError;", C0074.f36, "", "onNoAD", "(Lcom/qq/e/comm/util/AdError;)V", "", "Lcom/qq/e/ads/nativ/NativeUnifiedADData;", "onADLoaded", "(Ljava/util/List;)V", "adsdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkSF$loadGdt$nativeUnifiedAD$1 implements NativeADUnifiedListener {
    public final /* synthetic */ AdSdkConfigBean.Data $sConfig;
    public final /* synthetic */ AdSdkSF this$0;

    public AdSdkSF$loadGdt$nativeUnifiedAD$1(AdSdkSF adSdkSF, AdSdkConfigBean.Data data) {
        this.this$0 = adSdkSF;
        this.$sConfig = data;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0191 A[Catch: all -> 0x0264, TryCatch #0 {all -> 0x0264, blocks: (B:7:0x0004, B:9:0x000a, B:11:0x001e, B:13:0x0026, B:14:0x002e, B:17:0x003b, B:20:0x0045, B:22:0x004d, B:24:0x005b, B:25:0x00d9, B:26:0x00de, B:27:0x0106, B:29:0x0191, B:30:0x024d, B:32:0x01e8, B:34:0x0204, B:35:0x0207, B:37:0x0248, B:38:0x00df, B:40:0x00ed, B:41:0x0256, B:42:0x025b, B:3:0x025c), top: B:6:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01e8 A[Catch: all -> 0x0264, TryCatch #0 {all -> 0x0264, blocks: (B:7:0x0004, B:9:0x000a, B:11:0x001e, B:13:0x0026, B:14:0x002e, B:17:0x003b, B:20:0x0045, B:22:0x004d, B:24:0x005b, B:25:0x00d9, B:26:0x00de, B:27:0x0106, B:29:0x0191, B:30:0x024d, B:32:0x01e8, B:34:0x0204, B:35:0x0207, B:37:0x0248, B:38:0x00df, B:40:0x00ed, B:41:0x0256, B:42:0x025b, B:3:0x025c), top: B:6:0x0004 }] */
    @Override // com.qq.e.ads.nativ.NativeADUnifiedListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onADLoaded(final List<NativeUnifiedADData> list) {
        NativeUnifiedADData nativeUnifiedADData;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        ViewGroup viewGroup4;
        ViewGroup viewGroup5;
        ViewGroup viewGroup6;
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        boolean z;
        ViewGroup viewGroup7;
        MediaView mediaView;
        MediaView mediaView2;
        MediaView mediaView3;
        ViewGroup viewGroup8;
        ViewGroup viewGroup9;
        ViewGroup viewGroup10;
        ViewGroup viewGroup11;
        ViewGroup viewGroup12;
        ViewGroup viewGroup13;
        if (list != null) {
            try {
                if (list.size() != 0) {
                    this.this$0.gdtSplash = list.get(0);
                    nativeUnifiedADData = this.this$0.gdtSplash;
                    if (nativeUnifiedADData == null) {
                        return;
                    }
                    if (AdSdk.Companion.isOpenDownloadConfirm()) {
                        nativeUnifiedADData.setDownloadConfirmListener(new DownloadConfirmListener() { // from class: pro.dxys.ad.AdSdkSF$loadGdt$nativeUnifiedAD$1$onADLoaded$1$1
                            @Override // com.qq.e.comm.compliance.DownloadConfirmListener
                            public void onDownloadConfirm(Activity activity, int i, String str, DownloadConfirmCallBack downloadConfirmCallBack) {
                                new AdSdkDownloadApkConfirmDialogWebView(activity, i, str, downloadConfirmCallBack).show();
                            }
                        });
                    }
                    if (this.$sConfig.getKaiPingYuanShengLeiXing() != 1 && this.$sConfig.getKaiPingYuanShengLeiXing() != 0) {
                        if (this.$sConfig.getKaiPingYuanShengLeiXing() == 2) {
                            AdSdkSF adSdkSF = this.this$0;
                            View inflate = View.inflate(adSdkSF.getContext(), R.layout.adsdk_splash_f2_g, null);
                            if (inflate == null) {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                            }
                            adSdkSF.gdtInflateView = (ViewGroup) inflate;
                            viewGroup8 = this.this$0.gdtInflateView;
                            Intrinsics.checkNotNull(viewGroup8);
                            viewGroup8.findViewById(R.id.v_clickad_above).setOnClickListener(AdSdkSF$loadGdt$nativeUnifiedAD$1$onADLoaded$1$2.INSTANCE);
                            viewGroup9 = this.this$0.gdtInflateView;
                            Intrinsics.checkNotNull(viewGroup9);
                            viewGroup9.findViewById(R.id.v_clickad_bottom).setOnClickListener(AdSdkSF$loadGdt$nativeUnifiedAD$1$onADLoaded$1$3.INSTANCE);
                            viewGroup10 = this.this$0.gdtInflateView;
                            Intrinsics.checkNotNull(viewGroup10);
                            viewGroup10.findViewById(R.id.v_clickad_left1).setOnClickListener(AdSdkSF$loadGdt$nativeUnifiedAD$1$onADLoaded$1$4.INSTANCE);
                            viewGroup11 = this.this$0.gdtInflateView;
                            Intrinsics.checkNotNull(viewGroup11);
                            viewGroup11.findViewById(R.id.v_clickad_right1).setOnClickListener(AdSdkSF$loadGdt$nativeUnifiedAD$1$onADLoaded$1$5.INSTANCE);
                            viewGroup12 = this.this$0.gdtInflateView;
                            Intrinsics.checkNotNull(viewGroup12);
                            viewGroup12.findViewById(R.id.v_clickad_left2).setOnClickListener(AdSdkSF$loadGdt$nativeUnifiedAD$1$onADLoaded$1$6.INSTANCE);
                            viewGroup13 = this.this$0.gdtInflateView;
                            Intrinsics.checkNotNull(viewGroup13);
                            viewGroup13.findViewById(R.id.v_clickad_right2).setOnClickListener(AdSdkSF$loadGdt$nativeUnifiedAD$1$onADLoaded$1$7.INSTANCE);
                        }
                        AdSdkSF adSdkSF2 = this.this$0;
                        viewGroup2 = adSdkSF2.gdtInflateView;
                        Intrinsics.checkNotNull(viewGroup2);
                        adSdkSF2.tv_jump_gdt = (TextView) viewGroup2.findViewById(R.id.tv_jump);
                        AdSdkSF adSdkSF3 = this.this$0;
                        viewGroup3 = adSdkSF3.gdtInflateView;
                        Intrinsics.checkNotNull(viewGroup3);
                        adSdkSF3.rl_clickAd_gdt = (ViewGroup) viewGroup3.findViewById(R.id.rl_clickAd);
                        viewGroup4 = this.this$0.gdtInflateView;
                        Intrinsics.checkNotNull(viewGroup4);
                        View v_jump = viewGroup4.findViewById(R.id.v_jump);
                        Intrinsics.checkNotNullExpressionValue(v_jump, "v_jump");
                        ViewGroup.LayoutParams layoutParams = v_jump.getLayoutParams();
                        AdSdkUnitUtil adSdkUnitUtil = AdSdkUnitUtil.INSTANCE;
                        layoutParams.width = adSdkUnitUtil.dp2px(this.this$0.getContext(), this.$sConfig.getDaxiaoKaipingYuanshengKuanG());
                        v_jump.getLayoutParams().height = adSdkUnitUtil.dp2px(this.this$0.getContext(), this.$sConfig.getDaxiaoKaipingYuanshengGaoG());
                        v_jump.setOnClickListener(new View.OnClickListener() { // from class: pro.dxys.ad.AdSdkSF$loadGdt$nativeUnifiedAD$1$onADLoaded$$inlined$let$lambda$1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                AdSdkSF$loadGdt$nativeUnifiedAD$1.this.this$0.onComplete();
                            }
                        });
                        viewGroup5 = this.this$0.gdtInflateView;
                        Intrinsics.checkNotNull(viewGroup5);
                        NativeAdContainer nativeAdContainer = (NativeAdContainer) viewGroup5.findViewById(R.id.nativeAdContainer);
                        if (nativeUnifiedADData.getAdPatternType() != 2) {
                            AdSdkSF adSdkSF4 = this.this$0;
                            viewGroup7 = adSdkSF4.gdtInflateView;
                            Intrinsics.checkNotNull(viewGroup7);
                            adSdkSF4.mv_ad_gdt = (MediaView) viewGroup7.findViewById(R.id.mv_ad);
                            mediaView = this.this$0.mv_ad_gdt;
                            Intrinsics.checkNotNull(mediaView);
                            mediaView.setVisibility(0);
                            Context context = this.this$0.getContext();
                            mediaView2 = this.this$0.mv_ad_gdt;
                            nativeUnifiedADData.bindAdToView(context, nativeAdContainer, null, ArraysKt.toList(new MediaView[]{mediaView2}));
                            VideoOption build = new VideoOption.Builder().setAutoPlayPolicy(2).setNeedProgressBar(false).build();
                            mediaView3 = this.this$0.mv_ad_gdt;
                            nativeUnifiedADData.bindMediaView(mediaView3, build, new NativeADMediaListener() { // from class: pro.dxys.ad.AdSdkSF$loadGdt$nativeUnifiedAD$1$onADLoaded$$inlined$let$lambda$2
                                @Override // com.qq.e.ads.nativ.NativeADMediaListener
                                public void onVideoClicked() {
                                }

                                @Override // com.qq.e.ads.nativ.NativeADMediaListener
                                public void onVideoCompleted() {
                                }

                                @Override // com.qq.e.ads.nativ.NativeADMediaListener
                                public void onVideoError(AdError adError) {
                                }

                                @Override // com.qq.e.ads.nativ.NativeADMediaListener
                                public void onVideoInit() {
                                    boolean z2;
                                    boolean z3;
                                    Log.e("taggg", "onVideoLoaded:" + list);
                                    z2 = AdSdkSF$loadGdt$nativeUnifiedAD$1.this.this$0.isLoaded;
                                    if (!z2) {
                                        AdSdkSF$loadGdt$nativeUnifiedAD$1.this.this$0.isLoaded = true;
                                        AdSdkSF$loadGdt$nativeUnifiedAD$1.this.this$0.getOnLis().onAdLoaded();
                                        z3 = AdSdkSF$loadGdt$nativeUnifiedAD$1.this.this$0.isNeedShowWhenLoad;
                                        if (!z3) {
                                            return;
                                        }
                                        AdSdkSF$loadGdt$nativeUnifiedAD$1.this.this$0.showGdt();
                                    }
                                }

                                @Override // com.qq.e.ads.nativ.NativeADMediaListener
                                public void onVideoLoaded(int i) {
                                }

                                @Override // com.qq.e.ads.nativ.NativeADMediaListener
                                public void onVideoLoading() {
                                }

                                @Override // com.qq.e.ads.nativ.NativeADMediaListener
                                public void onVideoPause() {
                                }

                                @Override // com.qq.e.ads.nativ.NativeADMediaListener
                                public void onVideoReady() {
                                }

                                @Override // com.qq.e.ads.nativ.NativeADMediaListener
                                public void onVideoResume() {
                                }

                                @Override // com.qq.e.ads.nativ.NativeADMediaListener
                                public void onVideoStart() {
                                }

                                @Override // com.qq.e.ads.nativ.NativeADMediaListener
                                public void onVideoStop() {
                                }
                            });
                        } else {
                            AdSdkSF adSdkSF5 = this.this$0;
                            viewGroup6 = adSdkSF5.gdtInflateView;
                            Intrinsics.checkNotNull(viewGroup6);
                            adSdkSF5.iv_ad_gdt = (ImageView) viewGroup6.findViewById(R.id.iv_ad);
                            imageView = this.this$0.iv_ad_gdt;
                            if (imageView != null) {
                                imageView.setVisibility(0);
                            }
                            ArrayList arrayList = new ArrayList();
                            imageView2 = this.this$0.iv_ad_gdt;
                            Intrinsics.checkNotNull(imageView2);
                            arrayList.add(imageView2);
                            Context context2 = this.this$0.getContext();
                            imageView3 = this.this$0.iv_ad_gdt;
                            nativeUnifiedADData.bindAdToView(context2, nativeAdContainer, null, ArraysKt.toList(new ImageView[]{imageView3}));
                            nativeUnifiedADData.bindImageViews(arrayList, (byte[]) null);
                            this.this$0.isLoaded = true;
                            this.this$0.getOnLis().onAdLoaded();
                            z = this.this$0.isNeedShowWhenLoad;
                            if (z) {
                                this.this$0.showGdt();
                            }
                        }
                        nativeUnifiedADData.setNativeAdEventListener(new NativeADEventListener() { // from class: pro.dxys.ad.AdSdkSF$loadGdt$nativeUnifiedAD$1$onADLoaded$$inlined$let$lambda$3
                            @Override // com.qq.e.ads.nativ.NativeADEventListener
                            public void onADClicked() {
                                AdSdkSF$loadGdt$nativeUnifiedAD$1.this.this$0.getOnLis().onAdClick();
                                AdSdkHttpUtil.Companion.upload(2, 2);
                            }

                            @Override // com.qq.e.ads.nativ.NativeADEventListener
                            public void onADError(AdError adError) {
                                AdSdkSF adSdkSF6 = AdSdkSF$loadGdt$nativeUnifiedAD$1.this.this$0;
                                StringBuilder sb = new StringBuilder();
                                sb.append("pro.dxys.ad.AdSdkSF.loadGdt:onVideoError: code:");
                                String str = null;
                                sb.append(adError != null ? Integer.valueOf(adError.getErrorCode()) : null);
                                sb.append(" msg:");
                                if (adError != null) {
                                    str = adError.getErrorMsg();
                                }
                                sb.append(str);
                                adSdkSF6.failPlatform(sb.toString(), "g");
                            }

                            @Override // com.qq.e.ads.nativ.NativeADEventListener
                            public void onADExposed() {
                                AdSdkHttpUtil.Companion.upload(2, 1);
                            }

                            @Override // com.qq.e.ads.nativ.NativeADEventListener
                            public void onADStatusChanged() {
                            }
                        });
                        return;
                    }
                    AdSdkSF adSdkSF6 = this.this$0;
                    View inflate2 = View.inflate(adSdkSF6.getContext(), R.layout.adsdk_splash_f1_g, null);
                    if (inflate2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                    }
                    adSdkSF6.gdtInflateView = (ViewGroup) inflate2;
                    AdSdkSF adSdkSF7 = this.this$0;
                    viewGroup = adSdkSF7.gdtInflateView;
                    Intrinsics.checkNotNull(viewGroup);
                    adSdkSF7.rl_jumpParent_gdt = (RelativeLayout) viewGroup.findViewById(R.id.rl_jumpParent);
                    AdSdkSF adSdkSF22 = this.this$0;
                    viewGroup2 = adSdkSF22.gdtInflateView;
                    Intrinsics.checkNotNull(viewGroup2);
                    adSdkSF22.tv_jump_gdt = (TextView) viewGroup2.findViewById(R.id.tv_jump);
                    AdSdkSF adSdkSF32 = this.this$0;
                    viewGroup3 = adSdkSF32.gdtInflateView;
                    Intrinsics.checkNotNull(viewGroup3);
                    adSdkSF32.rl_clickAd_gdt = (ViewGroup) viewGroup3.findViewById(R.id.rl_clickAd);
                    viewGroup4 = this.this$0.gdtInflateView;
                    Intrinsics.checkNotNull(viewGroup4);
                    View v_jump2 = viewGroup4.findViewById(R.id.v_jump);
                    Intrinsics.checkNotNullExpressionValue(v_jump2, "v_jump");
                    ViewGroup.LayoutParams layoutParams2 = v_jump2.getLayoutParams();
                    AdSdkUnitUtil adSdkUnitUtil2 = AdSdkUnitUtil.INSTANCE;
                    layoutParams2.width = adSdkUnitUtil2.dp2px(this.this$0.getContext(), this.$sConfig.getDaxiaoKaipingYuanshengKuanG());
                    v_jump2.getLayoutParams().height = adSdkUnitUtil2.dp2px(this.this$0.getContext(), this.$sConfig.getDaxiaoKaipingYuanshengGaoG());
                    v_jump2.setOnClickListener(new View.OnClickListener() { // from class: pro.dxys.ad.AdSdkSF$loadGdt$nativeUnifiedAD$1$onADLoaded$$inlined$let$lambda$1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            AdSdkSF$loadGdt$nativeUnifiedAD$1.this.this$0.onComplete();
                        }
                    });
                    viewGroup5 = this.this$0.gdtInflateView;
                    Intrinsics.checkNotNull(viewGroup5);
                    NativeAdContainer nativeAdContainer2 = (NativeAdContainer) viewGroup5.findViewById(R.id.nativeAdContainer);
                    if (nativeUnifiedADData.getAdPatternType() != 2) {
                    }
                    nativeUnifiedADData.setNativeAdEventListener(new NativeADEventListener() { // from class: pro.dxys.ad.AdSdkSF$loadGdt$nativeUnifiedAD$1$onADLoaded$$inlined$let$lambda$3
                        @Override // com.qq.e.ads.nativ.NativeADEventListener
                        public void onADClicked() {
                            AdSdkSF$loadGdt$nativeUnifiedAD$1.this.this$0.getOnLis().onAdClick();
                            AdSdkHttpUtil.Companion.upload(2, 2);
                        }

                        @Override // com.qq.e.ads.nativ.NativeADEventListener
                        public void onADError(AdError adError) {
                            AdSdkSF adSdkSF62 = AdSdkSF$loadGdt$nativeUnifiedAD$1.this.this$0;
                            StringBuilder sb = new StringBuilder();
                            sb.append("pro.dxys.ad.AdSdkSF.loadGdt:onVideoError: code:");
                            String str = null;
                            sb.append(adError != null ? Integer.valueOf(adError.getErrorCode()) : null);
                            sb.append(" msg:");
                            if (adError != null) {
                                str = adError.getErrorMsg();
                            }
                            sb.append(str);
                            adSdkSF62.failPlatform(sb.toString(), "g");
                        }

                        @Override // com.qq.e.ads.nativ.NativeADEventListener
                        public void onADExposed() {
                            AdSdkHttpUtil.Companion.upload(2, 1);
                        }

                        @Override // com.qq.e.ads.nativ.NativeADEventListener
                        public void onADStatusChanged() {
                        }
                    });
                    return;
                }
            } catch (Throwable th) {
                this.this$0.failPlatform("pro.dxys.ad.AdSdkSF.loadGdt:gdt异常", "g");
                th.printStackTrace();
                return;
            }
        }
        this.this$0.failPlatform("pro.dxys.ad.AdSdkSF.loadGdt:广告数量为0", "g");
    }

    @Override // com.qq.e.ads.NativeAbstractAD.BasicADListener
    public void onNoAD(AdError adError) {
        try {
            AdSdkSF adSdkSF = this.this$0;
            StringBuilder sb = new StringBuilder();
            sb.append("pro.dxys.ad.AdSdkSF.loadGdt:gdt开屏广告失败:code:");
            String str = null;
            sb.append(adError != null ? Integer.valueOf(adError.getErrorCode()) : null);
            sb.append("  msg:");
            if (adError != null) {
                str = adError.getErrorMsg();
            }
            sb.append(str);
            adSdkSF.failPlatform(sb.toString(), "g");
        } catch (Throwable th) {
            this.this$0.failPlatform("pro.dxys.ad.AdSdkSF.loadGdt:gdt异常", "g");
            th.printStackTrace();
        }
    }
}
