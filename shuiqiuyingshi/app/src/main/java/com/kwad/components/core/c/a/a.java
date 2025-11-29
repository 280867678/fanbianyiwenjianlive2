package com.kwad.components.core.c.a;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.AdWebViewVideoActivityProxy;
import com.kwad.sdk.core.report.u;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: com.kwad.components.core.c.a.a$a */
    /* loaded from: classes6.dex */
    public static class C0278a {

        /* renamed from: a */
        private final Context f2520a;

        /* renamed from: b */
        private boolean f2521b;
        private boolean c;
        private AdTemplate d;
        private b e;
        private com.kwad.components.core.c.a.b f;
        private boolean g;
        private long h;
        private int i;
        private boolean j;
        private boolean k;
        private u.b l;
        private JSONObject m;
        private boolean n = false;
        private boolean o;
        private int p;
        private int q;

        public C0278a(Context context) {
            this.f2520a = context;
        }

        public final Context a() {
            return this.f2520a;
        }

        public final C0278a a(int i) {
            this.i = i;
            return this;
        }

        public final C0278a a(long j) {
            this.h = j;
            return this;
        }

        public final C0278a a(b bVar) {
            this.e = bVar;
            return this;
        }

        public final C0278a a(com.kwad.components.core.c.a.b bVar) {
            this.f = bVar;
            return this;
        }

        public final C0278a a(u.b bVar) {
            this.l = bVar;
            return this;
        }

        public final C0278a a(AdTemplate adTemplate) {
            this.d = adTemplate;
            return this;
        }

        public final C0278a a(JSONObject jSONObject) {
            this.m = jSONObject;
            return this;
        }

        public final C0278a a(boolean z) {
            this.g = z;
            return this;
        }

        public final C0278a b(int i) {
            this.p = i;
            return this;
        }

        public final C0278a b(boolean z) {
            this.j = z;
            return this;
        }

        public final AdTemplate b() {
            return this.d;
        }

        public final C0278a c(int i) {
            this.q = i;
            return this;
        }

        public final C0278a c(boolean z) {
            this.k = z;
            return this;
        }

        public final b c() {
            return this.e;
        }

        public final C0278a d(boolean z) {
            this.n = z;
            return this;
        }

        public final com.kwad.components.core.c.a.b d() {
            return this.f;
        }

        public final C0278a e(boolean z) {
            this.c = z;
            return this;
        }

        public final boolean e() {
            return this.g;
        }

        public final long f() {
            return this.h;
        }

        public final C0278a f(boolean z) {
            this.f2521b = z;
            return this;
        }

        public final C0278a g(boolean z) {
            this.o = z;
            return this;
        }

        public final boolean g() {
            return this.j;
        }

        public final int h() {
            return this.i;
        }

        public final boolean i() {
            return this.k;
        }

        public final u.b j() {
            return this.l;
        }

        public final boolean k() {
            return this.n;
        }

        public final JSONObject l() {
            return this.m;
        }

        public final boolean m() {
            return this.c;
        }

        public final boolean n() {
            return this.f2521b;
        }

        public final boolean o() {
            return this.o;
        }

        public final int p() {
            return this.p;
        }

        public final int q() {
            return this.q;
        }
    }

    /* loaded from: classes6.dex */
    public interface b {
        void a();
    }

    public static int a(Context context, AdTemplate adTemplate, b bVar, com.kwad.components.core.c.a.b bVar2, boolean z, boolean z2) {
        AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
        com.kwad.sdk.components.c.a(com.kwad.components.kwai.kwai.a.class);
        if (c.a(new C0278a(context).a(adTemplate), 1) == 1) {
            bVar.a();
            return 0;
        } else if (!com.kwad.sdk.core.response.a.a.I(i)) {
            bVar.a();
            if (com.kwad.sdk.utils.d.a(context, com.kwad.sdk.core.response.a.a.be(i), com.kwad.sdk.core.response.a.a.C(i))) {
                com.kwad.sdk.core.report.a.f(adTemplate, 0);
            } else {
                AdWebViewActivityProxy.launch(context, adTemplate);
            }
            return 0;
        } else if (bVar2 == null) {
            return 0;
        } else {
            int a2 = bVar2.a(new C0278a(context).a(z).a(adTemplate).b(z2).d(false));
            if (i.status != 2 && i.status != 3) {
                bVar.a();
            }
            return a2;
        }
    }

    public static int a(C0278a c0278a) {
        if (c0278a.n()) {
            a(c0278a.a(), c0278a.b(), c0278a.c(), c0278a.d(), c0278a.g, c0278a.g());
            return 0;
        } else if (b(c0278a)) {
            return 0;
        } else {
            AdInfo i = com.kwad.sdk.core.response.a.d.i(c0278a.b());
            com.kwad.sdk.components.c.a(com.kwad.components.kwai.kwai.a.class);
            if (c.a(c0278a, 1) == 1) {
                if (com.kwad.sdk.core.response.a.a.bb(i)) {
                    com.kwad.sdk.core.report.a.h(c0278a.b(), (int) Math.ceil(((float) c0278a.f()) / 1000.0f));
                }
                e(c0278a);
                return 0;
            } else if (d.a(c0278a.a(), c0278a.b())) {
                e(c0278a);
                return 0;
            } else if (c0278a.m() && (!com.kwad.sdk.core.response.a.a.I(i) || i(c0278a))) {
                e(c0278a);
                h(c0278a);
                return 0;
            } else if (!com.kwad.sdk.core.response.a.a.I(i)) {
                if (c0278a.b().isWebViewDownload) {
                    return g(c0278a);
                }
                boolean a2 = com.kwad.sdk.utils.d.a(c0278a.a(), com.kwad.sdk.core.response.a.a.be(i), com.kwad.sdk.core.response.a.a.C(i));
                e(c0278a);
                if (a2) {
                    com.kwad.sdk.core.report.a.f(c0278a.b(), 0);
                    return 0;
                }
                AdWebViewActivityProxy.launch(c0278a.a(), c0278a.b());
                return 0;
            } else {
                if (com.kwad.sdk.core.response.a.a.I(i)) {
                    if (c0278a.q() == 2 || c0278a.q() == 1) {
                        c0278a.d(false);
                        e(c0278a);
                    } else {
                        e(c0278a);
                        if (!c(c0278a)) {
                            c0278a.d(true);
                        }
                    }
                    return g(c0278a);
                }
                return 0;
            }
        }
    }

    private static boolean b(C0278a c0278a) {
        return com.kwad.sdk.core.response.a.a.I(com.kwad.sdk.core.response.a.d.i(c0278a.b())) ? !c0278a.o() && com.kwad.components.core.c.a.b.b(c0278a) == 3 : d(c0278a) == 1;
    }

    private static boolean c(C0278a c0278a) {
        AdTemplate b2 = c0278a.b();
        AdInfo i = com.kwad.sdk.core.response.a.d.i(b2);
        if (!c0278a.m() || !com.kwad.sdk.core.response.a.a.a(i, com.kwad.sdk.core.config.d.x()) || TextUtils.isEmpty(com.kwad.sdk.core.response.a.a.N(i)) || AdWebViewVideoActivityProxy.showingAdWebViewVideoActivity || c0278a.d().d()) {
            return false;
        }
        AdWebViewVideoActivityProxy.launch(c0278a.a(), b2);
        return true;
    }

    private static int d(C0278a c0278a) {
        AdInfo i = com.kwad.sdk.core.response.a.d.i(c0278a.b());
        if (i.unDownloadConf.unDownloadRegionConf != null) {
            int h = c0278a.h();
            return h != 2 ? h != 3 ? i.unDownloadConf.unDownloadRegionConf.actionBarType : i.unDownloadConf.unDownloadRegionConf.materialJumpType : i.unDownloadConf.unDownloadRegionConf.describeBarType;
        }
        return 0;
    }

    private static void e(C0278a c0278a) {
        f(c0278a);
        if (c0278a.c() != null) {
            c0278a.c().a();
        }
    }

    private static void f(C0278a c0278a) {
        if (c0278a.i()) {
            com.kwad.sdk.core.report.a.a(c0278a.d, c0278a.l, c0278a.l());
        }
    }

    private static int g(C0278a c0278a) {
        com.kwad.components.core.c.a.b d = c0278a.d();
        if (d == null) {
            d = new com.kwad.components.core.c.a.b(c0278a.d);
            c0278a.a(d);
        }
        return d.a(c0278a);
    }

    private static void h(C0278a c0278a) {
        AdTemplate b2 = c0278a.b();
        Context a2 = c0278a.a();
        AdInfo i = com.kwad.sdk.core.response.a.d.i(b2);
        if (com.kwad.sdk.utils.d.a(a2, com.kwad.sdk.core.response.a.a.be(i), com.kwad.sdk.core.response.a.a.C(i))) {
            com.kwad.sdk.core.report.a.f(b2, 0);
        } else if (i(c0278a)) {
            AdWebViewActivityProxy.launch(a2, b2, 4);
        } else if (!com.kwad.sdk.core.response.a.a.a(i, com.kwad.sdk.core.config.d.x()) || b2.mAdWebVideoPageShowing) {
            AdWebViewActivityProxy.launch(a2, b2, 0);
        } else {
            AdWebViewVideoActivityProxy.launch(a2, b2);
        }
    }

    private static boolean i(C0278a c0278a) {
        AdTemplate b2 = c0278a.b();
        return com.kwad.sdk.core.response.a.b.o(b2) && !b2.interactLandingPageShowing;
    }
}
