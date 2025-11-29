package com.kwad.components.ad.reward.presenter.a;

import com.kwad.components.ad.reward.c.d;
import com.kwad.components.ad.reward.c.f;
import com.kwad.components.ad.reward.c.g;
import com.kwad.components.ad.reward.c.k;
import com.kwad.components.ad.reward.l;
import com.kwad.components.ad.reward.presenter.a.a.c;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.sdk.mvp.Presenter;
import java.util.List;

/* loaded from: classes6.dex */
public class a extends com.kwad.components.ad.reward.presenter.a implements d, f, g {
    public a() {
        f();
    }

    private void g() {
        this.f2092a.a((f) this);
        com.kwad.components.ad.reward.b.a().a(this);
    }

    private void h() {
        List<Presenter> r = r();
        if (r == null) {
            return;
        }
        for (Presenter presenter : r) {
            if (presenter instanceof c) {
                ((c) presenter).d();
            }
        }
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if (l.a(this.f2092a)) {
            this.f2092a.a((d) this);
        } else {
            g();
        }
    }

    @Override // com.kwad.components.ad.reward.c.g
    public final void a(PlayableSource playableSource, k kVar) {
    }

    @Override // com.kwad.components.ad.reward.c.d
    public final void a(String str) {
        if ("ksad-video-top-bar".equals(str)) {
            g();
        }
    }

    @Override // com.kwad.components.ad.reward.c.g
    public final void d() {
    }

    @Override // com.kwad.components.ad.reward.c.f
    public final void d_() {
        h();
    }

    @Override // com.kwad.components.ad.reward.c.g
    public final void e() {
        h();
    }

    protected void f() {
        a((Presenter) new com.kwad.components.ad.reward.presenter.a.a.d());
        a((Presenter) new com.kwad.components.ad.reward.presenter.a.a.a());
        a((Presenter) new com.kwad.components.ad.reward.presenter.a.a.b());
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2092a.b((d) this);
        this.f2092a.b((f) this);
        com.kwad.components.ad.reward.b.a().b(this);
    }
}
