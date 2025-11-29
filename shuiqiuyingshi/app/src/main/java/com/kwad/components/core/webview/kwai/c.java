package com.kwad.components.core.webview.kwai;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import com.kwad.components.core.webview.KsAdWebView;
import com.kwad.sdk.core.report.u;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class c extends com.kwad.components.core.webview.kwai.a {

    /* renamed from: b */
    private a f2970b;
    private long c;
    private boolean d;

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a */
        private final Context f2971a;

        /* renamed from: b */
        private AdTemplate f2972b;
        private KsAdWebView.d c;
        private KsAdWebView.b d;
        private u.b e;
        private KsAdWebView.c g;
        private boolean j;
        private boolean f = true;
        private boolean h = true;
        private boolean i = true;

        public a(Context context) {
            this.f2971a = context;
        }

        public final a a(KsAdWebView.b bVar) {
            this.d = bVar;
            return this;
        }

        public final a a(KsAdWebView.c cVar) {
            this.g = cVar;
            return this;
        }

        public final a a(KsAdWebView.d dVar) {
            this.c = dVar;
            return this;
        }

        public final a a(u.b bVar) {
            this.e = bVar;
            return this;
        }

        public final a a(AdTemplate adTemplate) {
            this.f2972b = adTemplate;
            return this;
        }

        public final a a(boolean z) {
            this.h = z;
            return this;
        }

        public final AdTemplate a() {
            return this.f2972b;
        }

        public final Context b() {
            return this.f2971a;
        }

        public final a b(boolean z) {
            this.f = z;
            return this;
        }

        public final KsAdWebView.d c() {
            return this.c;
        }

        public final a c(boolean z) {
            this.j = true;
            return this;
        }

        public final KsAdWebView.b d() {
            return this.d;
        }

        public final u.b e() {
            return this.e;
        }

        public final boolean f() {
            return this.h;
        }

        public final boolean g() {
            return this.i;
        }

        public final boolean h() {
            return this.f;
        }

        public final KsAdWebView.c i() {
            return this.g;
        }

        public final boolean j() {
            return this.j;
        }
    }

    public final a a() {
        return this.f2970b;
    }

    public final void a(long j) {
        this.c = j;
    }

    public final void a(a aVar) {
        this.f2970b = aVar;
        a(aVar.g());
    }

    public final void a(String str) {
        this.f2968a = str;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        com.kwad.components.a.b.b.a(this.f2968a, "onPageFinished");
        a aVar = this.f2970b;
        if (aVar != null && aVar.j() && !this.d) {
            this.d = true;
            if (this.c > 0) {
                if (this.f2970b.e() == null) {
                    this.f2970b.a(new u.b());
                }
                this.f2970b.e().v = System.currentTimeMillis() - this.c;
                this.c = -1L;
            }
            com.kwad.sdk.core.report.a.b(this.f2970b.a(), this.f2970b.e());
        }
        a aVar2 = this.f2970b;
        if (aVar2 == null || aVar2.c() == null) {
            return;
        }
        this.f2970b.c().b();
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        com.kwad.components.a.b.b.a(this.f2968a, "onPageStart");
        a aVar = this.f2970b;
        if (aVar == null || aVar.c() == null) {
            return;
        }
        this.f2970b.c().a();
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        com.kwad.sdk.core.d.b.a("KsAdWebViewClient", "onReceivedError " + i);
        a aVar = this.f2970b;
        if (aVar != null && aVar.c() != null) {
            this.f2970b.c().a(i, str);
        }
        com.kwad.components.a.b.b.b(str2, str);
        a aVar2 = this.f2970b;
        if (aVar2 == null || !aVar2.j()) {
            return;
        }
        com.kwad.sdk.core.report.a.d(this.f2970b.a(), this.f2970b.e());
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return (Build.VERSION.SDK_INT >= 26 && renderProcessGoneDetail != null && renderProcessGoneDetail.didCrash()) || super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        com.kwad.sdk.core.d.b.e("KsAdWebViewClient", "shouldOverrideUrlLoading url=" + str);
        com.kwad.components.a.b.b.a(this.f2968a, "shouldOverrideUrlLoading");
        try {
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.a(e);
        }
        if (!str.startsWith("http") && !str.startsWith("https")) {
            if (!str.startsWith("tel:") && !str.startsWith("sms:")) {
                a aVar = this.f2970b;
                if (aVar != null && aVar.f()) {
                    int a2 = com.kwad.components.core.c.a.c.a(this.f2970b.b(), str);
                    if (a2 == 1) {
                        if (this.f2970b.d() != null) {
                            this.f2970b.d().a();
                        }
                        com.kwad.sdk.core.report.a.c(this.f2970b.a(), 2);
                        return true;
                    }
                    if (this.f2970b.d() != null) {
                        this.f2970b.d().b();
                    }
                    if (a2 == -1) {
                        com.kwad.sdk.core.report.a.d(this.f2970b.a(), 2);
                    }
                }
                return true;
            }
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            a aVar2 = this.f2970b;
            if (aVar2 != null) {
                aVar2.b().startActivity(intent);
            }
            return true;
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }
}
