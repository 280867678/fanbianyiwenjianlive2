package com.kwad.components.ad.e.a;

import android.view.View;
import com.kwad.sdk.R;

/* loaded from: classes6.dex */
public final class j extends com.kwad.components.ad.e.kwai.a {
    private View c;

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.c.getVisibility() == 0) {
            return;
        }
        this.c.setVisibility(0);
    }

    @Override // com.kwad.components.ad.e.kwai.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.c.setVisibility(8);
        this.f1507b = new com.kwad.components.core.video.h() { // from class: com.kwad.components.ad.e.a.j.1
            @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
            public final void a(int i, int i2) {
                j.this.d();
            }
        };
        this.f1506a.f.a(this.f1507b);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.c = b(R.id.ksad_video_error_container);
    }
}
