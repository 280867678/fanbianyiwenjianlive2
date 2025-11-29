package com.kwad.components.ad.reward.presenter;

import android.view.View;
import android.view.ViewGroup;
import com.kwad.components.ad.reward.i.g;
import com.kwad.components.ad.reward.i.w;
import com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;

/* loaded from: classes6.dex */
public final class h extends a implements com.kwad.components.ad.reward.presenter.platdetail.actionbar.a {

    /* renamed from: b  reason: collision with root package name */
    private com.kwad.components.ad.reward.i.g f2175b;
    private RewardActionBarControl c;
    private KsLogoView e;
    private com.kwad.components.ad.reward.i.m f;
    private boolean d = false;
    private com.kwad.components.core.video.g g = new com.kwad.components.core.video.h() { // from class: com.kwad.components.ad.reward.presenter.h.1
        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a(long j, long j2) {
            super.a(j, j2);
            if (!h.this.d) {
                if (h.this.f2175b == null) {
                    h.this.c.a(false);
                } else {
                    h.this.f2175b.a(new g.a() { // from class: com.kwad.components.ad.reward.presenter.h.1.1
                        @Override // com.kwad.components.ad.reward.i.g.a
                        public final void a() {
                            h.this.c.a(true);
                        }
                    }, 500L);
                }
                h.this.d = true;
            }
        }
    };

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.c = this.f2092a.m;
        this.f2092a.j.a(this.g);
        AdTemplate adTemplate = this.f2092a.g;
        boolean z = com.kwad.sdk.core.response.a.b.C(adTemplate).displayWeakCard;
        this.f2092a.a(z);
        if (z) {
            if (this.f2175b == null) {
                this.f2175b = new com.kwad.components.ad.reward.i.g(this.f2092a);
            }
            this.f2175b.a((ViewGroup) ((AdBaseFrameLayout) b(R.id.ksad_root_container)));
            this.f2175b.b(w.a(adTemplate));
        }
        AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
        if (com.kwad.sdk.core.response.a.a.b(adTemplate)) {
            if (this.f == null) {
                this.f = new com.kwad.components.ad.reward.i.m(this.f2092a);
            }
            this.f.a((ViewGroup) this.f2092a.h);
            this.f.b(w.a(adTemplate));
            com.kwad.components.ad.reward.presenter.platdetail.actionbar.d.a(u(), i, this.e, R.dimen.ksad_live_subscribe_card_logo_margin_bottom, false);
        }
        this.f2092a.m.a(this);
    }

    @Override // com.kwad.components.ad.reward.presenter.platdetail.actionbar.a
    public final void a(RewardActionBarControl.ShowActionBarResult showActionBarResult, View view) {
        com.kwad.components.ad.reward.i.m mVar = this.f;
        if (mVar != null) {
            mVar.c();
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.e = (KsLogoView) b(R.id.ksad_ad_label_play_bar);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2092a.j.b(this.g);
        this.f2092a.m.b(this);
        com.kwad.components.ad.reward.i.m mVar = this.f;
        if (mVar != null) {
            mVar.b();
        }
    }
}
