package pro.dxys.ad;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.kuaishou.weapon.p0.C0171;
import com.qq.e.ads.nativ.MediaView;
import com.qq.e.ads.nativ.NativeUnifiedAD;
import com.qq.e.ads.nativ.NativeUnifiedADData;
import com.umeng.analytics.pro.d;
import java.util.Timer;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pro.dxys.ad.AdSdk;
import pro.dxys.ad.bean.AdSdkConfigBean;
import pro.dxys.ad.listener.OnAdSdkSplashListener;
import pro.dxys.ad.util.AdSdkBigDecimalUtil;
import pro.dxys.ad.util.AdSdkHttpUtil;
import pro.dxys.ad.util.AdSdkLogger;
import pro.dxys.ad.util.AdSdkPlatformUtil;
import pro.dxys.ad.util.AdSdkScreenUtil;
import pro.dxys.ad.util.AdSdkUnitUtil;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 d2\u00020\u0001:\u0001dB!\u0012\u0006\u0010]\u001a\u00020\\\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010O\u001a\u00020N¢\u0006\u0004\ba\u0010bB\u0019\b\u0016\u0012\u0006\u0010]\u001a\u00020\\\u0012\u0006\u0010O\u001a\u00020N¢\u0006\u0004\ba\u0010cJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\f\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\bJ\u0015\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\bR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\u001aR\u0016\u0010+\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00103\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010'R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010,R\u0018\u00108\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010 R\u0018\u00109\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010'R\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010=\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010'R\u0016\u0010>\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010,R\u0016\u0010?\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010,R\u0016\u0010@\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010E\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010,R\u0018\u0010G\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010I\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010,R\u0016\u0010K\u001a\u00020J8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010M\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010,R\u0019\u0010O\u001a\u00020N8\u0006@\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0018\u0010S\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010/R\u0018\u0010U\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010W\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010HR\u0018\u0010Y\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010[\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010'R\u0019\u0010]\u001a\u00020\\8\u0006@\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`¨\u0006e"}, d2 = {"Lpro/dxys/ad/AdSdkSF;", "", "Lpro/dxys/ad/bean/AdSdkConfigBean$Data;", "sConfig", "", "loadGdt", "(Lpro/dxys/ad/bean/AdSdkConfigBean$Data;)V", "showGdt", "()V", "gdtStartTime", "loadCsj", "showCsj", "onComplete", "", "success", "", NotificationCompat.CATEGORY_MESSAGE, "(ZLjava/lang/String;)V", "errorMsg", "platform", "failPlatform", "(Ljava/lang/String;Ljava/lang/String;)V", "load", "Landroid/view/ViewGroup;", "adContainer", "show", "(Landroid/view/ViewGroup;)V", "Landroid/view/View;", "csjAdView", "Landroid/view/View;", "Landroid/widget/RelativeLayout;", "rl_jumpParent_gdt", "Landroid/widget/RelativeLayout;", "Ljava/util/Timer;", "timer", "Ljava/util/Timer;", "Lcom/qq/e/ads/nativ/NativeUnifiedADData;", "gdtSplash", "Lcom/qq/e/ads/nativ/NativeUnifiedADData;", "Landroid/view/ViewGroup;", "getAdContainer", "()Landroid/view/ViewGroup;", "setAdContainer", "isNeedShowWhenLoad", "Z", "Landroid/widget/ImageView;", "iv_ad_gdt", "Landroid/widget/ImageView;", "", "csjAdHeightDp", "F", "csjInflateView", "", "timeRemain", "I", "sIsSplashPaused", "rl_jumpParent_csj", "rl_clickAd_csj", "Lcom/bytedance/sdk/openadsdk/TTNativeExpressAd;", "csjSplash", "Lcom/bytedance/sdk/openadsdk/TTNativeExpressAd;", "gdtInflateView", "isCalleLoad", "isLoaded", "showPlatform", "Ljava/lang/String;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "sIsNeedJumpWhenResume", "Landroid/widget/TextView;", "tv_jump_gdt", "Landroid/widget/TextView;", "isCanJumpOnComplete", "Landroid/app/Application$ActivityLifecycleCallbacks;", "mActivityLifecycleCallbacks", "Landroid/app/Application$ActivityLifecycleCallbacks;", "isShowed", "Lpro/dxys/ad/listener/OnAdSdkSplashListener;", "onLis", "Lpro/dxys/ad/listener/OnAdSdkSplashListener;", "getOnLis", "()Lpro/dxys/ad/listener/OnAdSdkSplashListener;", "iv_logo_csj", "Lcom/qq/e/ads/nativ/MediaView;", "mv_ad_gdt", "Lcom/qq/e/ads/nativ/MediaView;", "tv_jump_csj", "Lpro/dxys/ad/util/AdSdkPlatformUtil;", "mAdSdkPlatformUtil", "Lpro/dxys/ad/util/AdSdkPlatformUtil;", "rl_clickAd_gdt", "Landroid/content/Context;", d.R, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;Lpro/dxys/ad/listener/OnAdSdkSplashListener;)V", "(Landroid/content/Context;Lpro/dxys/ad/listener/OnAdSdkSplashListener;)V", "Companion", "adsdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkSF {
    public static final Companion Companion = new Companion(null);
    private ViewGroup adContainer;
    private final Context context;
    private float csjAdHeightDp;
    private View csjAdView;
    private ViewGroup csjInflateView;
    private TTNativeExpressAd csjSplash;
    private ViewGroup gdtInflateView;
    private NativeUnifiedADData gdtSplash;
    private final Handler handler;
    private boolean isCalleLoad;
    private boolean isCanJumpOnComplete;
    private boolean isLoaded;
    private boolean isNeedShowWhenLoad;
    private boolean isShowed;
    private ImageView iv_ad_gdt;
    private ImageView iv_logo_csj;
    private final Application.ActivityLifecycleCallbacks mActivityLifecycleCallbacks;
    private AdSdkPlatformUtil mAdSdkPlatformUtil;
    private MediaView mv_ad_gdt;
    private final OnAdSdkSplashListener onLis;
    private ViewGroup rl_clickAd_csj;
    private ViewGroup rl_clickAd_gdt;
    private RelativeLayout rl_jumpParent_csj;
    private RelativeLayout rl_jumpParent_gdt;
    private boolean sIsNeedJumpWhenResume;
    private boolean sIsSplashPaused;
    private String showPlatform;
    private int timeRemain;
    private Timer timer;
    private TextView tv_jump_csj;
    private TextView tv_jump_gdt;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0007"}, d2 = {"Lpro/dxys/ad/AdSdkSF$Companion;", "", "", "changeToAdBar", "()V", "cancelAdBar", "<init>", "adsdk_release"}, k = 1, mv = {1, 4, 2})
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

    public AdSdkSF(Context context, ViewGroup viewGroup, OnAdSdkSplashListener onLis) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onLis, "onLis");
        this.context = context;
        this.adContainer = viewGroup;
        this.onLis = onLis;
        this.handler = new Handler(Looper.getMainLooper());
        this.isCanJumpOnComplete = true;
        this.showPlatform = "";
        this.timeRemain = 5;
        this.mActivityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: pro.dxys.ad.AdSdkSF$mActivityLifecycleCallbacks$1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                Timer timer;
                NativeUnifiedADData nativeUnifiedADData;
                TTNativeExpressAd tTNativeExpressAd;
                Intrinsics.checkNotNullParameter(activity, "activity");
                try {
                    if (activity != AdSdkSF.this.getContext()) {
                        return;
                    }
                    timer = AdSdkSF.this.timer;
                    if (timer != null) {
                        timer.cancel();
                    }
                    AdSdkSF.this.timer = null;
                    nativeUnifiedADData = AdSdkSF.this.gdtSplash;
                    if (nativeUnifiedADData != null) {
                        nativeUnifiedADData.destroy();
                    }
                    tTNativeExpressAd = AdSdkSF.this.csjSplash;
                    if (tTNativeExpressAd != null) {
                        tTNativeExpressAd.destroy();
                    }
                    AdSdkSF.this.csjAdView = null;
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (activity == AdSdkSF.this.getContext()) {
                    AdSdkSF.this.sIsSplashPaused = true;
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                boolean z;
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (Intrinsics.areEqual(activity, AdSdkSF.this.getContext())) {
                    AdSdkSF.this.sIsSplashPaused = false;
                    z = AdSdkSF.this.sIsNeedJumpWhenResume;
                    if (!z) {
                        return;
                    }
                    AdSdkSF.this.sIsNeedJumpWhenResume = false;
                    AdSdkSF.this.onComplete();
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
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdSdkSF(Context context, OnAdSdkSplashListener onLis) {
        this(context, null, onLis);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onLis, "onLis");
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
                companion.e("pro.dxys.ad.ADSdkSF.failPlatform:mADSdkPlatformUtil为null");
            }
        } catch (Throwable th) {
            onComplete(false, "pro.dxys.ad.ADSdkSF.failPlatform:异常");
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void gdtStartTime() {
        try {
            RelativeLayout relativeLayout = this.rl_jumpParent_gdt;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            ViewGroup viewGroup = this.rl_clickAd_gdt;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            TextView textView = this.tv_jump_gdt;
            if (textView != null) {
                textView.setVisibility(0);
            }
            Timer timer = new Timer();
            this.timer = timer;
            Intrinsics.checkNotNull(timer);
            timer.schedule(new AdSdkSF$gdtStartTime$1(this), 1000L, 1000L);
        } catch (Exception e) {
            failPlatform("pro.dxys.ad.AdSdkSF.gdtStartTime:异常", "g");
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadCsj(AdSdkConfigBean.Data data) {
        try {
            this.showPlatform = "c";
            AdSdkUnitUtil adSdkUnitUtil = AdSdkUnitUtil.INSTANCE;
            Context context = this.context;
            int px2dp = adSdkUnitUtil.px2dp(context, AdSdkScreenUtil.INSTANCE.getScreenWidth(context));
            TTAdSdk.getAdManager().createAdNative(this.context).loadNativeExpressAd(new AdSlot.Builder().setCodeId(data.getCsjKaipingYuansheng()).setSupportDeepLink(true).setAdCount(1).setExpressViewAcceptedSize(px2dp, (float) AdSdkBigDecimalUtil.div$default(AdSdkBigDecimalUtil.INSTANCE, px2dp, 0.5625d, 0, 4, null)).build(), new AdSdkSF$loadCsj$1(this, data));
        } catch (Exception e) {
            failPlatform("pro.dxys.ad.AdSdkSF.loadCsj:异常", "c");
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadGdt(AdSdkConfigBean.Data data) {
        try {
            this.showPlatform = "g";
            new NativeUnifiedAD(this.context, data.getGdtKaipingYuansheng(), new AdSdkSF$loadGdt$nativeUnifiedAD$1(this, data)).loadData(1);
        } catch (Exception e) {
            failPlatform("pro.dxys.ad.ADSdkSF.loadGdt:gdt异常", "g");
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onComplete() {
        onComplete(true, "成功");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onComplete(boolean z, String str) {
        try {
            Timer timer = this.timer;
            if (timer != null) {
                timer.cancel();
            }
            this.timer = null;
            AdSdkLogger.Companion companion = AdSdkLogger.Companion;
            companion.e(str);
            if (this.sIsSplashPaused) {
                this.sIsNeedJumpWhenResume = true;
            } else if (!this.isCanJumpOnComplete) {
            } else {
                this.isCanJumpOnComplete = false;
                AdSdkPlatformUtil adSdkPlatformUtil = this.mAdSdkPlatformUtil;
                if (adSdkPlatformUtil != null) {
                    adSdkPlatformUtil.success(this.showPlatform);
                } else {
                    companion.e("pro.dxys.ad.ADSdkSF.onComplete:mADSdkPlatformUtil为空");
                }
                AdSdk.Companion.getApp().unregisterActivityLifecycleCallbacks(this.mActivityLifecycleCallbacks);
                if (!z) {
                    AdSdkHttpUtil.Companion.upload(2, 3);
                }
                this.onLis.onComplete(Boolean.valueOf(z), str);
            }
        } catch (Throwable th) {
            this.onLis.onComplete(Boolean.FALSE, "pro.dxys.ad.ADSdkSF.onComplete(boolean, java.lang.String):异常");
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCsj() {
        try {
            if (this.csjInflateView != null) {
                ViewGroup viewGroup = this.adContainer;
                if (viewGroup != null) {
                    viewGroup.post(new AdSdkSF$showCsj$$inlined$let$lambda$1(this));
                } else {
                    onComplete(false, "pro.dxys.ad.AdSdkSF.showGdt:广告容器未传入");
                }
            }
        } catch (Exception e) {
            failPlatform("pro.dxys.ad.AdSdkSF.showCsj:异常", "g");
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showGdt() {
        try {
            if (this.gdtInflateView != null) {
                final ViewGroup viewGroup = this.adContainer;
                if (viewGroup != null) {
                    viewGroup.post(new Runnable() { // from class: pro.dxys.ad.AdSdkSF$showGdt$$inlined$let$lambda$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            ImageView imageView;
                            MediaView mediaView;
                            ViewGroup viewGroup2;
                            MediaView mediaView2;
                            MediaView mediaView3;
                            MediaView mediaView4;
                            try {
                                imageView = this.iv_ad_gdt;
                                if (imageView != null) {
                                    this.gdtStartTime();
                                }
                                mediaView = this.mv_ad_gdt;
                                if (mediaView != null) {
                                    double width = viewGroup.getWidth();
                                    double height = viewGroup.getHeight();
                                    AdSdkBigDecimalUtil adSdkBigDecimalUtil = AdSdkBigDecimalUtil.INSTANCE;
                                    double div$default = AdSdkBigDecimalUtil.div$default(adSdkBigDecimalUtil, width, height, 0, 4, null);
                                    int i = (div$default > 0.5625d ? 1 : (div$default == 0.5625d ? 0 : -1));
                                    if (i != 0) {
                                        if (i < 0) {
                                            double div$default2 = AdSdkBigDecimalUtil.div$default(adSdkBigDecimalUtil, width, 0.5625d, 0, 4, null);
                                            double div$default3 = AdSdkBigDecimalUtil.div$default(adSdkBigDecimalUtil, height, div$default2, 0, 4, null);
                                            mediaView3 = this.mv_ad_gdt;
                                            Intrinsics.checkNotNull(mediaView3);
                                            mediaView3.setPivotY((float) (div$default2 / 2));
                                            mediaView4 = this.mv_ad_gdt;
                                            Intrinsics.checkNotNull(mediaView4);
                                            mediaView4.setScaleY((float) div$default3);
                                        } else if (div$default > 0.5625d) {
                                            double div$default4 = AdSdkBigDecimalUtil.div$default(adSdkBigDecimalUtil, width, adSdkBigDecimalUtil.mul(height, 0.5625d), 0, 4, null);
                                            mediaView2 = this.mv_ad_gdt;
                                            Intrinsics.checkNotNull(mediaView2);
                                            mediaView2.setScaleX((float) div$default4);
                                        }
                                    }
                                    this.gdtStartTime();
                                }
                                ViewGroup viewGroup3 = viewGroup;
                                viewGroup2 = this.gdtInflateView;
                                viewGroup3.addView(viewGroup2, new ViewGroup.LayoutParams(-1, -1));
                                this.getOnLis().onAdShow();
                            } catch (Exception e) {
                                this.failPlatform("pro.dxys.ad.AdSdkSF.showGdt:异常", "g");
                                e.printStackTrace();
                            }
                        }
                    });
                } else {
                    onComplete(false, "pro.dxys.ad.AdSdkSF.showGdt:广告容器未传入");
                }
            } else {
                failPlatform("pro.dxys.ad.AdSdkSF.show:gdtAdInflateView为null", "g");
            }
        } catch (Exception e) {
            failPlatform("pro.dxys.ad.AdSdkSF.showGdt:异常", "g");
            e.printStackTrace();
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
            companion.checkIsInitFinish(new AdSdkSF$load$1(this));
        } catch (Throwable th) {
            onComplete(false, "pro.dxys.ad.ADSdkSF.load:异常");
            th.printStackTrace();
        }
    }

    public final void setAdContainer(ViewGroup viewGroup) {
        this.adContainer = viewGroup;
    }

    public final void show() {
        try {
            if (this.isShowed) {
                this.onLis.onComplete(Boolean.FALSE, AdSdkLogger.Companion.e("pro.dxys.ad.ADSdkSF.show:一个广告对象只能show一次"));
                return;
            }
            this.isShowed = true;
            if (!this.isCalleLoad) {
                this.isNeedShowWhenLoad = true;
                load();
            } else if (!this.isLoaded) {
                this.isNeedShowWhenLoad = true;
            } else {
                String str = this.showPlatform;
                int hashCode = str.hashCode();
                if (hashCode == 99) {
                    if (!str.equals("c")) {
                        return;
                    }
                    showCsj();
                } else if (hashCode != 103) {
                    if (hashCode != 107) {
                        return;
                    }
                    str.equals(C0171.f403);
                } else if (!str.equals("g")) {
                } else {
                    showGdt();
                }
            }
        } catch (Throwable th) {
            onComplete(false, "pro.dxys.ad.ADSdkSF.show:异常");
            th.printStackTrace();
        }
    }

    public final void show(ViewGroup adContainer) {
        Intrinsics.checkNotNullParameter(adContainer, "adContainer");
        this.adContainer = adContainer;
        show();
    }
}
