package com.kwad.components.ad.splashscreen.b;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.Vibrator;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import com.kwad.components.ad.splashscreen.h;
import com.kwad.components.ad.splashscreen.widget.KsShakeView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.az;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class j extends e implements View.OnClickListener, com.kwad.components.ad.splashscreen.g, com.kwad.sdk.core.f.b, com.kwad.sdk.widget.c {

    /* renamed from: b  reason: collision with root package name */
    private static long f2372b = 400;
    private View c;
    private KsShakeView d;
    private TextView e;
    private com.kwad.sdk.core.f.d f;
    private Vibrator g;
    private boolean h;
    private com.kwad.components.ad.splashscreen.d.a i;
    private com.kwad.components.ad.splashscreen.e j;

    private void g() {
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(this.j.a());
        }
        KsShakeView ksShakeView = this.d;
        if (ksShakeView != null) {
            ksShakeView.a(this.j.c());
        }
    }

    private void h() {
        if (this.f2358a != null) {
            com.kwad.components.ad.splashscreen.d.a aVar = this.i;
            if (aVar == null) {
                this.i = new com.kwad.components.ad.splashscreen.d.a(u(), this.f2358a.c) { // from class: com.kwad.components.ad.splashscreen.b.j.2
                    @Override // com.kwad.components.ad.splashscreen.d.a
                    public final void a(String str) {
                        if (j.this.e != null) {
                            TextView textView = j.this.e;
                            textView.setText("或点击" + str);
                        }
                    }
                };
            } else {
                aVar.a(this.f2358a.c);
            }
            com.kwad.components.core.c.a.b bVar = this.f2358a.f;
            if (bVar == null) {
                return;
            }
            bVar.a(this.i);
        }
    }

    private void i() {
        if (this.c == null || this.f2358a == null) {
            return;
        }
        this.c.setVisibility(0);
        com.kwad.sdk.core.report.a.c(this.f2358a.c, 185, (JSONObject) null);
    }

    @Override // com.kwad.components.ad.splashscreen.b.e, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if (this.f2358a == null) {
            return;
        }
        AdInfo i = com.kwad.sdk.core.response.a.d.i(this.f2358a.c);
        u();
        this.j = com.kwad.components.ad.splashscreen.e.a(this.f2358a.c, i, this.f2358a.f, 2);
        float u = com.kwad.sdk.core.response.a.b.u(this.f2358a.c);
        com.kwad.sdk.core.f.d dVar = this.f;
        if (dVar == null) {
            com.kwad.sdk.core.f.d dVar2 = new com.kwad.sdk.core.f.d(u);
            this.f = dVar2;
            dVar2.a(this);
        } else {
            dVar.a(u);
        }
        g();
        if (com.kwad.sdk.core.response.a.a.I(i)) {
            h();
        }
        i();
        this.f.a(u());
        this.d.post(new Runnable() { // from class: com.kwad.components.ad.splashscreen.b.j.1
            @Override // java.lang.Runnable
            public final void run() {
                j.this.d.c();
            }
        });
        com.kwad.components.ad.splashscreen.local.b.a(u());
        this.h = com.kwad.sdk.core.response.a.c.d(this.f2358a.c);
        new com.kwad.sdk.widget.f(this.d.getContext(), this.d, this);
        this.f2358a.a(this);
    }

    @Override // com.kwad.sdk.core.f.b
    public final void a(final double d) {
        boolean a2 = com.kwad.components.core.c.kwai.b.a();
        if (!this.f2358a.h.e() || a2) {
            az.a(new Runnable() { // from class: com.kwad.components.ad.splashscreen.b.j.3
                @Override // java.lang.Runnable
                public final void run() {
                    j.this.f.a();
                }
            }, null, 500L);
            return;
        }
        this.d.a(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.splashscreen.b.j.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (j.this.f2358a != null) {
                    j.this.f2358a.a(j.this.u(), 157, 2, new h.a() { // from class: com.kwad.components.ad.splashscreen.b.j.4.1
                        @Override // com.kwad.components.ad.splashscreen.h.a
                        public final void a(com.kwad.sdk.core.report.f fVar) {
                            fVar.a(d);
                        }
                    });
                }
                j.this.d.c();
                az.a(new Runnable() { // from class: com.kwad.components.ad.splashscreen.b.j.4.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.kwad.sdk.core.d.b.a("SplashShakePresenter", "onShakeEvent openGate2");
                        j.this.f.a();
                    }
                }, null, 500L);
            }
        });
        az.a(u(), this.g);
    }

    @Override // com.kwad.sdk.widget.c
    public final void a_(View view) {
        com.kwad.sdk.core.d.b.a("SplashShakePresenter", "onSingleTap: " + view);
        if (com.kwad.sdk.core.response.a.b.m(com.kwad.sdk.core.response.a.d.i(this.f2358a.c)) && this.f2358a != null) {
            this.f2358a.a(u(), 158, 1);
        }
    }

    @Override // com.kwad.sdk.widget.c
    public final void b(View view) {
        com.kwad.sdk.core.d.b.a("SplashShakePresenter", "onSlide: enableSlickClick: " + this.h);
        if (this.h && this.f2358a != null) {
            this.f2358a.a(view.getContext(), 153, 1);
        }
    }

    @Override // com.kwad.sdk.core.f.b
    public final void d() {
        com.kwad.sdk.core.report.a.k(this.f2358a.c);
    }

    @Override // com.kwad.components.ad.splashscreen.g
    public final void e() {
        com.kwad.sdk.core.f.d dVar = this.f;
        if (dVar != null) {
            dVar.b(u());
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        Context u = u();
        if (u != null) {
            this.g = (Vibrator) u.getSystemService("vibrator");
        }
        this.c = ((ViewStub) b(R.id.ksad_shake_layout)).inflate();
        this.e = (TextView) b(R.id.ksad_shake_action);
        KsShakeView ksShakeView = (KsShakeView) b(R.id.ksad_shake_view);
        this.d = ksShakeView;
        ksShakeView.setOnClickListener(this);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        com.kwad.sdk.core.d.b.a("SplashShakePresenter", "onUnbind");
        if (this.f2358a != null) {
            this.f2358a.b(this);
        }
        com.kwad.sdk.core.f.d dVar = this.f;
        if (dVar != null) {
            dVar.b(u());
        }
        KsShakeView ksShakeView = this.d;
        if (ksShakeView != null) {
            ksShakeView.d();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        com.kwad.sdk.core.d.b.a("SplashShakePresenter", "onClick: " + view);
        if (!view.equals(this.d) || this.f2358a == null || this.f2358a.c == null || !com.kwad.sdk.core.response.a.b.m(com.kwad.sdk.core.response.a.d.i(this.f2358a.c))) {
            return;
        }
        this.f2358a.a(u(), 158, 1);
    }
}
