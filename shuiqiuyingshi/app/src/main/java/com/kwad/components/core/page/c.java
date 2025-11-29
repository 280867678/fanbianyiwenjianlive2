package com.kwad.components.core.page;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kwad.components.ad.a.g;
import com.kwad.components.core.c.kwai.b;
import com.kwad.components.core.kwai.a;
import com.kwad.components.core.webview.KsAdWebView;
import com.kwad.components.core.webview.jshandler.ac;
import com.kwad.components.core.webview.jshandler.f;
import com.kwad.components.core.webview.jshandler.i;
import com.kwad.components.core.webview.jshandler.m;
import com.kwad.components.core.webview.jshandler.p;
import com.kwad.components.core.webview.jshandler.u;
import com.kwad.components.core.webview.jshandler.v;
import com.kwad.components.core.webview.jshandler.w;
import com.kwad.components.core.webview.jshandler.x;
import com.kwad.components.core.webview.jshandler.z;
import com.kwad.sdk.R;
import com.kwad.sdk.core.report.u;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class c implements u.b {
    private boolean A;
    private boolean B;
    private w C;
    private String D;

    /* renamed from: a  reason: collision with root package name */
    private Context f2680a;

    /* renamed from: b  reason: collision with root package name */
    private AdTemplate f2681b;
    private int c;
    private ViewGroup d;
    private KsAdWebView e;
    private LinearLayout f;
    private TextView g;
    private TextView h;
    private TextView i;
    private TextView j;
    private LinearLayout m;
    private TextView n;
    private ImageView o;
    private ViewGroup p;
    private com.kwad.components.core.webview.a q;
    private com.kwad.components.core.webview.a.a r;
    private com.kwad.sdk.core.webview.b s;
    private com.kwad.components.core.kwai.a u;
    private a v;
    private x w;
    private boolean y;
    private Handler k = new Handler(Looper.getMainLooper());
    private boolean l = true;
    private int x = -1;
    private boolean z = false;
    private int t = com.kwad.sdk.core.config.d.R();

    /* loaded from: classes6.dex */
    public interface a {
        void onBackBtnClicked(View view);

        void onCloseBtnClicked(View view);
    }

    /* loaded from: classes6.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final boolean f2690a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f2691b;
        private final String c;
        private final String d;

        private b(C0286c c0286c) {
            this.f2690a = c0286c.f2692a;
            this.f2691b = c0286c.f2693b;
            this.c = c0286c.d;
            this.d = c0286c.c;
        }

        /* synthetic */ b(C0286c c0286c, byte b2) {
            this(c0286c);
        }
    }

    /* renamed from: com.kwad.components.core.page.c$c  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0286c {

        /* renamed from: a  reason: collision with root package name */
        private boolean f2692a = true;

        /* renamed from: b  reason: collision with root package name */
        private boolean f2693b = true;
        private String c;
        private String d;

        public final b a() {
            return new b(this, (byte) 0);
        }

        public final C0286c a(String str) {
            this.c = str;
            return this;
        }

        public final C0286c a(boolean z) {
            this.f2692a = true;
            return this;
        }

        public final C0286c b(String str) {
            this.d = str;
            return this;
        }

        public final C0286c b(boolean z) {
            this.f2693b = false;
            return this;
        }
    }

    public c(Context context, AdTemplate adTemplate, int i, boolean z) {
        this.y = false;
        this.f2680a = context;
        this.f2681b = adTemplate;
        this.c = i;
        this.y = z;
        this.d = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.ksad_activity_ad_webview, (ViewGroup) null);
    }

    private <T extends View> T a(int i) {
        ViewGroup viewGroup = this.d;
        if (viewGroup == null) {
            return null;
        }
        return (T) viewGroup.findViewById(i);
    }

    private static void a(WebView webView) {
        webView.getSettings().setAllowFileAccess(true);
    }

    private void a(KsAdWebView ksAdWebView) {
        p();
        com.kwad.components.core.webview.a.a aVar = new com.kwad.components.core.webview.a.a(ksAdWebView, this.s);
        this.r = aVar;
        ksAdWebView.addJavascriptInterface(aVar, "KwaiAdForThird");
    }

    private void a(com.kwad.components.core.webview.a aVar) {
        x xVar = new x();
        this.w = xVar;
        aVar.a(xVar);
        aVar.a(new u(this, this.D));
        com.kwad.components.core.c.a.b bVar = new com.kwad.components.core.c.a.b(this.f2681b);
        aVar.a(new f(this.s, bVar, r(), true));
        aVar.a(new com.kwad.components.core.webview.jshandler.d(this.s, bVar, r(), true, 0, false));
        aVar.a(new z(this.s, bVar));
        aVar.a(new m(this.s));
        aVar.a(new v(this.s));
        aVar.a(new p(this.s));
        aVar.a(new i(this.s));
        aVar.a(new ac(new ac.a() { // from class: com.kwad.components.core.page.c.7
            @Override // com.kwad.components.core.webview.jshandler.ac.a
            public final void a() {
                if (com.kwad.sdk.core.response.a.b.x(c.this.f2681b)) {
                    com.kwad.components.core.c.kwai.b.a(new b.a().a(c.this.f2680a).a(c.this.f2681b).a(com.kwad.sdk.core.response.a.b.w(c.this.f2681b)).a());
                }
            }
        }));
        w wVar = new w();
        this.C = wVar;
        aVar.a(wVar);
    }

    private void b(b bVar) {
        com.kwad.components.core.kwai.a aVar;
        if (bVar == null || (aVar = this.u) == null) {
            return;
        }
        aVar.a(bVar.f2691b);
        this.u.b(bVar.f2690a);
    }

    private void b(KsAdWebView ksAdWebView) {
        p();
        com.kwad.components.core.webview.a aVar = new com.kwad.components.core.webview.a(ksAdWebView);
        this.q = aVar;
        a(aVar);
        ksAdWebView.addJavascriptInterface(this.q, "KwaiAd");
    }

    private void c(b bVar) {
        this.B = TextUtils.equals(bVar.c, com.kwad.sdk.core.response.a.a.N(com.kwad.sdk.core.response.a.d.i(this.f2681b)));
        String aC = this.A ? bVar.d : (this.f2681b.adInfoList == null || this.f2681b.adInfoList.size() <= 0 || this.f2681b.adInfoList.get(0) == null) ? "详情页面" : com.kwad.sdk.core.response.a.a.aC(com.kwad.sdk.core.response.a.d.i(this.f2681b));
        com.kwad.components.core.kwai.a aVar = new com.kwad.components.core.kwai.a(this.d);
        this.u = aVar;
        aVar.a(new com.kwad.components.core.kwai.b(aC));
        this.u.a(new a.AbstractC0284a() { // from class: com.kwad.components.core.page.c.5
            @Override // com.kwad.components.core.kwai.a.AbstractC0284a
            public final void a(View view) {
                if (c.this.e == null || !c.this.e.canGoBack()) {
                    if (c.this.v == null) {
                        return;
                    }
                    c.this.v.onBackBtnClicked(view);
                    return;
                }
                c.this.e.goBack();
                if (!c.this.B) {
                    return;
                }
                com.kwad.sdk.core.report.a.j(c.this.f2681b);
            }

            @Override // com.kwad.components.core.kwai.a.AbstractC0284a
            public final void b(View view) {
                if (c.this.e == null || !c.this.e.canGoBack()) {
                    if (c.this.v == null) {
                        return;
                    }
                    c.this.v.onCloseBtnClicked(view);
                    return;
                }
                c.this.e.goBack();
                if (!c.this.B) {
                    return;
                }
                com.kwad.sdk.core.report.a.j(c.this.f2681b);
            }
        });
    }

    private void f() {
        if (com.kwad.sdk.core.response.a.d.q(this.f2681b)) {
            this.f.setVisibility(0);
            if (!this.f2681b.mRewardVerifyCalled) {
                k();
                this.k.postDelayed(new Runnable() { // from class: com.kwad.components.core.page.c.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (c.this.l) {
                            c.this.k.postDelayed(this, 500L);
                            return;
                        }
                        if (c.this.t <= 0) {
                            c.this.g.setText("任务已完成");
                            c.this.h.setVisibility(8);
                            c.this.i.setVisibility(8);
                            c.this.j.setVisibility(8);
                            g gVar = (g) com.kwad.sdk.components.c.a(g.class);
                            if (gVar != null) {
                                gVar.a();
                            }
                        } else {
                            c.this.k();
                            c.this.k.postDelayed(this, 1000L);
                        }
                        c.i(c.this);
                    }
                }, 1000L);
                return;
            }
            this.g.setText("任务已完成");
            this.h.setVisibility(8);
            this.i.setVisibility(8);
            this.j.setVisibility(8);
        }
    }

    private void g() {
        a((WebView) this.e);
        this.e.setClientConfig(this.e.getClientConfig().a(this.f2681b).a(q()).a(j()).a(h()).a(i()));
        if (com.kwad.sdk.core.response.a.a.f(com.kwad.sdk.core.response.a.d.i(this.f2681b))) {
            o();
            a(this.e);
        } else if (this.c == 4) {
            this.f2681b.interactLandingPageShowing = true;
            o();
            b(this.e);
        }
        this.e.loadUrl(this.D);
        this.e.b();
    }

    private KsAdWebView.b h() {
        return new KsAdWebView.b() { // from class: com.kwad.components.core.page.c.2
            @Override // com.kwad.components.core.webview.KsAdWebView.b
            public final void a() {
                if (c.this.C != null) {
                    c.this.C.c();
                }
            }

            @Override // com.kwad.components.core.webview.KsAdWebView.b
            public final void b() {
                if (c.this.C != null) {
                    c.this.C.d();
                }
            }
        };
    }

    static /* synthetic */ int i(c cVar) {
        int i = cVar.t;
        cVar.t = i - 1;
        return i;
    }

    private KsAdWebView.c i() {
        return new KsAdWebView.c() { // from class: com.kwad.components.core.page.c.3
            @Override // com.kwad.components.core.webview.KsAdWebView.c
            public final void a() {
                if (!c.this.A || c.this.m.getVisibility() != 0) {
                    return;
                }
                c.this.m.setVisibility(8);
            }
        };
    }

    private KsAdWebView.d j() {
        return new KsAdWebView.d() { // from class: com.kwad.components.core.page.c.4
            @Override // com.kwad.components.core.webview.KsAdWebView.d
            public final void a() {
            }

            @Override // com.kwad.components.core.webview.KsAdWebView.d
            public final void a(int i, String str) {
                c.this.z = false;
            }

            @Override // com.kwad.components.core.webview.KsAdWebView.d
            public final void b() {
                c.this.z = true;
                if (c.this.y) {
                    c.this.c();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        this.h.setText(l());
        this.j.setText(m());
    }

    private String l() {
        int i = this.t / 60;
        StringBuilder sb = i >= 10 ? new StringBuilder() : new StringBuilder("0");
        sb.append(i);
        return sb.toString();
    }

    private String m() {
        int i = this.t % 60;
        StringBuilder sb = i >= 10 ? new StringBuilder() : new StringBuilder("0");
        sb.append(i);
        return sb.toString();
    }

    private void n() {
        LinearLayout linearLayout = (LinearLayout) a(R.id.ksad_web_tip_bar);
        this.m = linearLayout;
        if (this.A) {
            linearLayout.setVisibility(8);
            return;
        }
        this.n = (TextView) a(R.id.ksad_web_tip_bar_textview);
        ImageView imageView = (ImageView) a(R.id.ksad_web_tip_close_btn);
        this.o = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.c.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.this.m.setVisibility(8);
            }
        });
        AdInfo i = com.kwad.sdk.core.response.a.d.i(this.f2681b);
        boolean aj = com.kwad.sdk.core.response.a.a.aj(i);
        String af = com.kwad.sdk.core.response.a.a.af(i);
        if (!aj) {
            this.m.setVisibility(8);
            return;
        }
        this.m.setVisibility(0);
        this.n.setText(af);
        this.n.setSelected(true);
    }

    private void o() {
        com.kwad.sdk.core.webview.b bVar = new com.kwad.sdk.core.webview.b();
        this.s = bVar;
        bVar.a(this.f2681b);
        this.s.f3527a = 0;
        this.s.e = this.e;
        this.s.d = this.p;
    }

    private void p() {
        com.kwad.components.core.webview.a aVar = this.q;
        if (aVar != null) {
            aVar.a();
            this.q = null;
        }
        com.kwad.components.core.webview.a.a aVar2 = this.r;
        if (aVar2 != null) {
            aVar2.a();
            this.r = null;
        }
    }

    private u.b q() {
        u.b bVar = new u.b();
        bVar.p = 0;
        bVar.C = this.c;
        return bVar;
    }

    private com.kwad.sdk.core.webview.a.kwai.a r() {
        return new com.kwad.sdk.core.webview.a.kwai.a() { // from class: com.kwad.components.core.page.c.8
            @Override // com.kwad.sdk.core.webview.a.kwai.a
            public final void a(com.kwad.sdk.core.webview.a.a.a aVar) {
            }
        };
    }

    public final View a() {
        return this.d;
    }

    public final void a(a aVar) {
        this.v = aVar;
    }

    public final void a(b bVar) {
        if (this.f2681b == null) {
            return;
        }
        this.D = bVar.c;
        this.A = !TextUtils.isEmpty(bVar.d) && !TextUtils.isEmpty(bVar.c);
        this.e = (KsAdWebView) a(R.id.ksad_video_webview);
        this.p = (ViewGroup) a(R.id.ksad_landing_page_root);
        this.f = (LinearLayout) a(R.id.ksad_reward_land_page_open_tip);
        this.g = (TextView) a(R.id.ksad_reward_land_page_open_desc);
        this.h = (TextView) a(R.id.ksad_reward_land_page_open_minute);
        this.i = (TextView) a(R.id.ksad_reward_land_page_open_colon);
        this.j = (TextView) a(R.id.ksad_reward_land_page_open_second);
        n();
        c(bVar);
        g();
        b(bVar);
        f();
    }

    @Override // com.kwad.components.core.webview.jshandler.u.b
    public final void a(u.a aVar) {
        this.x = aVar.f2948a;
    }

    public final boolean b() {
        return this.x == 1;
    }

    public final void c() {
        if (!this.z) {
            return;
        }
        x xVar = this.w;
        if (xVar != null) {
            xVar.c();
        }
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        x xVar2 = this.w;
        if (xVar2 != null) {
            xVar2.d();
        }
        if (!com.kwad.sdk.core.response.a.d.q(this.f2681b)) {
            return;
        }
        this.l = false;
    }

    public final void d() {
        x xVar = this.w;
        if (xVar != null) {
            xVar.e();
        }
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        x xVar2 = this.w;
        if (xVar2 != null) {
            xVar2.f();
        }
        if (com.kwad.sdk.core.response.a.d.q(this.f2681b)) {
            this.l = true;
        }
    }

    public final void e() {
        KsAdWebView ksAdWebView = this.e;
        if (ksAdWebView != null) {
            ksAdWebView.c();
            this.e = null;
        }
        if (com.kwad.sdk.core.response.a.d.q(this.f2681b)) {
            this.k.removeCallbacksAndMessages(null);
        }
    }
}
