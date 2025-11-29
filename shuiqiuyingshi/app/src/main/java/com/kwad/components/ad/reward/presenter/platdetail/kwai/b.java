package com.kwad.components.ad.reward.presenter.platdetail.kwai;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.kwad.components.ad.reward.l;
import com.kwad.components.core.video.g;
import com.kwad.components.core.video.h;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class b extends com.kwad.components.ad.reward.presenter.a implements View.OnClickListener, com.kwad.components.ad.reward.c.d {

    /* renamed from: b  reason: collision with root package name */
    private TextView f2260b;
    private AdTemplate c;
    private com.kwad.components.core.c.a.b d;
    private long e;
    private g f = new h() { // from class: com.kwad.components.ad.reward.presenter.platdetail.kwai.b.1
        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a(long j, long j2) {
            if (j2 >= b.this.e) {
                b.this.e();
            }
        }
    };

    private void d() {
        this.c = this.f2092a.g;
        this.d = this.f2092a.k;
        this.e = com.kwad.sdk.core.response.a.c.a(this.c);
        this.f2092a.j.a(this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.f2260b.getVisibility() == 0) {
            return;
        }
        String b2 = com.kwad.sdk.core.response.a.c.b(this.c);
        if (TextUtils.isEmpty(b2)) {
            return;
        }
        this.f2260b.setText(b2);
        this.f2260b.setVisibility(0);
        this.f2260b.setOnClickListener(this);
        g();
    }

    private void g() {
        com.kwad.sdk.core.report.a.c(this.c, 18, this.f2092a.e);
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if (l.a(this.f2092a)) {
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
        this.f2260b = (TextView) b(R.id.ksad_detail_call_btn);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2092a.b(this);
        this.f2092a.j.b(this.f);
        this.f2260b.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.f2260b) {
            this.f2092a.a(view.getContext(), 40, 1, this.f2092a.j.i());
        }
    }
}
