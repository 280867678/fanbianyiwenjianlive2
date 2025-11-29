package com.kwad.components.ad.reward;

import android.view.ViewGroup;
import com.kwad.components.ad.reward.page.BackPressHandleResult;
import com.kwad.components.ad.reward.presenter.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.utils.ae;

/* loaded from: classes6.dex */
public final class q extends com.kwad.components.ad.reward.presenter.a implements com.kwad.components.ad.reward.c.f, com.kwad.components.ad.reward.e.b, e.b {

    /* renamed from: b */
    private com.kwad.components.ad.reward.model.c f2278b;
    private ViewGroup c;
    private l d;
    private a e;
    private com.kwad.components.ad.reward.presenter.p f;
    private com.kwad.components.ad.reward.presenter.n g;

    /* loaded from: classes6.dex */
    public interface a {
        void onUnbind();
    }

    public q(com.kwad.components.core.g.b bVar, ViewGroup viewGroup, com.kwad.components.ad.reward.model.c cVar, l lVar) {
        this.c = viewGroup;
        this.f2278b = cVar;
        this.d = lVar;
        lVar.a((e.a) this);
        this.d.a((e.b) this);
        a(bVar, cVar);
    }

    private void a(com.kwad.components.core.g.b bVar, com.kwad.components.ad.reward.model.c cVar) {
        com.kwad.components.ad.reward.model.c cVar2 = this.f2278b;
        if (cVar2 == null) {
            return;
        }
        AdInfo e = cVar2.e();
        AdTemplate d = this.f2278b.d();
        a(new com.kwad.components.ad.reward.presenter.r());
        if (com.kwad.sdk.core.response.a.a.K(e)) {
            a(new com.kwad.components.ad.reward.presenter.c());
        }
        a(new com.kwad.components.ad.reward.presenter.i());
        a(new com.kwad.components.ad.reward.presenter.f());
        a(new com.kwad.components.ad.reward.presenter.platdetail.b());
        a(new com.kwad.components.ad.reward.presenter.platdetail.kwai.e());
        a(new com.kwad.components.ad.reward.presenter.c.b());
        boolean a2 = cVar.a();
        boolean b2 = cVar.b();
        boolean z = cVar.c() && !ae.a();
        if (!a2 && !b2 && !z) {
            a(new com.kwad.components.ad.reward.presenter.platdetail.actionbar.c());
        }
        a(new com.kwad.components.ad.reward.presenter.j());
        com.kwad.components.ad.reward.presenter.n nVar = new com.kwad.components.ad.reward.presenter.n(d);
        this.g = nVar;
        a((Presenter) nVar);
        a(new com.kwad.components.ad.reward.presenter.b(e));
        a(new com.kwad.components.ad.reward.presenter.a.b(d, true));
        a(new com.kwad.components.ad.reward.presenter.kwai.a());
        a(new com.kwad.components.ad.reward.presenter.q());
        a(new com.kwad.components.ad.reward.presenter.d(d, e, this.c));
        if (a(d)) {
            com.kwad.components.ad.reward.presenter.p pVar = new com.kwad.components.ad.reward.presenter.p();
            this.f = pVar;
            a((Presenter) pVar);
        }
        a(new com.kwad.components.ad.reward.presenter.h());
    }

    public static boolean a(AdTemplate adTemplate) {
        AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
        return com.kwad.sdk.core.response.a.a.bf(i) && !(com.kwad.sdk.core.response.a.d.a(adTemplate, com.kwad.components.ad.reward.kwai.b.d(i)) || com.kwad.sdk.core.response.a.d.q(adTemplate));
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.d.a((com.kwad.components.ad.reward.c.f) this);
    }

    public final void a(a aVar) {
        this.e = aVar;
    }

    @Override // com.kwad.components.ad.reward.presenter.e.b
    public final void c_() {
        com.kwad.components.ad.reward.e.a.a(s(), this, this.d.g);
    }

    public final BackPressHandleResult d() {
        com.kwad.components.ad.reward.presenter.n nVar = this.g;
        if (nVar == null || !nVar.g()) {
            com.kwad.components.ad.reward.presenter.p pVar = this.f;
            return pVar != null ? pVar.g() : BackPressHandleResult.NOT_HANDLED;
        }
        return BackPressHandleResult.HANDLED;
    }

    @Override // com.kwad.components.ad.reward.c.f
    public final void d_() {
        this.d.e(true);
    }

    public final boolean e() {
        com.kwad.components.ad.reward.presenter.p pVar = this.f;
        return pVar != null && pVar.h();
    }

    @Override // com.kwad.components.ad.reward.presenter.e.a
    public final boolean g() {
        com.kwad.components.ad.reward.presenter.p pVar = this.f;
        if (pVar == null) {
            return false;
        }
        if (pVar.h()) {
            return true;
        }
        return this.f.e();
    }

    @Override // com.kwad.components.ad.reward.e.b
    public final void h() {
        this.d.f2032b.a(false);
        j();
    }

    public final boolean i() {
        com.kwad.components.ad.reward.presenter.n nVar = this.g;
        return nVar != null && nVar.h();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.d.b(this);
        a aVar = this.e;
        if (aVar != null) {
            aVar.onUnbind();
        }
    }

    @Override // com.kwad.components.ad.reward.e.c
    public final void onPlayAgainClick() {
        this.d.e();
    }
}
