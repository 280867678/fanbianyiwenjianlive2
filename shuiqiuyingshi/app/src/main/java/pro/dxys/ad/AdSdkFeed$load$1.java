package pro.dxys.ad;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.kuaishou.weapon.p0.C0171;
import com.kwad.sdk.api.KsFeedAd;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.qq.e.ads.nativ.ADSize;
import com.qq.e.ads.nativ.NativeExpressAD;
import com.qq.e.ads.nativ.NativeExpressADView;
import com.qq.e.comm.compliance.DownloadConfirmCallBack;
import com.qq.e.comm.compliance.DownloadConfirmListener;
import com.qq.e.comm.util.AdError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import pro.dxys.ad.AdSdk;
import pro.dxys.ad.AdSdkFeed;
import pro.dxys.ad.bean.AdSdkConfigBean;
import pro.dxys.ad.confirm.AdSdkDownloadApkConfirmDialogWebView;
import pro.dxys.ad.listener.OnLoadAdSdkExpressListener;
import pro.dxys.ad.util.AdSdkHttpUtil;
import pro.dxys.ad.util.AdSdkLogger;
import pro.dxys.ad.util.AdSdkPlatformUtil;
import pro.dxys.ad.util.AdSdkSPUtil;
import pro.dxys.ad.util.AdSdkUnitUtil;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"pro/dxys/ad/AdSdkFeed$load$1", "Lpro/dxys/ad/AdSdk$OnAdSdkInitListener;", "", "onSuccess", "()V", "onFailed", "adsdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkFeed$load$1 implements AdSdk.OnAdSdkInitListener {
    public final /* synthetic */ AdSdkFeed this$0;

    public AdSdkFeed$load$1(AdSdkFeed adSdkFeed) {
        this.this$0 = adSdkFeed;
    }

    @Override // pro.dxys.ad.AdSdk.OnAdSdkInitListener
    public void onFailed() {
        OnLoadAdSdkExpressListener onLoadLis = this.this$0.getOnLoadLis();
        if (onLoadLis != null) {
            onLoadLis.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.load.onFailed:AdSdk.sConfig为空:初始化未成功"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x021b  */
    @Override // pro.dxys.ad.AdSdk.OnAdSdkInitListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onSuccess() {
        int i;
        AdSdkLogger.Companion companion;
        String str;
        int i2;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        boolean z3;
        boolean z4;
        final AdSdkConfigBean.Data sConfig = AdSdk.Companion.getSConfig();
        if (sConfig == null) {
            AdSdkHttpUtil.Companion.upload(4, 3);
            OnLoadAdSdkExpressListener onLoadLis = this.this$0.getOnLoadLis();
            if (onLoadLis == null) {
                return;
            }
            onLoadLis.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.load:AdSdk.sConfig为空:初始化未成功"));
        } else if (this.this$0.getAdCount() == 1) {
            this.this$0.loadOne(sConfig);
        } else {
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = 0;
            final Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = 0;
            final Ref.IntRef intRef3 = new Ref.IntRef();
            intRef3.element = 0;
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = null;
            this.this$0.banCsj = false;
            Ref.IntRef intRef4 = new Ref.IntRef();
            intRef4.element = 0;
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = false;
            int adCount = this.this$0.getAdCount() + intRef4.element;
            int i5 = 0;
            while (i5 < adCount && !booleanRef.element) {
                z4 = this.this$0.banCsj;
                final Ref.IntRef intRef5 = intRef4;
                int i6 = i5;
                int i7 = adCount;
                final Ref.BooleanRef booleanRef2 = booleanRef;
                Ref.BooleanRef booleanRef3 = booleanRef;
                Ref.IntRef intRef6 = intRef4;
                AdSdkPlatformUtil adSdkPlatformUtil = new AdSdkPlatformUtil(AdSdkSPUtil.AdType_feed, sConfig.getYuansheng1(), sConfig.getYuansheng2(), sConfig.getYuansheng3(), sConfig.getYuanshengGdt(), z4 ? 0 : sConfig.getYuanshengCsj(), sConfig.getYuanshengKs(), new AdSdkPlatformUtil.OnShowWhichPlatformLis() { // from class: pro.dxys.ad.AdSdkFeed$load$1$onSuccess$$inlined$let$lambda$1
                    @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                    public void onCsj() {
                        Ref.IntRef intRef7 = intRef2;
                        int i8 = intRef7.element;
                        if (i8 != 3) {
                            Ref.ObjectRef.this.element = "c";
                            intRef7.element = i8 + 1;
                            return;
                        }
                        this.this$0.banCsj = true;
                        intRef5.element++;
                        if (sConfig.getYuanshengGdt() != 0 || sConfig.getYuanshengKs() != 0) {
                            AdSdkPlatformUtil.Companion companion2 = AdSdkPlatformUtil.Companion;
                            if (companion2.checkGdtExist() || companion2.checkKsExist()) {
                                return;
                            }
                        }
                        booleanRef2.element = true;
                    }

                    @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                    public void onFailed(String s) {
                        Intrinsics.checkNotNullParameter(s, "s");
                    }

                    @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                    public void onGdt() {
                        Ref.ObjectRef.this.element = "g";
                        intRef.element++;
                    }

                    @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                    public void onKs() {
                        Ref.ObjectRef.this.element = C0171.f403;
                        intRef3.element++;
                    }
                });
                adSdkPlatformUtil.start();
                String str2 = (String) objectRef.element;
                if (str2 != null) {
                    adSdkPlatformUtil.success(str2);
                }
                i5 = i6 + 1;
                adCount = i7;
                booleanRef = booleanRef3;
                intRef4 = intRef6;
            }
            if (intRef.element != 0) {
                z3 = this.this$0.isStopStatistic;
                new NativeExpressAD(this.this$0.getActivity(), new ADSize(this.this$0.getAdWidthDp() == 0 ? -1 : this.this$0.getAdWidthDp(), this.this$0.getAdHeightDp() == 0 ? -2 : this.this$0.getAdHeightDp()), z3 ? sConfig.getGdtChapingYuansheng() : sConfig.getGdtYuanshengheng(), new NativeExpressAD.NativeExpressADListener() { // from class: pro.dxys.ad.AdSdkFeed$load$1$onSuccess$$inlined$let$lambda$2
                    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
                    public void onADClicked(NativeExpressADView nativeExpressADView) {
                        ArrayList arrayList;
                        arrayList = AdSdkFeed$load$1.this.this$0.adList;
                        Iterator it = arrayList.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "adList.iterator()");
                        while (it.hasNext()) {
                            AdSdkFeed.AdSdkFeedHolder adSdkFeedHolder = (AdSdkFeed.AdSdkFeedHolder) it.next();
                            if (adSdkFeedHolder.getType() == AdSdkFeed.AdSdkFeedHolder.Companion.getType_gdt()) {
                                adSdkFeedHolder.onGdtClick(nativeExpressADView);
                            }
                        }
                    }

                    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
                    public void onADClosed(NativeExpressADView nativeExpressADView) {
                        ArrayList arrayList;
                        arrayList = AdSdkFeed$load$1.this.this$0.adList;
                        Iterator it = arrayList.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "adList.iterator()");
                        while (it.hasNext()) {
                            AdSdkFeed.AdSdkFeedHolder adSdkFeedHolder = (AdSdkFeed.AdSdkFeedHolder) it.next();
                            if (adSdkFeedHolder.getType() == AdSdkFeed.AdSdkFeedHolder.Companion.getType_gdt()) {
                                adSdkFeedHolder.onGdtAdClosed(nativeExpressADView);
                            }
                        }
                    }

                    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
                    public void onADExposure(NativeExpressADView nativeExpressADView) {
                        ArrayList arrayList;
                        arrayList = AdSdkFeed$load$1.this.this$0.adList;
                        Iterator it = arrayList.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "adList.iterator()");
                        while (it.hasNext()) {
                            AdSdkFeed.AdSdkFeedHolder adSdkFeedHolder = (AdSdkFeed.AdSdkFeedHolder) it.next();
                            if (adSdkFeedHolder.getType() == AdSdkFeed.AdSdkFeedHolder.Companion.getType_gdt()) {
                                adSdkFeedHolder.onGdtExposed(nativeExpressADView);
                            }
                        }
                    }

                    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
                    public void onADLeftApplication(NativeExpressADView nativeExpressADView) {
                        ArrayList arrayList;
                        arrayList = AdSdkFeed$load$1.this.this$0.adList;
                        Iterator it = arrayList.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "adList.iterator()");
                        while (it.hasNext()) {
                            AdSdkFeed.AdSdkFeedHolder adSdkFeedHolder = (AdSdkFeed.AdSdkFeedHolder) it.next();
                            if (adSdkFeedHolder.getType() == AdSdkFeed.AdSdkFeedHolder.Companion.getType_gdt()) {
                                adSdkFeedHolder.onGdtADLeftApplication(nativeExpressADView);
                            }
                        }
                    }

                    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
                    public void onADLoaded(List<NativeExpressADView> list) {
                        int i8;
                        int i9;
                        try {
                            if (AdSdk.Companion.isOpenDownloadConfirm() && list != null) {
                                for (NativeExpressADView nativeExpressADView : list) {
                                    nativeExpressADView.setDownloadConfirmListener(new DownloadConfirmListener() { // from class: pro.dxys.ad.AdSdkFeed$load$1$onSuccess$$inlined$let$lambda$2.1
                                        @Override // com.qq.e.comm.compliance.DownloadConfirmListener
                                        public void onDownloadConfirm(Activity activity, int i10, String str3, DownloadConfirmCallBack downloadConfirmCallBack) {
                                            new AdSdkDownloadApkConfirmDialogWebView(activity, i10, str3, downloadConfirmCallBack).show();
                                        }
                                    });
                                }
                            }
                            AdSdkFeed adSdkFeed = AdSdkFeed$load$1.this.this$0;
                            i9 = adSdkFeed.state_success;
                            adSdkFeed.gdtState = i9;
                            AdSdkFeed$load$1.this.this$0.gdtAdList = list;
                            AdSdkFeed$load$1.this.this$0.checkFinish();
                        } catch (Throwable th) {
                            AdSdkFeed adSdkFeed2 = AdSdkFeed$load$1.this.this$0;
                            i8 = adSdkFeed2.state_fail;
                            adSdkFeed2.gdtState = i8;
                            AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.load:gdt异常");
                            th.printStackTrace();
                        }
                    }

                    @Override // com.qq.e.ads.NativeAbstractAD.BasicADListener
                    public void onNoAD(AdError adError) {
                        int i8;
                        AdSdkFeed adSdkFeed = AdSdkFeed$load$1.this.this$0;
                        i8 = adSdkFeed.state_fail;
                        adSdkFeed.gdtState = i8;
                        AdSdkLogger.Companion companion2 = AdSdkLogger.Companion;
                        StringBuilder sb = new StringBuilder();
                        sb.append("pro.dxys.ad.AdSdkFeed.load:gdt信息流失败 msg:");
                        Integer num = null;
                        sb.append(adError != null ? adError.getErrorMsg() : null);
                        sb.append(" code:");
                        if (adError != null) {
                            num = Integer.valueOf(adError.getErrorCode());
                        }
                        sb.append(num);
                        companion2.e(sb.toString());
                        AdSdkFeed$load$1.this.this$0.checkFinish();
                    }

                    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
                    public void onRenderFail(NativeExpressADView nativeExpressADView) {
                        ArrayList arrayList;
                        arrayList = AdSdkFeed$load$1.this.this$0.adList;
                        Iterator it = arrayList.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "adList.iterator()");
                        while (it.hasNext()) {
                            AdSdkFeed.AdSdkFeedHolder adSdkFeedHolder = (AdSdkFeed.AdSdkFeedHolder) it.next();
                            if (adSdkFeedHolder.getType() == AdSdkFeed.AdSdkFeedHolder.Companion.getType_gdt()) {
                                adSdkFeedHolder.onGdtRenderFail(nativeExpressADView);
                            }
                        }
                    }

                    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
                    public void onRenderSuccess(NativeExpressADView nativeExpressADView) {
                        ArrayList arrayList;
                        arrayList = AdSdkFeed$load$1.this.this$0.adList;
                        Iterator it = arrayList.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "adList.iterator()");
                        while (it.hasNext()) {
                            AdSdkFeed.AdSdkFeedHolder adSdkFeedHolder = (AdSdkFeed.AdSdkFeedHolder) it.next();
                            if (adSdkFeedHolder.getType() == AdSdkFeed.AdSdkFeedHolder.Companion.getType_gdt()) {
                                adSdkFeedHolder.onGdtRenderSuccess(nativeExpressADView);
                            }
                        }
                    }
                }).loadAD(intRef.element);
            } else {
                AdSdkFeed adSdkFeed = this.this$0;
                i = adSdkFeed.state_fail;
                adSdkFeed.gdtState = i;
                AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.load:gdt广告数量为0");
            }
            if (intRef2.element != 0) {
                z2 = this.this$0.isStopStatistic;
                final AdSlot build = new AdSlot.Builder().setCodeId(z2 ? sConfig.getCsjChapingYuansheng() : sConfig.getCsjYuanshengheng()).setAdCount(intRef2.element).setExpressViewAcceptedSize(this.this$0.getAdWidthDp(), this.this$0.getAdHeightDp()).build();
                TTAdManager adManager = TTAdSdk.getAdManager();
                if (adManager != null) {
                    adManager.createAdNative(this.this$0.getActivity()).loadNativeExpressAd(build, new TTAdNative.NativeExpressAdListener() { // from class: pro.dxys.ad.AdSdkFeed$load$1$onSuccess$$inlined$let$lambda$3
                        @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener, com.bytedance.sdk.openadsdk.common.CommonListener
                        public void onError(int i8, String str3) {
                            int i9;
                            AdSdkFeed adSdkFeed2 = this.this$0;
                            i9 = adSdkFeed2.state_fail;
                            adSdkFeed2.csjState = i9;
                            AdSdkLogger.Companion companion2 = AdSdkLogger.Companion;
                            companion2.e("pro.dxys.ad.AdSdkFeed.load:csj信息流失败 msg:" + str3 + " code:" + i8);
                            this.this$0.checkFinish();
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
                        public void onNativeExpressAdLoad(List<TTNativeExpressAd> list) {
                            int i8;
                            int i9;
                            try {
                                AdSdkFeed adSdkFeed2 = this.this$0;
                                i9 = adSdkFeed2.state_success;
                                adSdkFeed2.csjState = i9;
                                this.this$0.csjAdList = list;
                                this.this$0.checkFinish();
                            } catch (Throwable th) {
                                AdSdkFeed adSdkFeed3 = this.this$0;
                                i8 = adSdkFeed3.state_fail;
                                adSdkFeed3.csjState = i8;
                                AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.load:csj异常");
                                th.printStackTrace();
                            }
                        }
                    });
                    if (intRef3.element != 0) {
                        AdSdkFeed adSdkFeed2 = this.this$0;
                        i3 = adSdkFeed2.state_fail;
                        adSdkFeed2.ksState = i3;
                        AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.load:ks广告数量为0");
                        this.this$0.checkFinish();
                        return;
                    }
                    z = this.this$0.isStopStatistic;
                    String ksChapingYuansheng = z ? sConfig.getKsChapingYuansheng() : sConfig.getKsYuanshengheng();
                    if (Intrinsics.areEqual(ksChapingYuansheng, "")) {
                        AdSdkFeed adSdkFeed3 = this.this$0;
                        i4 = adSdkFeed3.state_fail;
                        adSdkFeed3.ksState = i4;
                        AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.load:id为空");
                        this.this$0.checkFinish();
                        return;
                    }
                    KsScene.Builder builder = new KsScene.Builder(Long.parseLong(ksChapingYuansheng));
                    AdSdkUnitUtil adSdkUnitUtil = AdSdkUnitUtil.INSTANCE;
                    final KsScene build2 = builder.width(adSdkUnitUtil.dp2px(this.this$0.getActivity(), this.this$0.getAdWidthDp())).height(adSdkUnitUtil.dp2px(this.this$0.getActivity(), this.this$0.getAdHeightDp())).adNum(intRef3.element).build();
                    KsLoadManager ksManager = AdSdk.Companion.getKsManager();
                    if (ksManager != null) {
                        ksManager.loadConfigFeedAd(build2, new KsLoadManager.FeedAdListener() { // from class: pro.dxys.ad.AdSdkFeed$load$1$onSuccess$$inlined$let$lambda$4
                            @Override // com.kwad.sdk.api.KsLoadManager.FeedAdListener
                            public void onError(int i8, String str3) {
                                int i9;
                                AdSdkFeed adSdkFeed4 = this.this$0;
                                i9 = adSdkFeed4.state_fail;
                                adSdkFeed4.ksState = i9;
                                AdSdkLogger.Companion companion2 = AdSdkLogger.Companion;
                                companion2.e("pro.dxys.ad.AdSdkFeed.load:ks信息流失败 msg:" + str3 + " code:" + i8);
                                this.this$0.checkFinish();
                            }

                            @Override // com.kwad.sdk.api.KsLoadManager.FeedAdListener
                            public void onFeedAdLoad(List<KsFeedAd> list) {
                                int i8;
                                int i9;
                                try {
                                    AdSdkFeed adSdkFeed4 = this.this$0;
                                    i9 = adSdkFeed4.state_success;
                                    adSdkFeed4.ksState = i9;
                                    this.this$0.ksAdList = list;
                                    this.this$0.checkFinish();
                                } catch (Throwable th) {
                                    AdSdkFeed adSdkFeed5 = this.this$0;
                                    i8 = adSdkFeed5.state_fail;
                                    adSdkFeed5.ksState = i8;
                                    AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.load:ks异常");
                                    th.printStackTrace();
                                }
                            }
                        });
                        return;
                    }
                    AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.load:ks未初始化");
                    AdSdkFeed.access$getAdSdkPlatformUtil$p(this.this$0).failedPlatform(C0171.f403);
                    return;
                }
                companion = AdSdkLogger.Companion;
                str = "pro.dxys.ad.AdSdkFeed.load:TTAdSdk.getAdManager()为空";
            } else {
                companion = AdSdkLogger.Companion;
                str = "pro.dxys.ad.AdSdkFeed.load:csj广告数量为0";
            }
            companion.e(str);
            AdSdkFeed adSdkFeed4 = this.this$0;
            i2 = adSdkFeed4.state_fail;
            adSdkFeed4.csjState = i2;
            if (intRef3.element != 0) {
            }
        }
    }
}
