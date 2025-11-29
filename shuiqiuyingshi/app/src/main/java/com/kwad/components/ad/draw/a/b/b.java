package com.kwad.components.ad.draw.a.b;

import android.widget.FrameLayout;
import com.kwad.sdk.R;

/* loaded from: classes6.dex */
public final class b extends com.kwad.components.ad.draw.kwai.a {

    /* renamed from: b  reason: collision with root package name */
    private FrameLayout f1411b;
    private com.kwad.components.ad.h.b c;
    private com.kwad.sdk.core.webview.a.kwai.a d = new com.kwad.sdk.core.webview.a.kwai.a() { // from class: com.kwad.components.ad.draw.a.b.b.1
        @Override // com.kwad.sdk.core.webview.a.kwai.a
        public final void a(com.kwad.sdk.core.webview.a.a.a aVar) {
            if (b.this.f1439a.f1440a != null) {
                b.this.f1439a.f1440a.onAdClicked();
            }
        }
    };

    @Override // com.kwad.components.ad.draw.kwai.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        com.kwad.components.ad.h.b bVar = this.f1439a.g;
        this.c = bVar;
        if (bVar == null) {
            return;
        }
        bVar.a(this.d);
        this.c.a(this.f1411b, this.f1439a.f1441b, this.f1439a.c, this.f1439a.d);
        this.c.d();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f1411b = (FrameLayout) b(R.id.ksad_play_end_web_card_container);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        com.kwad.components.ad.h.b bVar = this.c;
        if (bVar != null) {
            bVar.i();
        }
    }
}
