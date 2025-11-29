package com.kwad.components.ad.interstitial.b;

import android.text.TextUtils;
import android.view.ViewGroup;
import com.kwad.components.ad.interstitial.b.c;
import com.kwad.components.core.video.a;
import com.kwad.components.core.widget.KsAutoCloseView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.ImageLoaderProxy;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.KSFrameLayout;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class f extends b {

    /* renamed from: a */
    private c f1730a;

    /* renamed from: b */
    private AdInfo f1731b;
    private AdTemplate c;
    private com.kwad.sdk.core.video.videoview.a d;
    private KsAutoCloseView e;
    private boolean f;
    private KSFrameLayout g;
    private com.kwad.components.core.widget.kwai.b h;
    private com.kwad.sdk.core.g.c i = new com.kwad.sdk.core.g.c() { // from class: com.kwad.components.ad.interstitial.b.f.4
        {
            f.this = this;
        }

        @Override // com.kwad.sdk.core.g.c, com.kwad.sdk.core.g.b
        public final void m_() {
            if (!f.this.c.mPvReported && !f.this.f1730a.h && f.this.f1730a.f1683b != null) {
                f.this.f1730a.f1683b.onAdShow();
            }
            com.kwad.components.core.l.c.a().a(f.this.c, null, new com.kwad.sdk.core.report.f().k(f.this.f1730a.n));
        }
    };

    public void a(int i, int i2) {
        this.f1730a.a(new c.b(u()).a(this.f).a(this.g.getTouchCoords()).a(i).b(i2));
        if (!com.kwad.components.ad.interstitial.kwai.b.g() || this.f1730a.c == null) {
            return;
        }
        this.f1730a.c.dismiss();
    }

    public void a(boolean z) {
        if (!this.f1730a.h && !z && !this.f1730a.f && !this.f1730a.g && com.kwad.components.ad.interstitial.c.a.a(this.f1730a)) {
            this.f1730a.g = true;
            com.kwad.components.ad.interstitial.a.b.b(u());
            return;
        }
        this.f1730a.a(z, this.d);
        this.f1730a.c.dismiss();
        com.kwad.sdk.core.video.videoview.a aVar = this.d;
        if (aVar != null) {
            aVar.i();
        }
        if (this.f1730a.h || this.f1730a.f1683b == null) {
            return;
        }
        this.f1730a.f1683b.onAdClosed();
    }

    private static boolean a(AdInfo adInfo) {
        return adInfo.adInsertScreenInfo.autoCloseTime > 0 && !com.kwad.sdk.core.response.a.a.ar(adInfo);
    }

    public void g() {
        final com.kwad.components.ad.interstitial.widget.f fVar = this.f1730a.e;
        fVar.setAdTemplate(this.c);
        if (com.kwad.sdk.core.response.a.a.X(this.f1731b)) {
            fVar.a(com.kwad.sdk.core.response.a.a.P(this.f1731b).materialUrl, this.c);
            fVar.a(true, true);
            fVar.a(false);
        } else {
            fVar.a(true);
            String a2 = com.kwad.sdk.core.response.a.a.ae(this.f1731b).a();
            if (!TextUtils.isEmpty(a2)) {
                fVar.a(a2, this.c);
                fVar.a(true, false);
            } else {
                fVar.a(false, false);
            }
            com.kwad.sdk.core.video.videoview.a aVar = this.f1730a.l;
            this.d = aVar;
            if (aVar.getParent() != null) {
                ((ViewGroup) this.d.getParent()).removeView(this.d);
            }
            if (com.kwad.sdk.core.response.a.a.W(this.f1731b)) {
                fVar.a(com.kwad.sdk.core.response.a.a.Q(this.f1731b).height / com.kwad.sdk.core.response.a.a.Q(this.f1731b).width, this.d);
            }
            fVar.b(this.f1730a.j.isVideoSoundEnable());
            final int c = com.kwad.sdk.core.response.a.a.c(this.f1731b);
            this.f1730a.a(new a.b() { // from class: com.kwad.components.ad.interstitial.b.f.5
                {
                    f.this = this;
                }

                @Override // com.kwad.components.core.video.a.b
                public final void a(long j) {
                    int i = c - ((int) (j / 1000));
                    com.kwad.components.ad.interstitial.widget.f fVar2 = fVar;
                    if (i >= 0) {
                        fVar2.a(String.valueOf(i));
                    } else {
                        fVar2.c();
                    }
                }

                @Override // com.kwad.components.core.video.a.b
                public final void f_() {
                    fVar.a(true);
                }

                @Override // com.kwad.components.core.video.a.b
                public final void g_() {
                    fVar.a(false, false);
                }

                @Override // com.kwad.components.core.video.a.b
                public final void h_() {
                    f.this.d.setVisibility(8);
                    if (!f.this.f1730a.a(f.this.u())) {
                        fVar.e();
                    }
                }
            });
            fVar.a(this.c, this.f1731b);
            fVar.a(true);
        }
        this.f1730a.a(u(), this.f1731b, this.c, fVar.getBlurBgView());
        String e = com.kwad.sdk.core.response.a.a.e(this.f1731b);
        if (TextUtils.isEmpty(e)) {
            e = com.kwad.sdk.core.response.a.a.k(this.f1731b);
        }
        ImageLoaderProxy.INSTANCE.load(fVar.getTailFrameView(), e);
        if (!a(this.f1731b)) {
            this.e.a(false);
            return;
        }
        this.e.a(true);
        h();
    }

    private void h() {
        int i = this.f1731b.adInsertScreenInfo.autoCloseTime;
        if (com.kwad.sdk.core.response.a.a.W(this.f1731b)) {
            i = Math.min(i, com.kwad.sdk.core.response.a.a.c(this.f1731b));
            this.f1730a.e.c();
            this.f1730a.e.d();
        }
        this.e.a(i);
        com.kwad.sdk.core.report.a.c(this.c, 165, (JSONObject) null);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        c cVar = (c) t();
        this.f1730a = cVar;
        this.c = cVar.f1682a;
        this.f1731b = com.kwad.sdk.core.response.a.d.i(this.f1730a.f1682a);
        this.f1730a.e.a(this.c);
        this.f1730a.a(new c.AbstractC0240c() { // from class: com.kwad.components.ad.interstitial.b.f.2
            {
                f.this = this;
            }

            @Override // com.kwad.components.ad.interstitial.b.c.AbstractC0240c
            public final void a() {
                f.this.g();
            }
        });
        this.f1730a.e.setViewListener(new com.kwad.components.ad.interstitial.widget.h() { // from class: com.kwad.components.ad.interstitial.b.f.3
            {
                f.this = this;
            }

            @Override // com.kwad.components.ad.interstitial.widget.h
            public final void a() {
                f.this.a(3, f.this.f1730a.e.f() ? 53 : 85);
            }

            @Override // com.kwad.components.ad.interstitial.widget.h
            public final void a(KSFrameLayout kSFrameLayout) {
                f.this.g = kSFrameLayout;
            }

            @Override // com.kwad.components.ad.interstitial.widget.h
            public final void a(boolean z) {
                if (f.this.d != null) {
                    f.this.d.setVideoSoundEnable(z);
                }
            }

            @Override // com.kwad.components.ad.interstitial.widget.h
            public final void b() {
                f.this.a(false);
            }

            @Override // com.kwad.components.ad.interstitial.widget.h
            public final void b(boolean z) {
                f.this.f = z;
            }

            @Override // com.kwad.components.ad.interstitial.widget.h
            public final void c() {
                f.this.a(1, 39);
            }

            @Override // com.kwad.components.ad.interstitial.widget.h
            public final void d() {
                f.this.a(1, 29);
            }

            @Override // com.kwad.components.ad.interstitial.widget.h
            public final void e() {
                f.this.a(3, 85);
            }

            @Override // com.kwad.components.ad.interstitial.widget.h
            public final void f() {
                f.this.a(3, 85);
            }

            @Override // com.kwad.components.ad.interstitial.widget.h
            public final void g() {
                f.this.a(2, 53);
            }

            @Override // com.kwad.components.ad.interstitial.widget.h
            public final void h() {
                f.this.a(2, 30);
            }

            @Override // com.kwad.components.ad.interstitial.widget.h
            public final void i() {
                f.this.a(2, 31);
            }

            @Override // com.kwad.components.ad.interstitial.widget.h
            public final void j() {
                f.this.a(2, 32);
            }

            @Override // com.kwad.components.ad.interstitial.widget.h
            public final void k() {
                f.this.a(2, 15);
            }

            @Override // com.kwad.components.ad.interstitial.widget.h
            public final void l() {
                f.this.a(2, 16);
            }

            @Override // com.kwad.components.ad.interstitial.widget.h
            public final void m() {
                f.this.a(2, 17);
            }

            @Override // com.kwad.components.ad.interstitial.widget.h
            public final void n() {
                f.this.a(2, 35);
            }
        });
        com.kwad.components.core.widget.kwai.b bVar = new com.kwad.components.core.widget.kwai.b(this.f1730a.e, 100);
        this.h = bVar;
        bVar.a(this.i);
        this.h.b();
    }

    @Override // com.kwad.components.ad.interstitial.b.b
    public final void d() {
        super.d();
        this.e.setCountDownPaused(false);
    }

    @Override // com.kwad.components.ad.interstitial.b.b
    public final void e() {
        super.e();
        this.e.setCountDownPaused(true);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        KsAutoCloseView ksAutoCloseView = (KsAutoCloseView) b(R.id.ksad_interstitial_auto_close);
        this.e = ksAutoCloseView;
        ksAutoCloseView.setViewListener(new KsAutoCloseView.a() { // from class: com.kwad.components.ad.interstitial.b.f.1
            {
                f.this = this;
            }

            @Override // com.kwad.components.core.widget.KsAutoCloseView.a
            public final void a() {
                f.this.a(true);
            }

            @Override // com.kwad.components.core.widget.KsAutoCloseView.a
            public final void b() {
                f.this.a(false);
            }
        });
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.h.b(this.i);
        this.h.c();
    }
}
