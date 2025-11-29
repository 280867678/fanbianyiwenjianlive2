package com.limit.cache.p342ui.page.mine;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.fragment.app.Fragment;
import com.basics.frame.base.BaseActivity;
import com.p481cw.p482x173d658.R;
import p063c.p089d.p090a.p093l.C1462i;

/* renamed from: com.limit.cache.ui.page.mine.NoticeWebViewActivity */
/* loaded from: classes.dex */
public class NoticeWebViewActivity extends BaseActivity {

    /* renamed from: u */
    private WebView f24130u;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.NoticeWebViewActivity$a */
    /* loaded from: classes.dex */
    public class C5940a extends WebViewClient {
        C5940a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            webView.loadUrl(str);
            return true;
        }
    }

    /* renamed from: G0 */
    private void m5737G0() {
        m14612F0(getIntent().getStringExtra("title"));
        this.f24130u.loadDataWithBaseURL(null, C1462i.m20669d(getIntent().getStringExtra("text")), "text/html", "utf-8", null);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: H0 */
    private void m5736H0() {
        WebView webView = (WebView) findViewById(R.id.webview);
        this.f24130u = webView;
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setAllowUniversalAccessFromFileURLs(true);
        settings.setDomStorageEnabled(true);
        settings.setAppCacheEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setDefaultTextEncodingName("utf-8");
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        this.f24130u.setWebViewClient(new C5940a());
    }

    /* renamed from: I0 */
    public static void m5735I0(Fragment fragment, String str, String str2) {
        Intent intent = new Intent(fragment.getActivity(), NoticeWebViewActivity.class);
        intent.putExtra("title", str);
        intent.putExtra("text", str2);
        fragment.startActivityForResult(intent, 1);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f24130u.canGoBack()) {
            this.f24130u.goBack();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_webview);
        m14615C0();
        m5736H0();
        m5737G0();
    }
}
