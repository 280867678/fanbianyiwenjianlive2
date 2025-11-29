package com.kwad.components.ad.reward.presenter.platdetail.actionbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.animation.DecelerateInterpolator;
import com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.webview.KsAdWebView;
import com.kwad.components.core.webview.b.j;
import com.kwad.components.core.webview.jshandler.h;
import com.kwad.components.core.webview.jshandler.i;
import com.kwad.components.core.webview.jshandler.l;
import com.kwad.components.core.webview.jshandler.n;
import com.kwad.components.core.webview.jshandler.o;
import com.kwad.components.core.webview.jshandler.p;
import com.kwad.components.core.webview.jshandler.u;
import com.kwad.components.core.webview.jshandler.x;
import com.kwad.components.core.webview.jshandler.z;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.ae;

/* loaded from: classes6.dex */
public final class g extends com.kwad.components.ad.reward.presenter.a implements com.kwad.components.ad.reward.c.d {

    /* renamed from: b  reason: collision with root package name */
    private KsAdWebView f2241b;
    private KsLogoView c;
    private o.a d;
    private com.kwad.components.core.c.a.b e;
    private RewardActionBarControl f;
    private com.kwad.components.core.webview.a g;
    private com.kwad.sdk.core.webview.b h;
    private x j;
    private boolean k;
    private long o;
    private ValueAnimator s;
    private ValueAnimator t;
    private int i = -1;
    private RewardActionBarControl.g l = new RewardActionBarControl.g() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.g.1
        @Override // com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl.g
        public final boolean a(a aVar) {
            g gVar = g.this;
            gVar.k = gVar.a(aVar);
            return g.this.k;
        }
    };
    private com.kwad.components.ad.reward.c.f m = new com.kwad.components.ad.reward.c.f() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.g.2
        @Override // com.kwad.components.ad.reward.c.f
        public final void d_() {
            g.this.e();
        }
    };
    private com.kwad.sdk.core.webview.a.kwai.a n = new com.kwad.sdk.core.webview.a.kwai.a() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.g.3
        @Override // com.kwad.sdk.core.webview.a.kwai.a
        public final void a(com.kwad.sdk.core.webview.a.a.a aVar) {
            g.this.f2092a.f2032b.a();
        }
    };
    private o.b p = new o.b() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.g.4
        @Override // com.kwad.components.core.webview.jshandler.o.b
        public final void a(o.a aVar) {
            g.this.d = aVar;
            g.this.f2241b.setTranslationY(aVar.f2919a + aVar.d);
        }
    };
    private n.b q = new n.b() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.g.5
        @Override // com.kwad.components.core.webview.jshandler.n.b
        public final void a(int i) {
            g.this.k = false;
            g.this.m();
        }
    };
    private u.b r = new u.b() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.g.6
        @Override // com.kwad.components.core.webview.jshandler.u.b
        public final void a(u.a aVar) {
            g.this.i = aVar.f2948a;
            long elapsedRealtime = SystemClock.elapsedRealtime() - g.this.o;
            com.kwad.sdk.core.d.b.c("RewardActionBarWeb", "load time:" + elapsedRealtime + ", pageStatus: " + g.this.i);
            if (g.this.i == 1) {
                com.kwad.components.core.i.a.a().b(g.this.f2092a.g, elapsedRealtime);
            }
            if (!g.this.f2092a.f()) {
                g.this.f.a();
            }
        }
    };

    private void a(com.kwad.components.core.webview.a aVar) {
        aVar.a(new com.kwad.components.core.webview.jshandler.f(this.h, this.e, this.n));
        aVar.a(new j());
        aVar.a(new com.kwad.components.core.webview.jshandler.d(this.h, this.e, this.n));
        aVar.a(new i(this.h));
        aVar.a(new l(this.h));
        aVar.a(new h(this.h));
        aVar.a(new o(this.h, this.p));
        aVar.a(new u(this.r, com.kwad.sdk.core.response.a.b.a(this.f2092a.g)));
        x xVar = new x();
        this.j = xVar;
        aVar.a(xVar);
        aVar.a(new z(this.h, this.e));
        aVar.a(new n(this.q));
        aVar.a(new p(this.h));
        aVar.a(new com.kwad.components.ad.reward.d.b(u(), this.f2092a.g, PlayableSource.ACTIONBAR_CLICK));
    }

    private void a(AdTemplate adTemplate) {
        KsLogoView ksLogoView;
        if (com.kwad.sdk.core.response.a.a.aV(com.kwad.sdk.core.response.a.d.i(adTemplate)) && !ae.a() && (ksLogoView = this.c) != null) {
            ksLogoView.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(a aVar) {
        KsAdWebView ksAdWebView = this.f2241b;
        if (ksAdWebView == null) {
            return false;
        }
        if (ksAdWebView.getVisibility() == 0) {
            return true;
        }
        if (this.i == 1) {
            b(aVar);
            return true;
        }
        w();
        return false;
    }

    private void b(final a aVar) {
        if (this.d == null) {
            l();
            return;
        }
        a(this.f2092a.g);
        v();
        this.f2241b.setVisibility(0);
        ValueAnimator b2 = com.kwad.components.core.l.n.b(this.f2241b, this.d.f2919a + this.d.d, 0);
        this.s = b2;
        b2.setInterpolator(new DecelerateInterpolator(2.0f));
        this.s.setDuration(500L);
        this.s.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.g.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (g.this.j != null) {
                    g.this.j.d();
                }
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a(RewardActionBarControl.ShowActionBarResult.SHOW_H5_SUCCESS, g.this.f2241b);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                if (g.this.j != null) {
                    g.this.j.c();
                }
            }
        });
        this.s.start();
    }

    private void d() {
        if (!com.kwad.sdk.core.response.a.b.c(this.f2092a.g)) {
            return;
        }
        this.e = this.f2092a.k;
        RewardActionBarControl rewardActionBarControl = this.f2092a.m;
        this.f = rewardActionBarControl;
        rewardActionBarControl.a(this.l);
        g();
        h();
        this.f2092a.a(this.m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.i = -1;
        this.f2241b.setVisibility(8);
        k();
    }

    private void g() {
        com.kwad.sdk.core.webview.b bVar = new com.kwad.sdk.core.webview.b();
        this.h = bVar;
        bVar.a(this.f2092a.g);
        this.h.f3527a = this.f2092a.f;
        this.h.f3528b = this.f2092a.h;
        this.h.d = this.f2092a.h;
        this.h.e = this.f2241b;
    }

    private void h() {
        this.i = -1;
        i();
        this.f2241b.setBackgroundColor(0);
        this.f2241b.getBackground().setAlpha(0);
        this.f2241b.setVisibility(4);
        this.o = SystemClock.elapsedRealtime();
        String a2 = com.kwad.sdk.core.response.a.b.a(this.f2092a.g);
        com.kwad.sdk.core.d.b.a("RewardActionBarWeb", "startPreloadWebView url: " + a2);
        this.f2241b.loadUrl(a2);
    }

    private void i() {
        k();
        com.kwad.components.core.webview.a aVar = new com.kwad.components.core.webview.a(this.f2241b);
        this.g = aVar;
        a(aVar);
        this.f2241b.addJavascriptInterface(this.g, "KwaiAd");
    }

    private void k() {
        com.kwad.components.core.webview.a aVar = this.g;
        if (aVar != null) {
            aVar.a();
            this.g = null;
        }
    }

    private void l() {
        a(this.f2092a.g);
        x xVar = this.j;
        if (xVar != null) {
            xVar.c();
        }
        this.f2241b.setVisibility(0);
        x xVar2 = this.j;
        if (xVar2 != null) {
            xVar2.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        if (this.f2241b.getVisibility() != 0) {
            return;
        }
        if (this.d == null) {
            n();
            return;
        }
        v();
        ValueAnimator b2 = com.kwad.components.core.l.n.b(this.f2241b, 0, this.d.f2919a + this.d.d);
        this.t = b2;
        b2.setInterpolator(new DecelerateInterpolator(2.0f));
        this.t.setDuration(300L);
        this.t.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.g.8
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                g.this.f2241b.setVisibility(4);
                if (g.this.j != null) {
                    g.this.j.f();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                if (g.this.j != null) {
                    g.this.j.e();
                }
            }
        });
        this.t.start();
    }

    private void n() {
        if (this.f2241b.getVisibility() != 0) {
            return;
        }
        x xVar = this.j;
        if (xVar != null) {
            xVar.e();
        }
        this.f2241b.setVisibility(4);
        x xVar2 = this.j;
        if (xVar2 == null) {
            return;
        }
        xVar2.f();
    }

    private void v() {
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.s.cancel();
        }
        ValueAnimator valueAnimator2 = this.t;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
            this.t.cancel();
        }
    }

    private void w() {
        int i = this.i;
        String str = i == -1 ? "timeout" : i != 1 ? "h5error" : "others";
        com.kwad.sdk.core.d.b.d("RewardActionBarWeb", "show webCard fail, reason: " + str);
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if (com.kwad.components.ad.reward.l.c(this.f2092a)) {
            this.f2092a.a(this);
        } else {
            d();
        }
    }

    @Override // com.kwad.components.ad.reward.c.d
    public final void a(String str) {
        if ("ksad-video-bottom-card-v2".equals(str)) {
            d();
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f2241b = (KsAdWebView) b(R.id.ksad_play_web_card_webView);
        this.c = (KsLogoView) b(R.id.ksad_ad_label_play_bar);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        RewardActionBarControl rewardActionBarControl = this.f;
        if (rewardActionBarControl != null) {
            rewardActionBarControl.a((RewardActionBarControl.g) null);
        }
        this.f2092a.b(this);
        this.f2092a.b(this.m);
        v();
        e();
    }
}
