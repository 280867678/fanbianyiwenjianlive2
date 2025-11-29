package com.kwad.components.ad.fullscreen.b;

import android.view.View;
import com.kwad.components.ad.fullscreen.b.kwai.e;
import com.kwad.components.ad.reward.c.d;
import com.kwad.components.ad.reward.c.f;
import com.kwad.components.ad.reward.c.g;
import com.kwad.components.ad.reward.c.k;
import com.kwad.components.ad.reward.l;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.sdk.R;
import com.kwad.sdk.mvp.Presenter;

/* loaded from: classes6.dex */
public final class c extends com.kwad.components.ad.reward.presenter.a implements d, g {

    /* renamed from: b  reason: collision with root package name */
    private View f1603b;
    private View c;
    private f d = new f() { // from class: com.kwad.components.ad.fullscreen.b.c.1
        @Override // com.kwad.components.ad.reward.c.f
        public final void d_() {
            c.this.h();
        }
    };

    public c() {
        a((Presenter) new e());
        a((Presenter) new com.kwad.components.ad.fullscreen.b.a.a());
        a((Presenter) new com.kwad.components.ad.fullscreen.b.b.a());
    }

    private void g() {
        this.f1603b.setVisibility(0);
        this.c.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        View view;
        int i = 8;
        if (this.f2092a.u) {
            this.f1603b.setVisibility(8);
            view = this.c;
        } else {
            this.f1603b.setVisibility(8);
            view = this.c;
            i = 0;
        }
        view.setVisibility(i);
    }

    private void i() {
        if (!this.f2092a.u) {
            this.f1603b.setVisibility(0);
            this.c.setVisibility(8);
        }
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if (l.b(this.f2092a)) {
            this.f2092a.a(this);
            this.f1603b.setVisibility(8);
            this.c.setVisibility(8);
        }
        this.f2092a.a(this.d);
        com.kwad.components.ad.reward.b.a().a(this);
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
        i();
    }

    @Override // com.kwad.components.ad.reward.c.g
    public final void e() {
        h();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f1603b = b(R.id.ksad_play_detail_top_toolbar);
        this.c = b(R.id.ksad_play_end_top_toolbar);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2092a.b(this);
        this.f2092a.b(this.d);
        com.kwad.components.ad.reward.b.a().b(this);
    }
}
