package com.one.cucumber.p292ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.entity.HtmlConfig;
import com.one.cucumber.utils.C10624ag;

/* renamed from: com.one.cucumber.ui.HSActivity */
/* loaded from: classes4.dex */
public class HSActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f30992a = "html_config";

    /* renamed from: d */
    public static final int f30993d = 2;

    /* renamed from: g */
    private static final int f30994g = 1;

    /* renamed from: b */
    public ValueCallback<Uri[]> f30995b;

    /* renamed from: c */
    public ValueCallback<Uri> f30996c;

    /* renamed from: e */
    private WebView f30997e;

    /* renamed from: f */
    private HtmlConfig f30998f;

    /* renamed from: h */
    private WebChromeClient f30999h = new WebChromeClient() { // from class: com.one.cucumber.ui.HSActivity.2
        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
        }

        public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
            HSActivity.this.m40374a(valueCallback);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            HSActivity.this.m40370b(valueCallback);
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
            if (HSActivity.this.f30998f.isDynamicTitle()) {
                HSActivity.this.titleTV.setText(str);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
            callback.invoke(str, true, false);
            super.onGeolocationPermissionsShowPrompt(str, callback);
        }
    };

    /* renamed from: i */
    private WebViewClient f31000i = new WebViewClient() { // from class: com.one.cucumber.ui.HSActivity.3
        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            String str2 = HSActivity.this.TAG;
            C10624ag.m36660a(str2, "重定向的url:" + str);
            return super.shouldOverrideUrlLoading(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            String str2 = HSActivity.this.TAG;
            C10624ag.m36660a(str2, "页面开始加载的url:" + str);
            HSActivity.this.showWaitingDialog();
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            String str2 = HSActivity.this.TAG;
            C10624ag.m36660a(str2, "页面加载结束的url:" + str);
            HSActivity.this.hideWaitingDialog();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            HSActivity.this.hideWaitingDialog();
        }

        @Override // android.webkit.WebViewClient
        public void onFormResubmission(WebView webView, Message message, Message message2) {
            message2.sendToTarget();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            sslErrorHandler.proceed();
        }
    };

    /* renamed from: a */
    public static void m40375a(Context context, HtmlConfig htmlConfig) {
        Intent intent = new Intent(context, HSActivity.class);
        intent.putExtra("html_config", htmlConfig);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m40376a();
        m40371b();
    }

    /* renamed from: a */
    private void m40376a() {
        WebSettings settings = this.f30997e.getSettings();
        settings.setAllowFileAccess(true);
        settings.setBuiltInZoomControls(true);
        settings.setSupportZoom(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptEnabled(true);
        settings.setCacheMode(2);
        settings.setPluginState(WebSettings.PluginState.OFF);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setBlockNetworkImage(false);
        settings.setGeolocationEnabled(true);
        settings.setDomStorageEnabled(true);
        this.f30997e.setWebChromeClient(this.f30999h);
        this.f30997e.setWebViewClient(this.f31000i);
        if (Build.VERSION.SDK_INT >= 21) {
            this.f30997e.getSettings().setMixedContentMode(0);
        }
        if (Build.VERSION.SDK_INT >= 11) {
            this.f30997e.getSettings().setDisplayZoomControls(false);
        }
        this.f30997e.setDownloadListener(new DownloadListener() { // from class: com.one.cucumber.ui.HSActivity.1
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                HSActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            }
        });
    }

    /* renamed from: b */
    private void m40371b() {
        initTitleBar();
        this.f30998f = (HtmlConfig) getIntent().getSerializableExtra("html_config");
        if (!TextUtils.isEmpty(this.f30998f.getTitle())) {
            this.titleTV.setText(this.f30998f.getTitle());
        }
        this.f30997e.loadUrl(this.f30998f.getUrl());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m40374a(ValueCallback<Uri> valueCallback) {
        this.f30996c = valueCallback;
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("image/*");
        startActivityForResult(Intent.createChooser(intent, "File Chooser"), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m40370b(ValueCallback<Uri[]> valueCallback) {
        this.f30995b = valueCallback;
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("image/*");
        Intent intent2 = new Intent("android.intent.action.CHOOSER");
        intent2.putExtra("android.intent.extra.INTENT", intent);
        intent2.putExtra("android.intent.extra.TITLE", "Image Chooser");
        startActivityForResult(intent2, 2);
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        ValueCallback<Uri[]> valueCallback;
        Uri data = (intent == null || i2 != -1) ? null : intent.getData();
        if (i == 1) {
            ValueCallback<Uri> valueCallback2 = this.f30996c;
            if (valueCallback2 != null) {
                valueCallback2.onReceiveValue(data);
                this.f30996c = null;
            }
        } else if (i == 2 && (valueCallback = this.f30995b) != null) {
            if (data != null) {
                valueCallback.onReceiveValue(new Uri[]{data});
            } else {
                valueCallback.onReceiveValue(new Uri[0]);
            }
            this.f30995b = null;
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f30997e.canGoBack()) {
            this.f30997e.goBack();
            return;
        }
        if (this.f30998f.getClazz() != null) {
            startActivity(new Intent(this, this.f30998f.getClazz()));
        }
        super.onBackPressed();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_html_show;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f30997e = (WebView) findViewById(C8607R.C8610id.webView);
    }
}
