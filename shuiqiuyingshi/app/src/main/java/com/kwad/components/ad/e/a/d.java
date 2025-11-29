package com.kwad.components.ad.e.a;

import android.view.View;
import com.kwad.sdk.R;
import com.kwad.sdk.utils.ac;

/* loaded from: classes6.dex */
public final class d extends com.kwad.components.ad.e.kwai.a {
    private View c;

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.c.getVisibility() != 0) {
            return;
        }
        this.c.setVisibility(8);
    }

    @Override // com.kwad.components.ad.e.kwai.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if (ac.b(this.c.getContext())) {
            this.c.setVisibility(8);
            return;
        }
        this.c.setVisibility(0);
        this.f1507b = new com.kwad.components.core.video.h() { // from class: com.kwad.components.ad.e.a.d.1
            @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
            public final void b() {
                super.b();
                d.this.d();
            }

            @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
            public final void c() {
                super.c();
                d.this.d();
            }
        };
        this.f1506a.f.a(this.f1507b);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.c = b(R.id.ksad_video_network_unavailable);
    }
}
