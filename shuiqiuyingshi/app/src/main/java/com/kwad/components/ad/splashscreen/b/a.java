package com.kwad.components.ad.splashscreen.b;

import android.view.View;
import com.kwad.sdk.R;

/* loaded from: classes6.dex */
public final class a extends e implements com.kwad.sdk.widget.c {

    /* renamed from: b  reason: collision with root package name */
    private View f2348b;
    private com.kwad.sdk.widget.f c;
    private boolean d;

    @Override // com.kwad.components.ad.splashscreen.b.e, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if (this.f2358a == null) {
            return;
        }
        this.d = com.kwad.sdk.core.response.a.c.d(this.f2358a.c);
        boolean a2 = m.a(com.kwad.sdk.core.response.a.d.i(this.f2358a.c));
        this.f2348b.setVisibility(a2 ? 0 : 8);
        if (!a2) {
            return;
        }
        this.c = new com.kwad.sdk.widget.f(this.f2348b.getContext(), this.f2348b, this);
    }

    @Override // com.kwad.sdk.widget.c
    public final void a_(View view) {
        this.f2358a.a(view.getContext(), 53, 2);
    }

    @Override // com.kwad.sdk.widget.c
    public final void b(View view) {
        com.kwad.sdk.core.d.b.a("FullScreenTouchConvertPresenter", "onSlide: enableSlickClick: " + this.d);
        if (!this.d) {
            return;
        }
        this.f2358a.a(view.getContext(), 153, 2);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f2348b = b(R.id.ksad_splash_actionbar_full_screen);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
    }
}
