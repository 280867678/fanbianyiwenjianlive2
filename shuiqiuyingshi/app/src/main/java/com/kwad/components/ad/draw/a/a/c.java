package com.kwad.components.ad.draw.a.a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import com.kwad.components.ad.draw.a.a.a;
import com.kwad.components.core.video.g;
import com.kwad.components.core.video.h;
import com.kwad.components.core.webview.KsAdWebView;
import com.kwad.components.core.webview.jshandler.d;
import com.kwad.components.core.webview.jshandler.f;
import com.kwad.components.core.webview.jshandler.i;
import com.kwad.components.core.webview.jshandler.l;
import com.kwad.components.core.webview.jshandler.n;
import com.kwad.components.core.webview.jshandler.o;
import com.kwad.components.core.webview.jshandler.p;
import com.kwad.components.core.webview.jshandler.u;
import com.kwad.components.core.webview.jshandler.x;
import com.kwad.components.core.webview.jshandler.z;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class c extends com.kwad.components.ad.draw.kwai.a {

    /* renamed from: b */
    private ViewGroup f1397b;
    private KsAdWebView c;
    private o.a d;
    private com.kwad.components.core.c.a.b e;
    private com.kwad.components.core.webview.a f;
    private com.kwad.sdk.core.webview.b g;
    private x i;
    private AdTemplate j;
    private ValueAnimator q;
    private ValueAnimator r;
    private int h = -1;
    private g k = new h() { // from class: com.kwad.components.ad.draw.a.a.c.1
        {
            c.this = this;
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void d() {
            super.d();
            c.this.d();
        }
    };
    private a.b l = new a.b() { // from class: com.kwad.components.ad.draw.a.a.c.2
        {
            c.this = this;
        }

        @Override // com.kwad.components.ad.draw.a.a.a.b
        public final boolean a() {
            return c.this.j();
        }
    };
    private com.kwad.sdk.core.webview.a.kwai.a m = new com.kwad.sdk.core.webview.a.kwai.a() { // from class: com.kwad.components.ad.draw.a.a.c.3
        {
            c.this = this;
        }

        @Override // com.kwad.sdk.core.webview.a.kwai.a
        public final void a(com.kwad.sdk.core.webview.a.a.a aVar) {
            if (c.this.f1439a.f1440a != null) {
                c.this.f1439a.f1440a.onAdClicked();
            }
        }
    };
    private o.b n = new o.b() { // from class: com.kwad.components.ad.draw.a.a.c.4
        {
            c.this = this;
        }

        @Override // com.kwad.components.core.webview.jshandler.o.b
        public final void a(o.a aVar) {
            c.this.d = aVar;
            c.this.c.setTranslationY(aVar.f2919a + aVar.d);
        }
    };
    private n.b o = new n.b() { // from class: com.kwad.components.ad.draw.a.a.c.5
        {
            c.this = this;
        }

        @Override // com.kwad.components.core.webview.jshandler.n.b
        public final void a(int i) {
            c.this.m();
        }
    };
    private u.b p = new u.b() { // from class: com.kwad.components.ad.draw.a.a.c.6
        {
            c.this = this;
        }

        @Override // com.kwad.components.core.webview.jshandler.u.b
        public final void a(u.a aVar) {
            c.this.h = aVar.f2948a;
            com.kwad.sdk.core.d.b.c("DrawPlayWebCard", "updatePageStatus mPageState: " + aVar);
        }
    };

    private void a(com.kwad.components.core.webview.a aVar) {
        aVar.a(new f(this.g, this.e, this.m));
        aVar.a(new d(this.g, this.e, this.m));
        aVar.a(new i(this.g));
        aVar.a(new l(this.g));
        aVar.a(new com.kwad.components.core.webview.jshandler.h(this.g));
        aVar.a(new o(this.g, this.n));
        aVar.a(new u(this.p, com.kwad.sdk.core.response.a.b.a(this.j)));
        x xVar = new x();
        this.i = xVar;
        aVar.a(xVar);
        aVar.a(new z(this.g, this.e));
        aVar.a(new n(this.o));
        aVar.a(new p(this.g));
    }

    public void d() {
        this.h = -1;
        this.c.setVisibility(8);
        i();
    }

    private void e() {
        com.kwad.sdk.core.webview.b bVar = new com.kwad.sdk.core.webview.b();
        this.g = bVar;
        bVar.a(this.f1439a.c);
        this.g.f3527a = 0;
        this.g.f3528b = this.f1439a.f1441b;
        this.g.d = this.f1439a.f1441b;
        this.g.e = this.c;
    }

    private void g() {
        this.h = -1;
        h();
        this.c.setBackgroundColor(0);
        this.c.getBackground().setAlpha(0);
        this.c.setVisibility(4);
        this.c.loadUrl(com.kwad.sdk.core.response.a.b.a(this.j));
    }

    private void h() {
        i();
        com.kwad.components.core.webview.a aVar = new com.kwad.components.core.webview.a(this.c);
        this.f = aVar;
        a(aVar);
        this.c.addJavascriptInterface(this.f, "KwaiAd");
    }

    private void i() {
        com.kwad.components.core.webview.a aVar = this.f;
        if (aVar != null) {
            aVar.a();
            this.f = null;
        }
    }

    public boolean j() {
        if (this.h == 1) {
            k();
            return true;
        }
        w();
        return false;
    }

    private void k() {
        if (this.d == null) {
            l();
            return;
        }
        v();
        this.f1397b.setVisibility(8);
        this.c.setVisibility(0);
        ValueAnimator b2 = com.kwad.components.core.l.n.b(this.c, this.d.f2919a + this.d.d, 0);
        this.q = b2;
        b2.setInterpolator(new DecelerateInterpolator(2.0f));
        this.q.setDuration(300L);
        this.q.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.draw.a.a.c.7
            {
                c.this = this;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (c.this.i != null) {
                    c.this.i.d();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                if (c.this.i != null) {
                    c.this.i.c();
                }
            }
        });
        this.q.start();
    }

    private void l() {
        x xVar = this.i;
        if (xVar != null) {
            xVar.c();
        }
        this.f1397b.setVisibility(8);
        this.c.setVisibility(0);
        x xVar2 = this.i;
        if (xVar2 != null) {
            xVar2.d();
        }
    }

    public void m() {
        if (this.c.getVisibility() != 0) {
            return;
        }
        if (this.d == null) {
            n();
            return;
        }
        v();
        ValueAnimator b2 = com.kwad.components.core.l.n.b(this.c, 0, this.d.f2919a + this.d.d);
        this.r = b2;
        b2.setInterpolator(new DecelerateInterpolator(2.0f));
        this.r.setDuration(300L);
        this.r.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.draw.a.a.c.8
            {
                c.this = this;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                c.this.c.setVisibility(4);
                c.this.f1397b.setVisibility(0);
                if (c.this.i != null) {
                    c.this.i.f();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                if (c.this.i != null) {
                    c.this.i.e();
                }
            }
        });
        this.r.start();
    }

    private void n() {
        if (this.c.getVisibility() != 0) {
            return;
        }
        x xVar = this.i;
        if (xVar != null) {
            xVar.e();
        }
        this.c.setVisibility(4);
        this.f1397b.setVisibility(0);
        x xVar2 = this.i;
        if (xVar2 == null) {
            return;
        }
        xVar2.f();
    }

    private void v() {
        ValueAnimator valueAnimator = this.q;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.q.cancel();
        }
        ValueAnimator valueAnimator2 = this.r;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
            this.r.cancel();
        }
    }

    private void w() {
        int i = this.h;
        String str = i == -1 ? "timeout" : i != 1 ? "h5error" : "others";
        com.kwad.sdk.core.d.b.d("DrawPlayWebCard", "show webCard fail, reason: " + str);
    }

    @Override // com.kwad.components.ad.draw.kwai.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.j = this.f1439a.c;
        this.f1439a.f.a(this.l);
        this.e = this.f1439a.d;
        this.f1439a.e.a(this.k);
        e();
        g();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f1397b = (ViewGroup) b(R.id.ksad_ad_normal_container);
        this.c = (KsAdWebView) b(R.id.ksad_play_web_card_webView);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f1439a.f.a((a.b) null);
        this.f1439a.e.b(this.k);
        v();
        d();
    }
}
