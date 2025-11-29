package com.kwad.components.ad.reward.presenter.kwai;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.kwad.components.ad.reward.model.EcOrderCardStyle;
import com.kwad.components.core.l.c;
import com.kwad.components.core.video.e;
import com.kwad.components.core.video.g;
import com.kwad.components.core.video.h;
import com.kwad.sdk.core.report.f;
import com.kwad.sdk.core.report.u;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.List;

/* loaded from: classes6.dex */
public final class a extends com.kwad.components.ad.reward.presenter.a {

    /* renamed from: b  reason: collision with root package name */
    private AdTemplate f2189b;
    private AdInfo c;
    private List<Integer> d;
    private final e e = new e();
    private long f = 0;
    private Handler g = new Handler(Looper.getMainLooper());
    private boolean h = true;
    private volatile boolean i = false;
    private Runnable j = new Runnable() { // from class: com.kwad.components.ad.reward.presenter.kwai.a.1
        @Override // java.lang.Runnable
        public final void run() {
            if (a.this.e.c()) {
                long elapsedRealtime = SystemClock.elapsedRealtime() - a.this.e.e();
                int a2 = a.this.e.d().a();
                a.this.f2092a.a(elapsedRealtime, a.this.e.d().b(), a2);
            } else if (a.this.h) {
                a.this.f2092a.a(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, 1);
            }
            com.kwad.components.core.i.a.a().c(a.this.f2189b);
        }
    };
    private g k = new h() { // from class: com.kwad.components.ad.reward.presenter.kwai.a.2
        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a() {
            super.a();
            a.this.e.b();
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a(int i, int i2) {
            super.a(i, i2);
            com.kwad.components.ad.reward.monitor.a.a(a.this.f2092a.t, a.this.f2092a.g, a.this.f2092a.F, i, i2);
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a(long j, long j2) {
            a.this.a(j2);
            a.this.f = j2;
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void b() {
            super.b();
            a.this.e.b();
            a.this.h = false;
            if (!a.this.i) {
                a.this.i = true;
                com.kwad.components.core.i.a.a().a(a.this.f2189b, System.currentTimeMillis(), 1);
                com.kwad.components.ad.reward.monitor.a.b(a.this.f2092a.t, a.this.f2189b, a.this.f2092a.f2031a);
            }
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void c() {
            f fVar;
            super.c();
            a.this.i = false;
            EcOrderCardStyle createFromAdInfo = EcOrderCardStyle.createFromAdInfo(a.this.c);
            if (createFromAdInfo != null) {
                fVar = new f();
                u.a aVar = new u.a();
                aVar.c = String.valueOf(createFromAdInfo.getValue());
                fVar.a(aVar);
            } else {
                fVar = null;
            }
            c.a().a(a.this.f2189b, null, fVar);
            com.kwad.sdk.core.report.a.f(a.this.f2189b, a.this.f2092a.e);
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void d() {
            if (!a.this.f2092a.t || !a.this.f2092a.v) {
                com.kwad.sdk.core.report.a.g(a.this.f2189b, a.this.f2092a.e);
            }
            a.this.e.b();
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void f() {
            super.f();
            a.this.e.a();
            a.this.g.removeCallbacks(a.this.j);
            a.this.g.postDelayed(a.this.j, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void g() {
            super.g();
            a.this.e.a();
            a.this.g.removeCallbacks(a.this.j);
            a.this.g.postDelayed(a.this.j, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        int ceil = (int) Math.ceil(((float) j) / 1000.0f);
        List<Integer> list = this.d;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (Integer num : this.d) {
            if (ceil >= num.intValue()) {
                com.kwad.sdk.core.report.a.b(this.f2189b, ceil, this.f2092a.e);
                this.d.remove(num);
                return;
            }
        }
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        AdTemplate adTemplate = this.f2092a.g;
        this.f2189b = adTemplate;
        AdInfo i = d.i(adTemplate);
        this.c = i;
        this.d = com.kwad.sdk.core.response.a.a.Z(i);
        this.f2092a.j.a(this.k);
        this.g.postDelayed(this.j, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.g.removeCallbacksAndMessages(null);
        this.f2092a.j.b(this.k);
        e.a d = this.e.d();
        com.kwad.components.core.i.a.a().a(this.f2092a.g, this.f, d.b(), d.a());
    }
}
