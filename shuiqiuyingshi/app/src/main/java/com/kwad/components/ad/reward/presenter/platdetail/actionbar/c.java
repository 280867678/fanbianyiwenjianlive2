package com.kwad.components.ad.reward.presenter.platdetail.actionbar;

import android.content.Context;
import com.kwad.components.ad.reward.l;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;

/* loaded from: classes6.dex */
public final class c extends com.kwad.components.ad.reward.presenter.a implements com.kwad.components.ad.reward.c.d {

    /* renamed from: b  reason: collision with root package name */
    private AdTemplate f2236b;
    private Context c;

    public c() {
        a((Presenter) new g());
        a((Presenter) new b());
        a((Presenter) new com.kwad.components.ad.reward.presenter.c.c());
    }

    private void d() {
        if (l.c(this.f2092a)) {
            this.f2092a.a(this);
        }
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.f2236b = this.f2092a.g;
        this.c = this.f2092a.M;
        d();
    }

    @Override // com.kwad.components.ad.reward.c.d
    public final void a(String str) {
        if ("ksad-video-bottom-card-v2".equals(str)) {
            this.f2092a.m.a(true);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2092a.b(this);
    }
}
