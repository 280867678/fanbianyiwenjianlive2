package com.limit.cache.p348ui.page.mine;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.fragment.app.Fragment;
import com.basics.frame.base.BaseActivity;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p093l.C1478j;

/* renamed from: com.limit.cache.ui.page.mine.NoticeWebViewActivity */
/* loaded from: classes.dex */
public class NoticeWebViewActivity extends BaseActivity {

    /* renamed from: u */
    private WebView f24778u;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.NoticeWebViewActivity$a */
    /* loaded from: classes.dex */
    public class C6233a extends WebViewClient {
        C6233a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            webView.loadUrl(str);
            return true;
        }
    }

    /* renamed from: Q0 */
    private void m6003Q0() {
        m15548P0(getIntent().getStringExtra("title"));
        this.f24778u.loadDataWithBaseURL(null, C1478j.m21688f(getIntent().getStringExtra("text")), "text/html", "utf-8", null);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: R0 */
    private void m6002R0() {
        WebView webView = (WebView) findViewById(R.id.webview);
        this.f24778u = webView;
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setAllowUniversalAccessFromFileURLs(true);
        settings.setDomStorageEnabled(true);
        settings.setAppCacheEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setDefaultTextEncodingName("utf-8");
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        this.f24778u.setWebViewClient(new C6233a());
    }

    /* renamed from: S0 */
    public static void m6001S0(Fragment fragment, String str, String str2) {
        Intent intent = new Intent(fragment.getActivity(), NoticeWebViewActivity.class);
        intent.putExtra("title", str);
        intent.putExtra("text", str2);
        fragment.startActivityForResult(intent, 1);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f24778u.canGoBack()) {
            this.f24778u.goBack();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_webview);
        m15551M0();
        m6002R0();
        m6003Q0();
    }
}
