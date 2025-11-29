package com.kwad.components.ad.draw.b;

import android.content.Context;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.video.g;
import com.kwad.components.core.widget.kwai.b;
import com.kwad.sdk.contentalliance.kwai.kwai.b;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.a.f;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.kwai.c;
import com.kwad.sdk.utils.k;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a */
    private AdTemplate f1427a;

    /* renamed from: b */
    private long f1428b;
    private b c;
    private DetailVideoView d;
    private com.kwad.components.core.video.b e;
    private com.kwad.sdk.contentalliance.kwai.kwai.a f;
    private Context g;
    private boolean h;
    private final com.kwad.sdk.core.g.b i = new com.kwad.sdk.core.g.b() { // from class: com.kwad.components.ad.draw.b.a.2
        {
            a.this = this;
        }

        @Override // com.kwad.sdk.core.g.b
        public final void b() {
            a.this.d();
        }

        @Override // com.kwad.sdk.core.g.b
        public final void m_() {
            if (a.this.f == null) {
                a aVar = a.this;
                aVar.f = com.kwad.sdk.contentalliance.kwai.kwai.a.a(aVar.f1427a);
                a.this.e.a(a.this.f);
            }
            if (a.this.h) {
                return;
            }
            a.this.c();
        }
    };

    public a(AdTemplate adTemplate, b bVar, DetailVideoView detailVideoView) {
        this.f1427a = adTemplate;
        this.f1428b = com.kwad.sdk.core.response.a.a.m(d.i(adTemplate));
        this.c = bVar;
        this.g = detailVideoView.getContext();
        this.d = detailVideoView;
        this.e = new com.kwad.components.core.video.b(detailVideoView);
        f();
        this.e.a(new c.e() { // from class: com.kwad.components.ad.draw.b.a.1
            {
                a.this = this;
            }

            @Override // com.kwad.sdk.core.video.kwai.c.e
            public final void a(c cVar) {
                a.this.a(k.d(a.this.f1427a));
            }
        });
    }

    public void a(long j) {
        if (this.c.a()) {
            this.e.a(new com.kwad.sdk.contentalliance.kwai.kwai.a(this.f1427a, j));
            this.e.d();
        }
    }

    private void f() {
        this.e.a(new b.a(this.f1427a).a(d.k(this.f1427a)).b(f.b(d.j(this.f1427a))).a(this.f1427a.mVideoPlayerStatus).a(new com.kwad.sdk.contentalliance.kwai.kwai.a(this.f1427a, System.currentTimeMillis())).a(), this.d);
        this.e.c();
    }

    public final void a() {
        long d = k.d(this.f1427a);
        if (this.e.a() == null) {
            f();
        }
        a(d);
        this.c.a(this.i);
    }

    public final void a(g gVar) {
        if (gVar == null) {
            return;
        }
        this.e.a(gVar);
    }

    public final void a(boolean z) {
        this.h = z;
    }

    public final void b() {
        this.f = null;
        this.c.b(this.i);
        this.e.g();
    }

    public final void b(g gVar) {
        if (gVar == null) {
            return;
        }
        this.e.b(gVar);
    }

    public final void c() {
        this.e.e();
        com.kwad.components.core.l.b.a(this.g).a(false);
    }

    public final void d() {
        this.e.f();
    }

    public final void e() {
        com.kwad.components.core.video.b bVar = this.e;
        if (bVar != null) {
            bVar.k();
            this.e.g();
        }
    }
}
