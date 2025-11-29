package com.kwad.components.ad.interstitial.b;

import com.kwad.components.core.video.a;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.az;

/* loaded from: classes6.dex */
public final class g extends b implements a.b {

    /* renamed from: a */
    private static long f1738a = 1000;

    /* renamed from: b */
    private c f1739b;
    private AdTemplate c;
    private a d;
    private int e;

    /* loaded from: classes6.dex */
    class a implements Runnable {

        /* renamed from: b */
        private int f1741b;
        private boolean c;
        private boolean d;

        private a() {
            g.this = r1;
            this.f1741b = Integer.MIN_VALUE;
            this.c = false;
            this.d = false;
        }

        /* synthetic */ a(g gVar, byte b2) {
            this();
        }

        public final void a(boolean z) {
            this.d = true;
        }

        public final void b(boolean z) {
            this.c = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.d) {
                return;
            }
            if (!this.c) {
                if (this.f1741b == Integer.MIN_VALUE) {
                    this.f1741b = g.this.e;
                }
                if (this.f1741b < 0) {
                    return;
                }
                com.kwad.sdk.core.d.b.a("InterstitialPlayablePresenter", g.this.toString() + ", this: " + toString() + " PlayableTimerRunnable run : " + this.f1741b);
                g.this.a(this.f1741b);
                this.f1741b = this.f1741b + (-1);
            }
            az.a(this, null, g.f1738a);
        }
    }

    public void a(int i) {
        if (this.f1739b.e == null) {
            return;
        }
        if (i != 0) {
            this.f1739b.e.a(true, i);
        } else if (this.f1739b.d()) {
        } else {
            this.f1739b.a(u(), this.c);
            h();
            c cVar = this.f1739b;
            cVar.a(true, cVar.l);
        }
    }

    private void h() {
        if (this.f1739b.l != null) {
            this.f1739b.l.i();
        }
        this.f1739b.c.dismiss();
        if (this.f1739b.h || this.f1739b.f1683b == null) {
            return;
        }
        this.f1739b.f1683b.onAdClosed();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        com.kwad.sdk.core.d.b.a("InterstitialPlayablePresenter", this + " onBind");
        c cVar = (c) t();
        this.f1739b = cVar;
        AdTemplate adTemplate = cVar.f1682a;
        this.c = adTemplate;
        AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
        long j = i.adInsertScreenInfo.autoCloseTime;
        if (j > 0) {
            this.e = (int) Math.min(com.kwad.components.ad.interstitial.kwai.b.a(i), j);
        } else {
            this.e = com.kwad.components.ad.interstitial.kwai.b.a(i);
        }
        if (this.f1739b.e != null) {
            this.f1739b.e.a(true, -1);
        }
        if (!com.kwad.sdk.core.response.a.a.W(i)) {
            a aVar = new a(this, (byte) 0);
            this.d = aVar;
            az.a(aVar, null, 1000L);
            return;
        }
        this.e = (int) Math.min(this.e, com.kwad.sdk.core.response.a.a.c(i));
        this.d = null;
        this.f1739b.a(this);
    }

    @Override // com.kwad.components.core.video.a.b
    public final void a(long j) {
        a(this.e - ((int) (j / 1000)));
    }

    @Override // com.kwad.components.ad.interstitial.b.b
    public final void d() {
        super.d();
        a aVar = this.d;
        if (aVar != null) {
            aVar.b(false);
        }
    }

    @Override // com.kwad.components.ad.interstitial.b.b
    public final void e() {
        super.e();
        a aVar = this.d;
        if (aVar != null) {
            aVar.b(true);
        }
    }

    @Override // com.kwad.components.core.video.a.b
    public final void f_() {
    }

    @Override // com.kwad.components.core.video.a.b
    public final void g_() {
    }

    @Override // com.kwad.components.core.video.a.b
    public final void h_() {
        if (!this.f1739b.d()) {
            this.f1739b.a(u(), this.c);
            h();
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        com.kwad.sdk.core.d.b.a("InterstitialPlayablePresenter", this + " onUnbind");
        this.f1739b.b(this);
        a aVar = this.d;
        if (aVar != null) {
            aVar.a(true);
            az.b(this.d);
            this.d = null;
        }
    }
}
