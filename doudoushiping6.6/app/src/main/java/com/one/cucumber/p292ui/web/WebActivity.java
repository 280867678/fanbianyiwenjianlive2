package com.one.cucumber.p292ui.web;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.app.AppCompatActivity;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.p292ui.web.C10599a;
import com.one.cucumber.p292ui.web.WebActivity;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10708m;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.success.wtsecret.wtsecret.C12047m;
import com.tbruyelle.rxpermissions2.RxPermissions;
import com.umeng.socialize.net.dplus.C16398a;
import com.zhihu.matisse.C17381b;
import com.zhihu.matisse.C17384c;
import com.zhihu.matisse.MimeType;
import com.zhihu.matisse.internal.entity.C17399a;
import com.zhihu.matisse.p452b.p453a.C17383a;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.List;

/* renamed from: com.one.cucumber.ui.web.WebActivity */
/* loaded from: classes4.dex */
public class WebActivity extends AppCompatActivity implements C10599a.AbstractC10600a {
    private static final int REQUEST_CODE_CHOOSER = 1001;
    private static final int REQUEST_CODE_REFRESH = 1000;
    private static final String TAG = "WebActivity";
    private FrameLayout customViewContainer;
    private ValueCallback<Uri[]> filePathCallback;
    private ProgressBar pbLoadProgress;
    private WebView webView;

    public static void test(@AbstractC0208af Context context) {
        start(context, "file:///android_asset/js-sdk-test.html");
    }

    public static void applyUper(@AbstractC0208af Context context) {
        start(context, C12047m.m31553a().m31552a(1021) + "#/pages/User/Ups/index?from=android&isHiddenTopBar=1");
    }

    public static void start(@AbstractC0208af Context context, String str) {
        Intent intent = new Intent(context, WebActivity.class);
        intent.putExtra("url", str);
        intent.addFlags(C16398a.f51297ad);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C8607R.C8611layout.activity_web);
        C7741b.m43974d(this, (View) null);
        C7741b.m43973e(this);
        this.customViewContainer = (FrameLayout) findViewById(C8607R.C8610id.custom_view_container);
        View findViewById = findViewById(C8607R.C8610id.fake_status_bar);
        ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
        layoutParams.height = CommonUtil.getStatusBarHeight(this);
        findViewById.setLayoutParams(layoutParams);
        this.pbLoadProgress = (ProgressBar) findViewById(C8607R.C8610id.pb_load_progress);
        this.webView = (WebView) findViewById(C8607R.C8610id.web_view);
        initWebView();
        String stringExtra = getIntent().getStringExtra("url");
        try {
            stringExtra = URLDecoder.decode(stringExtra, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        log("[loadUrl] url: " + stringExtra);
        this.webView.loadUrl(stringExtra);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
            this.webView.clearHistory();
            ((ViewGroup) this.webView.getParent()).removeView(this.webView);
            this.webView.destroy();
            this.webView = null;
        }
        super.onDestroy();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void initWebView() {
        WebSettings settings = this.webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setBlockNetworkImage(false);
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(0);
        }
        settings.setAppCacheEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setDatabaseEnabled(true);
        settings.setAppCachePath(getApplication().getCacheDir().getAbsolutePath());
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setLoadWithOverviewMode(true);
        settings.setSupportZoom(false);
        settings.setUseWideViewPort(false);
        settings.setBuiltInZoomControls(false);
        settings.setTextZoom(100);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        this.webView.addJavascriptInterface(new C10599a(this, this), C10599a.f35995a);
        this.webView.setWebViewClient(new WebViewClient() { // from class: com.one.cucumber.ui.web.WebActivity.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                WebActivity webActivity = WebActivity.this;
                webActivity.log("[shouldOverrideUrlLoading] url: " + str);
                WebActivity.this.webView.loadUrl(str);
                return true;
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                WebActivity webActivity = WebActivity.this;
                webActivity.log("[onPageStarted] url: " + str);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                WebActivity webActivity = WebActivity.this;
                webActivity.log("[onPageFinished] url: " + str);
            }
        });
        this.webView.setWebChromeClient(new C105972());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.web.WebActivity$2 */
    /* loaded from: classes4.dex */
    public class C105972 extends WebChromeClient {
        C105972() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            WebActivity.this.log("[onShowFileChooser]");
            WebActivity.this.callFileChooserBack(null);
            WebActivity.this.filePathCallback = valueCallback;
            WebActivity.this.runOnUiThread(new Runnable() { // from class: com.one.cucumber.ui.web.-$$Lambda$WebActivity$2$lCAoRQVNNATycD7kZvBOj_gnpHk
                @Override // java.lang.Runnable
                public final void run() {
                    WebActivity.C105972.this.m36787a();
                }
            });
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m36787a() {
            WebActivity.this.showFileChooser();
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            super.onShowCustomView(view, customViewCallback);
            WebActivity.this.getWindow().addFlags(1152);
            WebActivity.this.webView.setVisibility(8);
            WebActivity.this.webView.setBackgroundColor(-16777216);
            WebActivity.this.customViewContainer.setVisibility(0);
            WebActivity.this.customViewContainer.addView(view);
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            super.onHideCustomView();
            WebActivity.this.getWindow().clearFlags(1152);
            WebActivity.this.webView.setVisibility(0);
            WebActivity.this.webView.setBackgroundColor(-1);
            WebActivity.this.customViewContainer.setVisibility(8);
            WebActivity.this.customViewContainer.removeAllViews();
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            WebActivity webActivity = WebActivity.this;
            webActivity.log("[onReceivedTitle] title: " + str);
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, final int i) {
            WebActivity webActivity = WebActivity.this;
            webActivity.log("[onProgressChanged] progress: " + i + "%");
            WebActivity.this.runOnUiThread(new Runnable() { // from class: com.one.cucumber.ui.web.-$$Lambda$WebActivity$2$WtZ-eJf-6V30-hv97Pgb8FLk_78
                @Override // java.lang.Runnable
                public final void run() {
                    WebActivity.C105972.this.m36786a(i);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m36786a(int i) {
            ProgressBar progressBar = WebActivity.this.pbLoadProgress;
            if (i == 100) {
                i = 0;
            }
            progressBar.setProgress(i);
        }
    }

    @Override // com.one.cucumber.p292ui.web.C10599a.AbstractC10600a
    public void onJsStartActivity(Intent intent) {
        try {
            startActivityForResult(intent, 1000);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.one.cucumber.p292ui.web.C10599a.AbstractC10600a
    public void onJsFinish() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1000) {
            log("[onActivityResult] refresh page");
            this.webView.loadUrl("javascript:mtJsBridgeRefresh()");
        } else if (i == 1001) {
            try {
                List<Uri> a = C17381b.m18541a(intent);
                if (C10708m.m36153a(a)) {
                    Uri uri = a.get(0);
                    log("[onActivityResult] file chooser: " + uri);
                    callFileChooserBack(new Uri[]{uri});
                } else {
                    log("[onActivityResult] file chooser: null");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.webView.canGoBack()) {
            this.webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.support.p022v7.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        callH5GoBack();
        return true;
    }

    private void callH5GoBack() {
        try {
            this.webView.evaluateJavascript("javascript:jsBridgeGoBack()", new ValueCallback() { // from class: com.one.cucumber.ui.web.-$$Lambda$WebActivity$mMQt-bUqcPORLh0QIzVQ6_0ctHw
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    WebActivity.this.lambda$callH5GoBack$0$WebActivity((String) obj);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            onBackPressed();
        }
    }

    public /* synthetic */ void lambda$callH5GoBack$0$WebActivity(String str) {
        if (!TextUtils.equals(str, "1")) {
            runOnUiThread(new Runnable() { // from class: com.one.cucumber.ui.web.-$$Lambda$Cr-pWKZxLC6x_eh-sBbRCj00-bg
                @Override // java.lang.Runnable
                public final void run() {
                    WebActivity.this.onBackPressed();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callFileChooserBack(@AbstractC0209ag Uri[] uriArr) {
        ValueCallback<Uri[]> valueCallback = this.filePathCallback;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(uriArr);
            this.filePathCallback = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showFileChooser() {
        new RxPermissions(this).request("android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA").subscribe(new AbstractC17742ag<Boolean>() { // from class: com.one.cucumber.ui.web.WebActivity.3
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
            }

            /* renamed from: a */
            public void onNext(Boolean bool) {
                if (!bool.booleanValue()) {
                    C10650ay.m36472a(C8607R.string.pls_open_file_permission);
                    return;
                }
                C17384c a = C17381b.m18542a(WebActivity.this).m18538a(MimeType.ofImage(), true).m18519a(true).m18517b(true).m18515c(true).m18528a(C8607R.style.Matisse_theme1);
                a.m18523a(new C17399a(true, C10680c.m36263u() + ".imgProvider")).m18518b(1).m18513d(false).m18525a(new C17383a()).m18506j(1001);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"LogNotTimber"})
    public void log(String str) {
        C10624ag.m36657b(TAG, str);
    }
}
