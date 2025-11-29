package com.kwad.components.ad.draw.a;

import android.widget.TextView;
import com.kwad.components.core.video.g;
import com.kwad.components.core.video.h;
import com.kwad.sdk.R;
import com.kwad.sdk.utils.ac;

/* loaded from: classes6.dex */
public final class d extends com.kwad.components.ad.draw.kwai.a {

    /* renamed from: b  reason: collision with root package name */
    private TextView f1417b;
    private g c = new h() { // from class: com.kwad.components.ad.draw.a.d.1
        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a(int i, int i2) {
            d.this.f1417b.setVisibility(0);
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void b() {
            d.this.f1417b.setVisibility(8);
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void c() {
            d.this.f1417b.setVisibility(8);
        }
    };

    @Override // com.kwad.components.ad.draw.kwai.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        TextView textView;
        int i;
        super.a();
        if (!ac.b(u())) {
            textView = this.f1417b;
            i = 0;
        } else {
            textView = this.f1417b;
            i = 8;
        }
        textView.setVisibility(i);
        this.f1439a.e.a(this.c);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f1417b = (TextView) b(R.id.ksad_video_fail_tip);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f1439a.e.b(this.c);
    }
}
