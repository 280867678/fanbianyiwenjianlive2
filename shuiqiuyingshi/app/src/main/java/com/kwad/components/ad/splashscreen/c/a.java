package com.kwad.components.ad.splashscreen.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.View;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.video.g;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.contentalliance.kwai.kwai.b;
import com.kwad.sdk.core.g.b;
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
public final class a implements b {

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f2419a;

    /* renamed from: b  reason: collision with root package name */
    private String f2420b;
    private com.kwad.components.core.video.b c;
    private KsVideoPlayConfig d;
    private VideoPlayerStatus e;
    private boolean f;
    private AdTemplate g;
    private Context h;
    private DetailVideoView i;
    private boolean j;
    private final List<h.a> k = new ArrayList();
    private h.a l = new h.a() { // from class: com.kwad.components.ad.splashscreen.c.a.1
        @Override // com.kwad.sdk.utils.h.a
        public final void a() {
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

    public a(AdTemplate adTemplate, final DetailVideoView detailVideoView, KsVideoPlayConfig ksVideoPlayConfig) {
        this.g = adTemplate;
        this.d = ksVideoPlayConfig;
        this.h = detailVideoView.getContext();
        String U = com.kwad.sdk.core.response.a.a.U(d.i(adTemplate));
        this.e = adTemplate.mVideoPlayerStatus;
        File b2 = com.kwad.sdk.core.diskcache.a.a.a().b(U);
        if (b2 != null && b2.exists()) {
            this.f2420b = b2.getAbsolutePath();
        }
        this.i = detailVideoView;
        com.kwad.components.core.video.b bVar = new com.kwad.components.core.video.b(detailVideoView);
        this.c = bVar;
        bVar.a(new c.e() { // from class: com.kwad.components.ad.splashscreen.c.a.2
            @Override // com.kwad.sdk.core.video.kwai.c.e
            public final void a(c cVar) {
                boolean a2 = com.kwad.sdk.b.kwai.a.a((View) detailVideoView, 50, true);
                com.kwad.sdk.core.d.b.a("SplashPlayModule", " onPrepared" + a2);
                if (a2) {
                    a.this.c.d();
                }
            }
        });
        com.kwad.components.core.l.b.a(this.h).a(this.l);
    }

    private void k() {
        this.c.a(new b.a(this.g).a(this.e).a(this.f2420b).b(f.b(d.j(this.g))).a(com.kwad.sdk.contentalliance.kwai.kwai.a.a(this.g)).a(), this.i);
        KsVideoPlayConfig ksVideoPlayConfig = this.d;
        if (ksVideoPlayConfig != null) {
            a(ksVideoPlayConfig.isVideoSoundEnable(), false);
        }
        this.c.c();
    }

    public final void a(g gVar) {
        if (gVar == null) {
            return;
        }
        this.c.a(gVar);
    }

    public final void a(h.a aVar) {
        this.k.add(aVar);
    }

    public final void a(boolean z) {
        this.j = true;
    }

    public final void a(boolean z, boolean z2) {
        this.f = z;
        if (!z) {
            this.c.a(0.0f, 0.0f);
            return;
        }
        this.c.a(1.0f, 1.0f);
        if (!z2) {
            return;
        }
        com.kwad.components.core.l.b.a(this.h).a(true);
    }

    @Override // com.kwad.sdk.core.g.b
    public final void b() {
        g();
    }

    public final void b(g gVar) {
        if (gVar == null) {
            return;
        }
        this.c.b(gVar);
    }

    public final void b(h.a aVar) {
        this.k.remove(aVar);
    }

    public final TextureView c() {
        return this.i.f2742a;
    }

    public final AdTemplate d() {
        return this.g;
    }

    public final long e() {
        return this.c.j();
    }

    public final void f() {
        this.c.e();
        if (!this.f || !this.j) {
            return;
        }
        com.kwad.components.core.l.b.a(this.h).a(false);
        if (!com.kwad.components.core.l.b.a(this.h).a()) {
            return;
        }
        this.f = false;
        a(false, false);
    }

    public final void g() {
        this.c.f();
    }

    public final void h() {
        com.kwad.components.core.video.b bVar = this.c;
        if (bVar != null) {
            bVar.k();
            this.c.g();
        }
        com.kwad.components.core.l.b.a(this.h).b(this.l);
    }

    public final void i() {
        com.kwad.components.core.video.b bVar = this.c;
        if (bVar != null) {
            bVar.k();
            this.c.f();
        }
    }

    public final void j() {
        if (this.c.a() == null) {
            k();
        }
        this.c.d();
    }

    @Override // com.kwad.sdk.core.g.b
    public final void m_() {
        f();
    }
}
