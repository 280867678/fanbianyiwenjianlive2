package com.kwad.components.ad.reward.presenter.a.kwai;

import android.view.View;
import android.widget.FrameLayout;
import com.kwad.components.ad.reward.c.f;
import com.kwad.components.core.page.c;
import com.kwad.components.core.video.g;
import com.kwad.components.core.video.h;
import com.kwad.components.core.widget.ComplianceTextView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;

/* loaded from: classes6.dex */
public final class a extends com.kwad.components.ad.reward.presenter.a implements c.a {

    /* renamed from: b  reason: collision with root package name */
    private FrameLayout f2102b;
    private com.kwad.components.core.page.c c;
    private AdTemplate d;
    private AdBaseFrameLayout e;
    private ComplianceTextView f;
    private volatile long g = 0;
    private volatile boolean h = false;
    private final g i = new h() { // from class: com.kwad.components.ad.reward.presenter.a.kwai.a.1
        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a(long j, long j2) {
            super.a(j, j2);
            a.this.g = j2;
            a.this.h = j - j2 < 800;
        }
    };
    private final f j = new f() { // from class: com.kwad.components.ad.reward.presenter.a.kwai.a.2
        @Override // com.kwad.components.ad.reward.c.f
        public final void d_() {
            if (!a.this.f2092a.A && a.this.f2102b != null && a.this.c != null && a.this.c.b()) {
                a.this.f.setVisibility(8);
                a.this.f2102b.setVisibility(0);
                a.this.c.c();
            }
        }
    };

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.d = this.f2092a.g;
        if (this.c == null) {
            com.kwad.components.core.page.c cVar = new com.kwad.components.core.page.c(u(), this.d, 4, false);
            this.c = cVar;
            cVar.a(this);
            this.c.a(new c.C0286c().b(false).a(true).a("").b(com.kwad.sdk.core.response.a.b.n(this.d)).a());
            this.f2102b.addView(this.c.a());
        }
        this.g = 0L;
        this.h = false;
        this.e = this.f2092a.h;
        this.f2092a.a(this.j);
        this.f2092a.j.a(this.i);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void e_() {
        super.e_();
        com.kwad.components.core.page.c cVar = this.c;
        if (cVar != null) {
            cVar.e();
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f2102b = (FrameLayout) b(R.id.ksad_interactive_landing_page_container);
        this.f = (ComplianceTextView) b(R.id.ksad_compliance_view);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2092a.b(this.j);
        this.f2092a.j.b(this.i);
    }

    @Override // com.kwad.components.core.page.c.a
    public final void onBackBtnClicked(View view) {
        if (this.f2092a.f2032b != null) {
            long r = com.kwad.sdk.core.response.a.a.r(com.kwad.sdk.core.response.a.d.i(this.f2092a.g));
            boolean z = true;
            if (r >= 0 && !this.h && this.g < r) {
                z = false;
            }
            if (z) {
                this.f2092a.f2032b.e();
            }
        }
        this.f2092a.f2032b.a(false);
        j();
    }

    @Override // com.kwad.components.core.page.c.a
    public final void onCloseBtnClicked(View view) {
    }
}
