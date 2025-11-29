package com.limit.cache.p348ui.page.main;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.basics.frame.base.BaseActivity;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p093l.C1478j;

/* renamed from: com.limit.cache.ui.page.main.WebViewHtmlDataActivity */
/* loaded from: classes.dex */
public class WebViewHtmlDataActivity extends BaseActivity {

    /* renamed from: u */
    private WebView f24600u;

    /* renamed from: Q0 */
    private void m6188Q0() {
        String stringExtra = getIntent().getStringExtra("text");
        m15548P0(getIntent().getStringExtra("title"));
        this.f24600u.loadDataWithBaseURL(null, C1478j.m21688f(stringExtra), "text/html", "utf-8", null);
    }

    /* renamed from: R0 */
    private void m6187R0() {
        WebView webView = (WebView) findViewById(R.id.webview);
        this.f24600u = webView;
        WebSettings settings = webView.getSettings();
        settings.setDomStorageEnabled(true);
        settings.setAppCacheEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setSupportMultipleWindows(true);
        settings.setDefaultTextEncodingName("utf-8");
    }

    /* renamed from: S0 */
    public static void m6186S0(Activity activity, String str, String str2) {
        Intent intent = new Intent(activity, WebViewHtmlDataActivity.class);
        intent.putExtra("title", str);
        intent.putExtra("text", str2);
        activity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_webview);
        m15551M0();
        m6187R0();
        m6188Q0();
    }
}
