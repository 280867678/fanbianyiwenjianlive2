package com.kwad.components.ad.splashscreen.b;

import com.kwad.components.core.widget.ComplianceTextView;
import com.kwad.sdk.R;

/* loaded from: classes6.dex */
public final class f extends e {

    /* renamed from: b  reason: collision with root package name */
    private ComplianceTextView f2359b;

    @Override // com.kwad.components.ad.splashscreen.b.e, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.f2359b.setVisibility(0);
        this.f2359b.setAdTemplate(this.f2358a.c);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f2359b = (ComplianceTextView) b(R.id.ksad_compliance_view);
    }
}
