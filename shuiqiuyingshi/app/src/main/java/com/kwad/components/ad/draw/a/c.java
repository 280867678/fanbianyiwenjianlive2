package com.kwad.components.ad.draw.a;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import com.kwad.components.ad.draw.view.DrawDownloadProgressBar;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.l.n;
import com.kwad.components.core.video.g;
import com.kwad.components.core.video.h;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class c extends com.kwad.components.ad.draw.kwai.a implements View.OnClickListener {

    /* renamed from: b */
    private ViewGroup f1413b;
    private TextView c;
    private TextView d;
    private TextView e;
    private DrawDownloadProgressBar f;
    private AdTemplate g;
    private AdInfo h;
    private com.kwad.components.core.c.a.b i;
    private ValueAnimator j;
    private int k;
    private int l;
    private int m;
    private KsLogoView n;
    private g o = new h() { // from class: com.kwad.components.ad.draw.a.c.1
        {
            c.this = this;
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a(long j, long j2) {
            int i = (j2 > (c.this.m * 1000) ? 1 : (j2 == (c.this.m * 1000) ? 0 : -1));
            c cVar = c.this;
            if (i >= 0) {
                cVar.f1439a.f.a();
                return;
            }
            int i2 = (j2 > (cVar.l * 1000) ? 1 : (j2 == (cVar.l * 1000) ? 0 : -1));
            c cVar2 = c.this;
            if (i2 >= 0) {
                cVar2.h();
            } else if (j2 < cVar2.k * 1000) {
            } else {
                c.this.e();
            }
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void c() {
        }
    };
    private KsAppDownloadListener p = new com.kwad.sdk.core.download.kwai.a() { // from class: com.kwad.components.ad.draw.a.c.2
        {
            c.this = this;
        }

        @Override // com.kwad.sdk.core.download.kwai.a
        public final void a(int i) {
            super.a(i);
            c.this.e.setText(com.kwad.sdk.core.response.a.a.a());
            c.this.f.a(com.kwad.sdk.core.response.a.a.a(), i);
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onDownloadFailed() {
            c.this.e.setText(com.kwad.sdk.core.response.a.a.H(c.this.h));
            c.this.f.a(com.kwad.sdk.core.response.a.a.H(c.this.h), c.this.f.getMax());
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onDownloadFinished() {
            c.this.e.setText(com.kwad.sdk.core.response.a.a.a(c.this.g));
            c.this.f.a(com.kwad.sdk.core.response.a.a.a(c.this.g), c.this.f.getMax());
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onIdle() {
            c.this.e.setText(com.kwad.sdk.core.response.a.a.H(c.this.h));
            c.this.f.a(com.kwad.sdk.core.response.a.a.H(c.this.h), c.this.f.getMax());
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onInstalled() {
            c.this.e.setText(com.kwad.sdk.core.response.a.a.n(c.this.h));
            c.this.f.a(com.kwad.sdk.core.response.a.a.n(c.this.h), c.this.f.getMax());
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onProgressUpdate(int i) {
            TextView textView = c.this.e;
            textView.setText(i + "%");
            DrawDownloadProgressBar drawDownloadProgressBar = c.this.f;
            drawDownloadProgressBar.a(i + "%", i);
        }
    };

    private void a(boolean z, int i) {
        com.kwad.components.core.c.a.a.a(new a.C0278a(this.f1413b.getContext()).a(this.g).a(this.i).a(i).a(z).a(new a.b() { // from class: com.kwad.components.ad.draw.a.c.3
            {
                c.this = this;
            }

            @Override // com.kwad.components.core.c.a.a.b
            public final void a() {
                com.kwad.sdk.core.report.a.a(c.this.g, 1, c.this.f1439a.f1441b.getTouchCoords());
                if (c.this.f1439a.f1440a != null) {
                    c.this.f1439a.f1440a.onAdClicked();
                }
            }
        }));
    }

    private void d() {
        this.k = com.kwad.sdk.core.response.a.a.ab(this.h);
        this.l = com.kwad.sdk.core.response.a.a.ac(this.h);
        this.m = com.kwad.sdk.core.response.a.a.ad(this.h);
    }

    public void e() {
        if (this.e.getVisibility() == 0 || this.f.getVisibility() == 0) {
            return;
        }
        this.e.setOnClickListener(this);
        this.e.setVisibility(0);
        TextView textView = this.e;
        ValueAnimator a2 = n.a(textView, 0, com.kwad.sdk.b.kwai.a.a(textView.getContext(), 44.0f));
        this.j = a2;
        a2.setInterpolator(new DecelerateInterpolator(2.0f));
        this.j.setDuration(300L);
        this.j.start();
    }

    private void g() {
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.j.cancel();
        }
    }

    public void h() {
        if (this.f.getVisibility() == 0) {
            return;
        }
        this.f.setOnClickListener(this);
        this.f.setVisibility(0);
        this.e.setVisibility(8);
    }

    @Override // com.kwad.components.ad.draw.kwai.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        AdTemplate adTemplate = this.f1439a.c;
        this.g = adTemplate;
        this.h = com.kwad.sdk.core.response.a.d.i(adTemplate);
        this.i = this.f1439a.d;
        d();
        this.n.a(this.g);
        this.e.setText(com.kwad.sdk.core.response.a.a.H(this.h));
        this.e.setVisibility(8);
        this.f.a(com.kwad.sdk.core.response.a.a.H(this.h), this.f.getMax());
        this.f.setVisibility(8);
        this.f1413b.setVisibility(0);
        this.f1413b.setOnClickListener(this);
        if (com.kwad.sdk.core.response.a.a.I(this.h)) {
            this.c.setText(com.kwad.sdk.core.response.a.a.A(this.h));
            this.c.setVisibility(0);
            com.kwad.components.core.c.a.b bVar = this.i;
            if (bVar != null) {
                bVar.a(this.p);
            }
        } else {
            this.c.setVisibility(8);
        }
        this.d.setText(com.kwad.sdk.core.response.a.a.z(this.h));
        this.f1439a.e.a(this.o);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f1413b = (ViewGroup) b(R.id.ksad_ad_normal_container);
        this.c = (TextView) b(R.id.ksad_ad_normal_title);
        this.d = (TextView) b(R.id.ksad_ad_normal_des);
        this.n = (KsLogoView) b(R.id.ksad_ad_normal_logo);
        this.e = (TextView) b(R.id.ksad_ad_normal_convert_btn);
        DrawDownloadProgressBar drawDownloadProgressBar = (DrawDownloadProgressBar) b(R.id.ksad_ad_light_convert_btn);
        this.f = drawDownloadProgressBar;
        drawDownloadProgressBar.setTextSize(16);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        KsAppDownloadListener ksAppDownloadListener;
        super.k_();
        g();
        com.kwad.components.core.c.a.b bVar = this.i;
        if (bVar != null && (ksAppDownloadListener = this.p) != null) {
            bVar.b(ksAppDownloadListener);
        }
        this.f1439a.e.b(this.o);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.f1413b) {
            h();
            a(false, 2);
        } else if (view == this.e) {
            h();
            a(true, 1);
        } else if (view != this.f) {
        } else {
            a(true, 1);
        }
    }
}
