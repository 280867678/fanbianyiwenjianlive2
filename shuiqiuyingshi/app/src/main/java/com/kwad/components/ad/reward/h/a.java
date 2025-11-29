package com.kwad.components.ad.reward.h;

import android.content.Context;
import com.kwad.components.ad.reward.l;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.video.b;
import com.kwad.components.core.video.g;
import com.kwad.components.core.video.h;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.contentalliance.kwai.kwai.b;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.a.f;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.VideoPlayerStatus;
import com.kwad.sdk.core.video.kwai.c;
import com.kwad.sdk.utils.h;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes6.dex */
public final class a implements com.kwad.components.core.g.kwai.a {

    /* renamed from: b */
    private AdTemplate f1953b;
    private DetailVideoView c;
    private b d;
    private KsVideoPlayConfig e;
    private VideoPlayerStatus f;
    private h g;
    private Context h;
    private boolean i;
    private boolean j;
    private l n;
    private boolean k = false;
    private boolean l = false;
    private List<AbstractC0254a> m = new CopyOnWriteArrayList();
    private final List<h.a> o = new ArrayList();
    private h.a p = new h.a() { // from class: com.kwad.components.ad.reward.h.a.1
        {
            a.this = this;
        }

        @Override // com.kwad.sdk.utils.h.a
        public final void a() {
            a.this.k = true;
            if (a.this.d != null) {
                a.this.d.a(false);
            }
            synchronized (a.this.o) {
                for (h.a aVar : a.this.o) {
                    aVar.a();
                }
            }
        }

        @Override // com.kwad.sdk.utils.h.a
        public final void b() {
            synchronized (a.this.o) {
                for (h.a aVar : a.this.o) {
                    aVar.b();
                }
            }
        }
    };

    /* renamed from: a */
    private String f1952a = l();

    /* renamed from: com.kwad.components.ad.reward.h.a$a */
    /* loaded from: classes6.dex */
    public interface AbstractC0254a {
        boolean handledOnResume();
    }

    public a(l lVar, boolean z) {
        this.j = false;
        this.n = lVar;
        this.h = lVar.M;
        this.f1953b = lVar.g;
        this.e = lVar.d;
        this.f = this.f1953b.mVideoPlayerStatus;
        this.j = z;
        this.c = lVar.i;
        this.d = new b(this.c);
        m();
        com.kwad.components.core.video.h hVar = new com.kwad.components.core.video.h() { // from class: com.kwad.components.ad.reward.h.a.2
            {
                a.this = this;
            }

            @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
            public final void a(int i, int i2) {
                super.a(i, i2);
                com.kwad.components.core.i.a.a().b(a.this.f1953b, i, i2);
            }
        };
        this.g = hVar;
        this.d.a(hVar);
        this.d.a(new c.e() { // from class: com.kwad.components.ad.reward.h.a.3
            {
                a.this = this;
            }

            @Override // com.kwad.sdk.core.video.kwai.c.e
            public final void a(c cVar) {
                a.this.d.d();
            }
        });
        com.kwad.components.core.l.b.a(this.h).a(this.p);
    }

    private String l() {
        String b2 = com.kwad.sdk.core.response.a.a.b(d.i(this.f1953b));
        File b3 = com.kwad.sdk.core.diskcache.a.a.a().b(b2);
        return (b3 == null || !b3.exists()) ? com.kwad.sdk.core.config.d.J() > 0 ? com.kwad.sdk.core.videocache.b.a.a(this.h).a(b2) : b2 : b3.getAbsolutePath();
    }

    private void m() {
        this.d.a(new b.a(this.f1953b).a(this.f1952a).b(f.b(d.j(this.f1953b))).a(this.f).a(com.kwad.sdk.contentalliance.kwai.kwai.a.a(this.f1953b)).a(), this.c);
        KsVideoPlayConfig ksVideoPlayConfig = this.e;
        if (ksVideoPlayConfig != null) {
            a(ksVideoPlayConfig.isVideoSoundEnable(), false);
        }
        this.d.c();
    }

    private void n() {
        c();
        this.l = true;
    }

    public final void a(AbstractC0254a abstractC0254a) {
        this.m.add(abstractC0254a);
    }

    public final void a(g gVar) {
        if (gVar == null) {
            return;
        }
        this.d.a(gVar);
    }

    public final void a(h.a aVar) {
        this.o.add(aVar);
    }

    public final void a(boolean z, boolean z2) {
        this.i = z;
        if (!z) {
            this.d.a(0.0f, 0.0f);
            return;
        }
        this.d.a(1.0f, 1.0f);
        if (!z2) {
            return;
        }
        com.kwad.components.core.l.b.a(this.h).a(true);
    }

    public final boolean a() {
        return this.j;
    }

    public final void b() {
        this.l = false;
        if (l.d(this.n)) {
            return;
        }
        this.d.e();
    }

    public final void b(AbstractC0254a abstractC0254a) {
        this.m.remove(abstractC0254a);
    }

    public final void b(g gVar) {
        if (gVar == null) {
            return;
        }
        this.d.b(gVar);
    }

    public final void b(h.a aVar) {
        this.o.remove(aVar);
    }

    public final void c() {
        if (l.d(this.n)) {
            return;
        }
        this.d.f();
    }

    @Deprecated
    public final void d() {
        this.d.a(9);
        n();
    }

    public final void e() {
        com.kwad.components.core.video.b bVar = this.d;
        if (bVar != null) {
            bVar.k();
            this.d.g();
        }
        com.kwad.components.core.l.b.a(this.h).b(this.p);
    }

    public final void f() {
        com.kwad.components.core.video.b bVar = this.d;
        if (bVar != null) {
            bVar.k();
            this.d.h();
        }
        com.kwad.components.core.l.b.a(this.h).b(this.p);
    }

    @Override // com.kwad.components.core.g.kwai.a
    public final void g() {
        this.k = false;
        if (this.d.a() == null) {
            m();
        }
    }

    @Override // com.kwad.components.core.g.kwai.a
    public final void h() {
        boolean z;
        loop0: while (true) {
            z = false;
            for (AbstractC0254a abstractC0254a : this.m) {
                if (z || abstractC0254a.handledOnResume()) {
                    z = true;
                }
            }
        }
        if (!z && !this.l) {
            b();
        }
        if (this.i || (com.kwad.components.ad.reward.kwai.b.e() && this.k)) {
            com.kwad.components.core.l.b.a(this.h).a(com.kwad.components.ad.reward.kwai.b.e());
            if (com.kwad.components.ad.reward.kwai.b.e() && this.k) {
                this.k = false;
                this.i = true;
                a(true, false);
            } else if (!this.j && com.kwad.components.core.l.b.a(this.h).a()) {
                this.i = false;
                a(false, false);
            }
        }
    }

    public final long i() {
        com.kwad.components.core.video.b bVar = this.d;
        if (bVar != null) {
            return bVar.i();
        }
        return 0L;
    }

    @Override // com.kwad.components.core.g.kwai.a
    public final void j() {
        c();
    }

    @Override // com.kwad.components.core.g.kwai.a
    public final void k() {
        this.k = false;
        com.kwad.components.core.video.b bVar = this.d;
        if (bVar != null) {
            bVar.b(this.g);
            this.d.g();
        }
    }
}
