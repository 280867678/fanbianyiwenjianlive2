package pro.dxys.ad;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.umeng.analytics.pro.d;
import java.util.List;
import java.util.Timer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import pro.dxys.ad.AdSdkFeed;
import pro.dxys.ad.bean.AdSdkConfigBean;
import pro.dxys.ad.listener.OnAdSdkDialogListener;
import pro.dxys.ad.listener.OnAdSdkFeedListener;
import pro.dxys.ad.listener.OnLoadAdSdkExpressListener;
import pro.dxys.ad.util.AdSdkHttpUtil;
import pro.dxys.ad.util.AdSdkLogger;
import pro.dxys.ad.util.AdSdkScreenUtil;
import pro.dxys.ad.util.AdSdkUnitUtil;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010!\u001a\u00020 \u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b5\u00106B\u001b\b\u0016\u0012\u0006\u0010(\u001a\u00020'\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b5\u00107J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0004R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0014\u001a\u00020\u00138\u0006@\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0019\u0010!\u001a\u00020 8\u0006@\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010%\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u0016\u0010&\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001fR\u0019\u0010(\u001a\u00020'8\u0006@\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\"\u0010,\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\u001f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010\"R\u0016\u00104\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010\"¨\u00068"}, d2 = {"Lpro/dxys/ad/AdSdkDialogCustom;", "Landroid/app/Dialog;", "", "initView", "()V", "addAdView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "load", "show", "dismiss", "Landroid/view/ViewGroup;", "adContainer", "Landroid/view/ViewGroup;", "Lpro/dxys/ad/AdSdkFeed$AdSdkFeedHolder;", "adHolder", "Lpro/dxys/ad/AdSdkFeed$AdSdkFeedHolder;", "Ljava/util/Timer;", "timer", "Ljava/util/Timer;", "getTimer", "()Ljava/util/Timer;", "Lpro/dxys/ad/listener/OnAdSdkDialogListener;", "onLis", "Lpro/dxys/ad/listener/OnAdSdkDialogListener;", "getOnLis", "()Lpro/dxys/ad/listener/OnAdSdkDialogListener;", "", "isShowed", "Z", "", "widthDp", "I", "getWidthDp", "()I", "isNeedShowWhenLoad", "isCalledPreload", "Landroid/app/Activity;", d.R, "Landroid/app/Activity;", "getContext", "()Landroid/app/Activity;", "isLoaded", "()Z", "setLoaded", "(Z)V", "Landroid/view/View;", "v_jump", "Landroid/view/View;", "time", "widthPx", "<init>", "(Landroid/app/Activity;ILpro/dxys/ad/listener/OnAdSdkDialogListener;)V", "(Landroid/app/Activity;Lpro/dxys/ad/listener/OnAdSdkDialogListener;)V", "adsdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkDialogCustom extends Dialog {
    private ViewGroup adContainer;
    private AdSdkFeed.AdSdkFeedHolder adHolder;
    private final Activity context;
    private boolean isCalledPreload;
    private boolean isLoaded;
    private boolean isNeedShowWhenLoad;
    private boolean isShowed;
    private final OnAdSdkDialogListener onLis;
    private int time;
    private final Timer timer;
    private View v_jump;
    private final int widthDp;
    private int widthPx;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdSdkDialogCustom(Activity context, int i, OnAdSdkDialogListener onAdSdkDialogListener) {
        super(context, R.style.adsdk_dialog);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.widthDp = i;
        this.onLis = onAdSdkDialogListener;
        this.time = 5;
        this.timer = new Timer();
        try {
            AdSdkUnitUtil adSdkUnitUtil = AdSdkUnitUtil.INSTANCE;
            this.widthPx = adSdkUnitUtil.dp2px(context, i);
            int screenWidth = AdSdkScreenUtil.INSTANCE.getScreenWidth(context);
            if (this.widthPx > screenWidth) {
                this.widthPx = screenWidth;
            }
            if (this.widthPx != 0) {
                return;
            }
            this.widthPx = screenWidth != 0 ? (int) (screenWidth * 0.9f) : adSdkUnitUtil.dp2px(context, 320.0f);
        } catch (Throwable th) {
            AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkDF2.init:异常");
            th.printStackTrace();
            this.widthPx = 720;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdSdkDialogCustom(Activity context, OnAdSdkDialogListener onAdSdkDialogListener) {
        this(context, 0, onAdSdkDialogListener);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addAdView() {
        try {
            AdSdkFeed.AdSdkFeedHolder adSdkFeedHolder = this.adHolder;
            if (adSdkFeedHolder == null) {
                return;
            }
            adSdkFeedHolder.setOnFeedListener(new OnAdSdkFeedListener() { // from class: pro.dxys.ad.AdSdkDialogCustom$addAdView$$inlined$let$lambda$1
                @Override // pro.dxys.ad.listener.OnAdSdkFeedListener
                public void onAdClick() {
                    AdSdkHttpUtil.Companion.upload(5, 2);
                    OnAdSdkDialogListener onLis = AdSdkDialogCustom.this.getOnLis();
                    if (onLis != null) {
                        onLis.onAdClick();
                    }
                }

                @Override // pro.dxys.ad.listener.OnAdSdkFeedListener
                public void onAdClose() {
                    OnAdSdkDialogListener onLis = AdSdkDialogCustom.this.getOnLis();
                    if (onLis != null) {
                        onLis.onAdClose();
                    }
                    AdSdkDialogCustom.this.dismiss();
                }

                @Override // pro.dxys.ad.listener.OnAdSdkFeedListener
                public void onAdShow() {
                }

                @Override // pro.dxys.ad.listener.OnAdSdkFeedListener
                public void onError(String str) {
                    AdSdkDialogCustom.this.dismiss();
                    AdSdkHttpUtil.Companion.upload(5, 3);
                    OnAdSdkDialogListener onLis = AdSdkDialogCustom.this.getOnLis();
                    if (onLis != null) {
                        AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                        onLis.onError(companion.e("pro.dxys.ad.listener.OnAdSdkFeedListener.onError" + str));
                    }
                }

                @Override // pro.dxys.ad.listener.OnAdSdkFeedListener
                public void onRender() {
                    boolean z;
                    try {
                        AdSdkDialogCustom.this.setLoaded(true);
                        z = AdSdkDialogCustom.this.isNeedShowWhenLoad;
                        if (z) {
                            AdSdkDialogCustom.this.show();
                        }
                        OnAdSdkDialogListener onLis = AdSdkDialogCustom.this.getOnLis();
                        if (onLis == null) {
                            return;
                        }
                        onLis.onLoaded();
                    } catch (Throwable th) {
                        AdSdkDialogCustom.this.dismiss();
                        OnAdSdkDialogListener onLis2 = AdSdkDialogCustom.this.getOnLis();
                        if (onLis2 != null) {
                            onLis2.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkDF2.addAdView:异常"));
                        }
                        th.printStackTrace();
                    }
                }
            });
            adSdkFeedHolder.render();
        } catch (Throwable th) {
            dismiss();
            OnAdSdkDialogListener onAdSdkDialogListener = this.onLis;
            if (onAdSdkDialogListener != null) {
                onAdSdkDialogListener.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkDF2.addAdView:异常"));
            }
            th.printStackTrace();
        }
    }

    private final void initView() {
        try {
            View inflate = View.inflate(this.context, R.layout.adsdk_dialog2, null);
            setCancelable(false);
            requestWindowFeature(1);
            Window it = getWindow();
            if (it == null) {
                return;
            }
            it.setGravity(17);
            it.setContentView(inflate);
            it.setBackgroundDrawable(null);
            it.setLayout(this.widthPx, -2);
            Intrinsics.checkNotNullExpressionValue(it, "it");
            it.getDecorView().setPadding(0, 0, 0, 0);
        } catch (Throwable th) {
            dismiss();
            OnAdSdkDialogListener onAdSdkDialogListener = this.onLis;
            if (onAdSdkDialogListener != null) {
                onAdSdkDialogListener.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkDF2.initView:异常"));
            }
            th.printStackTrace();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.timer.cancel();
        this.isNeedShowWhenLoad = false;
        this.isLoaded = false;
        this.isCalledPreload = false;
        this.time = 5;
    }

    @Override // android.app.Dialog
    public final Activity getContext() {
        return this.context;
    }

    public final OnAdSdkDialogListener getOnLis() {
        return this.onLis;
    }

    public final Timer getTimer() {
        return this.timer;
    }

    public final int getWidthDp() {
        return this.widthDp;
    }

    public final boolean isLoaded() {
        return this.isLoaded;
    }

    public final void load() {
        try {
            this.isCalledPreload = true;
            Activity activity = this.context;
            AdSdkFeed adSdkFeed = new AdSdkFeed(activity, 1, AdSdkUnitUtil.INSTANCE.px2dp(activity, this.widthPx), new OnLoadAdSdkExpressListener() { // from class: pro.dxys.ad.AdSdkDialogCustom$load$adSdkFeed$1
                @Override // pro.dxys.ad.listener.OnLoadAdSdkExpressListener
                public void onError(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    AdSdkHttpUtil.Companion.upload(5, 3);
                    OnAdSdkDialogListener onLis = AdSdkDialogCustom.this.getOnLis();
                    if (onLis != null) {
                        onLis.onError(AdSdkLogger.Companion.e(msg));
                    }
                    AdSdkDialogCustom.this.dismiss();
                }

                @Override // pro.dxys.ad.listener.OnLoadAdSdkExpressListener
                public void onLoaded(List<AdSdkFeed.AdSdkFeedHolder> list) {
                    try {
                        if (list != null) {
                            AdSdkDialogCustom.this.adHolder = list.get(0);
                            AdSdkDialogCustom.this.addAdView();
                        } else {
                            AdSdkHttpUtil.Companion.upload(5, 3);
                            AdSdkDialogCustom.this.dismiss();
                            OnAdSdkDialogListener onLis = AdSdkDialogCustom.this.getOnLis();
                            if (onLis != null) {
                                onLis.onError(AdSdkLogger.Companion.e("pro.dxys.ad.listener.OnLoadAdSdkExpressListener.onLoaded:加载失败"));
                            }
                        }
                    } catch (Throwable th) {
                        AdSdkDialogCustom.this.dismiss();
                        OnAdSdkDialogListener onLis2 = AdSdkDialogCustom.this.getOnLis();
                        if (onLis2 != null) {
                            onLis2.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkDF2.load:异常"));
                        }
                        th.printStackTrace();
                    }
                }
            });
            adSdkFeed.stopStatistic();
            adSdkFeed.load();
        } catch (Throwable th) {
            dismiss();
            OnAdSdkDialogListener onAdSdkDialogListener = this.onLis;
            if (onAdSdkDialogListener != null) {
                onAdSdkDialogListener.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkDF2.load:异常"));
            }
            th.printStackTrace();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        AdSdkFeed.AdSdkFeedHolder adSdkFeedHolder;
        super.onCreate(bundle);
        try {
            initView();
            View findViewById = findViewById(R.id.adContainer);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.adContainer)");
            this.adContainer = (ViewGroup) findViewById;
            View findViewById2 = findViewById(R.id.v_jump);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(R.id.v_jump)");
            this.v_jump = findViewById2;
            AdSdkConfigBean.Data sConfig = AdSdk.Companion.getSConfig();
            if (sConfig != null) {
                View view = this.v_jump;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("v_jump");
                }
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                AdSdkUnitUtil adSdkUnitUtil = AdSdkUnitUtil.INSTANCE;
                layoutParams.width = adSdkUnitUtil.dp2px(this.context, sConfig.getDaxiaoTanchuangX());
                View view2 = this.v_jump;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("v_jump");
                }
                view2.getLayoutParams().height = adSdkUnitUtil.dp2px(this.context, sConfig.getDaxiaoTanchuangX());
            }
            View view3 = this.v_jump;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v_jump");
            }
            view3.setOnClickListener(new View.OnClickListener() { // from class: pro.dxys.ad.AdSdkDialogCustom$onCreate$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    AdSdkDialogCustom.this.dismiss();
                    OnAdSdkDialogListener onLis = AdSdkDialogCustom.this.getOnLis();
                    if (onLis != null) {
                        onLis.onAdClose();
                    }
                }
            });
            if (!this.isLoaded || (adSdkFeedHolder = this.adHolder) == null) {
                return;
            }
            ViewGroup viewGroup = this.adContainer;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adContainer");
            }
            viewGroup.addView(adSdkFeedHolder.getView());
            AdSdkHttpUtil.Companion.upload(5, 1);
            OnAdSdkDialogListener onAdSdkDialogListener = this.onLis;
            if (onAdSdkDialogListener == null) {
                return;
            }
            onAdSdkDialogListener.onAdShow();
        } catch (Throwable th) {
            OnAdSdkDialogListener onAdSdkDialogListener2 = this.onLis;
            if (onAdSdkDialogListener2 != null) {
                onAdSdkDialogListener2.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkDF2.onCreate:异常"));
            }
            th.printStackTrace();
        }
    }

    public final void setLoaded(boolean z) {
        this.isLoaded = z;
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            if (this.isShowed) {
                OnAdSdkDialogListener onAdSdkDialogListener = this.onLis;
                if (onAdSdkDialogListener == null) {
                    return;
                }
                onAdSdkDialogListener.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdsdkDialog1.show:一个广告对象只能show一次"));
            } else if (!this.isCalledPreload) {
                this.isNeedShowWhenLoad = true;
                load();
            } else if (!this.isLoaded) {
                this.isNeedShowWhenLoad = true;
            } else {
                this.isShowed = true;
                super.show();
            }
        } catch (Throwable th) {
            dismiss();
            OnAdSdkDialogListener onAdSdkDialogListener2 = this.onLis;
            if (onAdSdkDialogListener2 != null) {
                onAdSdkDialogListener2.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkDF2.show:异常"));
            }
            th.printStackTrace();
        }
    }
}
