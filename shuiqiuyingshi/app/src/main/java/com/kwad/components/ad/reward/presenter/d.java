package com.kwad.components.ad.reward.presenter;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.kwad.components.ad.reward.f.kwai.d;
import com.kwad.components.ad.reward.i.o;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;

/* loaded from: classes6.dex */
public final class d extends a {

    /* renamed from: b  reason: collision with root package name */
    private AdTemplate f2154b;
    private AdInfo c;
    private boolean d;

    public d(AdTemplate adTemplate, AdInfo adInfo, ViewGroup viewGroup) {
        View inflate;
        this.d = false;
        this.c = adInfo;
        this.f2154b = adTemplate;
        this.d = com.kwad.components.ad.reward.kwai.b.c(adInfo);
        if (com.kwad.components.ad.reward.kwai.b.a(this.c)) {
            boolean aU = com.kwad.sdk.core.response.a.a.aU(this.c);
            ViewStub viewStub = (ViewStub) viewGroup.findViewById(aU ? R.id.ksad_reward_followed_card : R.id.ksad_reward_follow_card);
            if (viewStub == null) {
                inflate = viewGroup.findViewById(aU ? R.id.ksad_reward_follow_root : R.id.ksad_reward_followed_root);
            } else {
                inflate = viewStub.inflate();
            }
            a(new com.kwad.components.ad.reward.presenter.platdetail.actionbar.d((ViewGroup) inflate));
        } else if (com.kwad.components.ad.reward.kwai.b.b(this.c)) {
            final com.kwad.components.ad.reward.a.c cVar = new com.kwad.components.ad.reward.a.c();
            a((Presenter) cVar);
            ViewStub viewStub2 = (ViewStub) viewGroup.findViewById(R.id.ksad_reward_order_card);
            a(new com.kwad.components.ad.reward.presenter.platdetail.actionbar.f((ViewGroup) (viewStub2 != null ? viewStub2.inflate() : viewGroup.findViewById(R.id.ksad_reward_order_root)), new o.a() { // from class: com.kwad.components.ad.reward.presenter.d.1
                @Override // com.kwad.components.ad.reward.i.o.a
                public final void a() {
                    cVar.d();
                }
            }));
        } else if (!com.kwad.sdk.core.response.a.a.aV(adInfo)) {
        } else {
            ViewStub viewStub3 = (ViewStub) viewGroup.findViewById(R.id.ksad_reward_jinniu_card);
            a(new com.kwad.components.ad.reward.presenter.platdetail.actionbar.e((ViewGroup) (viewStub3 != null ? viewStub3.inflate() : viewGroup.findViewById(R.id.ksad_reward_jinniu_root))));
        }
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if ((com.kwad.sdk.core.response.a.a.aT(this.c) || com.kwad.sdk.core.response.a.a.ba(this.c)) && this.f2092a.g.mAdScene != null) {
            this.c.adConversionInfo.deeplinkUrl = com.kwad.components.core.c.a.c.a(u(), this.c, this.f2092a.g.mAdScene);
        }
        if (this.d) {
            if (this.f2092a.o() == null) {
                d.b bVar = new d.b();
                bVar.a(this.f2154b);
                bVar.a("ksad-video-confirm-card");
                bVar.a(false);
                bVar.b(true);
                this.f2092a.a(com.kwad.components.ad.reward.f.kwai.d.a(bVar));
            }
            if (this.f2092a.p() != null) {
                return;
            }
            d.b bVar2 = new d.b();
            bVar2.a(this.f2154b);
            bVar2.a("ksad-video-playend-dialog-card");
            bVar2.a(true);
            bVar2.b(true);
            this.f2092a.b(com.kwad.components.ad.reward.f.kwai.d.a(bVar2));
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        if (this.f2092a.o() != null) {
            try {
                this.f2092a.o().dismiss();
                this.f2092a.a((com.kwad.components.ad.reward.f.kwai.d) null);
            } catch (Exception unused) {
            }
        }
        if (this.f2092a.p() != null) {
            try {
                this.f2092a.p().dismiss();
                this.f2092a.b((com.kwad.components.ad.reward.f.kwai.d) null);
            } catch (Exception unused2) {
            }
        }
    }
}
