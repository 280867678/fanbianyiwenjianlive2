package com.kwad.components.ad.reward.presenter.platdetail.kwai;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.kwad.components.ad.reward.c.f;
import com.kwad.components.ad.reward.c.g;
import com.kwad.components.ad.reward.c.k;
import com.kwad.components.ad.reward.l;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.sdk.R;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.utils.ae;

/* loaded from: classes6.dex */
public final class e extends com.kwad.components.ad.reward.presenter.a implements com.kwad.components.ad.reward.c.d, g {

    /* renamed from: b  reason: collision with root package name */
    private View f2270b;
    private View c;
    private ImageView d;
    private f e = new f() { // from class: com.kwad.components.ad.reward.presenter.platdetail.kwai.e.1
        @Override // com.kwad.components.ad.reward.c.f
        public final void d_() {
            e.this.g();
        }
    };

    public e() {
        a((Presenter) new com.kwad.components.ad.reward.presenter.platdetail.a());
        a((Presenter) new com.kwad.components.ad.reward.presenter.a.a());
        a((Presenter) new com.kwad.components.ad.reward.presenter.c.d());
    }

    private void h() {
        this.f2270b.setVisibility(0);
        this.c.setVisibility(8);
    }

    private void i() {
        if (!this.f2092a.u) {
            this.c.setVisibility(8);
        }
        this.f2270b.setVisibility(0);
        Context u = u();
        if (!l.b(this.f2092a.g) || !ae.e(u)) {
            return;
        }
        this.d.setVisibility(8);
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if (l.a(this.f2092a)) {
            this.f2092a.a(this);
            this.f2270b.setVisibility(8);
            this.c.setVisibility(8);
        }
        this.f2092a.a(this.e);
        com.kwad.components.ad.reward.b.a().a(this);
    }

    @Override // com.kwad.components.ad.reward.c.g
    public final void a(PlayableSource playableSource, k kVar) {
    }

    @Override // com.kwad.components.ad.reward.c.d
    public final void a(String str) {
        if ("ksad-video-top-bar".equals(str)) {
            h();
        }
    }

    @Override // com.kwad.components.ad.reward.c.g
    public final void d() {
        i();
    }

    @Override // com.kwad.components.ad.reward.c.g
    public final void e() {
        g();
    }

    public final void g() {
        if (this.f2092a.u) {
            this.f2270b.setVisibility(8);
        } else {
            this.f2270b.setVisibility(8);
            this.c.setVisibility(0);
        }
        Context u = u();
        if (!l.b(this.f2092a.g) || !ae.e(u)) {
            return;
        }
        this.d.setVisibility(0);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f2270b = b(R.id.ksad_play_detail_top_toolbar);
        this.c = b(R.id.ksad_play_end_top_toolbar);
        this.d = (ImageView) b(R.id.ksad_blur_end_cover);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        i();
        this.f2092a.b(this);
        this.f2092a.b(this.e);
        com.kwad.components.ad.reward.b.a().b(this);
        this.c.setVisibility(8);
    }
}
