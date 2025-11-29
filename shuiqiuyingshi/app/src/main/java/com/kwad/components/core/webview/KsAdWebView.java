package com.kwad.components.core.webview;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityManager;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebViewClient;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.l.p;
import com.kwad.components.core.webview.kwai.c;
import com.kwad.sdk.core.report.u;
import com.kwad.sdk.utils.j;
import com.kwad.sdk.utils.q;
import java.util.UUID;

/* loaded from: classes6.dex */
public class KsAdWebView extends com.kwad.components.core.webview.b {

    /* renamed from: a  reason: collision with root package name */
    private com.kwad.components.core.webview.kwai.c f2770a;

    /* renamed from: b  reason: collision with root package name */
    private c.a f2771b;
    private long c;
    private String d;
    private String e;
    private boolean f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public class a implements DownloadListener {
        private a() {
        }

        /* synthetic */ a(KsAdWebView ksAdWebView, byte b2) {
            this();
        }

        @Override // android.webkit.DownloadListener
        public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            if (KsAdWebView.this.f2771b == null || KsAdWebView.this.f2771b.a() == null || !KsAdWebView.this.f2771b.h()) {
                try {
                    KsAdWebView.this.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                    return;
                } catch (Exception e) {
                    com.kwad.sdk.core.d.b.a(e);
                    return;
                }
            }
            com.kwad.sdk.core.response.a.d.i(KsAdWebView.this.f2771b.a()).adConversionInfo.appDownloadUrl = str;
            KsAdWebView.this.f2771b.a().isWebViewDownload = true;
            if (KsAdWebView.this.getReadyClientConfig() != null) {
                KsAdWebView.this.getReadyClientConfig().a(KsAdWebView.this.f2771b.a());
            }
            com.kwad.components.core.c.a.a.a(new a.C0278a(KsAdWebView.this.getContext2()).a(KsAdWebView.this.f2771b.a()).c(true));
        }
    }

    /* loaded from: classes6.dex */
    public interface b {
        void a();

        void b();
    }

    /* loaded from: classes6.dex */
    public interface c {
        void a();
    }

    /* loaded from: classes6.dex */
    public interface d {
        void a();

        void a(int i, String str);

        void b();
    }

    public KsAdWebView(Context context) {
        super(context);
        a(context);
    }

    public KsAdWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public KsAdWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }

    public KsAdWebView(Context context, AttributeSet attributeSet, int i, boolean z) {
        super(context, attributeSet, i, z);
        a(context);
    }

    private void a(Context context) {
        com.kwad.sdk.core.d.b.e("KsAdWebView", "init");
        setAccessibilityStateDisable(context);
        WebSettings a2 = p.a(this);
        a2.setUseWideViewPort(true);
        a2.setDomStorageEnabled(true);
        setVerticalScrollBarEnabled(false);
        this.d = UUID.randomUUID().toString();
        com.kwad.components.core.webview.kwai.c cVar = new com.kwad.components.core.webview.kwai.c();
        this.f2770a = cVar;
        cVar.a(this.d);
        setWebViewClient(this.f2770a);
        setWebChromeClient(new com.kwad.components.core.webview.kwai.b());
        setDownloadListener(new a(this, (byte) 0));
        String userAgentString = a2.getUserAgentString();
        a2.setUserAgentString(userAgentString + d());
    }

    private void a(String str) {
        c.a aVar = this.f2771b;
        if (aVar == null || aVar.a() == null) {
            return;
        }
        boolean equals = TextUtils.equals(com.kwad.sdk.core.response.a.a.N(com.kwad.sdk.core.response.a.d.i(this.f2771b.a())), str);
        this.f = equals;
        if (!equals) {
            return;
        }
        this.f2771b.c(true);
    }

    private String d() {
        return "KSADSDK_V3.3.24_" + getContext().getPackageName() + "_" + j.a(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c.a getReadyClientConfig() {
        com.kwad.components.core.webview.kwai.c cVar = this.f2770a;
        if (cVar == null || cVar.a() == null) {
            return null;
        }
        return this.f2770a.a();
    }

    private void setAccessibilityStateDisable(Context context) {
        if (Build.VERSION.SDK_INT != 17 || context == null) {
            return;
        }
        try {
            AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
            if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                q.a((Object) accessibilityManager, "setState", 0);
            }
        } catch (Throwable unused) {
        }
    }

    public final void b() {
        c.a aVar = this.f2771b;
        if (aVar != null && aVar.j()) {
            com.kwad.sdk.core.report.a.a(this.f2771b.a(), this.f2771b.e());
        }
        if (this.f2770a != null) {
            long currentTimeMillis = System.currentTimeMillis();
            this.c = currentTimeMillis;
            this.f2770a.a(currentTimeMillis);
        }
    }

    public final void c() {
        a();
        c.a aVar = this.f2771b;
        if (aVar == null || !aVar.j()) {
            return;
        }
        u.b e = this.f2771b.e();
        if (e == null) {
            e = new u.b();
        }
        e.w = System.currentTimeMillis() - this.c;
        com.kwad.sdk.core.report.a.c(this.f2771b.a(), e);
    }

    public c.a getClientConfig() {
        if (this.f2771b == null) {
            this.f2771b = new c.a(getContext());
        }
        return this.f2771b;
    }

    public String getLoadUrl() {
        return this.e;
    }

    public String getUniqueId() {
        return this.d;
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        a(str);
        com.kwad.components.a.b.b.a(this.d);
        this.e = str;
        super.loadUrl(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        c.a aVar = this.f2771b;
        if (aVar == null || aVar.i() == null) {
            return;
        }
        this.f2771b.i().a();
    }

    public void setClientConfig(c.a aVar) {
        this.f2770a.a(aVar);
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        if (!com.kwad.kwai.kwai.a.f3032a.booleanValue() || (webChromeClient instanceof com.kwad.components.core.webview.kwai.b)) {
            super.setWebChromeClient(webChromeClient);
            return;
        }
        throw new IllegalArgumentException("client is not instanceof KSWebChromeClient");
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        if (!com.kwad.kwai.kwai.a.f3032a.booleanValue() || (webViewClient instanceof com.kwad.components.core.webview.kwai.a)) {
            super.setWebViewClient(webViewClient);
            return;
        }
        throw new IllegalArgumentException("Not supported set webViewClient, please check it");
    }
}
