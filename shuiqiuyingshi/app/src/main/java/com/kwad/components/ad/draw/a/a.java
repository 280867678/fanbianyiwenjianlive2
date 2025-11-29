package com.kwad.components.ad.draw.a;

import com.kwad.components.core.widget.ComplianceTextView;
import com.kwad.sdk.R;

/* loaded from: classes6.dex */
public final class a extends com.kwad.components.ad.draw.kwai.a {

    /* renamed from: b  reason: collision with root package name */
    private ComplianceTextView f1390b;

    @Override // com.kwad.components.ad.draw.kwai.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.f1390b.setVisibility(0);
        this.f1390b.setAdTemplate(this.f1439a.c);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f1390b = (ComplianceTextView) b(R.id.ksad_compliance_view);
    }
}
