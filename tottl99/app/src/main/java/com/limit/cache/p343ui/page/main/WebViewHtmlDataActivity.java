package com.limit.cache.p343ui.page.main;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.basics.frame.base.BaseActivity;
import com.p486fq.p000x2d5a7ca1.R;
import p063c.p089d.p090a.p093l.C1444i;

/* renamed from: com.limit.cache.ui.page.main.WebViewHtmlDataActivity */
/* loaded from: classes.dex */
public class WebViewHtmlDataActivity extends BaseActivity {

    /* renamed from: u */
    private WebView f21820u;

    /* renamed from: G0 */
    private void m25853G0() {
        String stringExtra = getIntent().getStringExtra("text");
        mo12190F0(getIntent().getStringExtra("title"));
        this.f21820u.loadDataWithBaseURL(null, C1444i.m7371d(stringExtra), "text/html", "utf-8", null);
    }

    /* renamed from: H0 */
    private void m25854H0() {
        WebView webView = (WebView) findViewById(R.id.webview);
        this.f21820u = webView;
        WebSettings settings = webView.getSettings();
        settings.setDomStorageEnabled(true);
        settings.setAppCacheEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setSupportMultipleWindows(true);
        settings.setDefaultTextEncodingName("utf-8");
    }

    /* renamed from: I0 */
    public static void m25855I0(Activity activity, String str, String str2) {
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
        mo12188C0();
        m25854H0();
        m25853G0();
    }
}
