package com.kwad.components.ad.reward;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.kwad.components.ad.reward.KSRewardVideoActivityProxy;
import com.kwad.components.ad.reward.f.kwai.d;
import com.kwad.components.ad.reward.m;
import com.kwad.components.ad.reward.p;
import com.kwad.components.ad.reward.presenter.e;
import com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.utils.az;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class l extends com.kwad.components.core.g.a {
    public com.kwad.components.ad.reward.g.a.a B;
    public com.kwad.components.ad.reward.g.kwai.a C;
    public int D;
    public long E;
    public long F;
    public boolean G;
    public boolean H;
    public m I;
    private com.kwad.components.ad.reward.e.c O;
    private com.kwad.components.core.webview.b.a.a P;
    private e.a Q;
    private e.b R;

    /* renamed from: a */
    public long f2031a;
    private com.kwad.components.ad.reward.f.kwai.d ac;
    private com.kwad.components.ad.reward.f.kwai.d ad;

    /* renamed from: b */
    public com.kwad.components.ad.reward.c.a f2032b;
    public com.kwad.components.ad.reward.c.c c;
    public KsVideoPlayConfig d;
    public JSONObject e;
    public int f;
    public AdTemplate g;
    public AdBaseFrameLayout h;
    public DetailVideoView i;
    public com.kwad.components.ad.reward.h.a j;
    public com.kwad.components.core.c.a.b k;
    public com.kwad.components.core.playable.a l;
    public RewardActionBarControl m;
    public com.kwad.components.ad.h.b n;
    public com.kwad.components.ad.h.b o;
    public com.kwad.components.ad.h.a p;
    public i q;
    public boolean t;
    private Set<com.kwad.components.ad.reward.c.f> N = new HashSet();
    public Set<com.kwad.components.ad.reward.c.e> r = new HashSet();
    public Set<com.kwad.components.ad.reward.c.d> s = new HashSet();
    private boolean S = false;
    public boolean u = false;
    private boolean T = false;
    public boolean v = false;
    public boolean w = false;
    public boolean x = false;
    public List<Integer> y = new ArrayList();
    public boolean z = false;
    private PlayableSource U = null;
    private boolean V = false;
    private Handler W = new Handler(Looper.getMainLooper());
    public boolean A = false;
    private int X = 2;
    private boolean Y = false;
    private boolean Z = false;
    private boolean aa = false;
    private boolean ab = false;

    public static long a(long j, AdInfo adInfo) {
        return Math.min(com.kwad.sdk.core.response.a.a.r(adInfo), j);
    }

    public static com.kwad.components.ad.reward.b.b a(List<com.kwad.components.ad.reward.b.b> list, long j) {
        if (j >= 0 && list != null) {
            for (com.kwad.components.ad.reward.b.b bVar : list) {
                if (com.kwad.sdk.core.response.a.d.t(bVar.b()) == j) {
                    return bVar;
                }
            }
        }
        return null;
    }

    public void a(int i, com.kwad.sdk.core.report.f fVar) {
        if (fVar == null) {
            fVar = new com.kwad.sdk.core.report.f();
        }
        fVar.a(i);
        fVar.a(this.h.getTouchCoords());
        com.kwad.sdk.core.report.a.a(this.g, fVar.a(), this.e);
        this.f2032b.a();
    }

    public static void a(l lVar, final Activity activity, final AdTemplate adTemplate, final p.b bVar) {
        com.kwad.components.ad.reward.f.kwai.d p = lVar.p();
        if (p != null) {
            com.kwad.components.ad.reward.f.kwai.d.a(p, lVar.L, lVar.j.i(), bVar, new d.a() { // from class: com.kwad.components.ad.reward.l.6
                @Override // com.kwad.components.ad.reward.f.kwai.d.a
                public final boolean a() {
                    p.a(activity, adTemplate, bVar);
                    return true;
                }
            });
        } else {
            p.a(activity, adTemplate, bVar);
        }
    }

    public static void a(l lVar, final m.c cVar, final m.a aVar) {
        com.kwad.components.ad.reward.f.kwai.d o = lVar.o();
        if (o != null) {
            com.kwad.components.ad.reward.f.kwai.d.a(o, lVar.L, lVar.j.i(), aVar, new d.a() { // from class: com.kwad.components.ad.reward.l.5
                {
                    l.this = lVar;
                }

                @Override // com.kwad.components.ad.reward.f.kwai.d.a
                public final boolean a() {
                    l.c(l.this, cVar, aVar);
                    return true;
                }
            });
        } else {
            c(lVar, cVar, aVar);
        }
    }

    public static boolean a(l lVar) {
        boolean z = false;
        if (!com.kwad.sdk.core.config.d.C()) {
            return false;
        }
        AdInfo i = com.kwad.sdk.core.response.a.d.i(lVar.g);
        boolean z2 = !com.kwad.sdk.core.response.a.a.aV(i) && !(com.kwad.sdk.core.response.a.a.ar(i) && com.kwad.components.ad.reward.kwai.b.i()) && !com.kwad.sdk.core.response.a.d.v(lVar.g);
        lVar.u = z2 && !lVar.ab;
        if (z2 && !lVar.ab) {
            z = true;
        }
        lVar.c(z);
        return z2;
    }

    public static boolean a(AdTemplate adTemplate) {
        return com.kwad.sdk.core.response.a.d.a(adTemplate, com.kwad.components.ad.reward.kwai.b.d(com.kwad.sdk.core.response.a.d.i(adTemplate)));
    }

    public static boolean b(l lVar) {
        boolean z = false;
        if (!com.kwad.sdk.core.config.d.C()) {
            return false;
        }
        AdInfo i = com.kwad.sdk.core.response.a.d.i(lVar.g);
        boolean z2 = com.kwad.components.ad.reward.kwai.b.c(i) || (!com.kwad.components.ad.reward.kwai.b.b(i) && !com.kwad.sdk.core.response.a.d.w(lVar.g) && !com.kwad.sdk.core.response.a.a.aV(i));
        if (z2 && !lVar.ab) {
            z = true;
        }
        lVar.u = z;
        return z2;
    }

    public static boolean b(AdTemplate adTemplate) {
        return com.kwad.sdk.core.response.a.d.q(adTemplate);
    }

    public static void c(l lVar, m.c cVar, m.a aVar) {
        if (d(lVar)) {
            return;
        }
        m.a(lVar.L, lVar.g, cVar, aVar);
    }

    public static boolean c(l lVar) {
        if (com.kwad.sdk.core.config.d.C() && !lVar.aa) {
            AdInfo i = com.kwad.sdk.core.response.a.d.i(lVar.g);
            boolean z = com.kwad.components.ad.reward.kwai.b.c(i) || (!com.kwad.components.ad.reward.kwai.b.b(i) && !com.kwad.sdk.core.response.a.a.aV(i) && !(com.kwad.sdk.core.response.a.a.ar(i) && com.kwad.components.ad.reward.kwai.b.i()) && !com.kwad.sdk.core.response.a.d.w(lVar.g) && !com.kwad.sdk.core.response.a.a.b(lVar.g));
            return com.kwad.sdk.core.response.a.b.a(lVar.M, lVar.g) ? z : !a(lVar.g) && !b(lVar.g) && z;
        }
        return false;
    }

    public static boolean c(AdTemplate adTemplate) {
        return a(adTemplate) || b(adTemplate);
    }

    public static boolean d(l lVar) {
        m mVar = lVar.I;
        return mVar != null && mVar.a();
    }

    private void q() {
        this.J.clear();
        this.N.clear();
        this.s.clear();
        com.kwad.components.core.c.a.b bVar = this.k;
        if (bVar != null) {
            bVar.i();
        }
        com.kwad.components.ad.h.b bVar2 = this.n;
        if (bVar2 != null) {
            bVar2.h();
        }
        i iVar = this.q;
        if (iVar != null) {
            iVar.h();
        }
        Set<com.kwad.components.ad.reward.c.e> set = this.r;
        if (set != null) {
            set.clear();
        }
    }

    private static boolean r() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public void s() {
        for (com.kwad.components.ad.reward.c.f fVar : this.N) {
            fVar.d_();
        }
    }

    @Override // com.kwad.components.core.g.a, com.kwad.sdk.mvp.a
    public final void a() {
        q();
        com.kwad.components.ad.reward.h.a aVar = this.j;
        if (aVar != null) {
            aVar.e();
        }
    }

    public final void a(int i) {
        this.X = i;
    }

    public final void a(long j, long j2, int i) {
        for (com.kwad.components.ad.reward.c.e eVar : this.r) {
            eVar.a();
        }
    }

    public final void a(Context context, int i, int i2) {
        b(context, i, i2);
    }

    public final void a(Context context, int i, int i2, long j) {
        a(context, 40, 1, j, false, null);
    }

    public final void a(Context context, final int i, int i2, long j, boolean z, final com.kwad.sdk.core.report.f fVar) {
        com.kwad.components.core.c.a.a.a(new a.C0278a(context).a(this.g).a(this.k).a(false).a(i2).a(j).a(new a.b() { // from class: com.kwad.components.ad.reward.l.2
            {
                l.this = this;
            }

            @Override // com.kwad.components.core.c.a.a.b
            public final void a() {
                l.this.a(i, fVar);
            }
        }));
    }

    public final void a(final com.kwad.components.ad.reward.b.b bVar) {
        final com.kwad.components.ad.reward.b.c b2 = KSRewardVideoActivityProxy.a.b();
        az.a(new Runnable() { // from class: com.kwad.components.ad.reward.l.3
            {
                l.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.kwad.components.ad.reward.b.c cVar = b2;
                if (cVar != null) {
                    cVar.a(bVar);
                }
            }
        });
    }

    public final void a(com.kwad.components.ad.reward.c.d dVar) {
        this.s.add(dVar);
    }

    public final void a(com.kwad.components.ad.reward.c.f fVar) {
        this.N.add(fVar);
    }

    public final void a(com.kwad.components.ad.reward.e.c cVar) {
        this.O = cVar;
    }

    public final void a(com.kwad.components.ad.reward.f.kwai.d dVar) {
        this.ac = dVar;
    }

    public final void a(e.a aVar) {
        this.Q = aVar;
    }

    public final void a(e.b bVar) {
        this.R = bVar;
    }

    public final void a(PlayableSource playableSource) {
        this.U = playableSource;
    }

    public final void a(com.kwad.components.core.webview.b.a.a aVar) {
        this.P = aVar;
    }

    public final void a(String str) {
        if ("ksad-video-bottom-card-v2".equals(str)) {
            this.aa = true;
        } else if ("ksad-video-top-bar".equals(str)) {
            this.ab = true;
        }
        for (com.kwad.components.ad.reward.c.d dVar : this.s) {
            dVar.a(str);
        }
    }

    public final void a(boolean z) {
        this.Z = z;
    }

    public final void b() {
        q();
        com.kwad.components.ad.reward.h.a aVar = this.j;
        if (aVar != null) {
            aVar.f();
        }
    }

    public final void b(Context context, int i, int i2) {
        a(context, i, i2, 0L, false, null);
    }

    public final void b(final com.kwad.components.ad.reward.b.b bVar) {
        final com.kwad.components.ad.reward.b.c b2 = KSRewardVideoActivityProxy.a.b();
        az.a(new Runnable() { // from class: com.kwad.components.ad.reward.l.4
            {
                l.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.kwad.components.ad.reward.b.c cVar = b2;
                if (cVar != null) {
                    cVar.b(bVar);
                }
            }
        });
    }

    public final void b(com.kwad.components.ad.reward.c.d dVar) {
        this.s.remove(dVar);
    }

    public final void b(com.kwad.components.ad.reward.c.f fVar) {
        this.N.remove(fVar);
    }

    public final void b(com.kwad.components.ad.reward.f.kwai.d dVar) {
        this.ad = dVar;
    }

    public final void b(boolean z) {
        this.S = true;
    }

    public final void c() {
        if (r()) {
            s();
        } else {
            this.W.post(new Runnable() { // from class: com.kwad.components.ad.reward.l.1
                {
                    l.this = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    l.this.s();
                }
            });
        }
    }

    public final void c(boolean z) {
        this.T = z;
    }

    public final int d() {
        return this.X;
    }

    public final void d(boolean z) {
        this.V = true;
    }

    public final void e() {
        com.kwad.components.ad.reward.e.c cVar = this.O;
        if (cVar == null) {
            return;
        }
        cVar.onPlayAgainClick();
    }

    public final void e(boolean z) {
        this.Y = true;
    }

    public final boolean f() {
        return this.Z;
    }

    public final void g() {
        com.kwad.components.core.webview.b.a.a aVar = this.P;
        if (aVar == null) {
            return;
        }
        aVar.a();
    }

    public final boolean h() {
        return this.S;
    }

    public final boolean i() {
        return this.T;
    }

    public final PlayableSource j() {
        return this.U;
    }

    public final boolean k() {
        return this.V;
    }

    public final e.a l() {
        return this.Q;
    }

    public final e.b m() {
        return this.R;
    }

    public final boolean n() {
        return this.Y;
    }

    public final com.kwad.components.ad.reward.f.kwai.d o() {
        return this.ac;
    }

    public final com.kwad.components.ad.reward.f.kwai.d p() {
        return this.ad;
    }
}
