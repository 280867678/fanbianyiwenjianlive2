package com.kwad.components.ad.draw.a.a;

import android.view.ViewGroup;
import com.kwad.components.ad.draw.a.a.a;
import com.kwad.components.ad.draw.view.playcard.DrawCardApp;
import com.kwad.components.ad.draw.view.playcard.DrawCardH5;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class b extends com.kwad.components.ad.draw.kwai.a {

    /* renamed from: b */
    private ViewGroup f1393b;
    private DrawCardApp c;
    private DrawCardH5 d;
    private AdTemplate e;
    private AdInfo f;
    private a.AbstractC0228a g = new a.AbstractC0228a() { // from class: com.kwad.components.ad.draw.a.a.b.1
        {
            b.this = this;
        }

        @Override // com.kwad.components.ad.draw.a.a.a.AbstractC0228a
        public final void a() {
            b.this.d();
        }
    };

    public void d() {
        if (com.kwad.sdk.core.response.a.a.I(this.f)) {
            e();
        } else {
            g();
        }
    }

    private void e() {
        this.f1393b.setVisibility(8);
        this.c.a(this.e, new DrawCardApp.a() { // from class: com.kwad.components.ad.draw.a.a.b.2
            {
                b.this = this;
            }

            @Override // com.kwad.components.ad.draw.view.playcard.DrawCardApp.a
            public final void a() {
                b.this.f1393b.setVisibility(0);
            }

            @Override // com.kwad.components.ad.draw.view.playcard.DrawCardApp.a
            public final void b() {
                b.this.h();
            }
        });
        this.c.setVisibility(0);
        this.c.b();
    }

    private void g() {
        this.f1393b.setVisibility(8);
        this.d.a(this.e, new DrawCardH5.a() { // from class: com.kwad.components.ad.draw.a.a.b.3
            {
                b.this = this;
            }

            @Override // com.kwad.components.ad.draw.view.playcard.DrawCardH5.a
            public final void a() {
                b.this.f1393b.setVisibility(0);
            }

            @Override // com.kwad.components.ad.draw.view.playcard.DrawCardH5.a
            public final void b() {
                b.this.h();
            }
        });
        this.d.setVisibility(0);
        this.d.b();
    }

    public void h() {
        com.kwad.sdk.core.report.a.a(this.e, 29, this.f1439a.f1441b.getTouchCoords());
        if (this.f1439a.f1440a != null) {
            this.f1439a.f1440a.onAdClicked();
        }
    }

    @Override // com.kwad.components.ad.draw.kwai.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        AdTemplate adTemplate = this.f1439a.c;
        this.e = adTemplate;
        this.f = d.i(adTemplate);
        this.f1439a.f.a(this.g);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f1393b = (ViewGroup) b(R.id.ksad_ad_normal_container);
        this.c = (DrawCardApp) b(R.id.ksad_card_app_container);
        this.d = (DrawCardH5) b(R.id.ksad_card_h5_container);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.c.a();
        this.d.a();
        this.f1439a.f.a((a.AbstractC0228a) null);
    }
}
