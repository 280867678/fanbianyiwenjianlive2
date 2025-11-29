package com.kwad.components.ad.interstitial.b;

import android.view.OrientationEventListener;
import android.view.View;
import com.kwad.components.ad.interstitial.b.c;
import com.kwad.components.core.widget.ComplianceTextView;
import com.kwad.components.core.widget.KsAutoCloseView;
import com.kwad.sdk.R;
import com.kwad.sdk.utils.ae;

/* loaded from: classes6.dex */
public final class a extends b {

    /* renamed from: a  reason: collision with root package name */
    private ComplianceTextView f1676a;

    /* renamed from: b  reason: collision with root package name */
    private OrientationEventListener f1677b;
    private KsAutoCloseView c;

    private void a(View view) {
        int a2 = com.kwad.sdk.b.kwai.a.a(u(), 4.0f);
        int a3 = com.kwad.sdk.b.kwai.a.a(u(), 4.0f);
        com.kwad.sdk.b.kwai.a.a(view, a3, a2, a3, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final c cVar) {
        OrientationEventListener orientationEventListener = new OrientationEventListener(cVar.c.getContext()) { // from class: com.kwad.components.ad.interstitial.b.a.2
            @Override // android.view.OrientationEventListener
            public final void onOrientationChanged(int i) {
                a.this.b(cVar);
            }
        };
        this.f1677b = orientationEventListener;
        if (orientationEventListener.canDetectOrientation()) {
            this.f1677b.enable();
        } else {
            this.f1677b.disable();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(c cVar) {
        a((View) this.f1676a);
        if (!ae.a()) {
            com.kwad.sdk.b.kwai.a.a(this.c, 0, 0, 0, 0);
        } else {
            com.kwad.sdk.b.kwai.a.a(this.c, 0, com.kwad.sdk.b.kwai.a.a(u(), 25.0f), 0, 0);
        }
        this.f1676a.setVisibility(0);
        this.f1676a.setAdTemplate(cVar.f1682a);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        final c cVar = (c) t();
        cVar.a(new c.AbstractC0240c() { // from class: com.kwad.components.ad.interstitial.b.a.1
            @Override // com.kwad.components.ad.interstitial.b.c.AbstractC0240c
            public final void a() {
                a.this.b(cVar);
                a.this.a(cVar);
            }
        });
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f1676a = (ComplianceTextView) b(R.id.ksad_compliance_view);
        this.c = (KsAutoCloseView) b(R.id.ksad_interstitial_auto_close);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        OrientationEventListener orientationEventListener = this.f1677b;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
    }
}
