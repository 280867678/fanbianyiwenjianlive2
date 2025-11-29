package com.kwad.components.ad.reward.presenter.c;

import android.widget.FrameLayout;
import com.kwad.components.ad.reward.c.f;
import com.kwad.components.ad.reward.l;
import com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.components.core.webview.jshandler.h;
import com.kwad.sdk.R;
import com.kwad.sdk.utils.av;

/* loaded from: classes6.dex */
public final class c extends a implements RewardActionBarControl.e {
    private FrameLayout c;

    /* renamed from: b  reason: collision with root package name */
    private int f2150b = 0;
    private f d = new f() { // from class: com.kwad.components.ad.reward.presenter.c.c.1
        @Override // com.kwad.components.ad.reward.c.f
        public final void d_() {
            c.this.d();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.c.setVisibility(8);
    }

    @Override // com.kwad.components.ad.reward.presenter.c.a, com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if (!i()) {
            return;
        }
        this.f2150b = this.c.getVisibility();
        q().findViewById(R.id.ksad_video_play_bar_h5).setVisibility(8);
        this.f2092a.a(this.d);
        this.f2092a.m.a(this);
    }

    @Override // com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl.e
    public final void a(com.kwad.components.ad.reward.presenter.platdetail.actionbar.a aVar) {
        this.c.setVisibility(0);
        RewardActionBarControl.a(aVar, this.c, RewardActionBarControl.ShowActionBarResult.TK);
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final void a(h.a aVar) {
        float d = com.kwad.sdk.b.kwai.a.d(u());
        aVar.f2883a = (int) ((av.k(u()) / d) + 0.5f);
        aVar.f2884b = (int) ((av.l(u()) / d) + 0.5f);
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final String f() {
        return "ksad-video-bottom-card-v2";
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final FrameLayout g() {
        return this.c;
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final void h() {
        this.f2092a.a(f());
        this.c.setVisibility(8);
    }

    @Override // com.kwad.components.ad.reward.presenter.c.a
    protected final boolean i() {
        return l.c(this.f2092a);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.c = (FrameLayout) b(R.id.ksad_js_bottom);
    }

    @Override // com.kwad.components.ad.reward.presenter.c.a, com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        if (!i()) {
            return;
        }
        this.f2092a.b(this.d);
        this.c.setVisibility(this.f2150b);
        this.f2092a.m.a((RewardActionBarControl.e) null);
    }
}
