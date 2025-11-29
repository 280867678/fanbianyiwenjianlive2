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
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebHistoryItem;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.Toolbar;
import butterknife.BindView;
import com.alipay.sdk.p113a.C1634a;
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.browser.utils.AndroidInterface;
import com.niming.weipa.utils.L;
import com.wechat.gogogo_0423.R;
import java.util.List;
import ren.yale.android.cachewebviewlib.WebViewCacheInterceptorInst;

/* loaded from: classes2.dex */
public class WebViewActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f29162a = "url_key";

    /* renamed from: b */
    public static final int f29163b = 121;

    /* renamed from: c */
    public static final int f29164c = 2223;

    /* renamed from: j */
    private static final int f29165j = 10000;

    /* renamed from: d */
    boolean f29166d = true;

    /* renamed from: e */
    private String f29167e;

    /* renamed from: f */
    private boolean f29168f;

    /* renamed from: g */
    private boolean f29169g;

    /* renamed from: h */
    private ValueCallback<Uri> f29170h;

    /* renamed from: i */
    private ValueCallback<Uri[]> f29171i;
    @BindView(R.id.titleView)
    TitleView titleView;
    @BindView(R.id.toolbar)
    Toolbar toolbar;
    @BindView(R.id.webview)
    WebView webview;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_webview_game;
    }

    /* renamed from: a */
    public static void m11403a(Context context, String str, boolean z, boolean z2) {
        if (!TextUtils.isEmpty(str)) {
            Intent intent = new Intent(context, WebViewActivity.class);
            intent.putExtra("url_key", str);
            intent.putExtra("isChace", z);
            intent.putExtra("showTitle", z2);
            context.startActivity(intent);
        }
    }

    /* renamed from: a */
    public static void m11405a(Activity activity, String str, boolean z, boolean z2) {
        if (!TextUtils.isEmpty(str)) {
            Intent intent = new Intent(activity, WebViewActivity.class);
            intent.putExtra("url_key", str);
            intent.putExtra("isChace", z);
            intent.putExtra("showTitle", z2);
            activity.startActivityForResult(intent, 121);
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        this.f29167e = getIntent().getStringExtra("url_key");
        int i = 0;
        this.f29168f = getIntent().getBooleanExtra("isChace", false);
        this.f29169g = getIntent().getBooleanExtra("showTitle", false);
        Toolbar toolbar = this.toolbar;
        if (!this.f29169g) {
            i = 8;
        }
        toolbar.setVisibility(i);
        m11387e();
        m11391c();
        m11395b();
        if (bundle == null) {
            if (this.f29168f) {
                WebViewCacheInterceptorInst.m504d().mo501a(this.webview, this.f29167e);
            } else {
                this.webview.loadUrl(this.f29167e);
            }
        }
        this.titleView.m11731b(R.drawable.icon_white_arrow_left, new View.OnClickListener() { // from class: com.niming.weipa.browser.activity.WebViewActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WebViewActivity.this.onBackPressed();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (BarUtils.m29517d() && !this.f29169g) {
            BarUtils.m29521c((Activity) this, false);
        }
    }

    /* renamed from: b */
    private void m11395b() {
        this.webview.setWebChromeClient(new WebChromeClient() { // from class: com.niming.weipa.browser.activity.WebViewActivity.2
            /* renamed from: a */
            public void m11386a(ValueCallback<Uri> valueCallback) {
                WebViewActivity.this.f29170h = valueCallback;
                WebViewActivity.this.m11388d();
            }

            /* renamed from: a */
            public void m11385a(ValueCallback valueCallback, String str) {
                WebViewActivity.this.f29170h = valueCallback;
                WebViewActivity.this.m11388d();
            }

            /* renamed from: a */
            public void m11384a(ValueCallback<Uri> valueCallback, String str, String str2) {
                WebViewActivity.this.f29170h = valueCallback;
                WebViewActivity.this.m11388d();
            }

            @Override // android.webkit.WebChromeClient
            public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                WebViewActivity.this.f29171i = valueCallback;
                WebViewActivity.this.m11388d();
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView, String str) {
                super.onReceivedTitle(webView, str);
                if (!TextUtils.isEmpty(str)) {
                    if (str.length() > 20) {
                        str = str.substring(0, 20).concat("...");
                    }
                    WebViewActivity.this.titleView.setTitle(str);
                }
            }
        });
    }

    /* renamed from: c */
    private void m11391c() {
        this.webview.setWebViewClient(new WebViewClient() { // from class: com.niming.weipa.browser.activity.WebViewActivity.3
            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                WebViewActivity webViewActivity = WebViewActivity.this;
                webViewActivity.setStatusLoading(webViewActivity.webview);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                WebViewActivity.this.setStatusComplete();
                if (BarUtils.m29517d() && !WebViewActivity.this.f29169g) {
                    BarUtils.m29521c((Activity) WebViewActivity.this, false);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                sslErrorHandler.proceed();
            }

            @Override // android.webkit.WebViewClient
            @TargetApi(21)
            public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                WebViewActivity.this.m11397a(webResourceRequest.getUrl().toString(), webView);
                return true;
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                WebViewActivity.this.m11397a(str, webView);
                return true;
            }

            @Override // android.webkit.WebViewClient
            @Nullable
            @TargetApi(21)
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                L.m6439a("shouldInterceptRequest", "shouldInterceptRequest");
                if (WebViewActivity.this.f29168f) {
                    return WebViewCacheInterceptorInst.m504d().mo502a(webResourceRequest);
                }
                return super.shouldInterceptRequest(webView, webResourceRequest);
            }

            @Override // android.webkit.WebViewClient
            @Nullable
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                L.m6439a("shouldInterceptRequest", "shouldInterceptRequest url");
                if (WebViewActivity.this.f29168f) {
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
                L.m6439a("shouldInterceptRequest", "onReceivedError ");
                webResourceError.getErrorCode();
                webResourceError.getDescription().toString();
                webResourceRequest.getUrl().toString();
                super.onReceivedError(webView, webResourceRequest, webResourceError);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m11388d() {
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
            ValueCallback<Uri> valueCallback = this.f29170h;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
                this.f29170h = null;
                return;
            }
            ValueCallback<Uri[]> valueCallback2 = this.f29171i;
            if (valueCallback2 != null) {
                valueCallback2.onReceiveValue(null);
                this.f29171i = null;
            }
        } else if (this.f29170h != null || this.f29171i != null) {
            Uri data = (intent == null || i2 != -1) ? null : intent.getData();
            if (this.f29171i != null) {
                m11406a(i, i2, intent);
                return;
            }
            ValueCallback<Uri> valueCallback3 = this.f29170h;
            if (valueCallback3 != null) {
                valueCallback3.onReceiveValue(data);
                this.f29170h = null;
            }
        }
    }

    @TargetApi(21)
    /* renamed from: a */
    private void m11406a(int i, int i2, Intent intent) {
        Uri[] uriArr;
        if (i == 10000 && this.f29171i != null) {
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
            this.f29171i.onReceiveValue(uriArr);
            this.f29171i = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11397a(String str, WebView webView) {
        try {
            if (str.startsWith(C1634a.f11105l) || str.startsWith("weixin://wap/pay?")) {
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
            } else if (this.f29168f) {
                WebViewCacheInterceptorInst.m504d().mo501a(this.webview, str);
            } else {
                webView.loadUrl(str);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private void m11398a(String str) {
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
    private boolean m11392b(String str) {
        if (str.startsWith("weixin://wap/pay?") && this.f29166d) {
            if (m11404a(this.activity)) {
                this.f29166d = false;
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                this.activity.startActivity(intent);
                return true;
            }
            ToastUtils.m30055a("您未安装微信~ 请安装微信并支付，祝您生活愉快");
            this.webview.goBack();
        }
        return true;
    }

    /* renamed from: a */
    public boolean m11404a(Context context) {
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
    private void m11387e() {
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
        this.webview.setDownloadListener(new DownloadListener() { // from class: com.niming.weipa.browser.activity.WebViewActivity.4
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                WebViewActivity.this.m11389c(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m11389c(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.BROWSABLE");
        intent.setData(Uri.parse(str));
        startActivity(intent);
    }

    /* renamed from: a */
    private void m11396a(String str, String str2, String str3) {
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
        LogUtils.m31413b("downloadId:{}", Long.valueOf(((DownloadManager) getSystemService("download")).enqueue(request)));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        setResult(f29164c);
        boolean canGoBack = this.webview.canGoBack();
        WebBackForwardList copyBackForwardList = this.webview.copyBackForwardList();
        if (copyBackForwardList == null) {
            super.onBackPressed();
            return;
        }
        WebHistoryItem currentItem = copyBackForwardList.getCurrentItem();
        if (currentItem == null) {
            super.onBackPressed();
            return;
        }
        String originalUrl = currentItem.getOriginalUrl();
        if (TextUtils.isEmpty(originalUrl)) {
            super.onBackPressed();
            return;
        }
        LogUtils.m31413b("stringExtra = " + this.f29167e);
        LogUtils.m31413b("originalUrl = " + originalUrl);
        if (canGoBack && !originalUrl.equals(this.f29167e)) {
            if (!originalUrl.equals(this.f29167e + "/index")) {
                this.webview.goBack();
                return;
            }
        }
        super.onBackPressed();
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
        m11407a();
        super.onDestroy();
    }

    /* renamed from: a */
    public void m11407a() {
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
