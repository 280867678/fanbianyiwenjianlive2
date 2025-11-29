package pro.dxys.ad;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTSplashAd;
import com.kuaishou.weapon.p0.C0171;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.KsSplashScreenAd;
import com.qq.e.ads.splash.SplashAD;
import com.qq.e.ads.splash.SplashADListener;
import com.qq.e.comm.compliance.DownloadConfirmCallBack;
import com.qq.e.comm.compliance.DownloadConfirmListener;
import com.qq.e.comm.util.AdError;
import com.umeng.analytics.pro.d;
import java.util.Timer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pro.dxys.ad.AdSdk;
import pro.dxys.ad.bean.AdSdkConfigBean;
import pro.dxys.ad.confirm.AdSdkDownloadApkConfirmDialogWebView;
import pro.dxys.ad.listener.OnAdSdkSplashListener;
import pro.dxys.ad.util.AdSdkHttpUtil;
import pro.dxys.ad.util.AdSdkLogger;
import pro.dxys.ad.util.AdSdkPlatformUtil;
import pro.dxys.ad.util.AdSdkUnitUtil;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 Z2\u00020\u0001:\u0001ZB!\u0012\u0006\u00104\u001a\u000203\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bX\u0010YJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J/\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0010\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0011J\u000f\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0011J\u001d\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u0011J\u0015\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\r\u0010\"\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010\u0011R\u0016\u0010$\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010&\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010%R\u0016\u0010'\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010%R\u0016\u0010-\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010%R\u0019\u00104\u001a\u0002038\u0006@\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R$\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010#R\u0019\u0010@\u001a\u00020?8\u0006@\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0016\u0010D\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010(R\u0016\u0010E\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010%R\u0018\u0010G\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010I\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010%R\u0016\u0010J\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010%R\u0016\u0010K\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010(R\u0018\u0010L\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u00101R\u0018\u0010N\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010P\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010(R\u0016\u0010R\u001a\u00020Q8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010%R\u0018\u0010V\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010W¨\u0006["}, d2 = {"Lpro/dxys/ad/AdSdkS;", "", "Lpro/dxys/ad/bean/AdSdkConfigBean$Data;", "sConfig", "", "loadGdt", "(Lpro/dxys/ad/bean/AdSdkConfigBean$Data;)V", "loadCsj", "Lcom/bytedance/sdk/openadsdk/TTAdManager;", "ttAdManager", "", "widthPx", "heightPx", "loadCsjWithSize", "(Lcom/bytedance/sdk/openadsdk/TTAdManager;Lpro/dxys/ad/bean/AdSdkConfigBean$Data;II)V", "loadKs", "onComplete", "()V", "", "success", "", NotificationCompat.CATEGORY_MESSAGE, "(ZLjava/lang/String;)V", "errorMsg", "platform", "failPlatform", "(Ljava/lang/String;Ljava/lang/String;)V", "showCsj", "showKs", "loadWithSize", "(II)V", "load", "Landroid/view/ViewGroup;", "adContainer", "show", "(Landroid/view/ViewGroup;)V", "isNeedShowWhenLoad", "Z", "isLoaded", "csjTime", "I", "Lpro/dxys/ad/util/AdSdkPlatformUtil;", "mAdSdkPlatformUtil", "Lpro/dxys/ad/util/AdSdkPlatformUtil;", "isCanJumpOnComplete", "showPlatform", "Ljava/lang/String;", "Ljava/util/Timer;", "ksSplashTimer", "Ljava/util/Timer;", "sIsNeedJumpWhenResume", "Landroid/content/Context;", d.R, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Landroid/view/ViewGroup;", "getAdContainer", "()Landroid/view/ViewGroup;", "setAdContainer", "Lpro/dxys/ad/listener/OnAdSdkSplashListener;", "onLis", "Lpro/dxys/ad/listener/OnAdSdkSplashListener;", "getOnLis", "()Lpro/dxys/ad/listener/OnAdSdkSplashListener;", "ksTime", "sIsSplashPaused", "Lcom/qq/e/ads/splash/SplashAD;", "gdtSplash", "Lcom/qq/e/ads/splash/SplashAD;", "isShowed", "isCalleLoad", "loadWithSize_width", "csjSplashTimer", "Lcom/kwad/sdk/api/KsSplashScreenAd;", "ksSplash", "Lcom/kwad/sdk/api/KsSplashScreenAd;", "loadWithSize_height", "Landroid/app/Application$ActivityLifecycleCallbacks;", "mActivityLifecycleCallbacks", "Landroid/app/Application$ActivityLifecycleCallbacks;", "isAutoShow", "Lcom/bytedance/sdk/openadsdk/TTSplashAd;", "csjSplashAd", "Lcom/bytedance/sdk/openadsdk/TTSplashAd;", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;Lpro/dxys/ad/listener/OnAdSdkSplashListener;)V", "Companion", "adsdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkS {
    public static final Companion Companion = new Companion(null);
    private ViewGroup adContainer;
    private final Context context;
    private TTSplashAd csjSplashAd;
    private Timer csjSplashTimer;
    private SplashAD gdtSplash;
    private boolean isAutoShow;
    private boolean isCalleLoad;
    private boolean isLoaded;
    private boolean isNeedShowWhenLoad;
    private boolean isShowed;
    private KsSplashScreenAd ksSplash;
    private Timer ksSplashTimer;
    private int loadWithSize_height;
    private int loadWithSize_width;
    private AdSdkPlatformUtil mAdSdkPlatformUtil;
    private final OnAdSdkSplashListener onLis;
    private boolean sIsNeedJumpWhenResume;
    private boolean sIsSplashPaused;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private int csjTime = 5;
    private int ksTime = 5;
    private boolean isCanJumpOnComplete = true;
    private String showPlatform = "";
    private final Application.ActivityLifecycleCallbacks mActivityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: pro.dxys.ad.AdSdkS$mActivityLifecycleCallbacks$1
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Timer timer;
            Timer timer2;
            Intrinsics.checkNotNullParameter(activity, "activity");
            try {
                if (activity != AdSdkS.this.getContext()) {
                    return;
                }
                timer = AdSdkS.this.csjSplashTimer;
                if (timer != null) {
                    timer.cancel();
                }
                AdSdkS.this.csjSplashTimer = null;
                timer2 = AdSdkS.this.ksSplashTimer;
                if (timer2 != null) {
                    timer2.cancel();
                }
                AdSdkS.this.ksSplashTimer = null;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (activity == AdSdkS.this.getContext()) {
                AdSdkS.this.sIsSplashPaused = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            boolean z;
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (Intrinsics.areEqual(activity, AdSdkS.this.getContext())) {
                AdSdkS.this.sIsSplashPaused = false;
                z = AdSdkS.this.sIsNeedJumpWhenResume;
                if (!z) {
                    return;
                }
                AdSdkS.this.sIsNeedJumpWhenResume = false;
                AdSdkS.this.onComplete();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }
    };

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0007"}, d2 = {"Lpro/dxys/ad/AdSdkS$Companion;", "", "", "changeToAdBar", "()V", "cancelAdBar", "<init>", "adsdk_release"}, k = 1, mv = {1, 4, 2})
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void cancelAdBar() {
            AdSdkConfigBean.Data sConfig = AdSdk.Companion.getSConfig();
            if (sConfig != null) {
                sConfig.setKaiPingLeiXing(1);
            }
        }

        @JvmStatic
        public final void changeToAdBar() {
            AdSdkConfigBean.Data sConfig = AdSdk.Companion.getSConfig();
            if (sConfig != null) {
                sConfig.setKaiPingLeiXing(2);
            }
        }
    }

    public AdSdkS(Context context, ViewGroup viewGroup, OnAdSdkSplashListener onLis) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onLis, "onLis");
        this.context = context;
        this.adContainer = viewGroup;
        this.onLis = onLis;
    }

    @JvmStatic
    public static final void cancelAdBar() {
        Companion.cancelAdBar();
    }

    @JvmStatic
    public static final void changeToAdBar() {
        Companion.changeToAdBar();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void failPlatform(String str, String str2) {
        try {
            AdSdkLogger.Companion companion = AdSdkLogger.Companion;
            companion.e(str);
            AdSdkPlatformUtil adSdkPlatformUtil = this.mAdSdkPlatformUtil;
            if (adSdkPlatformUtil != null) {
                adSdkPlatformUtil.failedPlatform(str2);
            } else {
                companion.e("pro.dxys.ad.ADSdkS.failPlatform:mADSdkPlatformUtil为null");
            }
        } catch (Throwable th) {
            onComplete(false, "pro.dxys.ad.ADSdkS.failPlatform:异常");
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadCsj(final AdSdkConfigBean.Data data) {
        int i;
        try {
            this.showPlatform = "c";
            final TTAdManager adManager = TTAdSdk.getAdManager();
            if (adManager != null) {
                int i2 = this.loadWithSize_width;
                if (i2 == 0 || (i = this.loadWithSize_height) == 0) {
                    ViewGroup viewGroup = this.adContainer;
                    if (viewGroup != null) {
                        viewGroup.post(new Runnable() { // from class: pro.dxys.ad.AdSdkS$loadCsj$$inlined$let$lambda$1
                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewGroup adContainer = this.getAdContainer();
                                if (adContainer == null) {
                                    this.onComplete(false, "pro.dxys.ad.AdSdkS.loadCsj:load时未传入广告容器,且未传入宽高");
                                    return;
                                }
                                try {
                                    if (adContainer.getVisibility() == 0) {
                                        this.loadCsjWithSize(TTAdManager.this, data, adContainer.getWidth(), adContainer.getHeight());
                                    } else {
                                        this.onComplete(false, "pro.dxys.ad.AdSdkS.loadCsj:load时广告容器不可见，且未传入宽高");
                                    }
                                } catch (Throwable th) {
                                    this.failPlatform("pro.dxys.ad.ADSdkS.loadCsj:csj异常", "c");
                                    th.printStackTrace();
                                }
                            }
                        });
                    } else {
                        onComplete(false, "pro.dxys.ad.AdSdkS.loadCsj:load时未传入广告容器,且未传入宽高");
                    }
                } else {
                    loadCsjWithSize(adManager, data, i2, i);
                }
            } else {
                failPlatform("pro.dxys.ad.ADSdkS.loadCsj:csj未初始化", "c");
            }
        } catch (Throwable th) {
            failPlatform("pro.dxys.ad.ADSdkS.loadCsj:csj异常", "c");
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadCsjWithSize(TTAdManager tTAdManager, AdSdkConfigBean.Data data, int i, int i2) {
        TTAdNative createAdNative = tTAdManager.createAdNative(this.context);
        AdSdkUnitUtil adSdkUnitUtil = AdSdkUnitUtil.INSTANCE;
        createAdNative.loadSplashAd(new AdSlot.Builder().setCodeId(data.getCsjKaiping()).setImageAcceptedSize(i, i2).setExpressViewAcceptedSize(adSdkUnitUtil.px2dp(this.context, i), adSdkUnitUtil.px2dp(this.context, i2)).build(), new AdSdkS$loadCsjWithSize$1(this), 5000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadGdt(AdSdkConfigBean.Data data) {
        try {
            this.showPlatform = "g";
            SplashAD splashAD = new SplashAD(this.context, data.getGdtKaipingid(), new SplashADListener() { // from class: pro.dxys.ad.AdSdkS$loadGdt$1
                @Override // com.qq.e.ads.splash.SplashADListener
                public void onADClicked() {
                    try {
                        AdSdkHttpUtil.Companion.upload(1, 2);
                        AdSdkS.this.getOnLis().onAdClick();
                    } catch (Throwable th) {
                        ViewGroup adContainer = AdSdkS.this.getAdContainer();
                        if (adContainer != null) {
                            adContainer.removeAllViews();
                        }
                        AdSdkS.this.failPlatform("pro.dxys.ad.ADSdkS.loadGdt:gdt异常", "g");
                        th.printStackTrace();
                    }
                }

                @Override // com.qq.e.ads.splash.SplashADListener
                public void onADDismissed() {
                    try {
                        AdSdkS.this.onComplete(true, "");
                    } catch (Throwable th) {
                        ViewGroup adContainer = AdSdkS.this.getAdContainer();
                        if (adContainer != null) {
                            adContainer.removeAllViews();
                        }
                        AdSdkS.this.failPlatform("pro.dxys.ad.ADSdkS.loadGdt:gdt异常", "g");
                        th.printStackTrace();
                    }
                }

                @Override // com.qq.e.ads.splash.SplashADListener
                public void onADExposure() {
                    try {
                        AdSdkHttpUtil.Companion.upload(1, 1);
                        AdSdkS.this.getOnLis().onAdShow();
                    } catch (Throwable th) {
                        ViewGroup adContainer = AdSdkS.this.getAdContainer();
                        if (adContainer != null) {
                            adContainer.removeAllViews();
                        }
                        AdSdkS.this.failPlatform("pro.dxys.ad.ADSdkS.loadGdt:gdt异常", "g");
                        th.printStackTrace();
                    }
                }

                /* JADX WARN: Code restructure failed: missing block: B:5:0x000a, code lost:
                    r4 = r2.this$0.gdtSplash;
                 */
                @Override // com.qq.e.ads.splash.SplashADListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onADLoaded(long j) {
                    boolean z;
                    SplashAD splashAD2;
                    SplashAD splashAD3;
                    try {
                        if (AdSdk.Companion.isOpenDownloadConfirm() && splashAD3 != null) {
                            splashAD3.setDownloadConfirmListener(new DownloadConfirmListener() { // from class: pro.dxys.ad.AdSdkS$loadGdt$1$onADLoaded$1
                                @Override // com.qq.e.comm.compliance.DownloadConfirmListener
                                public void onDownloadConfirm(Activity activity, int i, String str, DownloadConfirmCallBack downloadConfirmCallBack) {
                                    new AdSdkDownloadApkConfirmDialogWebView(activity, i, str, downloadConfirmCallBack).show();
                                }
                            });
                        }
                        AdSdkS.this.isLoaded = true;
                        z = AdSdkS.this.isNeedShowWhenLoad;
                        if (z) {
                            splashAD2 = AdSdkS.this.gdtSplash;
                            if (splashAD2 != null) {
                                splashAD2.showAd(AdSdkS.this.getAdContainer());
                            } else {
                                ViewGroup adContainer = AdSdkS.this.getAdContainer();
                                if (adContainer != null) {
                                    adContainer.removeAllViews();
                                }
                                AdSdkS.this.failPlatform("pro.dxys.ad.ADSdkS.loadGdt:gdt加载完成后展示时未初始化", "g");
                            }
                        }
                        AdSdkS.this.getOnLis().onAdLoaded();
                    } catch (Throwable th) {
                        ViewGroup adContainer2 = AdSdkS.this.getAdContainer();
                        if (adContainer2 != null) {
                            adContainer2.removeAllViews();
                        }
                        AdSdkS.this.failPlatform("pro.dxys.ad.ADSdkS.loadGdt:gdt异常", "g");
                        th.printStackTrace();
                    }
                }

                @Override // com.qq.e.ads.splash.SplashADListener
                public void onADPresent() {
                }

                @Override // com.qq.e.ads.splash.SplashADListener
                public void onADTick(long j) {
                }

                @Override // com.qq.e.ads.splash.SplashADListener
                public void onNoAD(AdError adError) {
                    try {
                        ViewGroup adContainer = AdSdkS.this.getAdContainer();
                        if (adContainer != null) {
                            adContainer.removeAllViews();
                        }
                        AdSdkS adSdkS = AdSdkS.this;
                        StringBuilder sb = new StringBuilder();
                        sb.append("pro.dxys.ad.ADSdkS.loadGdt:gdt开屏广告失败:code:");
                        String str = null;
                        sb.append(adError != null ? Integer.valueOf(adError.getErrorCode()) : null);
                        sb.append("  msg:");
                        if (adError != null) {
                            str = adError.getErrorMsg();
                        }
                        sb.append(str);
                        adSdkS.failPlatform(sb.toString(), "g");
                    } catch (Throwable th) {
                        AdSdkS.this.failPlatform("pro.dxys.ad.ADSdkS.loadGdt:gdt异常", "g");
                        th.printStackTrace();
                    }
                }
            }, 5000);
            this.gdtSplash = splashAD;
            if (this.isAutoShow) {
                splashAD.fetchAndShowIn(this.adContainer);
            } else {
                splashAD.fetchAdOnly();
            }
        } catch (Throwable th) {
            failPlatform("pro.dxys.ad.ADSdkS.loadGdt:gdt异常", "g");
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadKs(AdSdkConfigBean.Data data) {
        try {
            this.showPlatform = C0171.f403;
            if (Intrinsics.areEqual(data.getKsKaiping(), "")) {
                failPlatform("pro.dxys.ad.ADSdkS.loadKs:ksSplash失败:id为空", C0171.f403);
            }
            final KsScene build = new KsScene.Builder(Long.parseLong(data.getKsKaiping())).needShowMiniWindow(false).build();
            KsLoadManager ksManager = AdSdk.Companion.getKsManager();
            if (ksManager != null) {
                ksManager.loadSplashScreenAd(build, new KsLoadManager.SplashScreenAdListener() { // from class: pro.dxys.ad.AdSdkS$loadKs$$inlined$let$lambda$1
                    @Override // com.kwad.sdk.api.KsLoadManager.SplashScreenAdListener
                    public void onError(int i, String str) {
                        AdSdkS adSdkS = AdSdkS.this;
                        adSdkS.failPlatform("pro.dxys.ad.ADSdkS.loadKs:ksSplash失败:msg:" + str + " code:" + i, C0171.f403);
                    }

                    @Override // com.kwad.sdk.api.KsLoadManager.SplashScreenAdListener
                    public void onRequestResult(int i) {
                    }

                    @Override // com.kwad.sdk.api.KsLoadManager.SplashScreenAdListener
                    public void onSplashScreenAdLoad(KsSplashScreenAd ksSplashScreenAd) {
                        boolean z;
                        try {
                            AdSdkS.this.isLoaded = true;
                            AdSdkS.this.ksSplash = ksSplashScreenAd;
                            z = AdSdkS.this.isNeedShowWhenLoad;
                            if (z) {
                                AdSdkS.this.showKs();
                            }
                            AdSdkS.this.getOnLis().onAdLoaded();
                        } catch (Throwable th) {
                            AdSdkS.this.failPlatform("pro.dxys.ad.ADSdkS.loadKs:ks异常", C0171.f403);
                            th.printStackTrace();
                        }
                    }
                });
            } else {
                failPlatform("pro.dxys.ad.ADSdkS.loadKs:ks未初始化", C0171.f403);
            }
        } catch (Throwable th) {
            failPlatform("pro.dxys.ad.ADSdkS.loadKs:ks异常", C0171.f403);
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onComplete() {
        onComplete(true, "成功");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onComplete(boolean z, String str) {
        try {
            AdSdkLogger.Companion companion = AdSdkLogger.Companion;
            companion.e(str);
            Timer timer = this.csjSplashTimer;
            if (timer != null) {
                timer.cancel();
            }
            this.csjSplashTimer = null;
            Timer timer2 = this.ksSplashTimer;
            if (timer2 != null) {
                timer2.cancel();
            }
            this.ksSplashTimer = null;
            if (this.sIsSplashPaused) {
                this.sIsNeedJumpWhenResume = true;
            } else if (!this.isCanJumpOnComplete) {
            } else {
                this.isCanJumpOnComplete = false;
                AdSdkPlatformUtil adSdkPlatformUtil = this.mAdSdkPlatformUtil;
                if (adSdkPlatformUtil != null) {
                    adSdkPlatformUtil.success(this.showPlatform);
                } else {
                    companion.e("pro.dxys.ad.ADSdkS.onComplete:mADSdkPlatformUtil为空");
                }
                AdSdk.Companion.getApp().unregisterActivityLifecycleCallbacks(this.mActivityLifecycleCallbacks);
                if (!z) {
                    AdSdkHttpUtil.Companion.upload(1, 3);
                }
                this.onLis.onComplete(Boolean.valueOf(z), str);
            }
        } catch (Throwable th) {
            this.onLis.onComplete(Boolean.FALSE, "pro.dxys.ad.ADSdkS.onComplete(boolean, java.lang.String):异常");
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCsj() {
        Unit unit;
        try {
            TTSplashAd tTSplashAd = this.csjSplashAd;
            if (tTSplashAd == null) {
                return;
            }
            if (AdSdk.Companion.getSConfig() != null) {
                ViewGroup viewGroup = this.adContainer;
                if (viewGroup != null) {
                    viewGroup.removeAllViews();
                } else {
                    AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkS.showCsj.广告容器为空");
                }
                ViewGroup viewGroup2 = this.adContainer;
                if (viewGroup2 != null) {
                    viewGroup2.addView(tTSplashAd.getSplashView());
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit != null) {
                    return;
                }
            }
            AdSdkLogger.Companion.e("pro.dxys.ad.ADSdkS.csjShow:ADSdk.sConfig为空");
        } catch (Throwable th) {
            failPlatform("pro.dxys.ad.ADSdkS.csjShow:异常", "c");
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void showKs() {
        Object e;
        try {
            if (AdSdk.Companion.getSConfig() != null) {
                KsSplashScreenAd ksSplashScreenAd = this.ksSplash;
                if (ksSplashScreenAd != null) {
                    View view = ksSplashScreenAd.getView(this.context, new KsSplashScreenAd.SplashScreenAdInteractionListener() { // from class: pro.dxys.ad.AdSdkS$showKs$$inlined$let$lambda$1
                        @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                        public void onAdClicked() {
                            AdSdkHttpUtil.Companion.upload(1, 2);
                            AdSdkS.this.getOnLis().onAdClick();
                        }

                        @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                        public void onAdShowEnd() {
                            AdSdkS.this.onComplete();
                        }

                        @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                        public void onAdShowError(int i, String str) {
                            AdSdkS adSdkS = AdSdkS.this;
                            adSdkS.failPlatform("pro.dxys.ad.ADSdkS.ksShow:ksSplash失败:msg:" + str + " code:" + i, C0171.f403);
                        }

                        @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                        public void onAdShowStart() {
                            AdSdkHttpUtil.Companion.upload(1, 1);
                            AdSdkS.this.getOnLis().onAdShow();
                        }

                        @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                        public void onDownloadTipsDialogCancel() {
                        }

                        @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                        public void onDownloadTipsDialogDismiss() {
                        }

                        @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                        public void onDownloadTipsDialogShow() {
                        }

                        @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                        public void onSkippedAd() {
                            AdSdkS.this.onComplete();
                        }
                    });
                    ViewGroup viewGroup = this.adContainer;
                    if (viewGroup != null) {
                        viewGroup.removeAllViews();
                    }
                    ViewGroup viewGroup2 = this.adContainer;
                    if (viewGroup2 != null) {
                        viewGroup2.addView(view, new ViewGroup.LayoutParams(-1, -1));
                        e = Unit.INSTANCE;
                    } else {
                        e = null;
                    }
                    if (e != null) {
                        if (e != null) {
                            return;
                        }
                    }
                }
                e = AdSdkLogger.Companion.e("pro.dxys.ad.ADSdkS.ksShow:ksSplash为空");
                if (e != null) {
                }
            }
            AdSdkLogger.Companion.e("pro.dxys.ad.ADSdkS.ksShow:ADSdk.sConfig为空");
        } catch (Throwable th) {
            onComplete(false, "pro.dxys.ad.ADSdkS.ksShow:异常");
            th.printStackTrace();
        }
    }

    public final ViewGroup getAdContainer() {
        return this.adContainer;
    }

    public final Context getContext() {
        return this.context;
    }

    public final OnAdSdkSplashListener getOnLis() {
        return this.onLis;
    }

    public final void load() {
        try {
            this.isCalleLoad = true;
            this.isLoaded = false;
            AdSdk.Companion companion = AdSdk.Companion;
            companion.getApp().registerActivityLifecycleCallbacks(this.mActivityLifecycleCallbacks);
            companion.checkIsInitFinish(new AdSdkS$load$1(this));
        } catch (Throwable th) {
            onComplete(false, "pro.dxys.ad.ADSdkS.load:异常");
            th.printStackTrace();
        }
    }

    public final void loadWithSize(int i, int i2) {
        this.loadWithSize_width = i;
        this.loadWithSize_height = i2;
        load();
    }

    public final void setAdContainer(ViewGroup viewGroup) {
        this.adContainer = viewGroup;
    }

    public final void show() {
        String str;
        try {
            if (this.isShowed) {
                this.onLis.onComplete(Boolean.FALSE, AdSdkLogger.Companion.e("pro.dxys.ad.ADSdkS.show:一个广告对象只能show一次"));
                return;
            }
            this.isShowed = true;
            if (!this.isCalleLoad) {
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
                    showCsj();
                } else if (hashCode != 103) {
                    if (hashCode != 107 || !str2.equals(C0171.f403)) {
                        return;
                    }
                    showKs();
                } else if (!str2.equals("g")) {
                } else {
                    ViewGroup viewGroup = this.adContainer;
                    if (viewGroup != null) {
                        SplashAD splashAD = this.gdtSplash;
                        if (splashAD != null) {
                            splashAD.showAd(viewGroup);
                            return;
                        }
                        str = "pro.dxys.ad.ADSdkS.show:gdt展示时未初始化";
                    } else {
                        str = "pro.dxys.ad.ADSdkS.show:gdtContainer为null";
                    }
                    failPlatform(str, "g");
                }
            }
        } catch (Throwable th) {
            onComplete(false, "pro.dxys.ad.ADSdkS.show:异常");
            th.printStackTrace();
        }
    }

    public final void show(ViewGroup adContainer) {
        Intrinsics.checkNotNullParameter(adContainer, "adContainer");
        this.adContainer = adContainer;
        show();
    }
}
