package com.kwad.components.ad.reward.presenter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.ae;
import com.kwad.sdk.utils.y;

/* loaded from: classes6.dex */
public final class r extends a {

    /* renamed from: b  reason: collision with root package name */
    private DetailVideoView f2272b;
    private ViewGroup c;
    private FrameLayout d;
    private ImageView e;
    private View f;
    private View g;
    private View h;
    private ViewGroup.LayoutParams i = null;

    private void a(int i) {
        this.d.addView(LayoutInflater.from(u()).inflate(i, (ViewGroup) this.d, false), -1, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view, final boolean z) {
        com.kwad.components.core.c.a.a.a(new a.C0278a(view.getContext()).a(this.f2092a.g).a(this.f2092a.k).a(2).a(this.f2092a.j.i()).a(true).a(new a.b() { // from class: com.kwad.components.ad.reward.presenter.r.3
            @Override // com.kwad.components.core.c.a.a.b
            public final void a() {
                AdTemplate adTemplate;
                int i;
                if (z) {
                    adTemplate = r.this.f2092a.g;
                    i = 115;
                } else {
                    adTemplate = r.this.f2092a.g;
                    i = 117;
                }
                com.kwad.sdk.core.report.a.a(adTemplate, i, (y.a) null);
            }
        }));
    }

    private void d() {
        int i;
        AdInfo i2 = com.kwad.sdk.core.response.a.d.i(this.f2092a.g);
        boolean z = !ae.e(u());
        boolean ar = com.kwad.sdk.core.response.a.a.ar(i2);
        boolean z2 = com.kwad.components.ad.reward.l.a(this.f2092a.g) || com.kwad.components.ad.reward.l.b(this.f2092a.g) || ar;
        if (!z || !z2) {
            if (!z && com.kwad.sdk.core.response.a.a.bb(i2)) {
                this.g.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.presenter.r.1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        r.this.a(view, false);
                    }
                });
                this.h.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.presenter.r.2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        r.this.a(view, true);
                    }
                });
                this.f.setVisibility(0);
            }
            this.c.setVisibility(8);
            return;
        }
        this.c.setVisibility(0);
        if (ar) {
            this.e.setVisibility(8);
            i = R.layout.ksad_playable_end_info;
        } else {
            i = R.layout.ksad_activity_apk_info_landscape;
        }
        a(i);
        if (!com.kwad.sdk.core.response.a.a.T(i2)) {
            this.f2272b.a(17);
        } else {
            this.f2272b.a(21);
        }
    }

    private void e() {
        this.f.post(new Runnable() { // from class: com.kwad.components.ad.reward.presenter.r.4
            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup.LayoutParams layoutParams = r.this.f.getLayoutParams();
                layoutParams.height = (com.kwad.sdk.b.kwai.a.b(r.this.s()) * 550) / 1080;
                r.this.f.setLayoutParams(layoutParams);
                ViewGroup.LayoutParams layoutParams2 = r.this.g.getLayoutParams();
                layoutParams2.width = ((com.kwad.sdk.b.kwai.a.b(r.this.s()) - com.kwad.sdk.b.kwai.a.a(r.this.u(), 24.0f)) * 550) / 684;
                r.this.g.setLayoutParams(layoutParams2);
                ViewGroup.LayoutParams layoutParams3 = r.this.h.getLayoutParams();
                layoutParams3.width = ((com.kwad.sdk.b.kwai.a.b(r.this.s()) - com.kwad.sdk.b.kwai.a.a(r.this.u(), 24.0f)) * 550) / 324;
                r.this.h.setLayoutParams(layoutParams3);
            }
        });
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        ViewGroup.LayoutParams layoutParams = this.f2272b.getLayoutParams();
        if (layoutParams != null) {
            this.i = new ViewGroup.LayoutParams(layoutParams);
        }
        e();
        d();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f2272b = (DetailVideoView) b(R.id.ksad_video_player);
        this.c = (ViewGroup) b(R.id.ksad_play_right_area);
        this.e = (ImageView) b(R.id.ksad_play_right_area_bg_img);
        this.d = (FrameLayout) b(R.id.ksad_play_right_area_container);
        this.f = b(R.id.ksad_simulated_click_view);
        this.g = b(R.id.ksad_simulated_click_view_for_desc);
        this.h = b(R.id.ksad_simulated_click_view_for_product);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        DetailVideoView detailVideoView;
        super.k_();
        if (this.i == null || (detailVideoView = this.f2272b) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = detailVideoView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = this.i.width;
            layoutParams.height = this.i.height;
            this.f2272b.setLayoutParams(layoutParams);
        }
        this.i = null;
    }
}
