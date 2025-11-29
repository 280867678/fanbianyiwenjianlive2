package com.kwad.components.ad.reward.presenter.c;

import com.kwad.components.ad.reward.c.i;
import com.kwad.components.ad.reward.presenter.e;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.webview.b.d;
import com.kwad.components.core.webview.b.e;
import com.kwad.components.core.webview.b.kwai.f;
import com.kwad.components.core.webview.b.kwai.j;
import com.kwad.components.core.webview.b.kwai.l;
import com.kwad.components.core.webview.b.kwai.p;
import com.kwad.components.core.webview.b.l;
import com.kwad.components.core.webview.b.q;
import com.kwad.components.core.webview.b.r;
import com.kwad.components.core.webview.b.s;
import com.kwad.components.core.webview.b.t;
import com.kwad.sdk.components.g;
import com.kwad.sdk.utils.az;
import com.kwad.sdk.utils.h;

/* loaded from: classes6.dex */
public abstract class a extends com.kwad.components.ad.reward.presenter.a implements com.kwad.components.ad.reward.f.c {

    /* renamed from: b */
    private com.kwad.components.ad.reward.h.a f2124b;
    private com.kwad.components.ad.reward.f.b c;
    private t d;
    private s e;
    private q f;
    private r g;
    private com.kwad.components.core.webview.b.kwai.q h;
    private final h.a i = new h.a() { // from class: com.kwad.components.ad.reward.presenter.c.a.2
        {
            a.this = this;
        }

        @Override // com.kwad.sdk.utils.h.a
        public final void a() {
            if (a.this.e != null) {
                com.kwad.components.core.webview.b.kwai.h hVar = new com.kwad.components.core.webview.b.kwai.h();
                hVar.f2806a = true;
                a.this.e.a(hVar);
            }
        }

        @Override // com.kwad.sdk.utils.h.a
        public final void b() {
        }
    };
    private final i j = new i() { // from class: com.kwad.components.ad.reward.presenter.c.a.3
        {
            a.this = this;
        }

        @Override // com.kwad.components.ad.reward.c.i
        public final void a() {
            if (a.this.f != null) {
                f fVar = new f();
                fVar.f2803a = 1;
                a.this.f.a(fVar);
            }
        }
    };
    private final com.kwad.components.ad.reward.c.f k = new com.kwad.components.ad.reward.c.f() { // from class: com.kwad.components.ad.reward.presenter.c.a.4
        {
            a.this = this;
        }

        @Override // com.kwad.components.ad.reward.c.f
        public final void d_() {
            if (a.this.g != null) {
                az.a(new Runnable() { // from class: com.kwad.components.ad.reward.presenter.c.a.4.1
                    {
                        AnonymousClass4.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        j jVar = new j();
                        jVar.f2809a = 1;
                        a.this.g.a(jVar);
                    }
                }, 0L);
            }
        }
    };
    private final com.kwad.components.core.video.h l = new com.kwad.components.core.video.h() { // from class: com.kwad.components.ad.reward.presenter.c.a.5
        {
            a.this = this;
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a(int i, int i2) {
            a.this.A();
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a(long j, long j2) {
            a.this.a(j, j2);
            a.this.a(j2);
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void c() {
            a.this.a(0.0d);
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void d() {
            if (a.this.f2092a.v) {
                a.this.A();
            } else {
                a.this.z();
            }
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void h() {
            a.this.a(0.0d);
        }
    };

    public void A() {
        this.h.f2819b = true;
        this.h.c = false;
        B();
    }

    private void B() {
        com.kwad.components.core.webview.b.kwai.q qVar;
        t tVar = this.d;
        if (tVar == null || (qVar = this.h) == null) {
            return;
        }
        tVar.a(qVar);
    }

    public void a(double d) {
        this.h.f2819b = false;
        this.h.c = false;
        this.h.f2818a = (int) ((d / 1000.0d) + 0.5d);
        B();
    }

    public void a(long j, long j2) {
        long min = Math.min(com.kwad.sdk.core.response.a.a.r(this.f2092a.g.adInfoList.get(0)), j);
        if (j2 < min - 800) {
            this.f2092a.D = (int) ((((float) (min - j2)) / 1000.0f) + 0.5f);
        }
    }

    public void d() {
        com.kwad.sdk.core.report.a.c(this.f2092a.g, 17, this.f2092a.e);
    }

    public void e() {
        com.kwad.sdk.core.report.a.c(this.f2092a.g, 18, this.f2092a.e);
    }

    public void v() {
        com.kwad.sdk.core.report.a.a(this.f2092a.g, 39, this.f2092a.h.getTouchCoords(), this.f2092a.e);
        this.f2092a.f2032b.a();
    }

    public void w() {
        com.kwad.sdk.core.report.a.a(this.f2092a.g, 40, this.f2092a.h.getTouchCoords(), this.f2092a.e);
        this.f2092a.f2032b.a();
    }

    public void x() {
        com.kwad.sdk.core.report.a.a(this.f2092a.g, 41, this.f2092a.h.getTouchCoords(), this.f2092a.e);
        this.f2092a.f2032b.a();
    }

    public void y() {
        this.f2092a.f2032b.e();
    }

    public void z() {
        this.h.c = true;
        this.h.f2819b = false;
        this.h.f2818a = com.kwad.sdk.core.response.a.a.c(com.kwad.sdk.core.response.a.d.i(this.f2092a.g));
        B();
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public void a() {
        super.a();
        if (!i()) {
            return;
        }
        if (this.c == null) {
            this.c = new com.kwad.components.ad.reward.f.b(u());
        }
        if (this.h == null) {
            this.h = new com.kwad.components.core.webview.b.kwai.q();
        }
        this.f2124b = this.f2092a.j;
        this.c.a(this.f2092a.L, this.f2092a.g, this);
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final void a(com.kwad.components.core.webview.b.kwai.h hVar) {
        com.kwad.components.ad.reward.h.a aVar = this.f2124b;
        if (aVar != null) {
            aVar.a(!hVar.f2806a, true);
        }
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final void a(p pVar) {
        e.a(this.f2092a, false, (e.a) this.f2092a.m());
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final void a(s sVar) {
        this.e = sVar;
        this.f2124b.a(this.i);
        az.a(com.kwad.components.core.l.b.a(u()).a() ? new Runnable() { // from class: com.kwad.components.ad.reward.presenter.c.a.12
            {
                a.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.kwad.components.core.webview.b.kwai.h hVar = new com.kwad.components.core.webview.b.kwai.h();
                hVar.f2806a = true;
                a.this.e.a(hVar);
            }
        } : new Runnable() { // from class: com.kwad.components.ad.reward.presenter.c.a.13
            {
                a.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.kwad.components.core.webview.b.kwai.h hVar = new com.kwad.components.core.webview.b.kwai.h();
                hVar.f2806a = !a.this.f2092a.d.isVideoSoundEnable();
                a.this.e.a(hVar);
            }
        }, 0L);
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final void a(t tVar) {
        this.d = tVar;
        this.f2124b.a(this.l);
    }

    @Override // com.kwad.components.ad.reward.f.c
    public void a(g gVar, com.kwad.sdk.core.webview.b bVar) {
        long j = this.f2092a.E;
        gVar.a(new com.kwad.components.ad.reward.f.a(j > 0 ? ((int) j) / 1000 : 0));
        q qVar = new q();
        this.f = qVar;
        gVar.a(qVar);
        r rVar = new r();
        this.g = rVar;
        gVar.a(rVar);
        com.kwad.components.ad.reward.c.a().a(this.j);
        this.f2092a.a(this.k);
        com.kwad.components.core.webview.b.d dVar = new com.kwad.components.core.webview.b.d();
        dVar.a(new d.a() { // from class: com.kwad.components.ad.reward.presenter.c.a.1
            {
                a.this = this;
            }

            @Override // com.kwad.components.core.webview.b.d.a
            public final void a(final l lVar) {
                com.kwad.components.core.c.a.a.a(new a.C0278a(a.this.u()).a(a.this.f2092a.g).a(a.this.f2092a.k).a(1).a(new a.b() { // from class: com.kwad.components.ad.reward.presenter.c.a.1.1
                    {
                        AnonymousClass1.this = this;
                    }

                    @Override // com.kwad.components.core.c.a.a.b
                    public final void a() {
                        if (lVar.f2811a) {
                            a.this.v();
                        } else {
                            a.this.w();
                        }
                    }
                }));
            }
        });
        gVar.a(dVar);
        com.kwad.components.core.webview.b.e eVar = new com.kwad.components.core.webview.b.e();
        eVar.a(new e.a() { // from class: com.kwad.components.ad.reward.presenter.c.a.6
            {
                a.this = this;
            }

            @Override // com.kwad.components.core.webview.b.e.a
            public final void a() {
                com.kwad.components.core.c.a.a.a(new a.C0278a(a.this.u()).a(a.this.f2092a.g).a(a.this.f2092a.k).a(2).a(new a.b() { // from class: com.kwad.components.ad.reward.presenter.c.a.6.1
                    {
                        AnonymousClass6.this = this;
                    }

                    @Override // com.kwad.components.core.c.a.a.b
                    public final void a() {
                        a.this.x();
                    }
                }));
            }
        });
        gVar.a(eVar);
        gVar.a(new com.kwad.components.core.webview.b.l(new l.a() { // from class: com.kwad.components.ad.reward.presenter.c.a.7
            {
                a.this = this;
            }

            @Override // com.kwad.components.core.webview.b.l.a
            public final void a() {
                if (com.kwad.components.ad.reward.l.c(a.this.f2092a.g)) {
                    if (!com.kwad.components.ad.reward.l.a(a.this.f2092a.g) || a.this.f2092a.B == null) {
                        if (com.kwad.components.ad.reward.l.b(a.this.f2092a.g) && a.this.f2092a.C != null && !a.this.f2092a.C.j()) {
                            a.this.f2092a.C.h();
                        }
                    } else if (!a.this.f2092a.B.l()) {
                        a.this.f2092a.B.h();
                    }
                }
                a.this.y();
            }
        }));
        gVar.a(new com.kwad.components.core.webview.b.c() { // from class: com.kwad.components.ad.reward.presenter.c.a.8
            {
                a.this = this;
            }

            @Override // com.kwad.components.core.webview.b.c
            public final void c() {
                super.c();
                a.this.e();
            }
        });
        gVar.a(new com.kwad.components.core.webview.b.g() { // from class: com.kwad.components.ad.reward.presenter.c.a.9
            {
                a.this = this;
            }

            @Override // com.kwad.components.core.webview.b.g
            public final void c() {
                super.c();
                com.kwad.components.ad.reward.presenter.e.b(a.this.f2092a, a.this.f2092a.m());
            }
        });
        gVar.a(new com.kwad.components.core.webview.b.b() { // from class: com.kwad.components.ad.reward.presenter.c.a.10
            {
                a.this = this;
            }

            @Override // com.kwad.components.core.webview.b.b
            public final void c() {
                super.c();
                a.this.d();
            }
        });
        gVar.a(new com.kwad.components.ad.reward.d.b(u(), this.f2092a.g, PlayableSource.ACTIONBAR_CLICK));
    }

    protected abstract boolean i();

    @Override // com.kwad.components.ad.reward.f.c
    public final com.kwad.sdk.widget.e k() {
        return this.f2092a.h;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public void k_() {
        super.k_();
        if (!i()) {
            return;
        }
        this.c.a();
        this.f2124b.b(this.l);
        this.f2124b.b(this.i);
        com.kwad.components.ad.reward.c.a().b(this.j);
        this.f2092a.b(this.k);
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final void l() {
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final com.kwad.sdk.core.webview.a.kwai.a m() {
        return new com.kwad.sdk.core.webview.a.kwai.a() { // from class: com.kwad.components.ad.reward.presenter.c.a.11
            {
                a.this = this;
            }

            @Override // com.kwad.sdk.core.webview.a.kwai.a
            public final void a(com.kwad.sdk.core.webview.a.a.a aVar) {
                a.this.f2092a.f2032b.a();
            }
        };
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final void n() {
    }
}
