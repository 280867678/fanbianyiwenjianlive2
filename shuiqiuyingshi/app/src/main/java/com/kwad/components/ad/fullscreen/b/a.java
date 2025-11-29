package com.kwad.components.ad.fullscreen.b;

import com.kwad.components.ad.reward.c.j;
import com.kwad.components.ad.reward.d;
import com.kwad.components.core.video.g;
import com.kwad.components.core.video.h;
import com.kwad.components.core.webview.b.kwai.m;

/* loaded from: classes6.dex */
public final class a extends com.kwad.components.ad.reward.presenter.a {

    /* renamed from: b  reason: collision with root package name */
    private g f1597b = new h() { // from class: com.kwad.components.ad.fullscreen.b.a.1
        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void d() {
            super.d();
            a.this.f2092a.c();
        }
    };
    private final j c = new j() { // from class: com.kwad.components.ad.fullscreen.b.a.2
        @Override // com.kwad.components.ad.reward.c.j
        public final void a(m mVar) {
            if (mVar == null || mVar.f2813b != 1) {
                return;
            }
            a.this.f2092a.j.e();
            a.this.f2092a.c();
        }
    };

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.f2092a.j.a(this.f1597b);
        d.a().a(this.c);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2092a.j.b(this.f1597b);
        d.a().b(this.c);
    }
}
