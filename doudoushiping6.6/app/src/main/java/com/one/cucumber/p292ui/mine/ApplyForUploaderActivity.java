package com.one.cucumber.p292ui.mine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p292ui.login.LoginActivity;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10680c;
import com.success.wtsecret.wtsecret.C12047m;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.mine.ApplyForUploaderActivity */
/* loaded from: classes4.dex */
public class ApplyForUploaderActivity extends BaseActivity {

    /* renamed from: a */
    private WebView f32861a;

    /* renamed from: b */
    private FrameLayout f32862b;

    /* renamed from: c */
    private LinearLayout f32863c;

    /* renamed from: d */
    private String f32864d;

    /* renamed from: e */
    private boolean f32865e = false;

    /* renamed from: a */
    public static void m39107a(Context context) {
        m39106a(context, (String) null);
    }

    /* renamed from: a */
    public static void m39106a(Context context, String str) {
        Intent intent = new Intent(context, ApplyForUploaderActivity.class);
        intent.putExtra("url", str);
        context.startActivity(intent);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_apply_for_uploader;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        m39108a();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32862b = (FrameLayout) findViewById(C8607R.C8610id.custom_view_container);
        this.f32861a = (WebView) findViewById(C8607R.C8610id.webview);
        this.f32863c = (LinearLayout) findViewById(C8607R.C8610id.layout_loading);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: a */
    private void m39108a() {
        this.f32861a.addJavascriptInterface(new C9831a(), "hg");
        this.f32861a.setDrawingCacheEnabled(false);
        WebSettings settings = this.f32861a.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setLoadWithOverviewMode(true);
        settings.setDomStorageEnabled(true);
        settings.setBlockNetworkImage(false);
        settings.setUseWideViewPort(true);
        this.f32861a.setWebViewClient(new WebViewClient() { // from class: com.one.cucumber.ui.mine.ApplyForUploaderActivity.1
            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                C10624ag.m36657b("ApplyForUploader", str);
                super.onPageStarted(webView, str, bitmap);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                sslErrorHandler.proceed();
            }
        });
        this.f32861a.setWebChromeClient(new WebChromeClient() { // from class: com.one.cucumber.ui.mine.ApplyForUploaderActivity.2
            @Override // android.webkit.WebChromeClient
            public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                super.onShowCustomView(view, customViewCallback);
                ApplyForUploaderActivity.this.getWindow().addFlags(1152);
                ApplyForUploaderActivity.this.f32861a.setVisibility(8);
                ApplyForUploaderActivity.this.f32861a.setBackgroundColor(-16777216);
                ApplyForUploaderActivity.this.f32862b.setVisibility(0);
                ApplyForUploaderActivity.this.f32862b.addView(view);
            }

            @Override // android.webkit.WebChromeClient
            public void onHideCustomView() {
                super.onHideCustomView();
                ApplyForUploaderActivity.this.getWindow().clearFlags(1152);
                ApplyForUploaderActivity.this.f32861a.setVisibility(0);
                ApplyForUploaderActivity.this.f32861a.setBackgroundColor(-1);
                ApplyForUploaderActivity.this.f32862b.setVisibility(8);
                ApplyForUploaderActivity.this.f32862b.removeAllViews();
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (i == 100) {
                    ApplyForUploaderActivity.this.f32863c.setVisibility(8);
                }
            }
        });
        this.f32864d = getIntent().getStringExtra("url");
        String a = C12047m.m31553a().m31552a(1021);
        if (TextUtils.isEmpty(this.f32864d)) {
            this.f32864d = a + "#/pages/User/Ups/index?from=android&isHiddenTopBar=1";
        } else {
            this.f32864d = a + this.f32864d;
        }
        this.f32861a.loadUrl(this.f32864d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f32861a.destroy();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f32865e) {
            this.f32865e = false;
            this.f32861a.loadUrl(this.f32864d);
        }
    }

    /* renamed from: com.one.cucumber.ui.mine.ApplyForUploaderActivity$a */
    /* loaded from: classes4.dex */
    public class C9831a {
        public C9831a() {
        }

        @JavascriptInterface
        public boolean weapp_checkLogin() {
            if (TextUtils.isEmpty(C10633an.m36595a().m36569e())) {
                ApplyForUploaderActivity.this.f32865e = true;
                LoginActivity.m39795a(ApplyForUploaderActivity.this);
                return false;
            }
            C10624ag.m36657b("ApplyForUploader", "weapp_checkLogin");
            ApplyForUploaderActivity.this.runOnUiThread(new Runnable() { // from class: com.one.cucumber.ui.mine.ApplyForUploaderActivity.a.1
                @Override // java.lang.Runnable
                public void run() {
                    C8967c.m41225a(C8987b.C8999d.C9000a.C9005c.C9006a.f29691h);
                }
            });
            return true;
        }

        @JavascriptInterface
        public String weapp_getUserInfo() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(TopicDb.COLUMN_NAME_SEQ, C10680c.m36289h());
                jSONObject.put("authorize", C10633an.m36595a().m36569e());
                jSONObject.put("ptUrl", C10633an.m36595a().m36558l().getPotato_url());
                C10624ag.m36657b("ApplyForUploader", "weapp_getUserInfo object:" + jSONObject);
                return jSONObject.toString();
            } catch (JSONException e) {
                e.printStackTrace();
                return "";
            }
        }

        @JavascriptInterface
        public void wapp_openUrl(String str) {
            C10624ag.m36657b("ApplyForUploader", "wapp_openUrl url:" + str);
            try {
                C10680c.m36327a(str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @JavascriptInterface
        public void wapp_finish() {
            C10624ag.m36657b("ApplyForUploader", "wapp_finish");
            ApplyForUploaderActivity.this.finish();
        }
    }
}
