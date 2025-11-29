package com.kwad.components.ad.reward.presenter;

import com.kwad.components.core.widget.ComplianceTextView;
import com.kwad.sdk.R;

/* loaded from: classes6.dex */
public final class c extends a {

    /* renamed from: b  reason: collision with root package name */
    private ComplianceTextView f2122b;
    private com.kwad.components.ad.reward.c.d c = new com.kwad.components.ad.reward.c.d() { // from class: com.kwad.components.ad.reward.presenter.c.1
        @Override // com.kwad.components.ad.reward.c.d
        public final void a(String str) {
            if ("ksad-video-top-bar".equals(str)) {
                c.this.f2122b.setVisibility(0);
                c.this.f2122b.setAdTemplate(c.this.f2092a.g);
            }
        }
    };

    private boolean d() {
        return this.f2092a.t ? com.kwad.components.ad.reward.l.a(this.f2092a) : com.kwad.components.ad.reward.l.b(this.f2092a);
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if (!d()) {
            this.f2122b.setVisibility(0);
            this.f2122b.setAdTemplate(this.f2092a.g);
        }
        this.f2092a.a(this.c);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f2122b = (ComplianceTextView) b(R.id.ksad_compliance_view);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2092a.b(this.c);
    }
}
