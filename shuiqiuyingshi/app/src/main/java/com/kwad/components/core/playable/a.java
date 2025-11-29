package com.kwad.components.core.playable;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.c.a.b;
import com.kwad.components.core.webview.KsAdWebView;
import com.kwad.components.core.webview.jshandler.a;
import com.kwad.components.core.webview.jshandler.ad;
import com.kwad.components.core.webview.jshandler.j;
import com.kwad.components.core.webview.jshandler.k;
import com.kwad.components.core.webview.jshandler.p;
import com.kwad.components.core.webview.jshandler.u;
import com.kwad.components.core.webview.jshandler.x;
import com.kwad.sdk.core.config.d;
import com.kwad.sdk.core.report.u;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes6.dex */
public final class a implements a.c {

    /* renamed from: a */
    private final KsAdWebView f2737a;

    /* renamed from: b */
    private long f2738b;
    private AdBaseFrameLayout c;
    private Context d;
    private AdTemplate e;
    private b f;
    private com.kwad.components.core.webview.a g;
    private x h;
    private int i;
    private PlayableSource j = PlayableSource.UNKNOWN_TRYPLAY_ENTRY_SOURCE;
    private List<u.b> k = new CopyOnWriteArrayList();

    /* renamed from: com.kwad.components.core.playable.a$a */
    /* loaded from: classes6.dex */
    public static class C0288a implements ad.b {

        /* renamed from: a */
        private final WeakReference<a> f2741a;

        public C0288a(a aVar) {
            this.f2741a = new WeakReference<>(aVar);
        }

        @Override // com.kwad.components.core.webview.jshandler.ad.b
        public final void a(int i) {
            a aVar = this.f2741a.get();
            if (aVar != null) {
                aVar.a(i);
            }
        }
    }

    public a(KsAdWebView ksAdWebView) {
        this.f2737a = ksAdWebView;
        ksAdWebView.setOnTouchListener(new View.OnTouchListener() { // from class: com.kwad.components.core.playable.a.1
            {
                a.this = this;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 0) {
                    a.this.f2738b = SystemClock.elapsedRealtime();
                    return false;
                }
                return false;
            }
        });
        a(ksAdWebView);
    }

    public void a(int i) {
        if (f() == null) {
            return;
        }
        long ab = d.ab();
        if (ab > 0 && SystemClock.elapsedRealtime() - this.f2738b > ab) {
            return;
        }
        u.b bVar = new u.b();
        bVar.c = i;
        bVar.i = this.c.getTouchCoords();
        com.kwad.components.core.c.a.a.a(new a.C0278a(this.d).a(this.e).a(this.f).a(false).a(bVar).c(true));
    }

    private static void a(KsAdWebView ksAdWebView) {
        if (Build.VERSION.SDK_INT < 17 || !d.aa()) {
            return;
        }
        ksAdWebView.getSettings().setMediaPlaybackRequiresUserGesture(false);
    }

    private void a(com.kwad.sdk.core.webview.b bVar, com.kwad.components.core.webview.a aVar, b bVar2) {
        aVar.a(new ad(bVar, bVar2, new C0288a(this)));
        aVar.a(new com.kwad.components.core.webview.jshandler.u(new u.b() { // from class: com.kwad.components.core.playable.a.2
            {
                a.this = this;
            }

            @Override // com.kwad.components.core.webview.jshandler.u.b
            public final void a(u.a aVar2) {
                a.this.i = aVar2.f2948a;
                if (aVar2.f2948a == 1 && a.this.e != null) {
                    com.kwad.sdk.core.report.a.n(a.this.e);
                }
                for (u.b bVar3 : a.this.k) {
                    bVar3.a(aVar2);
                }
            }
        }, e()));
        aVar.a(new p(bVar));
        this.h = new x();
        aVar.a(new k());
        aVar.a(new j(bVar));
        aVar.a(new com.kwad.components.core.webview.b.j());
        aVar.a(this.h);
        aVar.a(new com.kwad.components.core.webview.jshandler.a(this));
    }

    private String e() {
        AdTemplate adTemplate = this.e;
        return adTemplate == null ? "" : com.kwad.sdk.core.response.a.a.at(com.kwad.sdk.core.response.a.d.i(adTemplate));
    }

    private AdTemplate f() {
        return this.e;
    }

    private void g() {
        com.kwad.components.core.webview.a aVar = this.g;
        if (aVar != null) {
            aVar.a();
            this.g = null;
        }
    }

    public final void a() {
        com.kwad.components.core.webview.a aVar = this.g;
        if (aVar != null) {
            aVar.a();
            this.g = null;
        }
    }

    public final void a(PlayableSource playableSource) {
        if (playableSource != null) {
            this.j = playableSource;
        }
        if (this.f2737a == null) {
            return;
        }
        com.kwad.sdk.core.d.b.a("PlayableViewHelper", "showPlayable");
        x xVar = this.h;
        if (xVar != null) {
            xVar.c();
        }
        this.f2737a.setVisibility(0);
        x xVar2 = this.h;
        if (xVar2 == null) {
            return;
        }
        xVar2.d();
    }

    @Override // com.kwad.components.core.webview.jshandler.a.c
    public final void a(com.kwad.components.core.webview.jshandler.a aVar, String str) {
        if ("playableSrc".equals(str)) {
            aVar.a(this.j);
        }
    }

    public final void a(u.b bVar) {
        this.k.add(bVar);
    }

    public final void a(AdTemplate adTemplate, AdBaseFrameLayout adBaseFrameLayout, b bVar) {
        if (this.f2737a == null) {
            com.kwad.sdk.core.d.b.d("PlayableViewHelper", "registerJsBridge mPlayableView is null");
            return;
        }
        this.d = adBaseFrameLayout.getContext();
        this.c = adBaseFrameLayout;
        this.e = adTemplate;
        this.f = bVar;
        this.i = -1;
        com.kwad.sdk.core.webview.b bVar2 = new com.kwad.sdk.core.webview.b();
        bVar2.a(adTemplate);
        bVar2.f3527a = 0;
        bVar2.f3528b = this.c;
        bVar2.d = this.c;
        bVar2.e = this.f2737a;
        g();
        com.kwad.components.core.webview.a aVar = new com.kwad.components.core.webview.a(this.f2737a);
        this.g = aVar;
        a(bVar2, aVar, bVar);
        this.f2737a.addJavascriptInterface(this.g, "KwaiAd");
    }

    public final void b() {
        if (this.e == null || this.f2737a == null) {
            return;
        }
        String e = e();
        if (!TextUtils.isEmpty(e)) {
            this.f2737a.loadUrl(e);
        }
        com.kwad.sdk.core.report.a.o(this.e);
    }

    public final void b(u.b bVar) {
        this.k.remove(bVar);
    }

    public final void c() {
        com.kwad.sdk.core.d.b.a("PlayableViewHelper", "showPlayable");
        if (this.f2737a == null) {
            return;
        }
        x xVar = this.h;
        if (xVar != null) {
            xVar.e();
        }
        this.f2737a.setVisibility(8);
        x xVar2 = this.h;
        if (xVar2 != null) {
            xVar2.f();
        }
        this.f2737a.reload();
    }

    public final boolean d() {
        return this.f2737a != null && this.i == 1;
    }
}
