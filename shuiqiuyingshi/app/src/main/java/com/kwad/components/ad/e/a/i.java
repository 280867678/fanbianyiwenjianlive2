package com.kwad.components.ad.e.a;

import android.view.View;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.sdk.R;

/* loaded from: classes6.dex */
public final class i extends com.kwad.components.ad.e.kwai.a implements View.OnClickListener {
    private DetailVideoView c;

    private void d() {
        com.kwad.components.core.c.a.a.a(new a.C0278a(this.c.getContext()).a(this.f1506a.d).a(this.f1506a.e).a(new a.b() { // from class: com.kwad.components.ad.e.a.i.2
            @Override // com.kwad.components.core.c.a.a.b
            public final void a() {
                com.kwad.sdk.core.report.a.a(i.this.f1506a.d, 2, i.this.f1506a.c.getTouchCoords());
            }
        }));
    }

    private void e() {
        this.f1506a.f1508a.a(this.c);
    }

    @Override // com.kwad.components.ad.e.kwai.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.f1507b = new com.kwad.components.core.video.h() { // from class: com.kwad.components.ad.e.a.i.1
            @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
            public final void c() {
                super.c();
                i.this.c.setOnClickListener(i.this);
            }
        };
        this.f1506a.f.a(this.f1507b);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.c = (DetailVideoView) b(R.id.ksad_video_player);
    }

    @Override // com.kwad.components.ad.e.kwai.a, com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.c.setOnClickListener(null);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.c) {
            d();
            e();
        }
    }
}
