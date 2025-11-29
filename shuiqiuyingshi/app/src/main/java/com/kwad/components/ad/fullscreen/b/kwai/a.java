package com.kwad.components.ad.fullscreen.b.kwai;

import android.widget.TextView;
import com.kwad.components.ad.reward.l;
import com.kwad.components.core.video.g;
import com.kwad.components.core.video.h;
import com.kwad.sdk.R;

/* loaded from: classes6.dex */
public final class a extends com.kwad.components.ad.reward.presenter.a implements com.kwad.components.ad.reward.c.d {

    /* renamed from: b  reason: collision with root package name */
    private TextView f1605b;
    private g c = new h() { // from class: com.kwad.components.ad.fullscreen.b.kwai.a.1
        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a(long j, long j2) {
            a.this.a((int) ((((float) (j - j2)) / 1000.0f) + 0.5f));
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        this.f1605b.setText(String.valueOf(i));
    }

    private void d() {
        this.f1605b.setText(String.valueOf(com.kwad.sdk.core.response.a.a.c(com.kwad.sdk.core.response.a.d.i(this.f2092a.g))));
        this.f1605b.setVisibility(0);
        this.f2092a.j.a(this.c);
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if (l.b(this.f2092a)) {
            this.f2092a.a(this);
        } else {
            d();
        }
    }

    @Override // com.kwad.components.ad.reward.c.d
    public final void a(String str) {
        if ("ksad-video-top-bar".equals(str)) {
            d();
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f1605b = (TextView) b(R.id.ksad_video_count_down);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2092a.b(this);
        this.f2092a.j.b(this.c);
    }
}
