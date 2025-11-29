package com.kwad.components.ad.reward.presenter;

/* loaded from: classes6.dex */
public final class i extends a {

    /* renamed from: b  reason: collision with root package name */
    private com.kwad.components.ad.reward.c.a f2178b;
    private com.kwad.components.ad.reward.h.a c;
    private long d;
    private final com.kwad.components.core.video.g e = new com.kwad.components.core.video.h() { // from class: com.kwad.components.ad.reward.presenter.i.1
        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a(int i, int i2) {
            i.this.f2178b.a(i, i2);
            i.this.j();
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a(long j, long j2) {
            i.this.f2092a.F = j2;
            i.this.f2092a.G = j - j2 < 800;
            if (!i.this.f2092a.v) {
                i.this.d = j2;
            }
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void c() {
            i.this.f2178b.c();
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void d() {
            if (!i.this.f2092a.t || !i.this.f2092a.v) {
                i.this.f2178b.d();
            } else {
                i.this.f2178b.a(i.this.d);
            }
            e.a(i.this.f2092a);
            if (i.this.f2092a.G) {
                com.kwad.components.ad.reward.o.a(i.this.f2092a);
            }
        }
    };

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.f2092a.F = 0L;
        this.f2092a.G = false;
        this.f2178b = this.f2092a.f2032b;
        com.kwad.components.ad.reward.h.a aVar = this.f2092a.j;
        this.c = aVar;
        aVar.a(this.e);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.c.b(this.e);
    }
}
