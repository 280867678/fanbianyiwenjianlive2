package com.one.cucumber.p292ui;

import android.annotation.SuppressLint;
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
import android.webkit.JavascriptInterface;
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

/* renamed from: com.one.cucumber.ui.PayShowPaymentHtmlActivity */
/* loaded from: classes4.dex */
public class PayShowPaymentHtmlActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f31044a = "html_config";

    /* renamed from: d */
    public static final int f31045d = 2;

    /* renamed from: g */
    private static final int f31046g = 1;

    /* renamed from: b */
    public ValueCallback<Uri[]> f31047b;

    /* renamed from: c */
    public ValueCallback<Uri> f31048c;

    /* renamed from: e */
    private WebView f31049e;

    /* renamed from: f */
    private HtmlConfig f31050f;

    /* renamed from: h */
    private WebChromeClient f31051h = new WebChromeClient() { // from class: com.one.cucumber.ui.PayShowPaymentHtmlActivity.2
        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
        }

        public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
            PayShowPaymentHtmlActivity.this.m40349a(valueCallback);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            PayShowPaymentHtmlActivity.this.m40345b(valueCallback);
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
            if (PayShowPaymentHtmlActivity.this.f31050f.isDynamicTitle()) {
                PayShowPaymentHtmlActivity.this.titleTV.setText(str);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
            callback.invoke(str, true, false);
            super.onGeolocationPermissionsShowPrompt(str, callback);
        }
    };

    /* renamed from: i */
    private WebViewClient f31052i = new WebViewClient() { // from class: com.one.cucumber.ui.PayShowPaymentHtmlActivity.3
        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            String str2 = PayShowPaymentHtmlActivity.this.TAG;
            C10624ag.m36660a(str2, "重定向的url:" + str);
            Uri parse = Uri.parse(str);
            if (!parse.getScheme().contains("alipay")) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            PayShowPaymentHtmlActivity.this.startActivity(new Intent("android.intent.action.VIEW", parse));
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            String str2 = PayShowPaymentHtmlActivity.this.TAG;
            C10624ag.m36660a(str2, "页面开始加载的url:" + str);
            PayShowPaymentHtmlActivity.this.showWaitingDialog();
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            String str2 = PayShowPaymentHtmlActivity.this.TAG;
            C10624ag.m36660a(str2, "页面加载结束的url:" + str);
            PayShowPaymentHtmlActivity.this.hideWaitingDialog();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            PayShowPaymentHtmlActivity.this.hideWaitingDialog();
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
    public static void m40350a(Context context, HtmlConfig htmlConfig) {
        Intent intent = new Intent(context, HSActivity.class);
        intent.putExtra("html_config", htmlConfig);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m40346b();
        m40342c();
    }

    /* renamed from: b */
    private void m40346b() {
        WebSettings settings = this.f31049e.getSettings();
        settings.setAllowFileAccess(true);
        settings.setBuiltInZoomControls(true);
        settings.setSupportZoom(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptEnabled(true);
        settings.setCacheMode(2);
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setBlockNetworkImage(false);
        settings.setGeolocationEnabled(true);
        settings.setDomStorageEnabled(true);
        this.f31049e.setWebChromeClient(this.f31051h);
        this.f31049e.setWebViewClient(this.f31052i);
        if (Build.VERSION.SDK_INT >= 21) {
            this.f31049e.getSettings().setMixedContentMode(0);
        }
        if (Build.VERSION.SDK_INT >= 11) {
            this.f31049e.getSettings().setDisplayZoomControls(false);
        }
        this.f31049e.setDownloadListener(new DownloadListener() { // from class: com.one.cucumber.ui.PayShowPaymentHtmlActivity.1
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                PayShowPaymentHtmlActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            }
        });
    }

    /* renamed from: c */
    private void m40342c() {
        initTitleBar();
        this.f31050f = (HtmlConfig) getIntent().getSerializableExtra("html_config");
        if (!TextUtils.isEmpty(this.f31050f.getTitle())) {
            this.titleTV.setText(this.f31050f.getTitle());
        }
        this.f31049e.loadUrl(this.f31050f.getUrl());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m40349a(ValueCallback<Uri> valueCallback) {
        this.f31048c = valueCallback;
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("image/*");
        startActivityForResult(Intent.createChooser(intent, "File Chooser"), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m40345b(ValueCallback<Uri[]> valueCallback) {
        this.f31047b = valueCallback;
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
            ValueCallback<Uri> valueCallback2 = this.f31048c;
            if (valueCallback2 != null) {
                valueCallback2.onReceiveValue(data);
                this.f31048c = null;
            }
        } else if (i == 2 && (valueCallback = this.f31047b) != null) {
            if (data != null) {
                valueCallback.onReceiveValue(new Uri[]{data});
            } else {
                valueCallback.onReceiveValue(new Uri[0]);
            }
            this.f31047b = null;
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f31049e.canGoBack()) {
            this.f31049e.goBack();
            return;
        }
        if (this.f31050f.getClazz() != null) {
            startActivity(new Intent(this, this.f31050f.getClazz()));
        }
        super.onBackPressed();
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public void m40351a() {
        this.f31049e.addJavascriptInterface(new C9350a(), "android");
        this.f31049e.evaluateJavascript("javascript:callActivity123123()", new ValueCallback<String>() { // from class: com.one.cucumber.ui.PayShowPaymentHtmlActivity.4
            /* renamed from: a */
            public void onReceiveValue(String str) {
                C10624ag.m36660a("", "");
            }
        });
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_pay_html_show;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31049e = (WebView) findViewById(C8607R.C8610id.webView);
    }

    /* renamed from: com.one.cucumber.ui.PayShowPaymentHtmlActivity$a */
    /* loaded from: classes4.dex */
    public class C9350a {
        @JavascriptInterface
        public void callActivity(String str) {
        }

        public C9350a() {
        }
    }
}
