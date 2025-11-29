package com.kwad.components.ad.fullscreen.b;

import android.view.ViewGroup;
import com.kwad.components.ad.reward.c.f;
import com.kwad.components.ad.reward.l;
import com.kwad.components.ad.reward.presenter.d;
import com.kwad.components.ad.reward.presenter.e;
import com.kwad.components.ad.reward.presenter.h;
import com.kwad.components.ad.reward.presenter.i;
import com.kwad.components.ad.reward.presenter.n;
import com.kwad.components.ad.reward.presenter.r;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.utils.ae;

/* loaded from: classes6.dex */
public final class b extends com.kwad.components.ad.reward.presenter.a implements f, com.kwad.components.ad.reward.e.b, e.b {

    /* renamed from: b */
    private com.kwad.components.ad.fullscreen.b f1600b;
    private ViewGroup c;
    private com.kwad.components.core.g.b d;
    private n e;

    public b(com.kwad.components.core.g.b bVar, ViewGroup viewGroup, com.kwad.components.ad.fullscreen.b bVar2, l lVar) {
        this.d = bVar;
        this.f1600b = bVar2;
        this.c = viewGroup;
        this.f2092a = lVar;
        this.f2092a.a((e.a) this);
        this.f2092a.a((e.b) this);
        i();
    }

    private void i() {
        com.kwad.components.ad.fullscreen.b bVar = this.f1600b;
        if (bVar == null) {
            return;
        }
        AdTemplate a2 = bVar.a();
        AdInfo b2 = this.f1600b.b();
        boolean z = this.f1600b.c() && !ae.a();
        a(new r());
        if (com.kwad.sdk.core.response.a.a.K(b2)) {
            a(new com.kwad.components.ad.reward.presenter.c());
        }
        a(new i());
        a(new com.kwad.components.ad.reward.presenter.platdetail.b());
        a(new c());
        a(new com.kwad.components.ad.reward.presenter.c.b());
        if (!z) {
            a(new com.kwad.components.ad.reward.presenter.platdetail.actionbar.c());
        }
        a(new a());
        n nVar = new n(a2, false, false);
        this.e = nVar;
        a((Presenter) nVar);
        a(new com.kwad.components.ad.reward.presenter.a.b(a2, false));
        a(new com.kwad.components.ad.reward.presenter.kwai.a());
        a(new d(a2, b2, this.c));
        a(new h());
        if (!com.kwad.sdk.core.response.a.b.D(a2)) {
            return;
        }
        a(new com.kwad.components.ad.fullscreen.b.kwai.f());
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.f2092a.a((f) this);
    }

    @Override // com.kwad.components.ad.reward.presenter.e.b
    public final void c_() {
        com.kwad.components.ad.reward.e.a.a(s(), this, this.f2092a.g);
    }

    public final boolean d() {
        n nVar = this.e;
        if (nVar != null) {
            return nVar.g();
        }
        return false;
    }

    @Override // com.kwad.components.ad.reward.c.f
    public final void d_() {
        this.f2092a.e(true);
    }

    public final boolean e() {
        n nVar = this.e;
        return nVar != null && nVar.h();
    }

    @Override // com.kwad.components.ad.reward.presenter.e.a
    public final boolean g() {
        return false;
    }

    @Override // com.kwad.components.ad.reward.e.b
    public final void h() {
        this.f2092a.f2032b.a(false);
        j();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2092a.b(this);
    }

    @Override // com.kwad.components.ad.reward.e.c
    public final void onPlayAgainClick() {
        this.f2092a.e();
    }
}
