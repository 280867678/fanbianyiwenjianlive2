package com.kwad.components.ad.splashscreen.d;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.kwad.components.ad.splashscreen.e;
import com.kwad.components.ad.splashscreen.f;
import com.kwad.components.core.webview.KsAdWebView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class b implements com.kwad.sdk.widget.c {

    /* renamed from: a  reason: collision with root package name */
    private ViewGroup f2427a;

    /* renamed from: b  reason: collision with root package name */
    private ViewStub f2428b;
    private KsAdWebView c;
    private ViewGroup d;
    private View e;
    private AdTemplate f;
    private AdInfo g;
    private TextView h;
    private boolean i;
    private f j;
    private com.kwad.sdk.widget.f k;
    private com.kwad.components.core.c.a.b l;
    private a m;

    public b(ViewGroup viewGroup, ViewStub viewStub, KsAdWebView ksAdWebView, boolean z, com.kwad.components.core.c.a.b bVar) {
        this.f2427a = viewGroup;
        this.f2428b = viewStub;
        this.c = ksAdWebView;
        this.l = bVar;
        this.i = z;
    }

    private void a(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        this.e = viewGroup.findViewById(R.id.ksad_splash_actionbar_native);
        this.h = (TextView) viewGroup.findViewById(R.id.ksad_splash_actionbar_text);
        this.k = new com.kwad.sdk.widget.f(this.e.getContext(), this.e, this);
        this.e.getContext();
        a(e.a(this.f, this.g, this.l, 4));
    }

    private void a(e eVar) {
        if (eVar == null) {
            return;
        }
        a(eVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        TextView textView = this.h;
        if (textView == null || str == null) {
            return;
        }
        textView.setText(str);
    }

    private void a(boolean z, boolean z2) {
        f fVar = this.j;
        if (fVar != null) {
            fVar.a(z, z2);
        }
    }

    public final void a() {
        com.kwad.sdk.core.d.b.a("SplashActionBarNativeHelper", "rollBackToNative mRootViewStub: " + this.f2428b + ", mSplashWebView: " + this.c);
        if (this.c == null) {
            return;
        }
        if (this.d == null) {
            ViewStub viewStub = this.f2428b;
            this.d = (ViewGroup) ((viewStub == null || viewStub.getParent() == null) ? this.f2427a.findViewById(R.id.ksad_splash_actionbar_native_root) : this.f2428b.inflate());
            a(this.d);
        }
        ViewGroup viewGroup = this.d;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(0);
        this.c.setVisibility(8);
    }

    public final void a(f fVar) {
        this.j = fVar;
    }

    public final void a(AdTemplate adTemplate) {
        a aVar;
        this.f = adTemplate;
        a aVar2 = this.m;
        if (aVar2 == null) {
            this.m = new a(this.f2428b.getContext(), this.f) { // from class: com.kwad.components.ad.splashscreen.d.b.1
                @Override // com.kwad.components.ad.splashscreen.d.a
                protected final void a(String str) {
                    b.this.a(str);
                }
            };
        } else {
            aVar2.a(adTemplate);
        }
        if (adTemplate != null) {
            this.g = d.i(adTemplate);
        }
        com.kwad.components.core.c.a.b bVar = this.l;
        if (bVar == null || (aVar = this.m) == null) {
            return;
        }
        bVar.a(aVar);
    }

    @Override // com.kwad.sdk.widget.c
    public final void a_(View view) {
        a(true, view.equals(this.e));
    }

    public final void b() {
        a aVar;
        com.kwad.components.core.c.a.b bVar = this.l;
        if (bVar == null || (aVar = this.m) == null) {
            return;
        }
        bVar.b(aVar);
    }

    @Override // com.kwad.sdk.widget.c
    public final void b(View view) {
        if (!this.i) {
            return;
        }
        a(false, view.equals(this.e));
    }
}
