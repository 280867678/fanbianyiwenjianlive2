package com.kwad.components.ad.reward.presenter;

import android.text.TextUtils;
import com.kwad.components.ad.reflux.KsRefluxView;
import com.kwad.components.ad.reward.f;
import com.kwad.components.ad.reward.page.BackPressHandleResult;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.webview.KsAdWebView;
import com.kwad.components.core.webview.jshandler.c;
import com.kwad.components.core.webview.jshandler.t;
import com.kwad.components.core.webview.jshandler.u;
import com.kwad.components.core.webview.jshandler.x;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.utils.at;
import com.kwad.sdk.utils.az;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class p extends a implements KsRefluxView.a, f.a, c.b, com.kwad.sdk.core.webview.a.kwai.a {
    private static long i = 2000;

    /* renamed from: b  reason: collision with root package name */
    private List<com.kwad.components.ad.reward.b.b> f2209b;
    private KsRefluxView d;
    private KsAdWebView e;
    private com.kwad.components.core.webview.a f;
    private com.kwad.sdk.core.webview.b g;
    private x k;
    private List<com.kwad.components.core.c.a.b> c = new ArrayList();
    private int h = -1;
    private Runnable j = new Runnable() { // from class: com.kwad.components.ad.reward.presenter.p.1
        @Override // java.lang.Runnable
        public final void run() {
            p.this.k();
        }
    };
    private com.kwad.components.ad.reward.b.c l = new com.kwad.components.ad.reward.b.c(null) { // from class: com.kwad.components.ad.reward.presenter.p.2
        {
            super(null);
        }

        @Override // com.kwad.components.ad.reward.b.c
        public final void a(com.kwad.components.ad.reward.b.b bVar) {
            p.this.f2092a.a(bVar);
        }

        @Override // com.kwad.components.ad.reward.b.c
        public final void b(com.kwad.components.ad.reward.b.b bVar) {
            p.this.f2092a.b(bVar);
        }
    };
    private u.b m = new u.b() { // from class: com.kwad.components.ad.reward.presenter.p.4
        @Override // com.kwad.components.core.webview.jshandler.u.b
        public final void a(u.a aVar) {
            KsRefluxView ksRefluxView;
            p.this.h = aVar.f2948a;
            boolean z = true;
            if (p.this.h == 1) {
                ksRefluxView = p.this.d;
            } else {
                ksRefluxView = p.this.d;
                z = false;
            }
            ksRefluxView.a(z);
            az.b(p.this.j);
        }
    };
    private KsAdWebView.d n = new KsAdWebView.d() { // from class: com.kwad.components.ad.reward.presenter.p.5
        @Override // com.kwad.components.core.webview.KsAdWebView.d
        public final void a() {
        }

        @Override // com.kwad.components.core.webview.KsAdWebView.d
        public final void a(int i2, String str) {
            p.this.k();
        }

        @Override // com.kwad.components.core.webview.KsAdWebView.d
        public final void b() {
        }
    };

    private void a(com.kwad.components.core.webview.a aVar) {
        x xVar = new x();
        this.k = xVar;
        aVar.a(xVar);
        aVar.a(new com.kwad.components.core.webview.jshandler.d(this.g, this.c, this));
        aVar.a(new com.kwad.components.core.webview.jshandler.i(this.g));
        aVar.a(new com.kwad.components.core.webview.jshandler.l(this.g));
        aVar.a(new com.kwad.components.core.webview.jshandler.h(this.g));
        aVar.a(new u(this.m, n()));
        List<AdTemplate> a2 = com.kwad.components.ad.reward.b.b.a(this.f2209b);
        aVar.a(new com.kwad.components.core.webview.jshandler.r(a2, this.c));
        aVar.a(new com.kwad.components.core.webview.jshandler.n(null));
        aVar.a(new com.kwad.components.core.webview.jshandler.p(this.g));
        com.kwad.components.core.webview.jshandler.c cVar = new com.kwad.components.core.webview.jshandler.c(a2);
        cVar.a(this);
        aVar.a(cVar);
        aVar.a(new t(new t.a() { // from class: com.kwad.components.ad.reward.presenter.p.3
            @Override // com.kwad.components.core.webview.jshandler.t.a
            public final void a(com.kwad.components.core.webview.a.b bVar) {
                if (bVar.a() <= 0 || p.this.f2209b == null) {
                    return;
                }
                AdTemplate adTemplate = null;
                Iterator it = p.this.f2209b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    AdTemplate b2 = ((com.kwad.components.ad.reward.b.b) it.next()).b();
                    if (com.kwad.sdk.core.response.a.d.t(b2) == bVar.a()) {
                        adTemplate = b2;
                        break;
                    }
                }
                if (adTemplate == null) {
                    return;
                }
                AdWebViewActivityProxy.launch(p.this.u(), new AdWebViewActivityProxy.a.C0285a().a(bVar.f2788b).b(bVar.f2787a).a(adTemplate).a());
            }
        }));
    }

    private void i() {
        SceneImpl m2347clone = this.f2092a.g.mAdScene != null ? this.f2092a.g.mAdScene.m2347clone() : null;
        if (m2347clone != null) {
            com.kwad.components.ad.reward.f.a(m2347clone, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        this.d.getNativeView().a(com.kwad.components.ad.reflux.a.a(this.f2209b, this.c));
        this.d.a(false);
    }

    private void l() {
        com.kwad.sdk.core.webview.b bVar = new com.kwad.sdk.core.webview.b();
        this.g = bVar;
        bVar.a(com.kwad.components.ad.reward.b.b.a(this.f2209b));
        this.g.f3527a = this.f2092a.f;
        this.g.f3528b = this.f2092a.h;
        this.g.d = this.f2092a.h;
        this.g.e = this.e;
    }

    private void m() {
        this.h = -1;
        v();
        this.d.a(false);
        String n = n();
        com.kwad.sdk.core.d.b.a("RewardRefluxPresenter", "startPreloadWebView url : " + n);
        if (at.a(n)) {
            k();
            return;
        }
        this.e.loadUrl(n);
        az.a(this.j, i);
    }

    private static String n() {
        String str = com.kwad.components.ad.reward.kwai.b.a() != null ? com.kwad.components.ad.reward.kwai.b.a().h5Url : "";
        return TextUtils.isEmpty(str) ? "" : str;
    }

    private void v() {
        w();
        com.kwad.components.core.webview.a aVar = new com.kwad.components.core.webview.a(this.e);
        this.f = aVar;
        a(aVar);
        this.e.addJavascriptInterface(this.f, "KwaiAd");
    }

    private void w() {
        com.kwad.components.core.webview.a aVar = this.f;
        if (aVar != null) {
            aVar.a();
            this.f = null;
        }
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        KsAdWebView ksAdWebView = this.e;
        if (ksAdWebView != null) {
            this.e.setClientConfig(ksAdWebView.getClientConfig().a(this.f2092a.g).a(this.n));
        }
        i();
    }

    @Override // com.kwad.components.ad.reward.f.a
    public final void a(int i2) {
    }

    @Override // com.kwad.components.core.webview.jshandler.c.b
    public final void a(AdTemplate adTemplate, long j) {
        this.f2092a.b(com.kwad.components.ad.reward.l.a(this.f2209b, j));
    }

    @Override // com.kwad.sdk.core.webview.a.kwai.a
    public final void a(com.kwad.sdk.core.webview.a.a.a aVar) {
        if (aVar != null) {
            com.kwad.components.ad.reward.b.b a2 = com.kwad.components.ad.reward.l.a(this.f2209b, aVar.f);
            if (a2 == null) {
                return;
            }
            this.f2092a.a(a2);
        }
    }

    @Override // com.kwad.components.ad.reward.f.a
    public final void a(String str) {
    }

    @Override // com.kwad.components.ad.reward.f.a
    public final void a(List<com.kwad.components.ad.reward.b.b> list) {
        com.kwad.sdk.core.d.b.a("RewardRefluxPresenter", "onRefluxAdLoad :" + list.size());
        this.f2209b = list;
        if (list.size() > 0) {
            this.c.clear();
            for (com.kwad.components.ad.reward.b.b bVar : this.f2209b) {
                com.kwad.components.core.c.a.b bVar2 = new com.kwad.components.core.c.a.b(bVar.b());
                com.kwad.sdk.core.d.b.a("RewardRefluxPresenter", "onRefluxAdLoad helper: " + bVar2.b());
                this.c.add(bVar2);
            }
            if (this.e == null) {
                k();
                return;
            }
            l();
            m();
        }
    }

    @Override // com.kwad.components.ad.reflux.KsRefluxView.a
    public final void c() {
        List<com.kwad.components.ad.reward.b.b> list = this.f2209b;
        if (list != null && list.size() > 0) {
            com.kwad.sdk.core.report.a.b(this.f2209b.get(0).b(), new com.kwad.sdk.core.report.f().b(1).h(this.d.a() ? 8 : 9), (JSONObject) null);
        }
        this.f2092a.f2032b.a(false);
        j();
    }

    @Override // com.kwad.components.ad.reflux.KsRefluxView.a
    public final void d() {
        this.f2092a.j.c();
    }

    public final boolean e() {
        List<com.kwad.components.ad.reward.b.b> list = this.f2209b;
        if (list == null || list.size() <= 0) {
            return false;
        }
        x xVar = this.k;
        if (xVar != null) {
            xVar.c();
        }
        this.d.c();
        x xVar2 = this.k;
        if (xVar2 == null) {
            return true;
        }
        xVar2.d();
        return true;
    }

    public final BackPressHandleResult g() {
        return !this.f2092a.n() ? BackPressHandleResult.NOT_HANDLED : h() ? BackPressHandleResult.HANDLED_CLOSE : e() ? BackPressHandleResult.HANDLED : BackPressHandleResult.NOT_HANDLED;
    }

    public final boolean h() {
        KsRefluxView ksRefluxView = this.d;
        return ksRefluxView != null && ksRefluxView.isShown();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        KsRefluxView ksRefluxView = (KsRefluxView) b(R.id.ksad_reward_reflux);
        this.d = ksRefluxView;
        this.e = ksRefluxView.getWebView();
        this.d.setViewListener(this);
        this.d.setInnerAdInteractionListener(this.l);
    }
}
