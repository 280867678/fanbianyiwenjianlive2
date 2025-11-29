package com.kwad.components.ad.fullscreen.b.kwai;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.kwad.components.ad.reward.l;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.video.g;
import com.kwad.components.core.video.h;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class b extends com.kwad.components.ad.reward.presenter.a implements View.OnClickListener, com.kwad.components.ad.reward.c.d {

    /* renamed from: b  reason: collision with root package name */
    private TextView f1607b;
    private AdTemplate c;
    private com.kwad.components.core.c.a.b d;
    private String e;
    private long f;
    private g g = new h() { // from class: com.kwad.components.ad.fullscreen.b.kwai.b.1
        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a(long j, long j2) {
            if (j2 >= b.this.f) {
                b.this.e();
            }
        }
    };

    private void d() {
        AdTemplate adTemplate = this.f2092a.g;
        this.c = adTemplate;
        this.f = com.kwad.sdk.core.response.a.c.a(adTemplate);
        String b2 = com.kwad.sdk.core.response.a.c.b(this.c);
        this.e = b2;
        if (TextUtils.isEmpty(b2)) {
            return;
        }
        this.d = this.f2092a.k;
        this.f2092a.j.a(this.g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.f1607b.getVisibility() == 0) {
            return;
        }
        String b2 = com.kwad.sdk.core.response.a.c.b(this.c);
        if (TextUtils.isEmpty(b2)) {
            return;
        }
        this.f1607b.setText(b2);
        this.f1607b.setVisibility(0);
        this.f1607b.setOnClickListener(this);
        g();
    }

    private void g() {
        com.kwad.sdk.core.report.a.c(this.c, 18, this.f2092a.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        com.kwad.sdk.core.report.a.a(this.c, 40, this.f2092a.h.getTouchCoords(), this.f2092a.e);
        this.f2092a.f2032b.a();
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
        this.f1607b = (TextView) b(R.id.ksad_detail_call_btn);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        if (TextUtils.isEmpty(this.e)) {
            return;
        }
        this.f2092a.b(this);
        this.f2092a.j.b(this.g);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.f1607b) {
            com.kwad.components.core.c.a.a.a(new a.C0278a(view.getContext()).a(this.c).a(this.d).a(false).a(1).a(new a.b() { // from class: com.kwad.components.ad.fullscreen.b.kwai.b.2
                @Override // com.kwad.components.core.c.a.a.b
                public final void a() {
                    b.this.h();
                }
            }));
        }
    }
}
