package com.limit.cache.p342ui.page.main;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.basics.frame.base.BaseActivity;
import com.p481cw.p482x173d658.R;
import p063c.p089d.p090a.p093l.C1462i;

/* renamed from: com.limit.cache.ui.page.main.WebViewHtmlDataActivity */
/* loaded from: classes.dex */
public class WebViewHtmlDataActivity extends BaseActivity {

    /* renamed from: u */
    private WebView f23972u;

    /* renamed from: G0 */
    private void m5913G0() {
        String stringExtra = getIntent().getStringExtra("text");
        m14612F0(getIntent().getStringExtra("title"));
        this.f23972u.loadDataWithBaseURL(null, C1462i.m20669d(stringExtra), "text/html", "utf-8", null);
    }

    /* renamed from: H0 */
    private void m5912H0() {
        WebView webView = (WebView) findViewById(R.id.webview);
        this.f23972u = webView;
        WebSettings settings = webView.getSettings();
        settings.setDomStorageEnabled(true);
        settings.setAppCacheEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setSupportMultipleWindows(true);
        settings.setDefaultTextEncodingName("utf-8");
    }

    /* renamed from: I0 */
    public static void m5911I0(Activity activity, String str, String str2) {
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
        m14615C0();
        m5912H0();
        m5913G0();
    }
}
