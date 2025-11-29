package com.kwad.components.ad.reward.presenter;

import com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.webview.jshandler.u;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;

/* loaded from: classes6.dex */
public final class n extends com.kwad.components.ad.reward.presenter.a implements com.kwad.components.ad.reward.c.f, com.kwad.components.ad.reward.c.g, u.b {

    /* renamed from: b  reason: collision with root package name */
    private boolean f2198b;
    private float c;
    private a d;
    private m e;
    private k f;
    private l g;
    private int h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;

    /* loaded from: classes6.dex */
    class a extends com.kwad.components.core.video.h {

        /* renamed from: b  reason: collision with root package name */
        private long f2200b;
        private long c;

        private a() {
        }

        /* synthetic */ a(n nVar, byte b2) {
            this();
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a(long j, long j2) {
            super.a(j, j2);
            this.f2200b = j2;
            this.c = j;
            if (!n.this.j) {
                n.this.a(j, j2, false);
            }
        }
    }

    public n(AdTemplate adTemplate) {
        this(adTemplate, true, true);
    }

    public n(AdTemplate adTemplate, boolean z, boolean z2) {
        this.h = 0;
        this.i = false;
        this.j = false;
        this.k = true;
        this.l = true;
        this.k = z;
        this.l = z2;
        AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
        if (!com.kwad.sdk.core.response.a.a.ar(i)) {
            if (com.kwad.sdk.core.response.a.a.as(i)) {
                return;
            }
            com.kwad.components.core.i.a.a().b(adTemplate);
            return;
        }
        l lVar = new l();
        this.g = lVar;
        a((Presenter) lVar);
        if (this.l) {
            m mVar = new m(this);
            this.e = mVar;
            a((Presenter) mVar);
        }
        if (this.k) {
            k kVar = new k(this);
            this.f = kVar;
            a((Presenter) kVar);
        }
        a(new com.kwad.components.ad.reward.presenter.b.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j, long j2, boolean z) {
        m mVar;
        if (!(i() && j2 >= 10000 && ((float) j2) >= ((float) j) * this.c)) {
            return;
        }
        if (!com.kwad.components.ad.reward.kwai.b.j()) {
            k kVar = this.f;
            if (kVar == null) {
                return;
            }
            kVar.b(!z);
            this.h = 2;
        } else if (this.i || (mVar = this.e) == null) {
        } else {
            mVar.d();
            this.h = 1;
            this.i = true;
        }
    }

    private boolean i() {
        return this.f2198b;
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.f2092a.a(this);
        if (this.f2092a.l != null) {
            this.f2092a.l.a(this);
        }
        boolean i = com.kwad.components.ad.reward.kwai.b.i();
        this.c = com.kwad.components.ad.reward.kwai.b.h();
        if (i) {
            this.d = new a(this, (byte) 0);
            this.f2092a.j.a(this.d);
        }
        com.kwad.components.ad.reward.b.a().a(this);
    }

    @Override // com.kwad.components.ad.reward.c.g
    public final void a(PlayableSource playableSource, com.kwad.components.ad.reward.c.k kVar) {
        k kVar2;
        m mVar;
        this.j = true;
        int i = this.h;
        if (i == 1 && (mVar = this.e) != null) {
            mVar.e();
        } else if (i != 2 || (kVar2 = this.f) == null) {
        } else {
            kVar2.d();
        }
    }

    @Override // com.kwad.components.core.webview.jshandler.u.b
    public final void a(u.a aVar) {
        a aVar2;
        boolean a2 = aVar.a();
        this.f2198b = a2;
        if (!a2 || (aVar2 = this.d) == null) {
            return;
        }
        a(aVar2.c, this.d.f2200b, false);
    }

    @Override // com.kwad.components.ad.reward.c.g
    public final void d() {
        this.j = false;
        a aVar = this.d;
        if (aVar == null || this.h != 2) {
            return;
        }
        a(aVar.c, this.d.f2200b, true);
    }

    @Override // com.kwad.components.ad.reward.c.f
    public final void d_() {
        RewardActionBarControl.ShowActionBarResult b2 = this.f2092a.m.b();
        if (b2 != null) {
            b2.equals(RewardActionBarControl.ShowActionBarResult.SHOW_NATIVE_PLAYABLE_PORTRAIT);
        }
        if (this.g == null || this.f2092a.k()) {
            return;
        }
        if (i()) {
            this.g.a(PlayableSource.PLAY_FINISHED_NORMAL);
        } else {
            this.g.d();
        }
    }

    @Override // com.kwad.components.ad.reward.c.g
    public final void e() {
    }

    public final boolean g() {
        boolean n = this.f2092a.n();
        if (!this.j || n) {
            return false;
        }
        com.kwad.components.ad.reward.b.a().b();
        this.j = false;
        return true;
    }

    public final boolean h() {
        return this.j;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2092a.b(this);
        if (this.f2092a.l != null) {
            this.f2092a.l.b(this);
        }
        if (this.d != null) {
            this.f2092a.j.b(this.d);
        }
        com.kwad.components.ad.reward.b.a().b(this);
    }
}
