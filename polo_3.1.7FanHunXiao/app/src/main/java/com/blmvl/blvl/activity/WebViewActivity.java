package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.RequiresApi;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import com.luck.picture.lib.config.PictureConfig;
import com.lzy.okgo.model.Progress;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.JumpUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.L;
import p067e.p130f.p131a.p135d.WebViewUtil;

/* loaded from: classes.dex */
public class WebViewActivity extends AbsActivity {

    /* renamed from: b */
    public ProgressBar f968b;

    /* renamed from: c */
    public WebView f969c;

    /* renamed from: d */
    public ValueCallback<Uri> f970d;

    /* renamed from: e */
    public ValueCallback<Uri[]> f971e;

    /* renamed from: com.blmvl.blvl.activity.WebViewActivity$a */
    /* loaded from: classes.dex */
    public class C0705a extends WebViewClient {
        public C0705a() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            WebViewActivity.this.m21291d(webView.getTitle());
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            L.m9079a("H5----1---->" + str);
            try {
                if (str.startsWith("boluomncode://share")) {
                    MyQRCodeActivity.m21004a(WebViewActivity.this);
                    return true;
                } else if (str.startsWith("boluomncode://person")) {
                    HomePageActivity.m21102a(WebViewActivity.this, Integer.parseInt(str.substring(str.indexOf("uid") + 4)));
                    return true;
                } else if (str.startsWith("boluomncode://tag")) {
                    TagVideoActivity.m20797a(WebViewActivity.this, str.substring(str.indexOf(Progress.TAG) + 4));
                    return true;
                } else if (str.startsWith("boluomncode://register")) {
                    RegisterLoginActivity.m20956a(WebViewActivity.this);
                    return true;
                } else if (str.startsWith("boluomncode://pvv")) {
                    BuyMemberActivity.m21257a(WebViewActivity.this);
                    return true;
                } else if (str.startsWith("boluomncode://elink")) {
                    WebViewUtil.m9087a(WebViewActivity.this, str.substring(str.indexOf("url") + 4));
                    return true;
                } else if (str.startsWith("boluomncode://uploadvideo")) {
                    JumpUtil.m9417a().m9415a(WebViewActivity.this);
                    return true;
                } else if (str.startsWith("weixin://") || str.startsWith("alipays://") || str.startsWith("mailto://") || str.startsWith("tel://")) {
                    WebViewActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                    return true;
                } else {
                    webView.loadUrl(str);
                    return true;
                }
            } catch (Exception unused) {
                return false;
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.WebViewActivity$b */
    /* loaded from: classes.dex */
    public class C0706b extends WebChromeClient {
        public C0706b() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            if (i == 100) {
                WebViewActivity.this.f968b.setVisibility(8);
            } else {
                WebViewActivity.this.f968b.setProgress(i);
            }
        }

        @Override // android.webkit.WebChromeClient
        @RequiresApi(api = 21)
        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            WebViewActivity.this.f971e = valueCallback;
            String[] acceptTypes = fileChooserParams.getAcceptTypes();
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.addCategory("android.intent.category.OPENABLE");
            if (acceptTypes.length <= 0) {
                intent.setType("*/*");
            } else if (acceptTypes[0].contains(PictureConfig.IMAGE)) {
                intent.setType("image/*");
            } else if (acceptTypes[0].contains("video")) {
                intent.setType("video/*");
            } else {
                intent.setType("*/*");
            }
            WebViewActivity.this.startActivityForResult(intent, 200);
            return true;
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: B */
    public void mo20620B() {
        if (Build.VERSION.SDK_INT >= 23) {
            Window window = getWindow();
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(getResources().getColor(R.color.white));
            window.getDecorView().setSystemUiVisibility(8192);
        }
    }

    /* renamed from: G */
    public boolean m20644G() {
        WebView webView = this.f969c;
        return webView != null && webView.canGoBack();
    }

    @RequiresApi(api = 21)
    /* renamed from: b */
    public final void m20639b(int i, Intent intent) {
        ValueCallback<Uri[]> valueCallback = this.f971e;
        if (valueCallback != null) {
            if (i != -1 || intent == null) {
                this.f971e.onReceiveValue(null);
            } else {
                valueCallback.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(i, intent));
            }
            this.f971e = null;
        }
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    @RequiresApi(api = 21)
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 100) {
            m20643a(i2, intent);
        } else if (i == 200) {
            m20639b(i2, intent);
        }
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (m20644G()) {
            this.f969c.goBack();
        } else {
            finish();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        ViewGroup viewGroup;
        try {
            if (!(this.f969c == null || (viewGroup = (ViewGroup) this.f969c.getParent()) == null)) {
                viewGroup.removeView(this.f969c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.onDestroy();
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_webview;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("url");
        L.m9079a("H5--->" + stringExtra);
        this.f968b = (ProgressBar) findViewById(R.id.progressbar);
        this.f969c = (WebView) findViewById(R.id.webView);
        this.f969c.getSettings().setJavaScriptEnabled(true);
        this.f969c.getSettings().setLoadWithOverviewMode(true);
        this.f969c.getSettings().setUseWideViewPort(true);
        this.f969c.getSettings().setDomStorageEnabled(true);
        this.f969c.getSettings().setSupportZoom(true);
        this.f969c.getSettings().setUseWideViewPort(true);
        this.f969c.getSettings().setLoadWithOverviewMode(true);
        this.f969c.getSettings().setDisplayZoomControls(false);
        this.f969c.getSettings().setAppCacheEnabled(false);
        this.f969c.getSettings().setAllowFileAccess(true);
        this.f969c.requestFocus();
        if (Build.VERSION.SDK_INT >= 21) {
            this.f969c.getSettings().setMixedContentMode(0);
            this.f969c.getSettings().setMixedContentMode(2);
        }
        this.f969c.setWebViewClient(new C0705a());
        this.f969c.setWebChromeClient(new C0706b());
        if (!TextUtils.isEmpty(stringExtra)) {
            this.f969c.loadUrl(stringExtra);
        }
        LogUtil.m9410a("BL_WEB_VIEW_PAGE");
    }

    /* renamed from: a */
    public final void m20643a(int i, Intent intent) {
        if (this.f970d != null) {
            if (i != -1 || intent == null) {
                this.f970d.onReceiveValue(null);
            } else {
                this.f970d.onReceiveValue(intent.getData());
            }
            this.f970d = null;
        }
    }

    /* renamed from: a */
    public static void m20642a(Context context, String str) {
        Intent intent = new Intent(context, WebViewActivity.class);
        intent.putExtra("url", str);
        context.startActivity(intent);
    }
}
