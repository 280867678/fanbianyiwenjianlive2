package com.kwad.components.core.page.a;

import android.content.Context;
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

/* loaded from: classes6.dex */
public final class a implements com.kwad.components.core.g.kwai.a {

    /* renamed from: a */
    private String f2667a;

    /* renamed from: b */
    private AdTemplate f2668b;
    private DetailVideoView c;
    private b d;
    private KsVideoPlayConfig e;
    private VideoPlayerStatus f;
    private h g;
    private Context h;
    private boolean i;
    private boolean j = false;
    private final List<h.a> k = new ArrayList();
    private h.a l = new h.a() { // from class: com.kwad.components.core.page.a.a.1
        {
            a.this = this;
        }

        @Override // com.kwad.sdk.utils.h.a
        public final void a() {
            a.this.j = true;
            if (a.this.d != null) {
                a.this.d.a(false);
            }
            synchronized (a.this.k) {
                for (h.a aVar : a.this.k) {
                    aVar.a();
                }
            }
        }

        @Override // com.kwad.sdk.utils.h.a
        public final void b() {
            synchronized (a.this.k) {
                for (h.a aVar : a.this.k) {
                    aVar.b();
                }
            }
        }
    };

    public a(final AdTemplate adTemplate, DetailVideoView detailVideoView, KsVideoPlayConfig ksVideoPlayConfig) {
        this.e = ksVideoPlayConfig;
        this.f2668b = adTemplate;
        this.h = detailVideoView.getContext();
        this.f = adTemplate.mVideoPlayerStatus;
        String b2 = com.kwad.sdk.core.response.a.a.b(d.i(adTemplate));
        int J = com.kwad.sdk.core.config.d.J();
        if (J < 0) {
            File b3 = com.kwad.sdk.core.diskcache.a.a.a().b(b2);
            if (b3 != null && b3.exists()) {
                b2 = b3.getAbsolutePath();
            }
            this.c = detailVideoView;
            this.d = new b(detailVideoView);
            b();
            com.kwad.components.core.video.h hVar = new com.kwad.components.core.video.h() { // from class: com.kwad.components.core.page.a.a.2
                {
                    a.this = this;
                }

                @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
                public final void a(int i, int i2) {
                    super.a(i, i2);
                    com.kwad.components.core.i.a.a().b(adTemplate, i, i2);
                }
            };
            this.g = hVar;
            this.d.a(hVar);
            this.d.a(new c.e() { // from class: com.kwad.components.core.page.a.a.3
                {
                    a.this = this;
                }

                @Override // com.kwad.sdk.core.video.kwai.c.e
                public final void a(c cVar) {
                    a.this.d.d();
                }
            });
            com.kwad.components.core.l.b.a(this.h).a(this.l);
        } else if (J != 0) {
            b2 = com.kwad.sdk.core.videocache.b.a.a(detailVideoView.getContext()).a(b2);
        }
        this.f2667a = b2;
        this.c = detailVideoView;
        this.d = new b(detailVideoView);
        b();
        com.kwad.components.core.video.h hVar2 = new com.kwad.components.core.video.h() { // from class: com.kwad.components.core.page.a.a.2
            {
                a.this = this;
            }

            @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
            public final void a(int i, int i2) {
                super.a(i, i2);
                com.kwad.components.core.i.a.a().b(adTemplate, i, i2);
            }
        };
        this.g = hVar2;
        this.d.a(hVar2);
        this.d.a(new c.e() { // from class: com.kwad.components.core.page.a.a.3
            {
                a.this = this;
            }

            @Override // com.kwad.sdk.core.video.kwai.c.e
            public final void a(c cVar) {
                a.this.d.d();
            }
        });
        com.kwad.components.core.l.b.a(this.h).a(this.l);
    }

    private void a(boolean z, boolean z2) {
        b bVar;
        float f;
        this.i = z;
        if (z) {
            bVar = this.d;
            f = 1.0f;
        } else {
            bVar = this.d;
            f = 0.0f;
        }
        bVar.a(f, f);
    }

    private void b() {
        this.d.a(new b.a(this.f2668b).a(this.f2667a).b(f.b(d.j(this.f2668b))).a(this.f).a(com.kwad.sdk.contentalliance.kwai.kwai.a.a(this.f2668b)).a(), this.c);
        KsVideoPlayConfig ksVideoPlayConfig = this.e;
        if (ksVideoPlayConfig != null) {
            a(ksVideoPlayConfig.isVideoSoundEnable(), false);
        }
        this.d.c();
    }

    private void c() {
        this.d.e();
    }

    private void d() {
        if (!this.f2668b.mXiaomiAppStoreDetailViewOpen || this.f2668b.mAdScene == null || this.f2668b.mAdScene.getAdStyle() != 2) {
            this.d.f();
        }
    }

    public final void a() {
        com.kwad.components.core.video.b bVar = this.d;
        if (bVar != null) {
            bVar.k();
            this.d.g();
        }
        com.kwad.components.core.l.b.a(this.h).b(this.l);
    }

    public final void a(g gVar) {
        if (gVar == null) {
            return;
        }
        this.d.a(gVar);
    }

    public final void b(g gVar) {
        if (gVar == null) {
            return;
        }
        this.d.b(gVar);
    }

    @Override // com.kwad.components.core.g.kwai.a
    public final void g() {
        this.j = false;
        if (this.d.a() == null) {
            b();
        }
    }

    @Override // com.kwad.components.core.g.kwai.a
    public final void h() {
        c();
    }

    @Override // com.kwad.components.core.g.kwai.a
    public final void j() {
        d();
    }

    @Override // com.kwad.components.core.g.kwai.a
    public final void k() {
        this.j = false;
        com.kwad.components.core.video.b bVar = this.d;
        if (bVar != null) {
            bVar.b(this.g);
            this.d.g();
        }
    }
}
