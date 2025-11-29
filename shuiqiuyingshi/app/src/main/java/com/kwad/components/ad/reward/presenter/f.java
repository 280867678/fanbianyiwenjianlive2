package com.kwad.components.ad.reward.presenter;

import com.kwad.components.core.l.f;
import com.kwad.sdk.core.response.model.AdInfo;

/* loaded from: classes6.dex */
public final class f extends a implements f.a {

    /* renamed from: b  reason: collision with root package name */
    private AdInfo f2174b;
    private com.kwad.components.ad.reward.h.a c;
    private com.kwad.components.core.l.f d;

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        AdInfo i = com.kwad.sdk.core.response.a.d.i(this.f2092a.g);
        this.f2174b = i;
        com.kwad.components.core.l.f fVar = this.d;
        if (fVar == null) {
            this.d = new com.kwad.components.core.l.f(com.kwad.sdk.core.response.a.a.C(i));
        } else {
            fVar.a(com.kwad.sdk.core.response.a.a.C(i));
        }
        this.c = this.f2092a.j;
        this.d.a(this.f2092a.M, this);
    }

    @Override // com.kwad.components.core.l.f.a
    public final void d() {
        if (this.f2092a.f2032b != null) {
            this.f2092a.f2032b.e();
        }
        this.c.e();
        this.f2092a.c();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.d.a(this.f2092a.M);
    }
}
