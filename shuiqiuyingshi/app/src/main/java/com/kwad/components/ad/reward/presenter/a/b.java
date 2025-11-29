package com.kwad.components.ad.reward.presenter.a;

import com.kwad.components.ad.reward.p;
import com.kwad.components.ad.reward.presenter.a.kwai.c;
import com.kwad.components.ad.reward.presenter.o;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;

/* loaded from: classes6.dex */
public final class b extends com.kwad.components.ad.reward.presenter.a {

    /* renamed from: b  reason: collision with root package name */
    private AdInfo f2100b;
    private AdTemplate c;
    private p.b d = new p.b(null, null) { // from class: com.kwad.components.ad.reward.presenter.a.b.1
        {
            super(null, null);
        }

        @Override // com.kwad.components.ad.reward.p.b, com.kwad.components.ad.reward.p.a
        public final void a(int i) {
            super.a(i);
            b.this.f2092a.a(b.this.u(), i, 1);
        }

        @Override // com.kwad.components.ad.reward.p.b, com.kwad.components.ad.reward.e
        public final void a(boolean z) {
            super.a(z);
            b.this.j();
        }

        @Override // com.kwad.components.ad.reward.p.b, com.kwad.components.ad.reward.p.a
        public final void c() {
            super.c();
            b.this.f2092a.a(b.this.u(), 17, 2);
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class a extends com.kwad.components.ad.reward.presenter.b {
        public a(AdInfo adInfo) {
            super(adInfo);
        }

        @Override // com.kwad.components.ad.reward.presenter.b
        public final int d() {
            return R.id.ksad_blur_end_cover;
        }

        @Override // com.kwad.components.ad.reward.presenter.b
        public final int e() {
            return 8;
        }
    }

    public b(AdTemplate adTemplate, boolean z) {
        this.c = adTemplate;
        this.f2100b = d.i(adTemplate);
        if (z) {
            d();
        } else {
            e();
        }
    }

    private void d() {
        Presenter aVar;
        if (!com.kwad.sdk.core.response.a.a.ar(this.f2100b)) {
            if (!com.kwad.components.ad.reward.kwai.b.d(this.f2100b) && com.kwad.sdk.core.response.a.b.n(this.f2100b)) {
                aVar = new o();
            } else if (com.kwad.sdk.core.response.a.b.o(this.c)) {
                aVar = new com.kwad.components.ad.reward.presenter.a.kwai.a();
            }
            a(aVar);
        }
        c cVar = new c();
        cVar.a(this.d);
        a((Presenter) cVar);
        if (com.kwad.sdk.core.response.a.b.m(this.c)) {
            a(new com.kwad.components.ad.reward.presenter.a.kwai.d());
        }
        a(new a(this.f2100b));
        if (com.kwad.components.ad.reward.kwai.b.d(this.f2100b) || !com.kwad.sdk.core.response.a.a.w(this.f2100b)) {
            return;
        }
        a(new com.kwad.components.ad.reward.presenter.a.kwai.b());
    }

    private void e() {
        c cVar = new c();
        cVar.a(this.d);
        a((Presenter) cVar);
        if (com.kwad.sdk.core.response.a.b.m(this.c)) {
            a(new com.kwad.components.ad.reward.presenter.a.kwai.d());
        }
        if (d.p(this.c)) {
            a(new com.kwad.components.ad.reward.presenter.a.kwai.b());
        }
        if (com.kwad.sdk.core.response.a.b.o(this.c)) {
            a(new com.kwad.components.ad.reward.presenter.a.kwai.a());
        }
    }
}
