package com.kwad.components.ad.reward.presenter.platdetail.actionbar;

import android.view.ViewGroup;
import com.kwad.components.ad.reward.i.j;
import com.kwad.components.ad.reward.i.w;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;

/* loaded from: classes6.dex */
public final class e extends com.kwad.components.ad.reward.presenter.a implements com.kwad.components.ad.reward.i.b {

    /* renamed from: b  reason: collision with root package name */
    private ViewGroup f2238b;
    private j c;
    private KsLogoView d;

    public e(ViewGroup viewGroup) {
        this.f2238b = viewGroup;
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        j jVar = new j(this.f2092a, this.f2238b, this.d);
        this.c = jVar;
        jVar.b(w.a(this.f2092a.g));
        d.a(u(), com.kwad.sdk.core.response.a.d.i(this.f2092a.g), this.d, R.dimen.ksad_reward_jinniu_logo_margin_bottom, false);
    }

    @Override // com.kwad.components.ad.reward.i.b
    public final void d() {
    }

    @Override // com.kwad.components.ad.reward.i.b
    public final void e() {
    }

    @Override // com.kwad.components.ad.reward.i.b
    public final void g() {
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.d = (KsLogoView) b(R.id.ksad_ad_label_play_bar);
    }
}
