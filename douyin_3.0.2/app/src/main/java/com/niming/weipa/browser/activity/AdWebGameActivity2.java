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
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.Toolbar;
import butterknife.BindView;
import butterknife.OnClick;
import com.alipay.sdk.p106a.C1422a;
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.browser.utils.AndroidInterface;
import com.niming.weipa.utils.L;
import com.niming.weipa.widget.WebBackImage;
import java.util.List;
import ren.yale.android.cachewebviewlib.WebViewCacheInterceptorInst;

/* loaded from: classes2.dex */
public class AdWebGameActivity2 extends BaseActivity {

    /* renamed from: a */
    public static final String f26902a = "url_key";

    /* renamed from: h */
    private static final int f26903h = 10000;

    /* renamed from: b */
    boolean f26904b = true;

    /* renamed from: c */
    private String f26905c;

    /* renamed from: d */
    private boolean f26906d;

    /* renamed from: e */
    private boolean f26907e;

    /* renamed from: f */
    private ValueCallback<Uri> f26908f;

    /* renamed from: g */
    private ValueCallback<Uri[]> f26909g;
    @BindView(R.id.toolbar_title)
    TextView mTitleTextView;
    @BindView(R.id.toolbar)
    Toolbar toolbar;
    @BindView(R.id.web_back_image)
    WebBackImage web_back_image;
    @BindView(R.id.webview)
    WebView webview;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_ad_web_game;
    }

    /* renamed from: a */
    public static void m9105a(Context context, String str, boolean z, boolean z2) {
        if (!TextUtils.isEmpty(str)) {
            Intent intent = new Intent(context, AdWebGameActivity2.class);
            intent.putExtra(f26902a, str);
            intent.putExtra("isChace", z);
            intent.putExtra("showTitle", z2);
            context.startActivity(intent);
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        this.f26905c = getIntent().getStringExtra(f26902a);
        int i = 0;
        this.f26906d = getIntent().getBooleanExtra("isChace", false);
        this.f26907e = getIntent().getBooleanExtra("showTitle", false);
        Toolbar toolbar = this.toolbar;
        if (!this.f26907e) {
            i = 8;
        }
        toolbar.setVisibility(i);
        m9089e();
        m9093c();
        m9097b();
        if (bundle == null) {
            if (this.f26906d) {
                WebViewCacheInterceptorInst.m504d().mo501a(this.webview, this.f26905c);
            } else {
                this.webview.loadUrl(this.f26905c);
            }
        }
        this.web_back_image.setOnFinishClickListener(new WebBackImage.AbstractC5555b() { // from class: com.niming.weipa.browser.activity.AdWebGameActivity2.1
            @Override // com.niming.weipa.widget.WebBackImage.AbstractC5555b
            /* renamed from: a */
            public void mo6198a() {
                AdWebGameActivity2.this.finish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (BarUtils.m26407d() && !this.f26907e) {
            BarUtils.m26411c((Activity) this, false);
        }
    }

    /* renamed from: b */
    private void m9097b() {
        this.webview.setWebChromeClient(new WebChromeClient() { // from class: com.niming.weipa.browser.activity.AdWebGameActivity2.2
            /* renamed from: a */
            public void m9088a(ValueCallback<Uri> valueCallback) {
                AdWebGameActivity2.this.f26908f = valueCallback;
                AdWebGameActivity2.this.m9090d();
            }

            /* renamed from: a */
            public void m9087a(ValueCallback valueCallback, String str) {
                AdWebGameActivity2.this.f26908f = valueCallback;
                AdWebGameActivity2.this.m9090d();
            }

            /* renamed from: a */
            public void m9086a(ValueCallback<Uri> valueCallback, String str, String str2) {
                AdWebGameActivity2.this.f26908f = valueCallback;
                AdWebGameActivity2.this.m9090d();
            }

            @Override // android.webkit.WebChromeClient
            public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                AdWebGameActivity2.this.f26909g = valueCallback;
                AdWebGameActivity2.this.m9090d();
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView, String str) {
                super.onReceivedTitle(webView, str);
                if (AdWebGameActivity2.this.mTitleTextView != null && !TextUtils.isEmpty(str)) {
                    if (str.length() > 20) {
                        str = str.substring(0, 20).concat("...");
                    }
                    AdWebGameActivity2.this.mTitleTextView.setText(str);
                }
            }
        });
    }

    /* renamed from: c */
    private void m9093c() {
        this.webview.setWebViewClient(new WebViewClient() { // from class: com.niming.weipa.browser.activity.AdWebGameActivity2.3
            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                AdWebGameActivity2 adWebGameActivity2 = AdWebGameActivity2.this;
                adWebGameActivity2.setStatusLoading(adWebGameActivity2.webview);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                AdWebGameActivity2.this.setStatusComplete();
                if (BarUtils.m26407d() && !AdWebGameActivity2.this.f26907e) {
                    BarUtils.m26411c((Activity) AdWebGameActivity2.this, false);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                sslErrorHandler.proceed();
            }

            @Override // android.webkit.WebViewClient
            @TargetApi(21)
            public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                AdWebGameActivity2.this.m9099a(webResourceRequest.getUrl().toString(), webView);
                return true;
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                AdWebGameActivity2.this.m9099a(str, webView);
                return true;
            }

            @Override // android.webkit.WebViewClient
            @Nullable
            @TargetApi(21)
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                L.m6387a("shouldInterceptRequest", "shouldInterceptRequest");
                if (AdWebGameActivity2.this.f26906d) {
                    return WebViewCacheInterceptorInst.m504d().mo502a(webResourceRequest);
                }
                return super.shouldInterceptRequest(webView, webResourceRequest);
            }

            @Override // android.webkit.WebViewClient
            @Nullable
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                L.m6387a("shouldInterceptRequest", "shouldInterceptRequest url");
                if (AdWebGameActivity2.this.f26906d) {
                    return WebViewCacheInterceptorInst.m504d().mo499a(str);
                }
                return super.shouldInterceptRequest(webView, str);
            }

            @Override // android.webkit.WebViewClient
            public void onLoadResource(WebView webView, String str) {
                super.onLoadResource(webView, str);
            }

            @Override // android.webkit.WebViewClient
            @RequiresApi(api = 23)
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                L.m6387a("shouldInterceptRequest", "onReceivedError ");
                webResourceError.getErrorCode();
                webResourceError.getDescription().toString();
                webResourceRequest.getUrl().toString();
                super.onReceivedError(webView, webResourceRequest, webResourceError);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m9090d() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        startActivityForResult(Intent.createChooser(intent, "Image Chooser"), 10000);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != 10000) {
            ValueCallback<Uri> valueCallback = this.f26908f;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
                this.f26908f = null;
                return;
            }
            ValueCallback<Uri[]> valueCallback2 = this.f26909g;
            if (valueCallback2 != null) {
                valueCallback2.onReceiveValue(null);
                this.f26909g = null;
            }
        } else if (this.f26908f != null || this.f26909g != null) {
            Uri data = (intent == null || i2 != -1) ? null : intent.getData();
            if (this.f26909g != null) {
                m9107a(i, i2, intent);
                return;
            }
            ValueCallback<Uri> valueCallback3 = this.f26908f;
            if (valueCallback3 != null) {
                valueCallback3.onReceiveValue(data);
                this.f26908f = null;
            }
        }
    }

    @TargetApi(21)
    /* renamed from: a */
    private void m9107a(int i, int i2, Intent intent) {
        Uri[] uriArr;
        if (i == 10000 && this.f26909g != null) {
            if (i2 != -1 || intent == null) {
                uriArr = null;
            } else {
                String dataString = intent.getDataString();
                ClipData clipData = intent.getClipData();
                if (clipData != null) {
                    uriArr = new Uri[clipData.getItemCount()];
                    for (int i3 = 0; i3 < clipData.getItemCount(); i3++) {
                        uriArr[i3] = clipData.getItemAt(i3).getUri();
                    }
                } else {
                    uriArr = null;
                }
                if (dataString != null) {
                    uriArr = new Uri[]{Uri.parse(dataString)};
                }
            }
            this.f26909g.onReceiveValue(uriArr);
            this.f26909g = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9099a(String str, WebView webView) {
        try {
            if (str.startsWith(C1422a.f9575l) || str.startsWith("weixin://wap/pay?")) {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                startActivity(intent);
            } else if (str.contains("platformapi/startapp")) {
                Intent parseUri = Intent.parseUri(str, 1);
                parseUri.addCategory("android.intent.category.BROWSABLE");
                parseUri.setComponent(null);
                startActivity(parseUri);
            } else if (Build.VERSION.SDK_INT > 23 && str.contains("platformapi") && str.contains("startapp")) {
                Intent parseUri2 = Intent.parseUri(str, 1);
                parseUri2.addCategory("android.intent.category.BROWSABLE");
                parseUri2.setComponent(null);
                startActivity(parseUri2);
            } else if (str.contains("download")) {
                startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            } else if (this.f26906d) {
                WebViewCacheInterceptorInst.m504d().mo501a(this.webview, str);
            } else {
                webView.loadUrl(str);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private void m9100a(String str) {
        try {
            Intent parseUri = Intent.parseUri(str, 1);
            parseUri.addCategory("android.intent.category.BROWSABLE");
            parseUri.setComponent(null);
            startActivity(parseUri);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    private boolean m9094b(String str) {
        if (str.startsWith("weixin://wap/pay?") && this.f26904b) {
            if (m9106a(this.activity)) {
                this.f26904b = false;
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                this.activity.startActivity(intent);
                return true;
            }
            ToastUtils.m26597a("您未安装微信~ 请安装微信并支付，祝您生活愉快");
            this.webview.goBack();
        }
        return true;
    }

    /* renamed from: a */
    public boolean m9106a(Context context) {
        List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
        if (installedPackages != null) {
            for (int i = 0; i < installedPackages.size(); i++) {
                if (installedPackages.get(i).packageName.equals("com.tencent.mm")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: e */
    private void m9089e() {
        WebSettings settings = this.webview.getSettings();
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
        this.webview.addJavascriptInterface(new AndroidInterface(this), "androidWP");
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
        this.webview.setDownloadListener(new DownloadListener() { // from class: com.niming.weipa.browser.activity.AdWebGameActivity2.4
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                AdWebGameActivity2.this.m9091c(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m9091c(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.BROWSABLE");
        intent.setData(Uri.parse(str));
        startActivity(intent);
    }

    /* renamed from: a */
    private void m9098a(String str, String str2, String str3) {
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
        request.allowScanningByMediaScanner();
        request.setNotificationVisibility(1);
        request.setAllowedOverMetered(false);
        request.setVisibleInDownloadsUi(false);
        request.setAllowedOverRoaming(true);
        request.setAllowedNetworkTypes(2);
        String guessFileName = URLUtil.guessFileName(str, str2, str3);
        LogUtils.m27671b("fileName:{}", guessFileName);
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
        LogUtils.m27671b("downloadId:{}", Long.valueOf(((DownloadManager) getSystemService("download")).enqueue(request)));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        boolean canGoBack = this.webview.canGoBack();
        String originalUrl = this.webview.copyBackForwardList().getCurrentItem().getOriginalUrl();
        LogUtils.m27671b("stringExtra = " + this.f26905c);
        LogUtils.m27671b("originalUrl = " + originalUrl);
        if (canGoBack && !originalUrl.equals(this.f26905c)) {
            if (!originalUrl.equals(this.f26905c + "/index")) {
                this.webview.goBack();
                return;
            }
        }
        super.onBackPressed();
    }

    @OnClick({R.id.iv_back, R.id.iv_finish})
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.iv_back) {
            onBackPressed();
        } else if (id == R.id.iv_finish) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.webview.saveState(bundle);
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        this.webview.restoreState(bundle);
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        m9108a();
        super.onDestroy();
    }

    /* renamed from: a */
    public void m9108a() {
        WebView webView = this.webview;
        if (webView != null) {
            ViewParent parent = webView.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(this.webview);
            }
            this.webview.stopLoading();
            this.webview.getSettings().setJavaScriptEnabled(false);
            this.webview.removeAllViews();
            this.webview.destroy();
        }
    }
}
