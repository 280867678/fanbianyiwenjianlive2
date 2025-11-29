package com.kwad.components.ad.reward.presenter;

import android.view.View;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.kwad.components.ad.reward.widget.KsToastView;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.sdk.R;
import com.kwad.sdk.utils.az;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class m extends a {

    /* renamed from: b */
    private KsToastView f2194b;
    private float e;
    private Runnable f;
    private n h;
    private boolean c = false;
    private boolean d = false;
    private boolean g = false;
    private boolean i = false;
    private com.kwad.components.ad.reward.c.f j = new com.kwad.components.ad.reward.c.f() { // from class: com.kwad.components.ad.reward.presenter.m.1
        {
            m.this = this;
        }

        @Override // com.kwad.components.ad.reward.c.f
        public final void d_() {
            m.this.f2194b.setVisibility(8);
        }
    };

    public m(n nVar) {
        this.h = nVar;
    }

    private synchronized void g() {
        if (this.i) {
            return;
        }
        com.kwad.sdk.core.report.a.c(this.f2092a.g, (JSONObject) null, new com.kwad.sdk.core.report.f().c(PsExtractor.AUDIO_STREAM).a(this.f2092a.j.i()));
        this.i = true;
    }

    private void h() {
        this.f = new Runnable() { // from class: com.kwad.components.ad.reward.presenter.m.3
            {
                m.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (m.this.g) {
                    return;
                }
                if (m.this.f2194b != null) {
                    m.this.f2194b.setVisibility(8);
                }
                com.kwad.components.ad.reward.b.a().a(PlayableSource.PENDANT_AUTO);
            }
        };
    }

    private void i() {
        az.b(this.f);
        this.f = null;
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.f2092a.a(this.j);
    }

    public final void d() {
        if (this.d) {
            return;
        }
        g();
        this.d = true;
        this.f2194b.setVisibility(0);
        this.f2194b.a(3);
        h();
        az.a(this.f, null, 3000L);
    }

    public final void e() {
        this.d = false;
        this.f2194b.setVisibility(8);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        KsToastView ksToastView = (KsToastView) b(R.id.ksad_toast_view);
        this.f2194b = ksToastView;
        ksToastView.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.presenter.m.2
            {
                m.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m.this.g = true;
                m.this.f2194b.setVisibility(8);
                com.kwad.components.ad.reward.b.a().a(PlayableSource.PENDANT_CLICK_AUTO);
            }
        });
        this.e = com.kwad.components.ad.reward.kwai.b.h();
        this.c = com.kwad.components.ad.reward.kwai.b.i() && com.kwad.components.ad.reward.kwai.b.j();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        i();
        this.f2092a.b(this.j);
    }
}
