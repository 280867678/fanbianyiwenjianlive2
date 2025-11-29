package com.kwad.components.ad.reward.presenter.platdetail;

import android.graphics.Color;
import android.view.View;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.report.f;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.c;

/* loaded from: classes6.dex */
public final class b extends com.kwad.components.ad.reward.presenter.a implements c {

    /* renamed from: b  reason: collision with root package name */
    private DetailVideoView f2251b;
    private AdTemplate c;
    private com.kwad.components.core.c.a.b d;

    private void a(View view, final boolean z) {
        com.kwad.components.core.c.a.a.a(new a.C0278a(view.getContext()).a(this.c).a(new a.b() { // from class: com.kwad.components.ad.reward.presenter.platdetail.b.1
            @Override // com.kwad.components.core.c.a.a.b
            public final void a() {
                b.this.b(z);
            }
        }).a(this.d).a(false).a(3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        com.kwad.sdk.core.report.a.a(this.c, new f().a(z ? 1 : 153).a(this.f2092a.h.getTouchCoords()), this.f2092a.e);
        this.f2092a.f2032b.a();
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.c = this.f2092a.g;
        this.d = this.f2092a.k;
        new com.kwad.sdk.widget.f(this.f2251b, this);
        this.f2251b.setBackgroundColor(Color.parseColor(com.kwad.sdk.core.response.a.a.T(d.i(this.c)) ? "#B3000000" : "#4D000000"));
    }

    @Override // com.kwad.sdk.widget.c
    public final void a_(View view) {
        a(view, true);
    }

    @Override // com.kwad.sdk.widget.c
    public final void b(View view) {
        if (com.kwad.sdk.core.response.a.c.d(this.c)) {
            a(view, false);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f2251b = (DetailVideoView) b(R.id.ksad_video_player);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2251b.setClickListener(null);
    }
}
