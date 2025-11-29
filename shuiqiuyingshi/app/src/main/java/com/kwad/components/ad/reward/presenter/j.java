package com.kwad.components.ad.reward.presenter;

import com.kwad.sdk.utils.az;

/* loaded from: classes6.dex */
public final class j extends a {

    /* renamed from: b  reason: collision with root package name */
    private com.kwad.components.core.video.g f2180b = new com.kwad.components.core.video.h() { // from class: com.kwad.components.ad.reward.presenter.j.1
        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void d() {
            super.d();
            if (g.a(j.this.f2092a)) {
                az.a(new Runnable() { // from class: com.kwad.components.ad.reward.presenter.j.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.this.f2092a.c();
                    }
                }, 200L);
            } else {
                j.this.f2092a.c();
            }
        }
    };
    private final com.kwad.components.ad.reward.c.j c = new com.kwad.components.ad.reward.c.j() { // from class: com.kwad.components.ad.reward.presenter.j.2
        @Override // com.kwad.components.ad.reward.c.j
        public final void a(com.kwad.components.core.webview.b.kwai.m mVar) {
            if (mVar == null || mVar.f2813b != 1) {
                return;
            }
            j.this.f2092a.j.e();
            j.this.f2092a.c();
        }
    };

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.f2092a.j.a(this.f2180b);
        com.kwad.components.ad.reward.d.a().a(this.c);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2092a.j.b(this.f2180b);
        com.kwad.components.ad.reward.d.a().b(this.c);
    }
}
