package com.niming.weipa.ui.focus_on.h0;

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
import com.niming.weipa.browser.utils.AndroidInterface;
import com.niming.weipa.utils.u;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CommonWebViewControl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 12\u00020\u0001:\u000212B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010\"\u001a\u00020!H\u0002J \u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010(J\"\u0010)\u001a\u00020!2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\b\u0010*\u001a\u0004\u0018\u00010(H\u0003J\b\u0010+\u001a\u00020!H\u0002J\b\u0010,\u001a\u00020!H\u0002J\b\u0010-\u001a\u00020!H\u0002J\u0015\u0010\u001a\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u0017H\u0007¢\u0006\u0002\b.J\u0018\u0010/\u001a\u00020!2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0007H\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0011\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u00063"}, d2 = {"Lcom/niming/weipa/ui/focus_on/manager/CommonWebViewControl;", "", "activity", "Landroid/app/Activity;", "url", "", "webview", "Landroid/webkit/WebView;", "(Landroid/app/Activity;Ljava/lang/String;Landroid/webkit/WebView;)V", "getActivity", "()Landroid/app/Activity;", "setActivity", "(Landroid/app/Activity;)V", "uploadMessage", "Landroid/webkit/ValueCallback;", "Landroid/net/Uri;", "uploadMessageAboveL", "", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "webViewClientListener", "Lcom/niming/weipa/ui/focus_on/manager/CommonWebViewControl$WebViewClientListener;", "getWebViewClientListener", "()Lcom/niming/weipa/ui/focus_on/manager/CommonWebViewControl$WebViewClientListener;", "setWebViewClientListener", "(Lcom/niming/weipa/ui/focus_on/manager/CommonWebViewControl$WebViewClientListener;)V", "getWebview", "()Landroid/webkit/WebView;", "setWebview", "(Landroid/webkit/WebView;)V", "downloadByBrowser", "", "initSettings", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onActivityResultAboveL", "intent", "openImageChooserActivity", "setWebChromeClient", "setWebViewClient", "setWebViewClientListener1", "startPayActivity", "webView", "Companion", "WebViewClientListener", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private ValueCallback<Uri> f8636a;

    /* renamed from: b  reason: collision with root package name */
    private ValueCallback<Uri[]> f8637b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private b f8638c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private Activity f8639d;
    @NotNull
    private String e;
    @NotNull
    private WebView f;
    public static final C0309a h = new C0309a(null);
    private static final int g = 10000;

    /* compiled from: CommonWebViewControl.kt */
    /* renamed from: com.niming.weipa.ui.focus_on.h0.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0309a {
        private C0309a() {
        }

        public /* synthetic */ C0309a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: CommonWebViewControl.kt */
    /* loaded from: classes2.dex */
    public interface b {
        void a(@NotNull WebView webView, @NotNull String str);

        void a(@NotNull WebView webView, @NotNull String str, @NotNull Bitmap bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommonWebViewControl.kt */
    /* loaded from: classes2.dex */
    public static final class c implements DownloadListener {
        c() {
        }

        @Override // android.webkit.DownloadListener
        public final void onDownloadStart(String url, String str, String str2, String str3, long j) {
            a aVar = a.this;
            Intrinsics.checkExpressionValueIsNotNull(url, "url");
            aVar.b(url);
        }
    }

    public a(@NotNull Activity activity, @NotNull String url, @NotNull WebView webview) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(url, "url");
        Intrinsics.checkParameterIsNotNull(webview, "webview");
        this.f8639d = activity;
        this.e = url;
        this.f = webview;
        e();
        h();
        g();
        this.f.loadUrl(this.e);
    }

    private final void e() {
        WebSettings settings = this.f.getSettings();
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
        this.f.addJavascriptInterface(new AndroidInterface(this.f8639d), "androidWP");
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
        this.f.setDownloadListener(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        this.f8639d.startActivityForResult(Intent.createChooser(intent, "Image Chooser"), g);
    }

    private final void g() {
        this.f.setWebChromeClient(new d());
    }

    private final void h() {
        this.f.setWebViewClient(new e());
    }

    @NotNull
    public final WebView d() {
        return this.f;
    }

    /* compiled from: CommonWebViewControl.kt */
    /* loaded from: classes2.dex */
    public static final class d extends WebChromeClient {
        d() {
        }

        public final void a(@Nullable ValueCallback<Uri> valueCallback) {
            a.this.f8636a = valueCallback;
            a.this.f();
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(@NotNull WebView view, @NotNull String title) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(title, "title");
            super.onReceivedTitle(view, title);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(@NotNull WebView webView, @NotNull ValueCallback<Uri[]> filePathCallback, @NotNull WebChromeClient.FileChooserParams fileChooserParams) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            Intrinsics.checkParameterIsNotNull(filePathCallback, "filePathCallback");
            Intrinsics.checkParameterIsNotNull(fileChooserParams, "fileChooserParams");
            a.this.f8637b = filePathCallback;
            a.this.f();
            return true;
        }

        public final void a(@NotNull ValueCallback<?> valueCallback, @Nullable String str) {
            Intrinsics.checkParameterIsNotNull(valueCallback, "valueCallback");
            a.this.f8636a = valueCallback;
            a.this.f();
        }

        public final void a(@NotNull ValueCallback<Uri> valueCallback, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkParameterIsNotNull(valueCallback, "valueCallback");
            a.this.f8636a = valueCallback;
            a.this.f();
        }
    }

    /* compiled from: CommonWebViewControl.kt */
    /* loaded from: classes2.dex */
    public static final class e extends WebViewClient {
        e() {
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(@NotNull WebView view, @NotNull String url) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(url, "url");
            super.onLoadResource(view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(@NotNull WebView view, @NotNull String url) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(url, "url");
            super.onPageFinished(view, url);
            b c2 = a.this.c();
            if (c2 != null) {
                c2.a(view, url);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(@NotNull WebView view, @NotNull String url, @NotNull Bitmap favicon) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(url, "url");
            Intrinsics.checkParameterIsNotNull(favicon, "favicon");
            super.onPageStarted(view, url, favicon);
            b c2 = a.this.c();
            if (c2 != null) {
                c2.a(view, url, favicon);
            }
        }

        @Override // android.webkit.WebViewClient
        @RequiresApi(api = 23)
        public void onReceivedError(@NotNull WebView view, @NotNull WebResourceRequest request, @NotNull WebResourceError error) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(request, "request");
            Intrinsics.checkParameterIsNotNull(error, "error");
            u.a("shouldInterceptRequest", "onReceivedError ");
            error.getErrorCode();
            error.getDescription().toString();
            Intrinsics.checkExpressionValueIsNotNull(request.getUrl().toString(), "request.url.toString()");
            super.onReceivedError(view, request, error);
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
        @Nullable
        public WebResourceResponse shouldInterceptRequest(@NotNull WebView view, @NotNull WebResourceRequest request) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(request, "request");
            u.a("shouldInterceptRequest", "shouldInterceptRequest");
            return super.shouldInterceptRequest(view, request);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(21)
        public boolean shouldOverrideUrlLoading(@NotNull WebView view, @NotNull WebResourceRequest request) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(request, "request");
            String uri = request.getUrl().toString();
            Intrinsics.checkExpressionValueIsNotNull(uri, "request.url.toString()");
            a.this.a(uri, view);
            return true;
        }

        @Override // android.webkit.WebViewClient
        @Nullable
        public WebResourceResponse shouldInterceptRequest(@NotNull WebView view, @NotNull String url) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(url, "url");
            u.a("shouldInterceptRequest", "shouldInterceptRequest url");
            return super.shouldInterceptRequest(view, url);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(@NotNull WebView view, @NotNull String url) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(url, "url");
            a.this.a(url, view);
            return true;
        }
    }

    @Nullable
    public final b c() {
        return this.f8638c;
    }

    @NotNull
    public final String b() {
        return this.e;
    }

    @JvmName(name = "setWebViewClientListener1")
    public final void b(@NotNull b webViewClientListener) {
        Intrinsics.checkParameterIsNotNull(webViewClientListener, "webViewClientListener");
        this.f8638c = webViewClientListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.BROWSABLE");
        intent.setData(Uri.parse(str));
        this.f8639d.startActivity(intent);
    }

    @NotNull
    public final Activity a() {
        return this.f8639d;
    }

    public final void a(@NotNull Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "<set-?>");
        this.f8639d = activity;
    }

    public final void a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.e = str;
    }

    public final void a(@NotNull WebView webView) {
        Intrinsics.checkParameterIsNotNull(webView, "<set-?>");
        this.f = webView;
    }

    @TargetApi(21)
    private final void b(int i, int i2, Intent intent) {
        Uri[] uriArr;
        if (i == g && this.f8637b != null) {
            if (i2 != -1 || intent == null) {
                uriArr = null;
            } else {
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
                } else {
                    uriArr = null;
                }
                if (dataString != null) {
                    uriArr = new Uri[]{Uri.parse(dataString)};
                }
            }
            ValueCallback<Uri[]> valueCallback = this.f8637b;
            if (valueCallback == null) {
                Intrinsics.throwNpe();
            }
            if (uriArr != null) {
                valueCallback.onReceiveValue(uriArr);
                this.f8637b = null;
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<android.net.Uri>");
        }
    }

    public final void a(@Nullable b bVar) {
        this.f8638c = bVar;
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
                        this.f8639d.startActivity(parseUri);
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
                                    this.f8639d.startActivity(parseUri2);
                                }
                            }
                        }
                        contains$default2 = StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "download", false, 2, (Object) null);
                        if (contains$default2) {
                            this.f8639d.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                            return;
                        }
                        webView.loadUrl(str);
                        return;
                    }
                }
            }
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            this.f8639d.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    public final void a(int i, int i2, @Nullable Intent intent) {
        if (i != g) {
            ValueCallback<Uri> valueCallback = this.f8636a;
            if (valueCallback != null) {
                if (valueCallback == null) {
                    Intrinsics.throwNpe();
                }
                valueCallback.onReceiveValue(null);
                this.f8636a = null;
                return;
            }
            ValueCallback<Uri[]> valueCallback2 = this.f8637b;
            if (valueCallback2 != null) {
                if (valueCallback2 == null) {
                    Intrinsics.throwNpe();
                }
                valueCallback2.onReceiveValue(null);
                this.f8637b = null;
            }
        } else if (this.f8636a != null || this.f8637b != null) {
            Uri data = (intent == null || i2 != -1) ? null : intent.getData();
            if (this.f8637b != null) {
                b(i, i2, intent);
                return;
            }
            ValueCallback<Uri> valueCallback3 = this.f8636a;
            if (valueCallback3 != null) {
                if (valueCallback3 == null) {
                    Intrinsics.throwNpe();
                }
                valueCallback3.onReceiveValue(data);
                this.f8636a = null;
            }
        }
    }
}
