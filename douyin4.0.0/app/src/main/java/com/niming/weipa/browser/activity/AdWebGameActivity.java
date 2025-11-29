package com.niming.weipa.browser.activity;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.DownloadManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.alipay.sdk.p113a.C1634a;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huxq17.floatball.libarary.MyFloatBallManager;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.model.Response;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.browser.utils.AndroidInterface;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.game.MyWalterActivity;
import com.niming.weipa.p298ui.game.wiget.NumberProgressBar;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import me.jessyan.autosize.internal.CancelAdapt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ren.yale.android.cachewebviewlib.WebViewCacheInterceptorInst;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: AdWebGameActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0001JB\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J \u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\b\u0010\u001e\u001a\u00020\bH\u0016J\b\u0010\u001f\u001a\u00020\u0018H\u0002J\b\u0010 \u001a\u00020\u0018H\u0002J\b\u0010!\u001a\u00020\u0018H\u0002J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u0018H\u0002J\b\u0010%\u001a\u00020\u0018H\u0002J\b\u0010&\u001a\u00020\u0018H\u0002J\u0012\u0010'\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u000e\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020,J\"\u0010-\u001a\u00020\u00182\u0006\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020#2\b\u00100\u001a\u0004\u0018\u000101H\u0014J\"\u00102\u001a\u00020\u00182\u0006\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020#2\b\u00103\u001a\u0004\u0018\u000101H\u0003J\b\u00104\u001a\u00020\u0018H\u0016J\b\u00105\u001a\u00020\u0018H\u0016J\b\u00106\u001a\u00020\u0018H\u0016J\b\u00107\u001a\u00020\u0018H\u0016J\u0010\u00108\u001a\u00020\u00182\u0006\u0010(\u001a\u00020)H\u0014J\b\u00109\u001a\u00020\u0018H\u0014J\u0010\u0010:\u001a\u00020\u00182\u0006\u0010;\u001a\u00020)H\u0014J\b\u0010<\u001a\u00020\u0018H\u0002J\b\u0010=\u001a\u00020\u0018H\u0002J\b\u0010>\u001a\u00020\u0018H\u0002J\b\u0010?\u001a\u00020\u0018H\u0002J\b\u0010@\u001a\u00020\u0018H\u0002J\u0010\u0010A\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J\u001a\u0010B\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00052\b\u0010C\u001a\u0004\u0018\u00010DH\u0002J\u0010\u0010E\u001a\u00020\b2\u0006\u0010F\u001a\u00020\u0005H\u0002J\u0012\u0010G\u001a\u00020\u00182\b\u0010H\u001a\u0004\u0018\u00010IH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0016\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006K"}, m3940d2 = {"Lcom/niming/weipa/browser/activity/AdWebGameActivity;", "Lcom/niming/weipa/base/BaseActivity;", "Lme/jessyan/autosize/internal/CancelAdapt;", "()V", "balance", "", "currentBalance", "isChace", "", "isPlayFlag", "()Z", "setPlayFlag", "(Z)V", "isfull", NotificationCompat.f4173aq, "Ljava/util/concurrent/ScheduledExecutorService;", "showTitle", "stringExtra", "uploadMessage", "Landroid/webkit/ValueCallback;", "Landroid/net/Uri;", "uploadMessageAboveL", "", "destroyWebView2", "", "downloadByBrowser", "url", "downloadBySystem", "contentDisposition", "mimeType", "enableSlideClose", "exitGame", "gameActionExit", "gameActionPing", "getViewRes", "", "initCountDownTimer", "initFloatBall", "initSettings", "initView", "savedInstanceState", "Landroid/os/Bundle;", "isWxInstall", "context", "Landroid/content/Context;", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onActivityResultAboveL", "intent", "onAttachedToWindow", "onBackPressed", "onDestroy", "onDetachedFromWindow", "onRestoreInstanceState", "onResume", "onSaveInstanceState", "outState", "openImageChooserActivity", "reload", "setFullScreen", "setWebChromeClient", "setWebViewClient", "startAlipayActivity", "startPayActivity", "webView", "Landroid/webkit/WebView;", "startWeixinActivity", "s", "viewListener", "v", "Landroid/view/View;", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class AdWebGameActivity extends BaseActivity implements CancelAdapt {
    @NotNull

    /* renamed from: a */
    public static final String f29138a = "url_key";

    /* renamed from: b */
    public static final C5218a f29139b = new C5218a(null);

    /* renamed from: m */
    private static final int f29140m = 10000;

    /* renamed from: c */
    private String f29141c;

    /* renamed from: d */
    private boolean f29142d;

    /* renamed from: e */
    private boolean f29143e;

    /* renamed from: f */
    private ValueCallback<Uri> f29144f;

    /* renamed from: g */
    private ValueCallback<Uri[]> f29145g;

    /* renamed from: i */
    private ScheduledExecutorService f29147i;

    /* renamed from: k */
    private boolean f29149k;

    /* renamed from: n */
    private HashMap f29151n;

    /* renamed from: h */
    private String f29146h = "0";

    /* renamed from: j */
    private String f29148j = "0";

    /* renamed from: l */
    private boolean f29150l = true;

    /* renamed from: a */
    public View m11459a(int i) {
        if (this.f29151n == null) {
            this.f29151n = new HashMap();
        }
        View view = (View) this.f29151n.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29151n.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: c */
    public void m11439c() {
        HashMap hashMap = this.f29151n;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseActivity
    public boolean enableSlideClose() {
        return false;
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_ad_web_game;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        m11434d();
        super.initView(bundle);
        this.f29141c = getIntent().getStringExtra("url_key");
        String stringExtra = getIntent().getStringExtra("balance");
        if (stringExtra == null) {
            stringExtra = "0";
        }
        this.f29146h = stringExtra;
        if (!TextUtils.isEmpty(this.f29146h)) {
            this.f29148j = this.f29146h;
        }
        Toolbar toolbar = (Toolbar) m11459a(C5205R.C5207id.toolbar);
        if (toolbar == null) {
            Intrinsics.throwNpe();
        }
        toolbar.setVisibility(this.f29143e ? 0 : 8);
        m11414n();
        m11418l();
        m11420k();
        if (bundle == null) {
            if (this.f29142d) {
                WebViewCacheInterceptorInst.m504d().mo501a((WebView) m11459a(C5205R.C5207id.webview), this.f29141c);
            } else {
                WebView webView = (WebView) m11459a(C5205R.C5207id.webview);
                if (webView == null) {
                    Intrinsics.throwNpe();
                }
                webView.loadUrl(this.f29141c);
            }
        }
        TitleView titleView = (TitleView) m11459a(C5205R.C5207id.titleView);
        if (titleView == null) {
            Intrinsics.throwNpe();
        }
        titleView.m11731b(R.drawable.icon_white_arrow_left, new View$OnClickListenerC5225h());
        m11432e();
        m11430f();
        m11456a((WebView) m11459a(C5205R.C5207id.webview));
    }

    /* compiled from: AdWebGameActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.browser.activity.AdWebGameActivity$h */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5225h implements View.OnClickListener {
        View$OnClickListenerC5225h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AdWebGameActivity.this.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m11434d() {
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        activity.getWindow().addFlags(128);
        Window window = getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window, "window");
        View decorView2 = window.getDecorView();
        Intrinsics.checkExpressionValueIsNotNull(decorView2, "decorView2");
        decorView2.setSystemUiVisibility(6);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.mo43481n();
        }
        getWindow().setFlags(1024, 1024);
        if (BarUtils.m29517d() && !this.f29143e) {
            BarUtils.m29521c((Activity) this, false);
        }
    }

    /* renamed from: e */
    private final void m11432e() {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(10);
        Intrinsics.checkExpressionValueIsNotNull(newScheduledThreadPool, "Executors.newScheduledThreadPool(10)");
        this.f29147i = newScheduledThreadPool;
        ScheduledExecutorService scheduledExecutorService = this.f29147i;
        if (scheduledExecutorService == null) {
            Intrinsics.throwUninitializedPropertyAccessException(NotificationCompat.f4173aq);
        }
        scheduledExecutorService.scheduleAtFixedRate(new RunnableC5222e(), 30L, 30L, TimeUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AdWebGameActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3940d2 = {"<anonymous>", "", "run"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.browser.activity.AdWebGameActivity$e */
    /* loaded from: classes2.dex */
    public static final class RunnableC5222e implements Runnable {
        RunnableC5222e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AdWebGameActivity.this.m11426h();
        }
    }

    /* compiled from: AdWebGameActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/browser/activity/AdWebGameActivity$initFloatBall$1", "Lcom/huxq17/floatball/libarary/MyFloatBallManager$OnFloatBallMenuListener;", "onMenuOption", "", "action", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.browser.activity.AdWebGameActivity$f */
    /* loaded from: classes2.dex */
    public static final class C5223f implements MyFloatBallManager.AbstractC4696a {
        C5223f() {
        }

        @Override // com.huxq17.floatball.libarary.MyFloatBallManager.AbstractC4696a
        /* renamed from: a */
        public void mo11411a(@Nullable String str) {
            if (str != null) {
                int hashCode = str.hashCode();
                if (hashCode != -1361632588) {
                    if (hashCode != -934641255) {
                        if (hashCode == 3127582 && str.equals(C1721d.f11593q)) {
                            AdWebGameActivity.this.m11428g();
                        }
                    } else if (str.equals("reload")) {
                        AdWebGameActivity.this.m11422j();
                    }
                } else if (str.equals("charge")) {
                    MyWalterActivity.C5794a aVar = MyWalterActivity.f30568b;
                    Activity activity = AdWebGameActivity.this.activity;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    aVar.m9223a(activity, AdWebGameActivity.this.f29146h);
                }
            }
        }
    }

    /* renamed from: f */
    private final void m11430f() {
        MyFloatBallManager.m14735a().m14731a(true, this.activity);
        MyFloatBallManager.m14735a().m14733a(new C5223f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public final void m11428g() {
        AlterDialogFragment b = AlterDialogFragment.f29350e.m11122a("确定要退出游戏吗", "退出", "取消").m11137b(new C5219b());
        Activity activity = this.activity;
        if (activity != null) {
            b.show(((FragmentActivity) activity).getSupportFragmentManager(), "AlterDialogFragment");
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
    }

    /* compiled from: AdWebGameActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/browser/activity/AdWebGameActivity$exitGame$1", "Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;", "onCancelClick", "", "onMakeSureClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.browser.activity.AdWebGameActivity$b */
    /* loaded from: classes2.dex */
    public static final class C5219b implements AlterDialogFragment.AbstractC5261b {
        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: b */
        public void mo6424b() {
        }

        C5219b() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: a */
        public void mo6425a() {
            AdWebGameActivity.this.m11424i();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        MyFloatBallManager.m14735a().m14730b();
        m11434d();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        MyFloatBallManager.m14735a().m14726c();
    }

    /* compiled from: AdWebGameActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m3940d2 = {"com/niming/weipa/browser/activity/AdWebGameActivity$viewListener$1", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onGlobalLayout", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.browser.activity.AdWebGameActivity$k */
    /* loaded from: classes2.dex */
    public static final class ViewTreeObserver$OnGlobalLayoutListenerC5228k implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b */
        final /* synthetic */ View f29161b;

        ViewTreeObserver$OnGlobalLayoutListenerC5228k(View view) {
            this.f29161b = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT >= 16) {
                this.f29161b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            } else {
                this.f29161b.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
            AdWebGameActivity.this.f29149k = true;
            AdWebGameActivity.this.m11434d();
        }
    }

    /* renamed from: a */
    private final void m11456a(View view) {
        ViewTreeObserver viewTreeObserver;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC5228k(view));
        }
    }

    /* compiled from: AdWebGameActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/browser/activity/AdWebGameActivity$gameActionPing$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.browser.activity.AdWebGameActivity$d */
    /* loaded from: classes2.dex */
    public static final class C5221d extends AbsHttpCallback {
        C5221d() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                LogUtils.m31413b("gameAction ping");
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public final void m11426h() {
        HttpHelper2.m11293a().m11152v("ping", new C5221d());
    }

    /* compiled from: AdWebGameActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0014¨\u0006\u000b"}, m3940d2 = {"com/niming/weipa/browser/activity/AdWebGameActivity$gameActionExit$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onError", "", "response", "Lcom/lzy/okgo/model/Response;", "", "onFinish", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.browser.activity.AdWebGameActivity$c */
    /* loaded from: classes2.dex */
    public static final class C5220c extends AbsHttpCallback {
        C5220c() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                AdWebGameActivity adWebGameActivity = AdWebGameActivity.this;
                Object a = JSONUtil.m12169a(result.getData(), String.class);
                Intrinsics.checkExpressionValueIsNotNull(a, "JSONUtil.parseObject(res…data, String::class.java)");
                adWebGameActivity.f29148j = (String) a;
                LogUtils.m31413b("gameAction exit");
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            EventUtils.m12180c(new RefreshEvent(31, AdWebGameActivity.this.f29148j));
            AdWebGameActivity.this.finish();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onError(@Nullable Response<String> bVar) {
            super.onError(bVar);
            EventUtils.m12180c(new RefreshEvent(31, AdWebGameActivity.this.f29148j));
            AdWebGameActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public final void m11424i() {
        HttpHelper2.m11293a().m11152v(C1721d.f11593q, new C5220c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public final void m11422j() {
        if (((WebView) m11459a(C5205R.C5207id.webview)) != null) {
            ((WebView) m11459a(C5205R.C5207id.webview)).onResume();
            ((WebView) m11459a(C5205R.C5207id.webview)).resumeTimers();
            ((WebView) m11459a(C5205R.C5207id.webview)).reload();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m11434d();
    }

    /* compiled from: AdWebGameActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000C\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J,\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\u00032\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u000fJ\"\u0010\u0014\u001a\u00020\u00032\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\nJ,\u0010\u0014\u001a\u00020\u00032\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\n¨\u0006\u0018"}, m3940d2 = {"com/niming/weipa/browser/activity/AdWebGameActivity$setWebChromeClient$1", "Landroid/webkit/WebChromeClient;", "onProgressChanged", "", "view", "Landroid/webkit/WebView;", "newProgress", "", "onReceivedTitle", "title", "", "onShowFileChooser", "", "webView", "filePathCallback", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "fileChooserParams", "Landroid/webkit/WebChromeClient$FileChooserParams;", "openFileChooser", "valueCallback", "acceptType", "capture", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.browser.activity.AdWebGameActivity$i */
    /* loaded from: classes2.dex */
    public static final class C5226i extends WebChromeClient {
        C5226i() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(@Nullable WebView webView, int i) {
            NumberProgressBar progressBar = (NumberProgressBar) AdWebGameActivity.this.m11459a(C5205R.C5207id.progressBar);
            Intrinsics.checkExpressionValueIsNotNull(progressBar, "progressBar");
            progressBar.setProgress(i);
            if (i >= 99) {
                NumberProgressBar progressBar2 = (NumberProgressBar) AdWebGameActivity.this.m11459a(C5205R.C5207id.progressBar);
                Intrinsics.checkExpressionValueIsNotNull(progressBar2, "progressBar");
                progressBar2.setVisibility(8);
            }
        }

        /* renamed from: a */
        public final void m11410a(@Nullable ValueCallback<Uri> valueCallback) {
            AdWebGameActivity.this.f29144f = valueCallback;
            AdWebGameActivity.this.m11416m();
        }

        /* renamed from: a */
        public final void m11409a(@Nullable ValueCallback<Uri> valueCallback, @Nullable String str) {
            AdWebGameActivity.this.f29144f = valueCallback;
            AdWebGameActivity.this.m11416m();
        }

        /* renamed from: a */
        public final void m11408a(@Nullable ValueCallback<Uri> valueCallback, @Nullable String str, @Nullable String str2) {
            AdWebGameActivity.this.f29144f = valueCallback;
            AdWebGameActivity.this.m11416m();
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(@NotNull WebView webView, @NotNull ValueCallback<Uri[]> filePathCallback, @NotNull WebChromeClient.FileChooserParams fileChooserParams) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            Intrinsics.checkParameterIsNotNull(filePathCallback, "filePathCallback");
            Intrinsics.checkParameterIsNotNull(fileChooserParams, "fileChooserParams");
            AdWebGameActivity.this.f29145g = filePathCallback;
            AdWebGameActivity.this.m11416m();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(@NotNull WebView view, @NotNull String title) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(title, "title");
            super.onReceivedTitle(view, title);
            if (!TextUtils.isEmpty(title)) {
                if (title.length() > 20) {
                    StringBuilder sb = new StringBuilder();
                    String substring = title.substring(0, 20);
                    Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    sb.append(substring);
                    sb.append("...");
                    title = sb.toString();
                }
                TitleView titleView = (TitleView) AdWebGameActivity.this.m11459a(C5205R.C5207id.titleView);
                if (titleView == null) {
                    Intrinsics.throwNpe();
                }
                titleView.setTitle(title);
            }
        }
    }

    /* renamed from: k */
    private final void m11420k() {
        WebView webview = (WebView) m11459a(C5205R.C5207id.webview);
        Intrinsics.checkExpressionValueIsNotNull(webview, "webview");
        webview.setWebChromeClient(new C5226i());
    }

    /* compiled from: AdWebGameActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000K\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J&\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J&\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0017J&\u0010\u0011\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u0014H\u0016J\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\u0017\u001a\u00020\u00182\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u001c\u0010\u0017\u001a\u00020\u00182\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\u0019"}, m3940d2 = {"com/niming/weipa/browser/activity/AdWebGameActivity$setWebViewClient$1", "Landroid/webkit/WebViewClient;", "onLoadResource", "", "view", "Landroid/webkit/WebView;", "url", "", "onPageFinished", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "onReceivedError", Progress.REQUEST, "Landroid/webkit/WebResourceRequest;", IjkMediaPlayer.AbstractC7649e.f37799n, "Landroid/webkit/WebResourceError;", "onReceivedSslError", "handler", "Landroid/webkit/SslErrorHandler;", "Landroid/net/http/SslError;", "shouldInterceptRequest", "Landroid/webkit/WebResourceResponse;", "shouldOverrideUrlLoading", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.browser.activity.AdWebGameActivity$j */
    /* loaded from: classes2.dex */
    public static final class C5227j extends WebViewClient {
        C5227j() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(@Nullable WebView webView, @Nullable String str, @Nullable Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(@Nullable WebView webView, @Nullable String str) {
            super.onPageFinished(webView, str);
            if (BarUtils.m29517d() && !AdWebGameActivity.this.f29143e) {
                BarUtils.m29521c((Activity) AdWebGameActivity.this, false);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(@Nullable WebView webView, @Nullable SslErrorHandler sslErrorHandler, @Nullable SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            if (sslErrorHandler != null) {
                sslErrorHandler.proceed();
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest) {
            AdWebGameActivity.this.m11448a(String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null), webView);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable String str) {
            if (str == null) {
                return true;
            }
            AdWebGameActivity.this.m11448a(str, webView);
            return true;
        }

        @Override // android.webkit.WebViewClient
        @Nullable
        public WebResourceResponse shouldInterceptRequest(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest) {
            if (AdWebGameActivity.this.f29142d) {
                return WebViewCacheInterceptorInst.m504d().mo502a(webResourceRequest);
            }
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        @Nullable
        public WebResourceResponse shouldInterceptRequest(@Nullable WebView webView, @Nullable String str) {
            if (AdWebGameActivity.this.f29142d) {
                return WebViewCacheInterceptorInst.m504d().mo499a(str);
            }
            return super.shouldInterceptRequest(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(@Nullable WebView webView, @Nullable String str) {
            super.onLoadResource(webView, str);
        }

        @Override // android.webkit.WebViewClient
        @RequiresApi(23)
        public void onReceivedError(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest, @Nullable WebResourceError webResourceError) {
            if (webResourceError != null) {
                Integer.valueOf(webResourceError.getErrorCode());
            }
            Uri uri = null;
            String.valueOf(webResourceError != null ? webResourceError.getDescription() : null);
            if (webResourceRequest != null) {
                uri = webResourceRequest.getUrl();
            }
            String.valueOf(uri);
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }
    }

    /* renamed from: l */
    private final void m11418l() {
        WebView webview = (WebView) m11459a(C5205R.C5207id.webview);
        Intrinsics.checkExpressionValueIsNotNull(webview, "webview");
        webview.setWebViewClient(new C5227j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public final void m11416m() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        startActivityForResult(Intent.createChooser(intent, "Image Chooser"), 10000);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != 10000) {
            ValueCallback<Uri> valueCallback = this.f29144f;
            if (valueCallback != null) {
                if (valueCallback == null) {
                    Intrinsics.throwNpe();
                }
                valueCallback.onReceiveValue(null);
                this.f29144f = null;
                return;
            }
            ValueCallback<Uri[]> valueCallback2 = this.f29145g;
            if (valueCallback2 != null) {
                if (valueCallback2 == null) {
                    Intrinsics.throwNpe();
                }
                valueCallback2.onReceiveValue(null);
                this.f29145g = null;
            }
        } else if (this.f29144f != null || this.f29145g != null) {
            Uri data = (intent == null || i2 != -1) ? null : intent.getData();
            if (this.f29145g != null) {
                m11458a(i, i2, intent);
                return;
            }
            ValueCallback<Uri> valueCallback3 = this.f29144f;
            if (valueCallback3 != null) {
                if (valueCallback3 == null) {
                    Intrinsics.throwNpe();
                }
                valueCallback3.onReceiveValue(data);
                this.f29144f = null;
            }
        }
    }

    @TargetApi(21)
    /* renamed from: a */
    private final void m11458a(int i, int i2, Intent intent) {
        if (i == 10000 && this.f29145g != null) {
            Uri[] uriArr = null;
            if (i2 == -1 && intent != null) {
                String dataString = intent.getDataString();
                ClipData clipData = intent.getClipData();
                if (clipData != null) {
                    uriArr = new Uri[clipData.getItemCount()];
                    int itemCount = clipData.getItemCount();
                    for (int i3 = 0; i3 < itemCount; i3++) {
                        ClipData.Item item = clipData.getItemAt(i3);
                        Intrinsics.checkExpressionValueIsNotNull(item, "item");
                        uriArr[i3] = item.getUri();
                    }
                }
                if (dataString != null) {
                    uriArr = new Uri[]{Uri.parse(dataString)};
                }
            }
            ValueCallback<Uri[]> valueCallback = this.f29145g;
            if (valueCallback == null) {
                Intrinsics.throwNpe();
            }
            if (uriArr != null) {
                valueCallback.onReceiveValue(uriArr);
                this.f29145g = null;
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<android.net.Uri>");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m11448a(String str, WebView webView) {
        try {
            if (StringsKt.startsWith$default(str, C1634a.f11105l, false, 2, (Object) null) || StringsKt.startsWith$default(str, "weixin://wap/pay?", false, 2, (Object) null)) {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                startActivity(intent);
            } else {
                String str2 = str;
                if (StringsKt.contains$default((CharSequence) str2, (CharSequence) "platformapi/startapp", false, 2, (Object) null)) {
                    Intent parseUri = Intent.parseUri(str, 1);
                    Intrinsics.checkExpressionValueIsNotNull(parseUri, "Intent.parseUri(url,\n   …Intent.URI_INTENT_SCHEME)");
                    parseUri.addCategory("android.intent.category.BROWSABLE");
                    parseUri.setComponent(null);
                    startActivity(parseUri);
                } else if (Build.VERSION.SDK_INT > 23 && StringsKt.contains$default((CharSequence) str2, (CharSequence) "platformapi", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) str2, (CharSequence) "startapp", false, 2, (Object) null)) {
                    Intent parseUri2 = Intent.parseUri(str, 1);
                    Intrinsics.checkExpressionValueIsNotNull(parseUri2, "Intent.parseUri(url,\n   …Intent.URI_INTENT_SCHEME)");
                    parseUri2.addCategory("android.intent.category.BROWSABLE");
                    parseUri2.setComponent(null);
                    startActivity(parseUri2);
                } else if (StringsKt.contains$default((CharSequence) str2, (CharSequence) "download", false, 2, (Object) null)) {
                    startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                } else if (this.f29142d) {
                    WebViewCacheInterceptorInst.m504d().mo501a((WebView) m11459a(C5205R.C5207id.webview), str);
                } else if (webView != null) {
                    webView.loadUrl(str);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private final void m11449a(String str) {
        try {
            Intent parseUri = Intent.parseUri(str, 1);
            Intrinsics.checkExpressionValueIsNotNull(parseUri, "Intent.parseUri(url,\n   …Intent.URI_INTENT_SCHEME)");
            parseUri.addCategory("android.intent.category.BROWSABLE");
            parseUri.setComponent(null);
            startActivity(parseUri);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public final void m11446a(boolean z) {
        this.f29150l = z;
    }

    /* renamed from: a */
    public final boolean m11460a() {
        return this.f29150l;
    }

    /* renamed from: b */
    private final boolean m11440b(String str) {
        if (StringsKt.startsWith$default(str, "weixin://wap/pay?", false, 2, (Object) null) && this.f29150l) {
            Activity activity = this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            if (m11457a(activity)) {
                this.f29150l = false;
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                this.activity.startActivity(intent);
                return true;
            }
            ToastUtils.m30052a("您未安装微信~ 请安装微信并支付，祝您生活愉快", new Object[0]);
            WebView webView = (WebView) m11459a(C5205R.C5207id.webview);
            if (webView == null) {
                Intrinsics.throwNpe();
            }
            webView.goBack();
        }
        return true;
    }

    /* renamed from: a */
    public final boolean m11457a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
        if (installedPackages != null) {
            int size = installedPackages.size();
            for (int i = 0; i < size; i++) {
                if (Intrinsics.areEqual(installedPackages.get(i).packageName, "com.tencent.mm")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: n */
    private final void m11414n() {
        WebView webView = (WebView) m11459a(C5205R.C5207id.webview);
        if (webView == null) {
            Intrinsics.throwNpe();
        }
        WebSettings webSettings = webView.getSettings();
        Intrinsics.checkExpressionValueIsNotNull(webSettings, "webSettings");
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);
        webSettings.setAllowFileAccess(true);
        webSettings.setUseWideViewPort(true);
        webSettings.setLoadWithOverviewMode(true);
        webSettings.setSupportZoom(true);
        webSettings.setBuiltInZoomControls(false);
        webSettings.setDisplayZoomControls(false);
        webSettings.setJavaScriptCanOpenWindowsAutomatically(true);
        webSettings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        webSettings.setUseWideViewPort(true);
        webSettings.setCacheMode(-1);
        WebView webView2 = (WebView) m11459a(C5205R.C5207id.webview);
        if (webView2 == null) {
            Intrinsics.throwNpe();
        }
        AdWebGameActivity adWebGameActivity = this;
        webView2.addJavascriptInterface(new AndroidInterface(adWebGameActivity), "androidWP");
        webSettings.setDefaultTextEncodingName("UTF-8");
        if (Build.VERSION.SDK_INT >= 16) {
            webSettings.setAllowFileAccessFromFileURLs(true);
            webSettings.setAllowUniversalAccessFromFileURLs(true);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            CookieManager.getInstance();
        }
        if (Build.VERSION.SDK_INT >= 21) {
            webSettings.setMixedContentMode(2);
        }
        ((WebView) m11459a(C5205R.C5207id.webview)).setBackgroundColor(ContextCompat.m39724c(adWebGameActivity, R.color.main_color));
        ((WebView) m11459a(C5205R.C5207id.webview)).setBackgroundResource(R.color.main_color);
        WebView webView3 = (WebView) m11459a(C5205R.C5207id.webview);
        if (webView3 == null) {
            Intrinsics.throwNpe();
        }
        webView3.setDownloadListener(new C5224g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AdWebGameActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0006\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\b\u001a\u00020\tH\n¢\u0006\u0002\b\n"}, m3940d2 = {"<anonymous>", "", "url", "", "kotlin.jvm.PlatformType", "userAgent", "contentDisposition", "mimetype", "contentLength", "", "onDownloadStart"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.browser.activity.AdWebGameActivity$g */
    /* loaded from: classes2.dex */
    public static final class C5224g implements DownloadListener {
        C5224g() {
        }

        @Override // android.webkit.DownloadListener
        public final void onDownloadStart(String url, String str, String str2, String str3, long j) {
            AdWebGameActivity adWebGameActivity = AdWebGameActivity.this;
            Intrinsics.checkExpressionValueIsNotNull(url, "url");
            adWebGameActivity.m11435c(url);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final void m11435c(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.BROWSABLE");
        intent.setData(Uri.parse(str));
        startActivity(intent);
    }

    /* renamed from: a */
    private final void m11447a(String str, String str2, String str3) {
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
        request.allowScanningByMediaScanner();
        request.setNotificationVisibility(1);
        request.setAllowedOverMetered(false);
        request.setVisibleInDownloadsUi(false);
        request.setAllowedOverRoaming(true);
        request.setAllowedNetworkTypes(2);
        String guessFileName = URLUtil.guessFileName(str, str2, str3);
        LogUtils.m31413b("fileName:{}", guessFileName);
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
        Object systemService = getSystemService("download");
        if (systemService != null) {
            LogUtils.m31413b("downloadId:{}", Long.valueOf(((DownloadManager) systemService).enqueue(request)));
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.app.DownloadManager");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m11428g();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkParameterIsNotNull(outState, "outState");
        super.onSaveInstanceState(outState);
        WebView webView = (WebView) m11459a(C5205R.C5207id.webview);
        if (webView == null) {
            Intrinsics.throwNpe();
        }
        webView.saveState(outState);
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(@NotNull Bundle savedInstanceState) {
        Intrinsics.checkParameterIsNotNull(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        WebView webView = (WebView) m11459a(C5205R.C5207id.webview);
        if (webView == null) {
            Intrinsics.throwNpe();
        }
        webView.restoreState(savedInstanceState);
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        m11445b();
        super.onDestroy();
        ScheduledExecutorService scheduledExecutorService = this.f29147i;
        if (scheduledExecutorService == null) {
            Intrinsics.throwUninitializedPropertyAccessException(NotificationCompat.f4173aq);
        }
        scheduledExecutorService.shutdown();
        MyFloatBallManager.m14735a().m14724d();
    }

    /* renamed from: b */
    public final void m11445b() {
        if (((WebView) m11459a(C5205R.C5207id.webview)) != null) {
            WebView webView = (WebView) m11459a(C5205R.C5207id.webview);
            if (webView == null) {
                Intrinsics.throwNpe();
            }
            ViewParent parent = webView.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView((WebView) m11459a(C5205R.C5207id.webview));
            }
            WebView webView2 = (WebView) m11459a(C5205R.C5207id.webview);
            if (webView2 == null) {
                Intrinsics.throwNpe();
            }
            webView2.stopLoading();
            WebView webView3 = (WebView) m11459a(C5205R.C5207id.webview);
            if (webView3 == null) {
                Intrinsics.throwNpe();
            }
            WebSettings settings = webView3.getSettings();
            Intrinsics.checkExpressionValueIsNotNull(settings, "webview!!.settings");
            settings.setJavaScriptEnabled(false);
            WebView webView4 = (WebView) m11459a(C5205R.C5207id.webview);
            if (webView4 == null) {
                Intrinsics.throwNpe();
            }
            webView4.removeAllViews();
            WebView webView5 = (WebView) m11459a(C5205R.C5207id.webview);
            if (webView5 == null) {
                Intrinsics.throwNpe();
            }
            webView5.destroy();
        }
    }

    /* compiled from: AdWebGameActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, m3940d2 = {"Lcom/niming/weipa/browser/activity/AdWebGameActivity$Companion;", "", "()V", "FILE_CHOOSER_RESULT_CODE", "", "URL_KEY", "", TtmlNode.f19458L, "", "activity", "Landroid/app/Activity;", "url", "balance", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.browser.activity.AdWebGameActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5218a {
        private C5218a() {
        }

        public /* synthetic */ C5218a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m11412a(@NotNull Activity activity, @Nullable String str, @NotNull String balance) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            Intrinsics.checkParameterIsNotNull(balance, "balance");
            if (!TextUtils.isEmpty(str)) {
                Intent intent = new Intent(activity, AdWebGameActivity.class);
                intent.putExtra("url_key", str);
                intent.putExtra("balance", balance);
                activity.startActivity(intent);
            }
        }
    }
}
