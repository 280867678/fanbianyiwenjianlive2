package com.kwad.components.ad.reward.presenter;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import com.kwad.components.ad.reward.m;
import com.kwad.sdk.core.report.u;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.az;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a */
    private static int f2165a;

    /* renamed from: b */
    private static long f2166b;

    /* loaded from: classes6.dex */
    public interface a {
        boolean g();
    }

    /* loaded from: classes6.dex */
    public interface b extends a {
        void c_();
    }

    public static void a(com.kwad.components.ad.reward.l lVar) {
        com.kwad.sdk.core.d.b.a("openAppMarket", "tryOpenAppMarket");
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - f2166b < 300) {
            com.kwad.sdk.core.d.b.a("openAppMarket", "连续点击");
            return;
        }
        f2166b = elapsedRealtime;
        if (a("openAppMarket")) {
            return;
        }
        AdTemplate adTemplate = lVar.g;
        Context context = lVar.M;
        AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
        if (a("openAppMarket", adTemplate, i)) {
            return;
        }
        String be = com.kwad.sdk.core.response.a.a.be(i);
        com.kwad.sdk.core.d.b.c("openAppMarket", "tryOpenMiAppStore url：" + be);
        if (!com.kwad.sdk.utils.d.a(context, be, adTemplate)) {
            com.kwad.sdk.core.d.b.c("openAppMarket", "tryOpenMiAppStore failed");
            return;
        }
        com.kwad.sdk.core.report.a.a(adTemplate, 2);
        com.kwad.sdk.core.report.a.a(adTemplate, 1, 8);
        f2165a++;
    }

    private static void a(final com.kwad.components.ad.reward.l lVar, final m.b bVar) {
        String str;
        final com.kwad.components.ad.reward.h.a aVar = lVar.j;
        final AdTemplate adTemplate = lVar.g;
        AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
        final JSONObject jSONObject = lVar.e;
        long o = com.kwad.sdk.core.response.a.a.o(i);
        if (o <= 0 || com.kwad.sdk.core.response.a.a.c(i) <= o) {
            str = "观看完整视频即可获取奖励";
        } else {
            str = "观看视频" + o + "s即可获取奖励";
        }
        final m.c a2 = com.kwad.components.ad.reward.m.a(lVar, str);
        com.kwad.components.ad.reward.l.a(lVar, a2, new m.b() { // from class: com.kwad.components.ad.reward.presenter.e.4
            @Override // com.kwad.components.ad.reward.m.b, com.kwad.components.ad.reward.e
            public final void a() {
                aVar.c();
                if (a2.a() == 0) {
                    com.kwad.sdk.core.report.a.i(adTemplate, jSONObject);
                } else {
                    com.kwad.sdk.core.report.a.c(adTemplate, 149, jSONObject);
                }
            }

            @Override // com.kwad.components.ad.reward.m.b, com.kwad.components.ad.reward.m.a
            public final void a(int i2, int i3) {
                super.a(i2, i3);
                com.kwad.components.ad.reward.l lVar2 = lVar;
                lVar2.a(lVar2.M, i2, i3);
            }

            @Override // com.kwad.components.ad.reward.m.b, com.kwad.components.ad.reward.e
            public final void a(boolean z) {
                if (!z) {
                    com.kwad.sdk.core.report.a.k(adTemplate, 151);
                }
                m.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.a(z);
                }
            }

            @Override // com.kwad.components.ad.reward.m.b, com.kwad.components.ad.reward.e
            public final void b() {
                aVar.b();
                if (a2.a() == 1 || a2.a() == 2 || a2.a() == 5 || a2.a() == 8) {
                    com.kwad.sdk.core.report.a.k(adTemplate, 150);
                } else {
                    com.kwad.sdk.core.report.a.j(adTemplate, jSONObject);
                }
            }

            @Override // com.kwad.components.ad.reward.m.b, com.kwad.components.ad.reward.m.a
            public final void c() {
                super.c();
                com.kwad.sdk.core.report.a.k(adTemplate, 150);
                com.kwad.components.ad.reward.l lVar2 = lVar;
                lVar2.a(lVar2.M, 156, 1);
            }

            @Override // com.kwad.components.ad.reward.m.b, com.kwad.components.ad.reward.m.a
            public final void d() {
                super.d();
                com.kwad.sdk.core.report.a.k(adTemplate, 150);
                com.kwad.components.ad.reward.l lVar2 = lVar;
                lVar2.a(lVar2.M, 156, 1);
            }
        });
    }

    public static void a(com.kwad.components.ad.reward.l lVar, b bVar) {
        if (com.kwad.components.ad.reward.q.a(lVar.g) && bVar != null && bVar.g()) {
            return;
        }
        b(lVar.L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ba, code lost:
        r11 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(final com.kwad.components.ad.reward.l lVar, boolean z, a aVar) {
        AdTemplate adTemplate = lVar.g;
        final AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
        if (!lVar.t) {
            lVar.f2032b.b();
            if (com.kwad.sdk.core.response.a.a.aw(i)) {
                lVar.a();
                b(lVar.L);
                return;
            } else if (lVar.u) {
                f(lVar);
                return;
            } else {
                com.kwad.sdk.core.report.a.h(adTemplate, lVar.e);
                lVar.j.e();
                lVar.c();
                a(lVar);
                return;
            }
        }
        e(lVar);
        boolean z2 = false;
        boolean z3 = !lVar.w && a(lVar.g);
        if (b(adTemplate) || c(adTemplate) || lVar.F < com.kwad.sdk.core.response.a.a.r(i)) {
            boolean z4 = lVar.n() ? false : false;
            if (!z3) {
                if (com.kwad.sdk.core.response.a.a.ax(i)) {
                    lVar.a();
                    b(lVar.L);
                    return;
                }
                f(lVar);
                com.kwad.components.ad.reward.o.a(lVar);
                return;
            }
            if (z4 && aVar != null && aVar.g()) {
                z2 = true;
            }
            if (z2) {
                return;
            }
            a(lVar, new m.b() { // from class: com.kwad.components.ad.reward.presenter.e.1
                @Override // com.kwad.components.ad.reward.m.b, com.kwad.components.ad.reward.e
                public final void a(boolean z5) {
                    super.a(z5);
                    if (lVar.A || com.kwad.components.ad.reward.kwai.b.d(i)) {
                        e.b(lVar.L);
                    } else if (com.kwad.sdk.core.response.a.a.ax(i)) {
                        lVar.a();
                        e.b(lVar.L);
                    } else {
                        e.f(lVar);
                        com.kwad.components.ad.reward.o.a(lVar);
                    }
                }
            });
        } else if (lVar.A) {
            b(lVar.L);
        } else if (!lVar.G && lVar.F < com.kwad.sdk.core.response.a.a.r(i)) {
            if (!z) {
                return;
            }
            b(lVar.L);
        } else {
            if (lVar.G) {
                lVar.a(2);
            } else {
                lVar.a(1);
            }
            j(lVar);
            if (com.kwad.sdk.core.response.a.a.ax(i)) {
                lVar.a();
                b(lVar.L);
                return;
            }
            f(lVar);
            com.kwad.components.ad.reward.o.a(lVar);
        }
    }

    private static boolean a(AdTemplate adTemplate) {
        return com.kwad.sdk.core.response.a.a.s(com.kwad.sdk.core.response.a.d.i(adTemplate));
    }

    private static boolean a(String str) {
        if (!com.kwad.components.ad.reward.kwai.b.n()) {
            com.kwad.sdk.core.d.b.e(str, "isEnable false");
            return true;
        }
        int m = com.kwad.components.ad.reward.kwai.b.m();
        com.kwad.sdk.core.d.b.a(str, "JumpDirectMaxCount " + m);
        if (m <= 0) {
            return true;
        }
        if (f2165a < m) {
            return false;
        }
        com.kwad.sdk.core.d.b.a(str, "has JumpDirect times " + f2165a);
        return true;
    }

    private static boolean a(String str, AdTemplate adTemplate, AdInfo adInfo) {
        String str2;
        if (com.kwad.sdk.core.response.a.a.ar(adInfo)) {
            str2 = "is playable return";
        } else if (!com.kwad.sdk.core.response.a.a.I(adInfo)) {
            str2 = "is not Download type";
        } else if (adTemplate.mPlayAgain != null) {
            str2 = "is playAgain return";
        } else if (com.kwad.sdk.core.response.a.d.a(adTemplate, com.kwad.components.ad.reward.kwai.b.d(adInfo))) {
            str2 = "isRewardLaunchAppTask";
        } else if (!com.kwad.sdk.core.response.a.b.n(adInfo)) {
            return false;
        } else {
            str2 = "is Aggregation return";
        }
        com.kwad.sdk.core.d.b.c(str, str2);
        return true;
    }

    public static void b(Activity activity) {
        if (activity == null) {
            return;
        }
        activity.finish();
    }

    public static void b(com.kwad.components.ad.reward.l lVar, b bVar) {
        AdTemplate adTemplate = lVar.g;
        AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
        boolean a2 = com.kwad.components.ad.reward.q.a(adTemplate);
        if (lVar.t) {
            int d = lVar.d();
            boolean z = true;
            if (!b(adTemplate) && !c(adTemplate)) {
                if (com.kwad.sdk.core.response.a.b.A(lVar.g) && lVar.g.mPlayAgain != null && !lVar.h() && lVar.w && d == 2) {
                    if (bVar == null) {
                        return;
                    }
                    bVar.c_();
                    return;
                }
                if (lVar.G || lVar.F >= com.kwad.sdk.core.response.a.a.r(i)) {
                    j(lVar);
                }
                i(lVar);
                if (!a2 || bVar == null || !bVar.g()) {
                    z = false;
                }
                if (z) {
                    return;
                }
                b(lVar.L);
                return;
            }
            e(lVar);
            if (lVar.w || !a(lVar.g) || lVar.v) {
                z = false;
            }
            if (z) {
                h(lVar);
                return;
            }
        }
        i(lVar);
        b(lVar.L);
    }

    private static boolean b(AdTemplate adTemplate) {
        return com.kwad.sdk.core.response.a.d.a(adTemplate, com.kwad.components.ad.reward.kwai.b.d(com.kwad.sdk.core.response.a.d.i(adTemplate)));
    }

    private static boolean c(AdTemplate adTemplate) {
        return com.kwad.sdk.core.response.a.d.q(adTemplate);
    }

    private static void e(com.kwad.components.ad.reward.l lVar) {
        int i = 0;
        int i2 = lVar.E != 0 ? (int) (lVar.E / 1000) : 0;
        if (lVar.F != 0) {
            i = (int) (lVar.F / 1000);
        }
        u.b bVar = new u.b();
        bVar.e = 69;
        bVar.t = i2;
        bVar.u = i;
        com.kwad.sdk.core.report.a.b(lVar.g, 141, bVar, lVar.e);
    }

    public static void f(final com.kwad.components.ad.reward.l lVar) {
        int i = lVar.F != 0 ? (int) (lVar.F / 1000) : 0;
        lVar.v = true;
        com.kwad.sdk.core.report.a.b(lVar.g, com.kwad.sdk.core.response.a.a.p(com.kwad.sdk.core.response.a.d.i(lVar.g)), i);
        if (g.a(lVar)) {
            az.a(new Runnable() { // from class: com.kwad.components.ad.reward.presenter.e.2
                @Override // java.lang.Runnable
                public final void run() {
                    e.g(lVar);
                }
            }, 200L);
        } else {
            g(lVar);
        }
    }

    public static void g(com.kwad.components.ad.reward.l lVar) {
        lVar.j.d();
    }

    private static void h(final com.kwad.components.ad.reward.l lVar) {
        final AdTemplate adTemplate = lVar.g;
        com.kwad.components.ad.reward.l.a(lVar, com.kwad.components.ad.reward.m.a(lVar, (String) null), new m.b() { // from class: com.kwad.components.ad.reward.presenter.e.3
            @Override // com.kwad.components.ad.reward.m.b, com.kwad.components.ad.reward.e
            public final void a() {
                com.kwad.sdk.core.report.a.c(adTemplate, 149, lVar.e);
            }

            @Override // com.kwad.components.ad.reward.m.b, com.kwad.components.ad.reward.e
            public final void a(boolean z) {
                if (!z) {
                    com.kwad.sdk.core.report.a.k(adTemplate, 151);
                }
                e.i(lVar);
                e.b(lVar.L);
            }

            @Override // com.kwad.components.ad.reward.m.b, com.kwad.components.ad.reward.e
            public final void b() {
                com.kwad.sdk.core.report.a.k(adTemplate, 150);
            }
        });
    }

    public static void i(com.kwad.components.ad.reward.l lVar) {
        lVar.f2032b.a(false);
    }

    private static void j(com.kwad.components.ad.reward.l lVar) {
        lVar.f2032b.e();
    }
}
