package com.alipay.sdk.app;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.alipay.sdk.app.p200a.C1869a;
import com.alipay.sdk.p210j.C1930k;
import com.tencent.open.SocialConstants;

/* loaded from: classes.dex */
public class H5PayActivity extends Activity {

    /* renamed from: a */
    private WebView f8172a;

    /* renamed from: b */
    private WebViewClient f8173b;

    @Override // android.app.Activity
    public void onBackPressed() {
        if (!this.f8172a.canGoBack()) {
            C1880j.f8219a = C1880j.m16474a();
            finish();
        } else if (((C1873c) this.f8173b).f8205c) {
            EnumC1881k a = EnumC1881k.m16472a(EnumC1881k.NETWORK_ERROR.f8228h);
            C1880j.f8219a = C1880j.m16473a(a.f8228h, a.f8229i, "");
            finish();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        mo16497a();
        super.finish();
    }

    /* renamed from: a */
    public void mo16497a() {
        Object obj = PayTask.f8174a;
        synchronized (obj) {
            try {
                obj.notify();
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        WebView webView = this.f8172a;
        if (webView != null) {
            webView.removeAllViews();
            ((ViewGroup) this.f8172a.getParent()).removeAllViews();
            try {
                this.f8172a.destroy();
            } catch (Throwable unused) {
            }
            this.f8172a = null;
        }
        WebViewClient webViewClient = this.f8173b;
        if (webViewClient != null) {
            C1873c cVar = (C1873c) webViewClient;
            cVar.f8204b = null;
            cVar.f8203a = null;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        try {
            super.requestWindowFeature(1);
        } catch (Throwable unused) {
        }
        super.onCreate(bundle);
        try {
            Bundle extras = getIntent().getExtras();
            String string = extras.getString(SocialConstants.PARAM_URL);
            if (!C1930k.m16353b(string)) {
                finish();
                return;
            }
            try {
                this.f8172a = C1930k.m16364a(this, string, extras.getString("cookie"));
                this.f8173b = new C1873c(this);
                this.f8172a.setWebViewClient(this.f8173b);
            } catch (Throwable th) {
                C1869a.m16486a("biz", "GetInstalledAppEx", th);
                finish();
            }
        } catch (Exception unused2) {
            finish();
        }
    }
}
