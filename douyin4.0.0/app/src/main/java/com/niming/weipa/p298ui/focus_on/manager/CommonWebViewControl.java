package com.niming.weipa.p298ui.focus_on.manager;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import com.alipay.sdk.p113a.C1634a;
import com.lzy.okgo.model.Progress;
import com.niming.weipa.browser.utils.AndroidInterface;
import com.niming.weipa.utils.L;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: CommonWebViewControl.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 12\u00020\u0001:\u000212B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010\"\u001a\u00020!H\u0002J \u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010(J\"\u0010)\u001a\u00020!2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\b\u0010*\u001a\u0004\u0018\u00010(H\u0003J\b\u0010+\u001a\u00020!H\u0002J\b\u0010,\u001a\u00020!H\u0002J\b\u0010-\u001a\u00020!H\u0002J\u0015\u0010\u001a\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u0017H\u0007¢\u0006\u0002\b.J\u0018\u0010/\u001a\u00020!2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0007H\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0011\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u00063"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/manager/CommonWebViewControl;", "", "activity", "Landroid/app/Activity;", "url", "", "webview", "Landroid/webkit/WebView;", "(Landroid/app/Activity;Ljava/lang/String;Landroid/webkit/WebView;)V", "getActivity", "()Landroid/app/Activity;", "setActivity", "(Landroid/app/Activity;)V", "uploadMessage", "Landroid/webkit/ValueCallback;", "Landroid/net/Uri;", "uploadMessageAboveL", "", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "webViewClientListener", "Lcom/niming/weipa/ui/focus_on/manager/CommonWebViewControl$WebViewClientListener;", "getWebViewClientListener", "()Lcom/niming/weipa/ui/focus_on/manager/CommonWebViewControl$WebViewClientListener;", "setWebViewClientListener", "(Lcom/niming/weipa/ui/focus_on/manager/CommonWebViewControl$WebViewClientListener;)V", "getWebview", "()Landroid/webkit/WebView;", "setWebview", "(Landroid/webkit/WebView;)V", "downloadByBrowser", "", "initSettings", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onActivityResultAboveL", "intent", "openImageChooserActivity", "setWebChromeClient", "setWebViewClient", "setWebViewClientListener1", "startPayActivity", "webView", "Companion", "WebViewClientListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.b.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class CommonWebViewControl {

    /* renamed from: a */
    public static final C5599a f30166a = new C5599a(null);

    /* renamed from: h */
    private static final int f30167h = 10000;

    /* renamed from: b */
    private ValueCallback<Uri> f30168b;

    /* renamed from: c */
    private ValueCallback<Uri[]> f30169c;
    @Nullable

    /* renamed from: d */
    private AbstractC5600b f30170d;
    @NotNull

    /* renamed from: e */
    private Activity f30171e;
    @NotNull

    /* renamed from: f */
    private String f30172f;
    @NotNull

    /* renamed from: g */
    private WebView f30173g;

    /* compiled from: CommonWebViewControl.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J \u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/manager/CommonWebViewControl$WebViewClientListener;", "", "onPageFinished", "", "view", "Landroid/webkit/WebView;", "url", "", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.b.a$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5600b {
        /* renamed from: a */
        void mo9977a(@NotNull WebView webView, @NotNull String str);

        /* renamed from: a */
        void mo9976a(@NotNull WebView webView, @NotNull String str, @NotNull Bitmap bitmap);
    }

    public CommonWebViewControl(@NotNull Activity activity, @NotNull String url, @NotNull WebView webview) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(url, "url");
        Intrinsics.checkParameterIsNotNull(webview, "webview");
        this.f30171e = activity;
        this.f30172f = url;
        this.f30173g = webview;
        m9981e();
        m9978h();
        m9980f();
        this.f30173g.loadUrl(this.f30172f);
    }

    /* renamed from: a */
    public final void m9999a(@NotNull Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "<set-?>");
        this.f30171e = activity;
    }

    /* renamed from: a */
    public final void m9998a(@NotNull WebView webView) {
        Intrinsics.checkParameterIsNotNull(webView, "<set-?>");
        this.f30173g = webView;
    }

    /* renamed from: a */
    public final void m9992a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f30172f = str;
    }

    @NotNull
    /* renamed from: b */
    public final Activity m9990b() {
        return this.f30171e;
    }

    @NotNull
    /* renamed from: c */
    public final String m9984c() {
        return this.f30172f;
    }

    @NotNull
    /* renamed from: d */
    public final WebView m9982d() {
        return this.f30173g;
    }

    /* compiled from: CommonWebViewControl.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/manager/CommonWebViewControl$Companion;", "", "()V", "FILE_CHOOSER_RESULT_CODE", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.b.a$a */
    /* loaded from: classes2.dex */
    public static final class C5599a {
        private C5599a() {
        }

        public /* synthetic */ C5599a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: e */
    private final void m9981e() {
        WebSettings settings = this.f30173g.getSettings();
        Intrinsics.checkExpressionValueIsNotNull(settings, "webview.getSettings()");
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        settings.setUseWideViewPort(true);
        this.f30173g.addJavascriptInterface(new AndroidInterface(this.f30171e), "androidWP");
        settings.setDefaultTextEncodingName("UTF-8");
        if (Build.VERSION.SDK_INT >= 16) {
            settings.setAllowFileAccessFromFileURLs(true);
            settings.setAllowUniversalAccessFromFileURLs(true);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            CookieManager.getInstance();
        }
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(2);
        }
        this.f30173g.setDownloadListener(new C5601c());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommonWebViewControl.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0006\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\b\u001a\u00020\tH\n¢\u0006\u0002\b\n"}, m3940d2 = {"<anonymous>", "", "url", "", "kotlin.jvm.PlatformType", "userAgent", "contentDisposition", "mimetype", "contentLength", "", "onDownloadStart"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.b.a$c */
    /* loaded from: classes2.dex */
    public static final class C5601c implements DownloadListener {
        C5601c() {
        }

        @Override // android.webkit.DownloadListener
        public final void onDownloadStart(String url, String str, String str2, String str3, long j) {
            CommonWebViewControl aVar = CommonWebViewControl.this;
            Intrinsics.checkExpressionValueIsNotNull(url, "url");
            aVar.m9985b(url);
        }
    }

    @Nullable
    /* renamed from: a */
    public final AbstractC5600b m10002a() {
        return this.f30170d;
    }

    /* renamed from: a */
    public final void m9997a(@Nullable AbstractC5600b bVar) {
        this.f30170d = bVar;
    }

    @JvmName(name = "setWebViewClientListener1")
    /* renamed from: b */
    public final void m9988b(@NotNull AbstractC5600b webViewClientListener) {
        Intrinsics.checkParameterIsNotNull(webViewClientListener, "webViewClientListener");
        this.f30170d = webViewClientListener;
    }

    /* compiled from: CommonWebViewControl.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J,\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001c\u0010\u0011\u001a\u00020\u00032\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007J(\u0010\u0011\u001a\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007J\u0016\u0010\u0011\u001a\u00020\u00032\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f¨\u0006\u0015"}, m3940d2 = {"com/niming/weipa/ui/focus_on/manager/CommonWebViewControl$setWebChromeClient$1", "Landroid/webkit/WebChromeClient;", "onReceivedTitle", "", "view", "Landroid/webkit/WebView;", "title", "", "onShowFileChooser", "", "webView", "filePathCallback", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "fileChooserParams", "Landroid/webkit/WebChromeClient$FileChooserParams;", "openFileChooser", "valueCallback", "acceptType", "capture", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.b.a$d */
    /* loaded from: classes2.dex */
    public static final class C5602d extends WebChromeClient {
        C5602d() {
        }

        /* renamed from: a */
        public final void m9975a(@Nullable ValueCallback<Uri> valueCallback) {
            CommonWebViewControl.this.f30168b = valueCallback;
            CommonWebViewControl.this.m9979g();
        }

        /* renamed from: a */
        public final void m9974a(@NotNull ValueCallback<?> valueCallback, @Nullable String str) {
            Intrinsics.checkParameterIsNotNull(valueCallback, "valueCallback");
            CommonWebViewControl.this.f30168b = valueCallback;
            CommonWebViewControl.this.m9979g();
        }

        /* renamed from: a */
        public final void m9973a(@NotNull ValueCallback<Uri> valueCallback, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkParameterIsNotNull(valueCallback, "valueCallback");
            CommonWebViewControl.this.f30168b = valueCallback;
            CommonWebViewControl.this.m9979g();
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(@NotNull WebView webView, @NotNull ValueCallback<Uri[]> filePathCallback, @NotNull WebChromeClient.FileChooserParams fileChooserParams) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            Intrinsics.checkParameterIsNotNull(filePathCallback, "filePathCallback");
            Intrinsics.checkParameterIsNotNull(fileChooserParams, "fileChooserParams");
            CommonWebViewControl.this.f30169c = filePathCallback;
            CommonWebViewControl.this.m9979g();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(@NotNull WebView view, @NotNull String title) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(title, "title");
            super.onReceivedTitle(view, title);
        }
    }

    /* renamed from: f */
    private final void m9980f() {
        this.f30173g.setWebChromeClient(new C5602d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public final void m9979g() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        this.f30171e.startActivityForResult(Intent.createChooser(intent, "Image Chooser"), f30167h);
    }

    /* compiled from: CommonWebViewControl.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000K\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J \u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016J \u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0017J \u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0014H\u0016J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0017J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0017J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u0019"}, m3940d2 = {"com/niming/weipa/ui/focus_on/manager/CommonWebViewControl$setWebViewClient$1", "Landroid/webkit/WebViewClient;", "onLoadResource", "", "view", "Landroid/webkit/WebView;", "url", "", "onPageFinished", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "onReceivedError", Progress.REQUEST, "Landroid/webkit/WebResourceRequest;", IjkMediaPlayer.AbstractC7649e.f37799n, "Landroid/webkit/WebResourceError;", "onReceivedSslError", "handler", "Landroid/webkit/SslErrorHandler;", "Landroid/net/http/SslError;", "shouldInterceptRequest", "Landroid/webkit/WebResourceResponse;", "shouldOverrideUrlLoading", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.b.a$e */
    /* loaded from: classes2.dex */
    public static final class C5603e extends WebViewClient {
        C5603e() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(@NotNull WebView view, @NotNull String url, @NotNull Bitmap favicon) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(url, "url");
            Intrinsics.checkParameterIsNotNull(favicon, "favicon");
            super.onPageStarted(view, url, favicon);
            AbstractC5600b a = CommonWebViewControl.this.m10002a();
            if (a != null) {
                a.mo9976a(view, url, favicon);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(@NotNull WebView view, @NotNull String url) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(url, "url");
            super.onPageFinished(view, url);
            AbstractC5600b a = CommonWebViewControl.this.m10002a();
            if (a != null) {
                a.mo9977a(view, url);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(@NotNull WebView view, @NotNull SslErrorHandler handler, @NotNull SslError error) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(handler, "handler");
            Intrinsics.checkParameterIsNotNull(error, "error");
            handler.proceed();
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(21)
        public boolean shouldOverrideUrlLoading(@NotNull WebView view, @NotNull WebResourceRequest request) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(request, "request");
            String uri = request.getUrl().toString();
            Intrinsics.checkExpressionValueIsNotNull(uri, "request.url.toString()");
            CommonWebViewControl.this.m9991a(uri, view);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(@NotNull WebView view, @NotNull String url) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(url, "url");
            CommonWebViewControl.this.m9991a(url, view);
            return true;
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(21)
        @Nullable
        public WebResourceResponse shouldInterceptRequest(@NotNull WebView view, @NotNull WebResourceRequest request) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(request, "request");
            L.m6439a("shouldInterceptRequest", "shouldInterceptRequest");
            return super.shouldInterceptRequest(view, request);
        }

        @Override // android.webkit.WebViewClient
        @Nullable
        public WebResourceResponse shouldInterceptRequest(@NotNull WebView view, @NotNull String url) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(url, "url");
            L.m6439a("shouldInterceptRequest", "shouldInterceptRequest url");
            return super.shouldInterceptRequest(view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(@NotNull WebView view, @NotNull String url) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(url, "url");
            super.onLoadResource(view, url);
        }

        @Override // android.webkit.WebViewClient
        @RequiresApi(api = 23)
        public void onReceivedError(@NotNull WebView view, @NotNull WebResourceRequest request, @NotNull WebResourceError error) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(request, "request");
            Intrinsics.checkParameterIsNotNull(error, "error");
            L.m6439a("shouldInterceptRequest", "onReceivedError ");
            error.getErrorCode();
            error.getDescription().toString();
            Intrinsics.checkExpressionValueIsNotNull(request.getUrl().toString(), "request.url.toString()");
            super.onReceivedError(view, request, error);
        }
    }

    /* renamed from: h */
    private final void m9978h() {
        this.f30173g.setWebViewClient(new C5603e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m9985b(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.BROWSABLE");
        intent.setData(Uri.parse(str));
        this.f30171e.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m9991a(String str, WebView webView) {
        try {
            if (StringsKt.startsWith$default(str, C1634a.f11105l, false, 2, (Object) null) || StringsKt.startsWith$default(str, "weixin://wap/pay?", false, 2, (Object) null)) {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                this.f30171e.startActivity(intent);
            } else {
                String str2 = str;
                if (StringsKt.contains$default((CharSequence) str2, (CharSequence) "platformapi/startapp", false, 2, (Object) null)) {
                    Intent parseUri = Intent.parseUri(str, 1);
                    Intrinsics.checkExpressionValueIsNotNull(parseUri, "Intent.parseUri(url,\n   …Intent.URI_INTENT_SCHEME)");
                    parseUri.addCategory("android.intent.category.BROWSABLE");
                    parseUri.setComponent(null);
                    this.f30171e.startActivity(parseUri);
                } else if (Build.VERSION.SDK_INT > 23 && StringsKt.contains$default((CharSequence) str2, (CharSequence) "platformapi", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) str2, (CharSequence) "startapp", false, 2, (Object) null)) {
                    Intent parseUri2 = Intent.parseUri(str, 1);
                    Intrinsics.checkExpressionValueIsNotNull(parseUri2, "Intent.parseUri(url,\n   …Intent.URI_INTENT_SCHEME)");
                    parseUri2.addCategory("android.intent.category.BROWSABLE");
                    parseUri2.setComponent(null);
                    this.f30171e.startActivity(parseUri2);
                } else if (StringsKt.contains$default((CharSequence) str2, (CharSequence) "download", false, 2, (Object) null)) {
                    this.f30171e.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                } else {
                    webView.loadUrl(str);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public final void m10000a(int i, int i2, @Nullable Intent intent) {
        if (i != f30167h) {
            ValueCallback<Uri> valueCallback = this.f30168b;
            if (valueCallback != null) {
                if (valueCallback == null) {
                    Intrinsics.throwNpe();
                }
                valueCallback.onReceiveValue(null);
                this.f30168b = null;
                return;
            }
            ValueCallback<Uri[]> valueCallback2 = this.f30169c;
            if (valueCallback2 != null) {
                if (valueCallback2 == null) {
                    Intrinsics.throwNpe();
                }
                valueCallback2.onReceiveValue(null);
                this.f30169c = null;
            }
        } else if (this.f30168b != null || this.f30169c != null) {
            Uri data = (intent == null || i2 != -1) ? null : intent.getData();
            if (this.f30169c != null) {
                m9989b(i, i2, intent);
                return;
            }
            ValueCallback<Uri> valueCallback3 = this.f30168b;
            if (valueCallback3 != null) {
                if (valueCallback3 == null) {
                    Intrinsics.throwNpe();
                }
                valueCallback3.onReceiveValue(data);
                this.f30168b = null;
            }
        }
    }

    @TargetApi(21)
    /* renamed from: b */
    private final void m9989b(int i, int i2, Intent intent) {
        if (i == f30167h && this.f30169c != null) {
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
            ValueCallback<Uri[]> valueCallback = this.f30169c;
            if (valueCallback == null) {
                Intrinsics.throwNpe();
            }
            if (uriArr != null) {
                valueCallback.onReceiveValue(uriArr);
                this.f30169c = null;
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<android.net.Uri>");
        }
    }
}
