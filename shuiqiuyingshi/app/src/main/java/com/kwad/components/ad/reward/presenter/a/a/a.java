package com.kwad.components.ad.reward.presenter.a.a;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.kwad.components.ad.reward.l;
import com.kwad.components.core.c.a.a;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class a extends com.kwad.components.ad.reward.presenter.a implements View.OnClickListener, com.kwad.components.ad.reward.c.d, c {

    /* renamed from: b */
    private TextView f2093b;
    private TextView c;
    private com.kwad.components.ad.reward.c.a d;
    private AdTemplate e;
    private com.kwad.components.core.c.a.b f;

    private void e() {
        this.d = this.f2092a.f2032b;
        this.e = this.f2092a.g;
        this.f = this.f2092a.k;
    }

    private void g() {
        TextView textView;
        String c = com.kwad.sdk.core.response.a.c.c(this.e);
        if (TextUtils.isEmpty(c)) {
            return;
        }
        if (this.f2092a.f == 1) {
            this.c.setVisibility(8);
            this.f2093b.setText(c);
            this.f2093b.setVisibility(0);
            textView = this.f2093b;
        } else {
            this.f2093b.setVisibility(8);
            this.c.setText(c);
            this.c.setVisibility(0);
            textView = this.c;
        }
        textView.setOnClickListener(this);
        h();
    }

    private void h() {
        com.kwad.sdk.core.report.a.c(this.e, 17, this.f2092a.e);
    }

    public void i() {
        com.kwad.sdk.core.report.a.a(this.e, 39, this.f2092a.h.getTouchCoords(), this.f2092a.e);
    }

    public void k() {
        this.d.a();
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if (l.a(this.f2092a)) {
            this.f2092a.a(this);
        } else {
            e();
        }
    }

    @Override // com.kwad.components.ad.reward.c.d
    public final void a(String str) {
        if ("ksad-video-top-bar".equals(str)) {
            e();
        }
    }

    @Override // com.kwad.components.ad.reward.presenter.a.a.c
    public final void d() {
        if (this.f2092a.z) {
            return;
        }
        g();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f2093b = (TextView) b(R.id.ksad_end_left_call_btn);
        this.c = (TextView) b(R.id.ksad_end_right_call_btn);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2092a.b(this);
        this.f2093b.setVisibility(8);
        this.c.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.f2093b || view == this.c) {
            com.kwad.components.core.c.a.a.a(new a.C0278a(view.getContext()).a(this.e).a(this.f).a(false).a(1).a(new a.b() { // from class: com.kwad.components.ad.reward.presenter.a.a.a.1
                {
                    a.this = this;
                }

                @Override // com.kwad.components.core.c.a.a.b
                public final void a() {
                    a.this.i();
                    a.this.k();
                }
            }));
        }
    }
}
