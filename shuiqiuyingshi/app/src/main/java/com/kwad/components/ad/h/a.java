package com.kwad.components.ad.h;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.kwad.components.core.webview.KsAdWebView;
import com.kwad.components.core.webview.kwai.c;
import com.kwad.sdk.R;
import com.kwad.sdk.core.report.u;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    protected View f1656a;
    private AdBaseFrameLayout c;
    private long d;
    private Activity e;
    private ImageView f;
    private KsAdWebView g;
    private boolean h;
    private boolean i;
    private AdTemplate j;
    private AbstractC0238a k;
    private FrameLayout m;
    private com.kwad.sdk.core.webview.a.kwai.a n;
    private b o;
    private c.a s;
    private c t;

    /* renamed from: b  reason: collision with root package name */
    private boolean f1657b = true;
    private Handler l = new Handler(Looper.getMainLooper());
    private boolean p = false;
    private boolean q = false;
    private boolean r = false;

    /* renamed from: com.kwad.components.ad.h.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public interface AbstractC0238a {
    }

    /* loaded from: classes6.dex */
    public interface b {
        void a(boolean z);
    }

    /* loaded from: classes6.dex */
    public interface c {
        void d();
    }

    private static String a(AdTemplate adTemplate) {
        return com.kwad.sdk.core.response.a.a.N(d.i(adTemplate));
    }

    private void c() {
        this.m.removeAllViews();
        this.m.setVisibility(4);
        this.f1656a = com.kwad.sdk.b.kwai.a.a((ViewGroup) this.m, f(), true);
        KsAdWebView ksAdWebView = (KsAdWebView) this.m.findViewById(R.id.ksad_web_card_webView);
        this.g = ksAdWebView;
        ksAdWebView.setBackgroundColor(-1);
        u.b bVar = new u.b();
        bVar.p = 1;
        c.a a2 = this.g.getClientConfig().a(false).b(false).a(bVar).a(this.j).a(e()).a(d());
        this.s = a2;
        this.g.setClientConfig(a2);
        this.g.setDownloadListener(new DownloadListener() { // from class: com.kwad.components.ad.h.a.1
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                a.this.q = true;
                if (a.this.o != null) {
                    a.this.o.a(a.this.g());
                }
            }
        });
        ImageView imageView = (ImageView) this.f1656a.findViewById(R.id.ksad_end_close_btn);
        this.f = imageView;
        imageView.setVisibility(8);
        this.f.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.h.a.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (a.this.t != null) {
                    a.this.t.d();
                }
            }
        });
    }

    private KsAdWebView.d d() {
        return new KsAdWebView.d() { // from class: com.kwad.components.ad.h.a.3
            @Override // com.kwad.components.core.webview.KsAdWebView.d
            public final void a() {
            }

            @Override // com.kwad.components.core.webview.KsAdWebView.d
            public final void a(int i, String str) {
                a.this.f1657b = true;
                if (a.this.o != null) {
                    a.this.o.a(a.this.g());
                }
            }

            @Override // com.kwad.components.core.webview.KsAdWebView.d
            public final void b() {
                if (a.this.o != null) {
                    a.this.o.a(a.this.g());
                }
            }
        };
    }

    private KsAdWebView.b e() {
        return new KsAdWebView.b() { // from class: com.kwad.components.ad.h.a.4
            @Override // com.kwad.components.core.webview.KsAdWebView.b
            public final void a() {
                a.this.p = true;
                if (a.this.o != null) {
                    a.this.o.a(a.this.g());
                }
            }

            @Override // com.kwad.components.core.webview.KsAdWebView.b
            public final void b() {
                a.this.p = true;
                if (a.this.o != null) {
                    a.this.o.a(a.this.g());
                }
            }
        };
    }

    private static int f() {
        return R.layout.ksad_ad_landingpage_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g() {
        return this.r ? !this.f1657b : !this.f1657b && !this.p && !this.q;
    }

    private boolean h() {
        if (!g()) {
            FrameLayout frameLayout = this.m;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            return false;
        }
        FrameLayout frameLayout2 = this.m;
        if (frameLayout2 == null) {
            return true;
        }
        frameLayout2.setVisibility(0);
        return true;
    }

    public final a a(boolean z) {
        this.i = z;
        return this;
    }

    public final void a() {
        this.m.setVisibility(4);
        String a2 = a(this.j);
        if (TextUtils.isEmpty(a2)) {
            return;
        }
        this.g.loadUrl(a2);
    }

    public final void a(Activity activity) {
        this.e = activity;
    }

    public final void a(FrameLayout frameLayout, AdBaseFrameLayout adBaseFrameLayout, AdTemplate adTemplate) {
        this.m = frameLayout;
        this.c = adBaseFrameLayout;
        this.j = adTemplate;
        c();
        this.f1657b = false;
    }

    public final void a(AbstractC0238a abstractC0238a) {
        this.k = abstractC0238a;
    }

    public final void a(b bVar) {
        this.o = bVar;
    }

    public final void a(c cVar) {
        this.t = cVar;
    }

    public final void a(com.kwad.sdk.core.webview.a.kwai.a aVar) {
        this.n = aVar;
    }

    public final boolean b() {
        boolean h = h();
        this.r = true;
        if (h && this.e != null) {
            if (this.g.getClientConfig() != null) {
                this.g.getClientConfig().a(true);
                this.g.getClientConfig().b(true);
            }
            this.c.a(new View.OnTouchListener() { // from class: com.kwad.components.ad.h.a.5
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getX() > a.this.f.getX() && motionEvent.getX() - a.this.f.getX() < a.this.f.getWidth() && motionEvent.getY() > a.this.f.getY() && motionEvent.getY() - a.this.f.getY() < a.this.f.getHeight()) {
                        com.kwad.sdk.core.d.b.a("LandingPageWebCard", "onClick backIcon");
                        return false;
                    }
                    if (motionEvent.getAction() == 0) {
                        a.this.d = SystemClock.elapsedRealtime();
                    } else if (motionEvent.getAction() == 1) {
                        long elapsedRealtime = SystemClock.elapsedRealtime() - a.this.d;
                        if (a.this.d > 0 && elapsedRealtime > 30 && elapsedRealtime < 500) {
                            com.kwad.sdk.core.report.a.a(a.this.j, 155, a.this.c.getTouchCoords());
                            if (!a.this.h) {
                                a.this.h = true;
                                if (a.this.n != null) {
                                    com.kwad.sdk.core.webview.a.a.a aVar = new com.kwad.sdk.core.webview.a.a.a();
                                    aVar.c = 3;
                                    a.this.n.a(aVar);
                                }
                            }
                        }
                        a.this.d = 0L;
                    }
                    return false;
                }
            });
            long u = com.kwad.sdk.core.response.a.a.u(d.i(this.j));
            if (u == 0 || !this.i) {
                this.f.setVisibility(0);
            } else {
                this.l.postDelayed(new Runnable() { // from class: com.kwad.components.ad.h.a.6
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (a.this.e == null || a.this.e.isFinishing()) {
                            return;
                        }
                        a.this.f.setVisibility(0);
                        a.this.f.setAlpha(0.0f);
                        a.this.f.animate().alpha(1.0f).setDuration(500L).start();
                    }
                }, u);
            }
            KsAdWebView ksAdWebView = this.g;
            if (ksAdWebView != null) {
                ksAdWebView.b();
            }
        }
        return h;
    }
}
