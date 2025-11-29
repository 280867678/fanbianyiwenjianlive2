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
import androidx.fragment.app.FragmentActivity;
import c.d.a.a.f;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.browser.utils.AndroidInterface;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.ui.game.MyWalterActivity;
import com.niming.weipa.ui.game.wiget.NumberProgressBar;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import me.jessyan.autosize.internal.CancelAdapt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AdWebGameActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0001JB\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J \u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\b\u0010\u001e\u001a\u00020\bH\u0016J\b\u0010\u001f\u001a\u00020\u0018H\u0002J\b\u0010 \u001a\u00020\u0018H\u0002J\b\u0010!\u001a\u00020\u0018H\u0002J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u0018H\u0002J\b\u0010%\u001a\u00020\u0018H\u0002J\b\u0010&\u001a\u00020\u0018H\u0002J\u0012\u0010'\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u000e\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020,J\"\u0010-\u001a\u00020\u00182\u0006\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020#2\b\u00100\u001a\u0004\u0018\u000101H\u0014J\"\u00102\u001a\u00020\u00182\u0006\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020#2\b\u00103\u001a\u0004\u0018\u000101H\u0003J\b\u00104\u001a\u00020\u0018H\u0016J\b\u00105\u001a\u00020\u0018H\u0016J\b\u00106\u001a\u00020\u0018H\u0016J\b\u00107\u001a\u00020\u0018H\u0016J\u0010\u00108\u001a\u00020\u00182\u0006\u0010(\u001a\u00020)H\u0014J\b\u00109\u001a\u00020\u0018H\u0014J\u0010\u0010:\u001a\u00020\u00182\u0006\u0010;\u001a\u00020)H\u0014J\b\u0010<\u001a\u00020\u0018H\u0002J\b\u0010=\u001a\u00020\u0018H\u0002J\b\u0010>\u001a\u00020\u0018H\u0002J\b\u0010?\u001a\u00020\u0018H\u0002J\b\u0010@\u001a\u00020\u0018H\u0002J\u0010\u0010A\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J\u001a\u0010B\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00052\b\u0010C\u001a\u0004\u0018\u00010DH\u0002J\u0010\u0010E\u001a\u00020\b2\u0006\u0010F\u001a\u00020\u0005H\u0002J\u0012\u0010G\u001a\u00020\u00182\b\u0010H\u001a\u0004\u0018\u00010IH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0016\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lcom/niming/weipa/browser/activity/AdWebGameActivity;", "Lcom/niming/weipa/base/BaseActivity;", "Lme/jessyan/autosize/internal/CancelAdapt;", "()V", "balance", "", "currentBalance", "isChace", "", "isPlayFlag", "()Z", "setPlayFlag", "(Z)V", "isfull", NotificationCompat.q0, "Ljava/util/concurrent/ScheduledExecutorService;", "showTitle", "stringExtra", "uploadMessage", "Landroid/webkit/ValueCallback;", "Landroid/net/Uri;", "uploadMessageAboveL", "", "destroyWebView2", "", "downloadByBrowser", "url", "downloadBySystem", "contentDisposition", "mimeType", "enableSlideClose", "exitGame", "gameActionExit", "gameActionPing", "getViewRes", "", "initCountDownTimer", "initFloatBall", "initSettings", "initView", "savedInstanceState", "Landroid/os/Bundle;", "isWxInstall", "context", "Landroid/content/Context;", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onActivityResultAboveL", "intent", "onAttachedToWindow", "onBackPressed", "onDestroy", "onDetachedFromWindow", "onRestoreInstanceState", "onResume", "onSaveInstanceState", "outState", "openImageChooserActivity", "reload", "setFullScreen", "setWebChromeClient", "setWebViewClient", "startAlipayActivity", "startPayActivity", "webView", "Landroid/webkit/WebView;", "startWeixinActivity", "s", "viewListener", "v", "Landroid/view/View;", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class AdWebGameActivity extends BaseActivity implements CancelAdapt {
    private static final int A0 = 10000;
    public static final a B0 = new a(null);
    @NotNull
    public static final String z0 = "url_key";
    private String o0;
    private boolean p0;
    private boolean q0;
    private ValueCallback<Uri> r0;
    private ValueCallback<Uri[]> s0;
    private ScheduledExecutorService u0;
    private boolean w0;
    private HashMap y0;
    private String t0 = "0";
    private String v0 = "0";
    private boolean x0 = true;

    /* compiled from: AdWebGameActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final void a(@NotNull Activity activity, @Nullable String str, @NotNull String balance) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            Intrinsics.checkParameterIsNotNull(balance, "balance");
            if (!TextUtils.isEmpty(str)) {
                Intent intent = new Intent(activity, AdWebGameActivity.class);
                intent.putExtra("url_key", str);
                intent.putExtra("balance", balance);
                activity.startActivity(intent);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: AdWebGameActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b implements AlterDialogFragment.b {
        b() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void a() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void b() {
            AdWebGameActivity.this.h();
        }
    }

    /* compiled from: AdWebGameActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c extends com.niming.weipa.e.a {
        c() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onError(@Nullable com.lzy.okgo.model.b<String> bVar) {
            super.onError(bVar);
            com.niming.framework.b.d.b(new RefreshEvent(31, AdWebGameActivity.this.v0));
            AdWebGameActivity.this.finish();
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            com.niming.framework.b.d.b(new RefreshEvent(31, AdWebGameActivity.this.v0));
            AdWebGameActivity.this.finish();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                AdWebGameActivity adWebGameActivity = AdWebGameActivity.this;
                Object b2 = com.niming.framework.b.g.b(result.getData(), String.class);
                Intrinsics.checkExpressionValueIsNotNull(b2, "JSONUtil.parseObject(res…data, String::class.java)");
                adWebGameActivity.v0 = (String) b2;
                LogUtils.b("gameAction exit");
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: AdWebGameActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d extends com.niming.weipa.e.a {
        d() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                LogUtils.b("gameAction ping");
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AdWebGameActivity.kt */
    /* loaded from: classes2.dex */
    public static final class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AdWebGameActivity.this.i();
        }
    }

    /* compiled from: AdWebGameActivity.kt */
    /* loaded from: classes2.dex */
    public static final class f implements f.e {
        f() {
        }

        @Override // c.d.a.a.f.e
        public void a(@Nullable String str) {
            if (str != null) {
                int hashCode = str.hashCode();
                if (hashCode != -1361632588) {
                    if (hashCode != -934641255) {
                        if (hashCode == 3127582 && str.equals(com.alipay.sdk.widget.d.N0)) {
                            AdWebGameActivity.this.g();
                        }
                    } else if (str.equals("reload")) {
                        AdWebGameActivity.this.n();
                    }
                } else if (str.equals("charge")) {
                    MyWalterActivity.a aVar = MyWalterActivity.s0;
                    Activity activity = ((com.niming.framework.base.BaseActivity) AdWebGameActivity.this).activity;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    aVar.a(activity, AdWebGameActivity.this.t0);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AdWebGameActivity.kt */
    /* loaded from: classes2.dex */
    public static final class g implements DownloadListener {
        g() {
        }

        @Override // android.webkit.DownloadListener
        public final void onDownloadStart(String url, String str, String str2, String str3, long j) {
            AdWebGameActivity adWebGameActivity = AdWebGameActivity.this;
            Intrinsics.checkExpressionValueIsNotNull(url, "url");
            adWebGameActivity.b(url);
        }
    }

    /* compiled from: AdWebGameActivity.kt */
    /* loaded from: classes2.dex */
    static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AdWebGameActivity.this.onBackPressed();
        }
    }

    /* compiled from: AdWebGameActivity.kt */
    /* loaded from: classes2.dex */
    public static final class k implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ View p0;

        k(View view) {
            this.p0 = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT >= 16) {
                this.p0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            } else {
                this.p0.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
            AdWebGameActivity.this.w0 = true;
            AdWebGameActivity.this.o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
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
            supportActionBar.t();
        }
        getWindow().setFlags(1024, 1024);
        if (com.blankj.utilcode.util.e.d() && !this.q0) {
            com.blankj.utilcode.util.e.b((Activity) this, false);
        }
    }

    private final void p() {
        WebView webview = (WebView) a(R.id.webview);
        Intrinsics.checkExpressionValueIsNotNull(webview, "webview");
        webview.setWebChromeClient(new i());
    }

    private final void q() {
        WebView webview = (WebView) a(R.id.webview);
        Intrinsics.checkExpressionValueIsNotNull(webview, "webview");
        webview.setWebViewClient(new j());
    }

    public View a(int i2) {
        if (this.y0 == null) {
            this.y0 = new HashMap();
        }
        View view = (View) this.y0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i2);
        this.y0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.y0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseActivity
    public boolean enableSlideClose() {
        return false;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_ad_web_game;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        o();
        super.initView(bundle);
        this.o0 = getIntent().getStringExtra("url_key");
        String stringExtra = getIntent().getStringExtra("balance");
        if (stringExtra == null) {
            stringExtra = "0";
        }
        this.t0 = stringExtra;
        if (!TextUtils.isEmpty(this.t0)) {
            this.v0 = this.t0;
        }
        Toolbar toolbar = (Toolbar) a(R.id.toolbar);
        if (toolbar == null) {
            Intrinsics.throwNpe();
        }
        toolbar.setVisibility(this.q0 ? 0 : 8);
        l();
        q();
        p();
        if (bundle == null) {
            if (this.p0) {
                ren.yale.android.cachewebviewlib.g.d().a((WebView) a(R.id.webview), this.o0);
            } else {
                WebView webView = (WebView) a(R.id.webview);
                if (webView == null) {
                    Intrinsics.throwNpe();
                }
                webView.loadUrl(this.o0);
            }
        }
        TitleView titleView = (TitleView) a(R.id.titleView);
        if (titleView == null) {
            Intrinsics.throwNpe();
        }
        titleView.a(com.wechat.zeroone_twenty_five_0125.R.drawable.icon_white_arrow_left, new h());
        j();
        k();
        a((WebView) a(R.id.webview));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 != 10000) {
            ValueCallback<Uri> valueCallback = this.r0;
            if (valueCallback != null) {
                if (valueCallback == null) {
                    Intrinsics.throwNpe();
                }
                valueCallback.onReceiveValue(null);
                this.r0 = null;
                return;
            }
            ValueCallback<Uri[]> valueCallback2 = this.s0;
            if (valueCallback2 != null) {
                if (valueCallback2 == null) {
                    Intrinsics.throwNpe();
                }
                valueCallback2.onReceiveValue(null);
                this.s0 = null;
            }
        } else if (this.r0 != null || this.s0 != null) {
            Uri data = (intent == null || i3 != -1) ? null : intent.getData();
            if (this.s0 != null) {
                a(i2, i3, intent);
                return;
            }
            ValueCallback<Uri> valueCallback3 = this.r0;
            if (valueCallback3 != null) {
                if (valueCallback3 == null) {
                    Intrinsics.throwNpe();
                }
                valueCallback3.onReceiveValue(data);
                this.r0 = null;
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        c.d.a.a.f.d().b();
        o();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        g();
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        c();
        super.onDestroy();
        ScheduledExecutorService scheduledExecutorService = this.u0;
        if (scheduledExecutorService == null) {
            Intrinsics.throwUninitializedPropertyAccessException(NotificationCompat.q0);
        }
        scheduledExecutorService.shutdown();
        c.d.a.a.f.d().c();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c.d.a.a.f.d().a();
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(@NotNull Bundle savedInstanceState) {
        Intrinsics.checkParameterIsNotNull(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        WebView webView = (WebView) a(R.id.webview);
        if (webView == null) {
            Intrinsics.throwNpe();
        }
        webView.restoreState(savedInstanceState);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        o();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkParameterIsNotNull(outState, "outState");
        super.onSaveInstanceState(outState);
        WebView webView = (WebView) a(R.id.webview);
        if (webView == null) {
            Intrinsics.throwNpe();
        }
        webView.saveState(outState);
    }

    /* compiled from: AdWebGameActivity.kt */
    /* loaded from: classes2.dex */
    public static final class i extends WebChromeClient {
        i() {
        }

        public final void a(@Nullable ValueCallback<Uri> valueCallback) {
            AdWebGameActivity.this.r0 = valueCallback;
            AdWebGameActivity.this.m();
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(@Nullable WebView webView, int i) {
            NumberProgressBar progressBar = (NumberProgressBar) AdWebGameActivity.this.a(R.id.progressBar);
            Intrinsics.checkExpressionValueIsNotNull(progressBar, "progressBar");
            progressBar.setProgress(i);
            if (i >= 99) {
                NumberProgressBar progressBar2 = (NumberProgressBar) AdWebGameActivity.this.a(R.id.progressBar);
                Intrinsics.checkExpressionValueIsNotNull(progressBar2, "progressBar");
                progressBar2.setVisibility(8);
            }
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
                TitleView titleView = (TitleView) AdWebGameActivity.this.a(R.id.titleView);
                if (titleView == null) {
                    Intrinsics.throwNpe();
                }
                titleView.setTitle(title);
            }
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(@NotNull WebView webView, @NotNull ValueCallback<Uri[]> filePathCallback, @NotNull WebChromeClient.FileChooserParams fileChooserParams) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            Intrinsics.checkParameterIsNotNull(filePathCallback, "filePathCallback");
            Intrinsics.checkParameterIsNotNull(fileChooserParams, "fileChooserParams");
            AdWebGameActivity.this.s0 = filePathCallback;
            AdWebGameActivity.this.m();
            return true;
        }

        public final void a(@Nullable ValueCallback<Uri> valueCallback, @Nullable String str) {
            AdWebGameActivity.this.r0 = valueCallback;
            AdWebGameActivity.this.m();
        }

        public final void a(@Nullable ValueCallback<Uri> valueCallback, @Nullable String str, @Nullable String str2) {
            AdWebGameActivity.this.r0 = valueCallback;
            AdWebGameActivity.this.m();
        }
    }

    /* compiled from: AdWebGameActivity.kt */
    /* loaded from: classes2.dex */
    public static final class j extends WebViewClient {
        j() {
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(@Nullable WebView webView, @Nullable String str) {
            super.onLoadResource(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(@Nullable WebView webView, @Nullable String str) {
            super.onPageFinished(webView, str);
            if (com.blankj.utilcode.util.e.d() && !AdWebGameActivity.this.q0) {
                com.blankj.utilcode.util.e.b((Activity) AdWebGameActivity.this, false);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(@Nullable WebView webView, @Nullable String str, @Nullable Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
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

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(@Nullable WebView webView, @Nullable SslErrorHandler sslErrorHandler, @Nullable SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            if (sslErrorHandler != null) {
                sslErrorHandler.proceed();
            }
        }

        @Override // android.webkit.WebViewClient
        @Nullable
        public WebResourceResponse shouldInterceptRequest(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest) {
            if (AdWebGameActivity.this.p0) {
                return ren.yale.android.cachewebviewlib.g.d().a(webResourceRequest);
            }
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest) {
            AdWebGameActivity.this.a(String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null), webView);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable String str) {
            if (str == null) {
                return true;
            }
            AdWebGameActivity.this.a(str, webView);
            return true;
        }

        @Override // android.webkit.WebViewClient
        @Nullable
        public WebResourceResponse shouldInterceptRequest(@Nullable WebView webView, @Nullable String str) {
            if (AdWebGameActivity.this.p0) {
                return ren.yale.android.cachewebviewlib.g.d().a(str);
            }
            return super.shouldInterceptRequest(webView, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        AlterDialogFragment b2 = AlterDialogFragment.z0.a("确定要退出游戏吗", "退出", "取消").b(new b());
        Activity activity = this.activity;
        if (activity != null) {
            b2.show(((FragmentActivity) activity).getSupportFragmentManager(), "AlterDialogFragment");
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        com.niming.weipa.e.c.b().i(com.alipay.sdk.widget.d.N0, new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        com.niming.weipa.e.c.b().i("ping", new d());
    }

    private final void j() {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(10);
        Intrinsics.checkExpressionValueIsNotNull(newScheduledThreadPool, "Executors.newScheduledThreadPool(10)");
        this.u0 = newScheduledThreadPool;
        ScheduledExecutorService scheduledExecutorService = this.u0;
        if (scheduledExecutorService == null) {
            Intrinsics.throwUninitializedPropertyAccessException(NotificationCompat.q0);
        }
        scheduledExecutorService.scheduleAtFixedRate(new e(), 30L, 30L, TimeUnit.SECONDS);
    }

    private final void k() {
        c.d.a.a.f.d().b(true, this.activity);
        c.d.a.a.f.d().a(new f());
    }

    private final void l() {
        WebView webView = (WebView) a(R.id.webview);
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
        WebView webView2 = (WebView) a(R.id.webview);
        if (webView2 == null) {
            Intrinsics.throwNpe();
        }
        webView2.addJavascriptInterface(new AndroidInterface(this), "androidWP");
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
        ((WebView) a(R.id.webview)).setBackgroundColor(androidx.core.content.c.a(this, (int) com.wechat.zeroone_twenty_five_0125.R.color.main_color));
        ((WebView) a(R.id.webview)).setBackgroundResource(com.wechat.zeroone_twenty_five_0125.R.color.main_color);
        WebView webView3 = (WebView) a(R.id.webview);
        if (webView3 == null) {
            Intrinsics.throwNpe();
        }
        webView3.setDownloadListener(new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        startActivityForResult(Intent.createChooser(intent, "Image Chooser"), 10000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        if (((WebView) a(R.id.webview)) != null) {
            ((WebView) a(R.id.webview)).onResume();
            ((WebView) a(R.id.webview)).resumeTimers();
            ((WebView) a(R.id.webview)).reload();
        }
    }

    public final boolean d() {
        return this.x0;
    }

    private final boolean d(String str) {
        boolean startsWith$default;
        startsWith$default = StringsKt__StringsJVMKt.startsWith$default(str, "weixin://wap/pay?", false, 2, null);
        if (startsWith$default && this.x0) {
            Activity activity = this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            if (a(activity)) {
                this.x0 = false;
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                this.activity.startActivity(intent);
                return true;
            }
            ToastUtils.c("您未安装微信~ 请安装微信并支付，祝您生活愉快", new Object[0]);
            WebView webView = (WebView) a(R.id.webview);
            if (webView == null) {
                Intrinsics.throwNpe();
            }
            webView.goBack();
        }
        return true;
    }

    private final void c(String str) {
        try {
            Intent parseUri = Intent.parseUri(str, 1);
            Intrinsics.checkExpressionValueIsNotNull(parseUri, "Intent.parseUri(url,\n   …Intent.URI_INTENT_SCHEME)");
            parseUri.addCategory("android.intent.category.BROWSABLE");
            parseUri.setComponent(null);
            startActivity(parseUri);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void b(boolean z) {
        this.x0 = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.BROWSABLE");
        intent.setData(Uri.parse(str));
        startActivity(intent);
    }

    private final void a(View view) {
        ViewTreeObserver viewTreeObserver;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new k(view));
        }
    }

    @TargetApi(21)
    private final void a(int i2, int i3, Intent intent) {
        Uri[] uriArr;
        if (i2 == 10000 && this.s0 != null) {
            if (i3 != -1 || intent == null) {
                uriArr = null;
            } else {
                String dataString = intent.getDataString();
                ClipData clipData = intent.getClipData();
                if (clipData != null) {
                    uriArr = new Uri[clipData.getItemCount()];
                    int itemCount = clipData.getItemCount();
                    for (int i4 = 0; i4 < itemCount; i4++) {
                        ClipData.Item item = clipData.getItemAt(i4);
                        Intrinsics.checkExpressionValueIsNotNull(item, "item");
                        uriArr[i4] = item.getUri();
                    }
                } else {
                    uriArr = null;
                }
                if (dataString != null) {
                    uriArr = new Uri[]{Uri.parse(dataString)};
                }
            }
            ValueCallback<Uri[]> valueCallback = this.s0;
            if (valueCallback == null) {
                Intrinsics.throwNpe();
            }
            if (uriArr != null) {
                valueCallback.onReceiveValue(uriArr);
                this.s0 = null;
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<android.net.Uri>");
        }
    }

    public final void c() {
        if (((WebView) a(R.id.webview)) != null) {
            WebView webView = (WebView) a(R.id.webview);
            if (webView == null) {
                Intrinsics.throwNpe();
            }
            ViewParent parent = webView.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView((WebView) a(R.id.webview));
            }
            WebView webView2 = (WebView) a(R.id.webview);
            if (webView2 == null) {
                Intrinsics.throwNpe();
            }
            webView2.stopLoading();
            WebView webView3 = (WebView) a(R.id.webview);
            if (webView3 == null) {
                Intrinsics.throwNpe();
            }
            WebSettings settings = webView3.getSettings();
            Intrinsics.checkExpressionValueIsNotNull(settings, "webview!!.settings");
            settings.setJavaScriptEnabled(false);
            WebView webView4 = (WebView) a(R.id.webview);
            if (webView4 == null) {
                Intrinsics.throwNpe();
            }
            webView4.removeAllViews();
            WebView webView5 = (WebView) a(R.id.webview);
            if (webView5 == null) {
                Intrinsics.throwNpe();
            }
            webView5.destroy();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, WebView webView) {
        boolean startsWith$default;
        boolean startsWith$default2;
        boolean contains$default;
        boolean contains$default2;
        boolean contains$default3;
        boolean contains$default4;
        startsWith$default = StringsKt__StringsJVMKt.startsWith$default(str, c.a.b.c.a.l, false, 2, null);
        try {
            if (!startsWith$default) {
                startsWith$default2 = StringsKt__StringsJVMKt.startsWith$default(str, "weixin://wap/pay?", false, 2, null);
                if (!startsWith$default2) {
                    contains$default = StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "platformapi/startapp", false, 2, (Object) null);
                    if (contains$default) {
                        Intent parseUri = Intent.parseUri(str, 1);
                        Intrinsics.checkExpressionValueIsNotNull(parseUri, "Intent.parseUri(url,\n   …Intent.URI_INTENT_SCHEME)");
                        parseUri.addCategory("android.intent.category.BROWSABLE");
                        parseUri.setComponent(null);
                        startActivity(parseUri);
                    } else {
                        if (Build.VERSION.SDK_INT > 23) {
                            contains$default3 = StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "platformapi", false, 2, (Object) null);
                            if (contains$default3) {
                                contains$default4 = StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "startapp", false, 2, (Object) null);
                                if (contains$default4) {
                                    Intent parseUri2 = Intent.parseUri(str, 1);
                                    Intrinsics.checkExpressionValueIsNotNull(parseUri2, "Intent.parseUri(url,\n   …Intent.URI_INTENT_SCHEME)");
                                    parseUri2.addCategory("android.intent.category.BROWSABLE");
                                    parseUri2.setComponent(null);
                                    startActivity(parseUri2);
                                }
                            }
                        }
                        contains$default2 = StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "download", false, 2, (Object) null);
                        if (contains$default2) {
                            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                            return;
                        } else if (this.p0) {
                            ren.yale.android.cachewebviewlib.g.d().a((WebView) a(R.id.webview), str);
                            return;
                        } else if (webView != null) {
                            webView.loadUrl(str);
                            return;
                        } else {
                            return;
                        }
                    }
                }
            }
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            startActivity(intent);
        } catch (Exception unused) {
        }
    }

    public final boolean a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
        if (installedPackages != null) {
            int size = installedPackages.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (Intrinsics.areEqual(installedPackages.get(i2).packageName, "com.tencent.mm")) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void a(String str, String str2, String str3) {
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
        request.allowScanningByMediaScanner();
        request.setNotificationVisibility(1);
        request.setAllowedOverMetered(false);
        request.setVisibleInDownloadsUi(false);
        request.setAllowedOverRoaming(true);
        request.setAllowedNetworkTypes(2);
        String guessFileName = URLUtil.guessFileName(str, str2, str3);
        LogUtils.b("fileName:{}", guessFileName);
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
        Object systemService = getSystemService("download");
        if (systemService != null) {
            LogUtils.b("downloadId:{}", Long.valueOf(((DownloadManager) systemService).enqueue(request)));
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.app.DownloadManager");
    }
}
