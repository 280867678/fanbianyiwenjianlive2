package com.kwad.components.ad.draw.a.b;

import com.kwad.components.ad.draw.view.playend.DrawVideoTailFrame;
import com.kwad.components.core.video.g;
import com.kwad.components.core.video.h;
import com.kwad.sdk.R;

/* loaded from: classes6.dex */
public final class a extends com.kwad.components.ad.draw.kwai.a {

    /* renamed from: b */
    private DrawVideoTailFrame f1409b;
    private com.kwad.components.ad.h.b c;
    private g d = new h() { // from class: com.kwad.components.ad.draw.a.b.a.1
        {
            a.this = this;
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void d() {
            super.d();
            if (a.this.c == null || !a.this.c.e()) {
                a.this.d();
            } else {
                a.this.f1409b.setVisibility(8);
            }
        }
    };

    public void d() {
        this.f1409b.a();
        this.f1409b.setVisibility(0);
    }

    @Override // com.kwad.components.ad.draw.kwai.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.c = this.f1439a.g;
        this.f1409b.a(this.f1439a.c);
        this.f1409b.setAdBaseFrameLayout(this.f1439a.f1441b);
        this.f1409b.setApkDownloadHelper(this.f1439a.d);
        this.f1409b.setVisibility(8);
        this.f1409b.setAdInteractionListener(this.f1439a.f1440a);
        this.f1439a.e.a(this.d);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f1409b = (DrawVideoTailFrame) b(R.id.ksad_video_tail_frame);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f1439a.e.b(this.d);
        this.f1409b.b();
    }
}
