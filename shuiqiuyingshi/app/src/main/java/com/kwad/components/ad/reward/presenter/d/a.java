package com.kwad.components.ad.reward.presenter.d;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.kwad.components.ad.reward.c.i;
import com.kwad.components.ad.reward.g.d;
import com.kwad.components.ad.reward.i.c;
import com.kwad.components.ad.reward.i.e;
import com.kwad.components.ad.reward.i.v;
import com.kwad.components.ad.reward.l;
import com.kwad.components.core.webview.KsAdWebView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.utils.ae;
import com.kwad.sdk.widget.KSFrameLayout;
import com.kwad.sdk.widget.f;

/* loaded from: classes6.dex */
public final class a extends com.kwad.components.ad.reward.presenter.a implements c.a, com.kwad.sdk.core.webview.a.kwai.a, com.kwad.sdk.widget.c {

    /* renamed from: b  reason: collision with root package name */
    private ViewGroup f2157b;
    private v c;
    private ViewGroup d;
    private e e;
    private c f;
    private c g;
    private com.kwad.components.ad.reward.g.kwai.a h;
    private final i i = new i() { // from class: com.kwad.components.ad.reward.presenter.d.a.1
        @Override // com.kwad.components.ad.reward.c.i
        public final void a() {
            if (a.this.f != null) {
                a.this.f.b();
            }
            if (a.this.g != null) {
                a.this.g.b();
            }
        }
    };

    private void a(View view, boolean z) {
        int id = view.getId();
        if (id == R.id.ksad_reward_apk_info_card_native_container || id == R.id.ksad_activity_apk_info_area_native) {
            b(z, 2);
        }
    }

    private void a(AdBaseFrameLayout adBaseFrameLayout) {
        Context u;
        float f;
        if (!ae.e(u())) {
            com.kwad.sdk.core.d.b.a("LandPageOpenTaskPresenter", "initBottomActionBar screen is horizontal");
            return;
        }
        ((ViewStub) b(R.id.ksad_reward_apk_info_stub)).inflate();
        KSFrameLayout kSFrameLayout = (KSFrameLayout) b(R.id.ksad_reward_apk_info_card_root);
        kSFrameLayout.setRadius(u().getResources().getDimension(R.dimen.ksad_reward_apk_info_card_step_icon_radius));
        int size = com.kwad.sdk.core.response.a.c.f(this.f2092a.g).size();
        kSFrameLayout.setRatio(0.0f);
        if (size == 0) {
            u = u();
            f = 136.0f;
        } else {
            u = u();
            f = 155.0f;
        }
        com.kwad.sdk.b.kwai.a.b(kSFrameLayout, com.kwad.sdk.b.kwai.a.a(u, f));
        ViewGroup viewGroup = (ViewGroup) b(R.id.ksad_reward_apk_info_card_native_container);
        this.d = viewGroup;
        viewGroup.setClickable(true);
        new f(this.d, this);
        c cVar = new c(this.d);
        this.f = cVar;
        cVar.a(this);
        this.f.a(this.f2092a.g, true);
        e eVar = new e((KsAdWebView) b(R.id.ksad_reward_apk_info_card_h5), this.d, null, this);
        this.e = eVar;
        eVar.a(this.f2092a.g, adBaseFrameLayout);
    }

    private void b(boolean z, int i) {
        this.f2092a.a(u(), z ? 1 : 153, i);
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        com.kwad.sdk.core.d.b.a("LandPageOpenTaskPresenter", "onBind");
        if (!l.b(this.f2092a.g)) {
            return;
        }
        this.h = d.b();
        this.f2092a.C = this.h;
        com.kwad.components.ad.reward.c.a().a(this.i);
        AdBaseFrameLayout adBaseFrameLayout = (AdBaseFrameLayout) b(R.id.ksad_root_container);
        ViewGroup viewGroup = (ViewGroup) b(R.id.ksad_activity_apk_info_area_native);
        this.f2157b = viewGroup;
        if (viewGroup != null) {
            viewGroup.setClickable(true);
            this.f2157b.setVisibility(8);
            new f(this.f2157b, this);
            c cVar = new c(this.f2157b);
            this.g = cVar;
            cVar.a(this);
            this.g.a(this.f2092a.g, false);
            ((KSFrameLayout) b(R.id.ksad_right_area_webview_container)).setWidthBasedRatio(false);
            v vVar = new v((KsAdWebView) b(R.id.ksad_right_area_webview), this.f2157b, null, this);
            this.c = vVar;
            vVar.a(this.f2092a.g, adBaseFrameLayout);
        }
        a(adBaseFrameLayout);
    }

    @Override // com.kwad.sdk.core.webview.a.kwai.a
    public final void a(com.kwad.sdk.core.webview.a.a.a aVar) {
    }

    @Override // com.kwad.components.ad.reward.i.c.a
    public final void a(boolean z, int i) {
        b(z, 1);
    }

    @Override // com.kwad.sdk.widget.c
    public final void a_(View view) {
        a(view, true);
    }

    @Override // com.kwad.sdk.widget.c
    public final void b(View view) {
        if (com.kwad.sdk.core.response.a.c.d(this.f2092a.g)) {
            a(view, false);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        com.kwad.sdk.core.d.b.a("LandPageOpenTaskPresenter", "onUnbind");
        e eVar = this.e;
        if (eVar != null) {
            eVar.a();
            this.e = null;
        }
        c cVar = this.g;
        if (cVar != null) {
            cVar.a();
        }
        com.kwad.components.ad.reward.c.a().b(this.i);
        this.f2092a.C = null;
    }
}
