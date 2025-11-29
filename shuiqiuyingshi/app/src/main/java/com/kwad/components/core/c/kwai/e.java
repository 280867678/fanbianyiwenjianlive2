package com.kwad.components.core.c.kwai;

import android.view.View;
import com.kwad.components.core.c.kwai.b;
import com.kwad.components.core.webview.KsAdWebView;
import com.kwad.components.core.webview.jshandler.f;
import com.kwad.components.core.webview.jshandler.h;
import com.kwad.components.core.webview.jshandler.i;
import com.kwad.components.core.webview.jshandler.l;
import com.kwad.components.core.webview.jshandler.n;
import com.kwad.components.core.webview.jshandler.o;
import com.kwad.components.core.webview.jshandler.p;
import com.kwad.components.core.webview.jshandler.u;
import com.kwad.components.core.webview.jshandler.x;
import com.kwad.components.core.webview.jshandler.z;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.t;

/* loaded from: classes6.dex */
public final class e extends c implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public b f2549b;
    public b.C0280b c;
    private AdTemplate d;
    private com.kwad.components.core.c.a.b e;
    private KsAdWebView f;
    private com.kwad.components.core.webview.a g;
    private com.kwad.sdk.core.webview.b h;
    private x i;
    private Runnable j;
    private boolean k = false;
    private com.kwad.sdk.core.webview.a.kwai.a l = new com.kwad.sdk.core.webview.a.kwai.a() { // from class: com.kwad.components.core.c.kwai.e.1
        @Override // com.kwad.sdk.core.webview.a.kwai.a
        public final void a(com.kwad.sdk.core.webview.a.a.a aVar) {
            com.kwad.sdk.core.d.b.a("DownloadTipsDialogWebCardPresenter", "onAdClicked convertBridgeClicked: " + e.this.k);
            e.this.k = true;
        }
    };
    private o.b m = new o.b() { // from class: com.kwad.components.core.c.kwai.e.3
        @Override // com.kwad.components.core.webview.jshandler.o.b
        public final void a(o.a aVar) {
            com.kwad.sdk.core.d.b.a("DownloadTipsDialogWebCardPresenter", "onAdFrameValid=" + aVar);
            e.this.f.setTranslationY((float) (aVar.f2919a + aVar.d));
        }
    };
    private n.b n = new n.b() { // from class: com.kwad.components.core.c.kwai.e.4
        @Override // com.kwad.components.core.webview.jshandler.n.b
        public final void a(int i) {
            com.kwad.sdk.core.d.b.a("DownloadTipsDialogWebCardPresenter", "handleWebCardHide");
            e.this.l();
        }
    };
    private u.b o = new u.b() { // from class: com.kwad.components.core.c.kwai.e.5
        @Override // com.kwad.components.core.webview.jshandler.u.b
        public final void a(u.a aVar) {
            com.kwad.sdk.core.d.b.c("DownloadTipsDialogWebCardPresenter", "updatePageStatus mPageState: " + aVar);
            if (aVar.f2948a == 1) {
                e.this.k();
                return;
            }
            e.this.l();
            if (e.this.u() == null) {
                return;
            }
            t.a(e.this.u(), com.kwad.sdk.utils.u.b(e.this.u()));
        }
    };

    private void a(com.kwad.components.core.webview.a aVar) {
        aVar.a(new f(this.h, this.e, this.l));
        aVar.a(new com.kwad.components.core.webview.jshandler.d(this.h, this.e, this.l, 1));
        aVar.a(new i(this.h));
        aVar.a(new l(this.h));
        aVar.a(new h(this.h));
        aVar.a(new o(this.h, this.m));
        aVar.a(new u(this.o, this.c.c));
        x xVar = new x();
        this.i = xVar;
        aVar.a(xVar);
        aVar.a(new z(this.h, this.e));
        aVar.a(new n(this.n));
        aVar.a(new p(this.h));
    }

    private void d() {
        this.f.setVisibility(8);
        this.f.a();
        j();
    }

    private void e() {
        com.kwad.sdk.core.webview.b bVar = new com.kwad.sdk.core.webview.b();
        this.h = bVar;
        bVar.a(this.f2546a.c);
        this.h.f3528b = this.f2546a.d;
        this.h.d = this.f2546a.d;
        this.h.e = this.f;
    }

    private void g() {
        i();
        this.f.loadUrl(this.c.c);
        this.f.postDelayed(h(), 1500L);
        this.f.setBackgroundColor(0);
        this.f.getBackground().setAlpha(0);
        this.f.setVisibility(0);
    }

    private Runnable h() {
        if (this.j == null) {
            this.j = new Runnable() { // from class: com.kwad.components.core.c.kwai.e.2
                @Override // java.lang.Runnable
                public final void run() {
                    e.this.l();
                    if (e.this.u() != null) {
                        t.a(e.this.u(), com.kwad.sdk.utils.u.b(e.this.u()));
                    }
                }
            };
        }
        return this.j;
    }

    private void i() {
        com.kwad.sdk.core.d.b.a("DownloadTipsDialogWebCardPresenter", "setupJsBridge");
        j();
        com.kwad.components.core.webview.a aVar = new com.kwad.components.core.webview.a(this.f);
        this.g = aVar;
        a(aVar);
        this.f.addJavascriptInterface(this.g, "KwaiAd");
    }

    private void j() {
        com.kwad.components.core.webview.a aVar = this.g;
        if (aVar != null) {
            aVar.a();
            this.g = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        Runnable runnable = this.j;
        if (runnable != null) {
            this.f.removeCallbacks(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        com.kwad.sdk.core.d.b.a("DownloadTipsDialogWebCardPresenter", "hideWithOutAnimation  convertBridgeClicked: " + this.k);
        if (this.f.getVisibility() != 0) {
            return;
        }
        x xVar = this.i;
        if (xVar != null) {
            xVar.e();
        }
        this.f.setVisibility(4);
        x xVar2 = this.i;
        if (xVar2 != null) {
            xVar2.f();
        }
        if (this.k) {
            com.kwad.sdk.core.report.a.m(this.d);
        }
        b bVar = this.f2549b;
        if (bVar == null || !bVar.isShowing()) {
            return;
        }
        this.f2549b.a(this.k);
    }

    @Override // com.kwad.components.core.c.kwai.c, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.f2549b = this.f2546a.f2547a;
        this.c = this.f2546a.f2548b;
        this.d = this.f2546a.c;
        this.f2546a.d.setOnClickListener(this);
        this.e = this.f2546a.e;
        e();
        g();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void e_() {
        super.e_();
        d();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f = (KsAdWebView) b(R.id.ksad_download_tips_web_card_webView);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        k();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        com.kwad.sdk.core.report.a.m(this.d);
        b bVar = this.f2549b;
        if (bVar != null) {
            bVar.dismiss();
        }
    }
}
