package com.kwad.components.ad.fullscreen.b.b;

import android.widget.FrameLayout;
import com.kwad.components.ad.reward.b;
import com.kwad.components.ad.reward.c.f;
import com.kwad.components.ad.reward.c.g;
import com.kwad.components.ad.reward.c.k;
import com.kwad.components.ad.reward.l;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.webview.jshandler.h;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.a.d;

/* loaded from: classes6.dex */
public final class a extends com.kwad.components.ad.reward.presenter.c.a implements g {

    /* renamed from: b  reason: collision with root package name */
    private FrameLayout f1601b;
    private final f c = new f() { // from class: com.kwad.components.ad.fullscreen.b.b.a.1
        @Override // com.kwad.components.ad.reward.c.f
        public final void d_() {
            if (d.p(a.this.f2092a.g)) {
                a.this.f1601b.setVisibility(8);
            }
        }
    };

    @Override // com.kwad.components.ad.reward.presenter.c.a, com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if (!i()) {
            return;
        }
        this.f1601b.setVisibility(0);
        this.f2092a.a(this.c);
        b.a().a(this);
    }

    @Override // com.kwad.components.ad.reward.c.g
    public final void a(PlayableSource playableSource, k kVar) {
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final void a(h.a aVar) {
        aVar.f2883a = (int) ((com.kwad.sdk.b.kwai.a.c(u()) / com.kwad.sdk.b.kwai.a.d(u())) + 0.5f);
        aVar.f2884b = 44;
    }

    @Override // com.kwad.components.ad.reward.c.g
    public final void d() {
        if (this.f2092a.u) {
            this.f1601b.setVisibility(8);
        }
    }

    @Override // com.kwad.components.ad.reward.c.g
    public final void e() {
        if (!this.f2092a.u || d.p(this.f2092a.g)) {
            return;
        }
        this.f1601b.setVisibility(0);
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final String f() {
        return "ksad-video-top-bar";
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final FrameLayout g() {
        return this.f1601b;
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final void h() {
        this.f2092a.u = false;
        this.f1601b.setVisibility(8);
        this.f2092a.a(f());
    }

    @Override // com.kwad.components.ad.reward.presenter.c.a
    public final boolean i() {
        return l.b(this.f2092a);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f1601b = (FrameLayout) b(R.id.ksad_js_top);
    }

    @Override // com.kwad.components.ad.reward.presenter.c.a, com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        if (!i()) {
            return;
        }
        this.f2092a.b(this.c);
        b.a().b(this);
    }
}
