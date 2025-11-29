package com.kwad.components.ad.e.a;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.kwad.components.core.c.a.a;
import com.kwad.sdk.R;

/* loaded from: classes6.dex */
public final class h extends com.kwad.components.ad.e.kwai.a implements View.OnClickListener {
    private ViewGroup c;
    private TextView d;

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.d.setText(com.kwad.sdk.core.response.a.a.H(com.kwad.sdk.core.response.a.d.i(this.f1506a.d)));
        this.c.setOnClickListener(this);
        this.c.setVisibility(0);
    }

    private void e() {
        com.kwad.components.core.c.a.a.a(new a.C0278a(this.c.getContext()).a(this.f1506a.d).a(2).a(new a.b() { // from class: com.kwad.components.ad.e.a.h.2
            @Override // com.kwad.components.core.c.a.a.b
            public final void a() {
                com.kwad.sdk.core.report.a.a(h.this.f1506a.d, 2, h.this.f1506a.c.getTouchCoords());
            }
        }));
    }

    private void g() {
        this.f1506a.f1508a.a(this.c);
    }

    @Override // com.kwad.components.ad.e.kwai.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.f1507b = new com.kwad.components.core.video.h() { // from class: com.kwad.components.ad.e.a.h.1
            @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
            public final void d() {
                h.this.d();
            }
        };
        this.f1506a.f.a(this.f1507b);
        this.c.setVisibility(8);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.c = (ViewGroup) b(R.id.ksad_video_complete_h5_container);
        this.d = (TextView) b(R.id.ksad_h5_open);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e();
        g();
    }
}
