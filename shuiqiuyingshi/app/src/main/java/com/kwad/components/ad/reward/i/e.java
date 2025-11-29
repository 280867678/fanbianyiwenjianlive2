package com.kwad.components.ad.reward.i;

import android.view.View;
import android.view.ViewGroup;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.webview.KsAdWebView;
import com.kwad.components.core.webview.jshandler.ab;
import com.kwad.components.core.webview.jshandler.o;
import com.kwad.components.core.webview.jshandler.u;
import com.kwad.components.core.webview.jshandler.z;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.at;

/* loaded from: classes6.dex */
public class e extends com.kwad.sdk.core.download.kwai.a implements o.b, u.b {

    /* renamed from: a */
    private View f1965a;

    /* renamed from: b */
    private KsAdWebView f1966b;
    private com.kwad.sdk.core.webview.b c;
    private com.kwad.components.core.webview.a e;
    private com.kwad.components.core.c.a.b f;
    private ab g;
    private com.kwad.sdk.core.webview.a.kwai.a h;
    private f i;
    private AdTemplate j;
    private final com.kwad.components.ad.reward.c.i k = new com.kwad.components.ad.reward.c.i() { // from class: com.kwad.components.ad.reward.i.e.1
        {
            e.this = this;
        }

        @Override // com.kwad.components.ad.reward.c.i
        public final void a() {
            if (e.this.g != null) {
                e.this.g.a(true);
            }
        }
    };

    public e(KsAdWebView ksAdWebView, View view, com.kwad.components.core.c.a.b bVar, com.kwad.sdk.core.webview.a.kwai.a aVar) {
        this.f1965a = view;
        this.f1966b = ksAdWebView;
        this.f = bVar;
        this.h = aVar;
    }

    private void a(com.kwad.components.core.webview.a aVar, String str) {
        aVar.a(new com.kwad.components.core.webview.jshandler.d(this.c, this.f, this.h));
        aVar.a(new com.kwad.components.core.webview.jshandler.i(this.c));
        aVar.a(new com.kwad.components.core.webview.jshandler.h(this.c));
        aVar.a(new com.kwad.components.core.webview.jshandler.u(this, str));
        ab abVar = new ab();
        this.g = abVar;
        aVar.a(abVar);
        aVar.a(new com.kwad.components.core.webview.jshandler.p(this.c));
        aVar.a(new com.kwad.components.core.webview.jshandler.l(this.c));
        aVar.a(new com.kwad.components.core.webview.b.j());
        aVar.a(new com.kwad.components.core.webview.jshandler.o(this.c, this));
        aVar.a(new z(this.c, this.f));
        aVar.a(new com.kwad.components.ad.reward.d.b(this.f1966b.getContext(), this.j, PlayableSource.ACTIONBAR_CLICK));
    }

    private void a(String str) {
        if (at.a(str)) {
            b();
            return;
        }
        d();
        this.f1966b.setClientConfig(this.f1966b.getClientConfig().a(this.j).a(c()));
        com.kwad.components.core.webview.a aVar = new com.kwad.components.core.webview.a(this.f1966b);
        this.e = aVar;
        a(aVar, str);
        this.f1966b.addJavascriptInterface(this.e, "KwaiAd");
        this.f1966b.loadUrl(str);
    }

    private void a(String str, int i) {
        f fVar = this.i;
        if (fVar != null) {
            fVar.a(str, i);
        }
    }

    private void a(boolean z) {
        com.kwad.sdk.core.d.b.a("BottomCardWebViewHelper", "switchWebView: " + z);
        KsAdWebView ksAdWebView = this.f1966b;
        if (ksAdWebView == null) {
            return;
        }
        ksAdWebView.setVisibility(z ? 0 : 8);
    }

    public void b() {
        View view = this.f1965a;
        if (view != null) {
            view.setVisibility(0);
        }
        a(false);
    }

    private void b(AdTemplate adTemplate, ViewGroup viewGroup) {
        com.kwad.sdk.core.webview.b bVar = new com.kwad.sdk.core.webview.b();
        this.c = bVar;
        bVar.a(adTemplate);
        this.c.f3527a = 0;
        this.c.f3528b = null;
        this.c.d = viewGroup;
        this.c.e = this.f1966b;
        this.c.c = null;
        this.c.g = true;
    }

    private KsAdWebView.d c() {
        return new KsAdWebView.d() { // from class: com.kwad.components.ad.reward.i.e.2
            {
                e.this = this;
            }

            @Override // com.kwad.components.core.webview.KsAdWebView.d
            public final void a() {
            }

            @Override // com.kwad.components.core.webview.KsAdWebView.d
            public final void a(int i, String str) {
                com.kwad.sdk.core.d.b.a("BottomCardWebViewHelper", "onReceivedHttpError: " + i + ", " + str);
                e.this.b();
            }

            @Override // com.kwad.components.core.webview.KsAdWebView.d
            public final void b() {
            }
        };
    }

    private void d() {
        com.kwad.components.core.webview.a aVar = this.e;
        if (aVar != null) {
            aVar.a();
            this.e = null;
        }
    }

    public final void a() {
        com.kwad.components.core.c.a.b bVar = this.f;
        if (bVar != null) {
            bVar.b(this);
        }
        com.kwad.components.ad.reward.c.a().b(this.k);
    }

    @Override // com.kwad.sdk.core.download.kwai.a
    public final void a(int i) {
        a(com.kwad.sdk.core.response.a.a.b(i), i);
    }

    public final void a(f fVar) {
        this.i = fVar;
    }

    @Override // com.kwad.components.core.webview.jshandler.o.b
    public final void a(o.a aVar) {
        com.kwad.sdk.core.d.b.a("BottomCardWebViewHelper", "onAdFrameValid : " + aVar.toJson());
    }

    @Override // com.kwad.components.core.webview.jshandler.u.b
    public final void a(u.a aVar) {
        com.kwad.sdk.core.d.b.a("BottomCardWebViewHelper", getClass().getName() + " updatePageStatus: " + aVar);
        if (aVar.f2948a == 1) {
            a(true);
        } else {
            b();
        }
    }

    public final void a(AdTemplate adTemplate, ViewGroup viewGroup) {
        KsAdWebView ksAdWebView = this.f1966b;
        if (ksAdWebView != null) {
            ksAdWebView.setBackgroundColor(0);
            if (this.f1966b.getBackground() != null) {
                this.f1966b.getBackground().setAlpha(0);
            }
        }
        com.kwad.components.ad.reward.c.a().a(this.k);
        this.j = adTemplate;
        b(adTemplate, viewGroup);
        a(com.kwad.sdk.core.response.a.b.a(this.j));
        com.kwad.components.core.c.a.b bVar = this.f;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onDownloadFailed() {
        AdTemplate adTemplate = this.j;
        a(adTemplate != null ? com.kwad.sdk.core.response.a.a.H(com.kwad.sdk.core.response.a.d.i(adTemplate)) : "立即下载", 100);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onDownloadFinished() {
        AdTemplate adTemplate = this.j;
        a(adTemplate == null ? "" : com.kwad.sdk.core.response.a.a.a(adTemplate), 100);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onIdle() {
        AdTemplate adTemplate = this.j;
        a(adTemplate != null ? com.kwad.sdk.core.response.a.a.H(com.kwad.sdk.core.response.a.d.i(adTemplate)) : "立即下载", 100);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onInstalled() {
        AdTemplate adTemplate = this.j;
        a(adTemplate != null ? com.kwad.sdk.core.response.a.a.n(com.kwad.sdk.core.response.a.d.i(adTemplate)) : "立即打开", 100);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onProgressUpdate(int i) {
        if (i != 0) {
            a(com.kwad.sdk.core.response.a.a.a(i), i);
        }
    }
}
